CREATE OR REPLACE FORCE VIEW EPISVOC.GN_GLCODE_WISE_REPORT_VW
(ZONE_ID, TRANSACTION_DT, ASST_REFUND_TYPE, GL_CODE, GL_DESCRIPTION, 
 CFS_REFUND_NO, ASST_REFUND_DATE, VESSEL_NO, VESSEL_NAME, AGENT_CUSTOMER_ID, 
 AGENT, CR_AMT, CR_ST, CR_E_CESS, CR_HE_CESS, 
 CR_TDS, CR_TOTAL, DR_AMT, DR_ST, DR_E_CESS, 
 DR_HE_CESS, DR_TDS, DR_TOTAL, CASH_REF, M_T_FLAG)
AS 
(
select ZONE_ID, TRANSACTION_DT, ASST_REFUND_TYPE, /*AGENT_CATEGORY,*/ GL_CODE, 
 GL_DESCRIPTION, CFS_REFUND_NO, ASST_REFUND_DATE, VESSEL_NO, VESSEL_NAME, 
 AGENT_CUSTOMER_ID, AGENT, sum(CR_AMT) CR_AMT, sum(CR_ST) CR_ST, sum(CR_E_CESS) CR_E_CESS, 
 sum(CR_HE_CESS) CR_HE_CESS, sum(CR_TDS) CR_TDS, sum(CR_TOTAL) CR_TOTAL, sum(DR_AMT) DR_AMT, sum(DR_ST) DR_ST, 
 sum(DR_E_CESS) DR_E_CESS, sum(DR_HE_CESS) DR_HE_CESS, sum(DR_TDS) DR_TDS, sum(DR_TOTAL) DR_TOTAL, CASH_BOOK_REF_NO, M_T_FLAG
 from
 (
(SELECT a.zone_id,to_date(a.transaction_dt,'dd-mm-rrrr') TRANSACTION_DT, 'A' ASST_REFUND_TYPE, /*a.agent_category,*/ a.gl_code,
           b.gl_description, a.ref_cfs_no CFS_REFUND_NO, to_date(a.ref_assessment_date,'dd-mm-rrrr') ASST_REFUND_DATE, a.vessel_no,
           a.vessel_name, a.agent_customer_id, a.agent_customer_name AS AGENT,
           (nvl(a.ref_assess_amt,0) - nvl(a.ref_refund_amt,0)) CR_AMT, 
           (nvl(a.ref_assess_st,0) - nvl(a.ref_refund_st,0)) CR_ST,
           (nvl(a.ref_assess_edu_cess,0) - nvl(a.ref_refund_edu_cess,0)) CR_E_CESS ,
           (nvl(a.ref_assess_h_edu_cess,0) - nvl(a.ref_refund_h_edu_cess,0)) CR_HE_CESS,
           (nvl(a.ref_assess_tds,0) - nvl(a.ref_refund_tds,0))  CR_TDS,
           (nvl(a.ref_assess_tot_amt,0) - nvl(a.ref_refund_tot_amt,0)) CR_TOTAL,
           0 DR_AMT,0 DR_ST,0 DR_E_CESS,0 DR_HE_CESS,0 DR_TDS,0 DR_TOTAL,A.CASH_BOOK_REF_NO,
           case when substr(a.ref_cfs_no,-3) in ('PDS','PLT','BHC','ANC','LGT','PLO','TUG','WTS') 
           then 'Marine Assessment'
           when substr(a.ref_cfs_no,-3) = 'MSC' and a.ref_cfs_no in (select ass.misc_cfs_no from vs_t_misc_ass ass 
           where ass.marine_trafic_flag = 'M' and ass.misc_cfs_no = a.ref_cfs_no)
           then 'Marine Assessment'
           else 'Traffic Assessment'
           end m_t_flag
      FROM gn_th_invoice a, gn_m_gl b
     WHERE a.gl_code = b.gl_code
     AND   a.TYPE_OF_TRANSACTION = 'A' AND A.REF_CFS_NO not like '%CHD%'
     --AND A.PAYMENT_REALISED_FLAG='Y'
     )
    UNION
    (
    SELECT a.zone_id,to_date(a.transaction_dt,'dd-mm-rrrr') TRANSACTION_DT, 'R' ASST_REFUND_TYPE, /*a.agent_category,*/ a.gl_code,
           b.gl_description, a.ref_refund_no CFS_REFUND_NO, to_date(a.ref_refund_date,'dd-mm-rrrr') ASST_REFUND_DATE, a.vessel_no,
           a.vessel_name, a.agent_customer_id, a.agent_customer_name AS AGENT,
           0 CR_AMT,0 CR_ST,0 CR_E_CESS,0 CR_HE_CESS,0 CR_TDS,0 CR_TOTAL,
           (nvl(a.ref_refund_amt,0) - nvl(a.ref_assess_amt,0)) DR_AMT, 
           (nvl(a.ref_refund_st,0) - nvl(a.ref_assess_st,0)) DR_ST,
           (nvl(a.ref_refund_edu_cess,0) - nvl(a.ref_assess_edu_cess,0)) DR_E_CESS,
           (nvl(a.ref_refund_h_edu_cess,0) - nvl(a.ref_assess_h_edu_cess,0)) DR_HE_CESS,
           (nvl(a.ref_refund_tds,0) - nvl(a.ref_assess_tds,0)) DR_TDS, 
           (nvl(a.ref_refund_tot_amt,0) - nvl(a.ref_assess_tot_amt,0)) DR_TOTAL,
           A.CASH_BOOK_REF_NO,
            case when substr(a.ref_endorsement_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') 
           then 'Marine Refund'
           when substr(a.ref_endorsement_no ,-3) = 'MSE' and a.ref_endorsement_no in (select ass.endr_no from VS_TH_MISC_END ass 
           where ass.marine_trafic_flag = 'M' and ass.endr_no = a.ref_endorsement_no)
           then 'Marine Refund'
           else 'Traffic Refund'
           end m_t_flag
      FROM gn_th_invoice a, gn_m_gl b
     WHERE a.gl_code = b.gl_code AND a.ref_refund_amt > 0
     AND   a.TYPE_OF_TRANSACTION = 'E'  AND A.REF_ENDORSEMENT_NO not like '%CHD%'
     --AND A.PAYMENT_REALISED_FLAG='Y'    
     )
UNION
(SELECT 'CHD' zone_id, to_date(a.transaction_dt,'dd-mm-rrrr') TRANSACTION_DT, 'A' ASST_REFUND_TYPE, /*a.agent_category,*/ a.gl_code,
           b.gl_description, a.ref_cfs_no CFS_REFUND_NO, to_date(a.ref_assessment_date,'dd-mm-rrrr') ASST_REFUND_DATE, a.vessel_no,
           a.vessel_name, a.agent_customer_id, a.agent_customer_name AS AGENT,
           a.ref_assess_amt CR_AMT, a.REF_ASSESS_ST CR_ST,a.REF_ASSESS_EDU_CESS CR_E_CESS,a.REF_ASSESS_H_EDU_CESS CR_HE_CESS,a.REF_ASSESS_TDS CR_TDS,
           a.REF_ASSESS_TOT_AMT CR_TOTAL,0 DR_AMT,0 DR_ST,0 DR_E_CESS,0 DR_HE_CESS,0 DR_TDS,0 DR_TOTAL,A.CASH_BOOK_REF_NO,
           'CHD Assessment' m_t_flag
      FROM gn_th_invoice a, gn_m_gl b
     WHERE a.gl_code = b.gl_code
     AND   a.TYPE_OF_TRANSACTION = 'A' AND A.REF_CFS_NO like '%CHD%'
    -- AND A.PAYMENT_REALISED_FLAG='Y'
     )
)
group by ZONE_ID, TRANSACTION_DT, ASST_REFUND_TYPE, /*AGENT_CATEGORY,*/ GL_CODE, 
 GL_DESCRIPTION, CFS_REFUND_NO, ASST_REFUND_DATE, VESSEL_NO, VESSEL_NAME, 
 AGENT_CUSTOMER_ID, AGENT, CASH_BOOK_REF_NO, M_T_FLAG
 )
/



