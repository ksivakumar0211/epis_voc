CREATE OR REPLACE PROCEDURE EPISVOC.VS_TH_BILL_ENDR_INV_PROC (
p_endorse_no VS_TH_BILL_ENDR.BILL_ENDR_NO%TYPE,
p_end_service_type VARCHAR2,
p_agent_cd VS_TH_BILL_ENDR.PARTY_CD%TYPE,
p_vessel_no VS_TH_BILL_ENDR.VESSEL_NO%TYPE,
p_zone_id VS_TH_BILL_ENDR.ZONE_ID%TYPE,
p_created_by VS_TH_BILL_ENDR.CREATED_BY%TYPE,
p_created_on VS_TH_BILL_ENDR.CREATED_ON%TYPE
) IS
/* Change on 21-April-2013 due to logic change by ML */

/* As per Suvashis we are considering service code in curosr and also considering only endorsement service code  */
cursor c_gl_amt is
select x.ass_gl_code,x.ass_f_c_flag,nvl(x.ass_service_amt,0) ass_service_amt,nvl(x.ass_dl_amt,0) ass_dl_amt,nvl(x.ass_crane_amt,0) ass_crane_amt,
y.end_gl_code,y.end_f_c_flag,nvl(y.end_service_amt,0) end_service_amt,nvl(y.end_dl_amt,0) end_dl_amt,nvl(y.end_crane_amt,0) end_crane_amt,
(nvl(x.ass_service_amt,0) - nvl(y.end_service_amt,0)) service_refund,
(nvl(x.ass_dl_amt,0) - nvl(y.end_dl_amt,0)) dl_refund,
(nvl(x.ass_crane_amt,0) - nvl(y.end_crane_amt,0)) crane_refund
from
(SELECT GL_CODE ass_gl_code,a.STATUS_FOREIGN_COASTAL ass_f_c_flag, 
case 
when SUBSTR(b.SERV_REQ_ID, -3) in ('BHC') then
sum(b.BILL_AMT - NVL(b.DREDGING_LEVY,0) - NVL(b.EXMP_AMT,0)- NVL(PENALTY_AMT,0))
when SUBSTR(b.SERV_REQ_ID, -3) in ('PDS','PLT') then
sum(b.BILL_AMT - NVL(b.DREDGING_LEVY,0)- NVL(PENALTY_AMT,0))
else
sum(b.BILL_AMT- NVL(PENALTY_AMT,0))
end ass_service_amt,
sum(NVL(b.DREDGING_LEVY,0)) ass_dl_amt,
case 
when SUBSTR(b.SERV_REQ_ID, -3) in ('BHC') then
sum(NVL(b.EXMP_AMT,0))
else
0
end ass_crane_amt
FROM VS_TH_BILL_ASST a,VS_TD_BILL_ASST b
WHERE SUBSTR(b.SERV_REQ_ID, -3) = ( SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC') FROM dual)
AND A.BILL_ASST_NO = B.BILL_ASST_NO
AND A.VESSEL_NO = p_vessel_no
AND A.PARTY_CD = p_agent_cd
GROUP BY GL_CODE,a.STATUS_FOREIGN_COASTAL,SUBSTR(b.SERV_REQ_ID, -3)) X,
(SELECT GL_CODE end_gl_code,FC_FLAG end_f_c_flag,
case 
when SUBSTR(a.BILL_ENDR_NO,-3) in ('BHE') then
sum(b.BILL_AMT - NVL(b.DREDGING_LEVY,0) - NVL(b.EXMP_AMT,0))
when SUBSTR(a.BILL_ENDR_NO,-3) in ('PDE','PLE') then
sum(b.BILL_AMT - NVL(b.DREDGING_LEVY,0))
else
sum(b.BILL_AMT)
end end_service_amt,
sum(NVL(b.DREDGING_LEVY,0)) end_dl_amt,
case 
when SUBSTR(a.BILL_ENDR_NO,-3) in ('BHE') then
sum(NVL(b.EXMP_AMT,0))
else
0
end end_crane_amt
FROM VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
WHERE SUBSTR(a.BILL_ENDR_NO,-3) = p_end_service_type
AND A.BILL_ENDR_NO = B.BILL_ENDR_NO
AND A.VESSEL_NO = p_vessel_no
AND A.PARTY_CD = p_agent_cd
GROUP BY GL_CODE,FC_FLAG,SUBSTR(a.BILL_ENDR_NO,-3)) Y
where x.ass_gl_code(+) = y.end_gl_code
union
select x.ass_gl_code,x.ass_f_c_flag,nvl(x.ass_service_amt,0) ass_service_amt,nvl(x.ass_dl_amt,0) ass_dl_amt,nvl(x.ass_crane_amt,0) ass_crane_amt,
y.end_gl_code,y.end_f_c_flag,nvl(y.end_service_amt,0) end_service_amt,nvl(y.end_dl_amt,0) end_dl_amt,nvl(y.end_crane_amt,0) end_crane_amt,
(nvl(x.ass_service_amt,0) - nvl(y.end_service_amt,0)) service_refund,
(nvl(x.ass_dl_amt,0) - nvl(y.end_dl_amt,0)) dl_refund,
(nvl(x.ass_crane_amt,0) - nvl(y.end_crane_amt,0)) crane_refund
from
(SELECT GL_CODE ass_gl_code,a.STATUS_FOREIGN_COASTAL ass_f_c_flag, 
case 
when SUBSTR(b.SERV_REQ_ID, -3) in ('BHC') then
sum(b.BILL_AMT - NVL(b.DREDGING_LEVY,0) - NVL(b.EXMP_AMT,0)- NVL(PENALTY_AMT,0))
when SUBSTR(b.SERV_REQ_ID, -3) in ('PDS','PLT') then
sum(b.BILL_AMT - NVL(b.DREDGING_LEVY,0)- NVL(PENALTY_AMT,0))
else
sum(b.BILL_AMT- NVL(PENALTY_AMT,0))
end ass_service_amt,
sum(NVL(b.DREDGING_LEVY,0)) ass_dl_amt,
case 
when SUBSTR(b.SERV_REQ_ID, -3) in ('BHC') then
sum(NVL(b.EXMP_AMT,0))
else
0
end ass_crane_amt
FROM VS_TH_BILL_ASST a,VS_TD_BILL_ASST b
WHERE SUBSTR(b.SERV_REQ_ID, -3) = ( SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC') FROM dual)
AND A.BILL_ASST_NO = B.BILL_ASST_NO
AND A.VESSEL_NO = p_vessel_no
AND A.PARTY_CD = p_agent_cd
GROUP BY GL_CODE,a.STATUS_FOREIGN_COASTAL,SUBSTR(b.SERV_REQ_ID, -3)) X,
(SELECT GL_CODE end_gl_code,FC_FLAG end_f_c_flag,
case 
when SUBSTR(a.BILL_ENDR_NO,-3) in ('BHE') then
sum(b.BILL_AMT - NVL(b.DREDGING_LEVY,0) - NVL(b.EXMP_AMT,0))
when SUBSTR(a.BILL_ENDR_NO,-3) in ('PDE','PLE') then
sum(b.BILL_AMT - NVL(b.DREDGING_LEVY,0))
else
sum(b.BILL_AMT)
end end_service_amt,
sum(NVL(b.DREDGING_LEVY,0)) end_dl_amt,
case 
when SUBSTR(a.BILL_ENDR_NO,-3) in ('BHE') then
sum(NVL(b.EXMP_AMT,0))
else
0
end end_crane_amt
FROM VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
WHERE SUBSTR(a.BILL_ENDR_NO,-3) = p_end_service_type
AND A.BILL_ENDR_NO = B.BILL_ENDR_NO
AND A.VESSEL_NO = p_vessel_no
AND A.PARTY_CD = p_agent_cd
GROUP BY GL_CODE,FC_FLAG,SUBSTR(a.BILL_ENDR_NO,-3)) Y
where x.ass_gl_code = y.end_gl_code(+);


l_transaction_no GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_agent_customer_name PO_MH_AGENT.AGENT_NM%TYPE;
l_sap_party_code PO_MH_AGENT.SAP_PARTY_CODE%TYPE;
l_vessel_no VS_VSINFO_VW.VESSEL_NO%TYPE;
l_vessel_name VS_VSINFO_VW.VESSEL_NAME%TYPE;
l_vcn VS_VSINFO_VW.CALINV_VCN%TYPE;
l_agent_account_type PO_MD_AGENT_BANK.ACCOUNT_TYPE%TYPE;
l_agent_account_number PO_MD_AGENT_BANK.ACCOUNT_NUMBER%TYPE;
l_agent_bank_name PO_MD_AGENT_BANK.BANK_NAME%TYPE;
l_agent_branch_name PO_MD_AGENT_BANK.BRANCH_NAME%TYPE;
l_agent_micr_code PO_MD_AGENT_BANK.MICR_CODE%TYPE;
l_port_account_type PO_MD_AGENT_BANK.PORT_ACCOUNT_TYPE%TYPE;
l_port_account_number PO_MD_AGENT_BANK.PORT_ACCOUNT_NUMBER%TYPE;
l_port_bank_name PO_MD_AGENT_BANK.PORT_BANK_NAME%TYPE;
l_port_branch_name PO_MD_AGENT_BANK.PORT_BRANCH_NAME%TYPE;
l_port_micr_code PO_MD_AGENT_BANK.PORT_MICR_CODE%TYPE;
l_foreign_costal VS_TH_BILL_ENDR.STATUS_FOREIGN_COASTAL%TYPE;
l_h_vcn VS_TH_BILL_ENDR.CALINV_VCN%TYPE;
l_agent_cd VS_TH_BILL_ENDR.PARTY_CD%TYPE;
l_zone_id VS_TH_BILL_ENDR.ZONE_ID%TYPE;
l_payment_mode VS_TH_BILL_ENDR.BILLING_MODE_FLAG%TYPE;
l_endorse_date VS_TH_BILL_ENDR.BILL_ENDR_DT%TYPE;
l_only_service_tax TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_higher_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_tdsval TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_ass_normal_service_tax GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_ass_dredg_service_tax GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_ass_crane_service_tax GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_ass_normal_edu_cess GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_ass_dredg_edu_cess GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_ass_crane_edu_cess GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_ass_normal_h_edu_cess GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_ass_dredg_h_edu_cess GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_ass_crane_h_edu_cess GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_ass_normal_tdsval GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_ass_dredg_tdsval GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_ass_crane_tdsval GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_ass_normal_gross_amt GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_ass_dredg_gross_amt GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_ass_crane_gross_amt GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_ass_service_amount GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_ass_dredging_levy GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_ass_exmp_amt GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_end_normal_service_tax GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_end_dredg_service_tax GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_end_crane_service_tax GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_end_normal_edu_cess GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_end_dredg_edu_cess GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_end_crane_edu_cess GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_end_normal_h_edu_cess GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_end_dredg_h_edu_cess GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_end_crane_h_edu_cess GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_end_normal_tdsval GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_end_dredg_tdsval GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_end_crane_tdsval GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_end_normal_gross_amt GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_end_dredg_gross_amt GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_end_crane_gross_amt GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_end_dredging_levy GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_end_exmp_amt GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_transaction_no_dredg GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_transaction_no_crane GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_crane_flag VARCHAR2(1):= 'N';
l_dredg_flag VARCHAR2(1):= 'N';
l_assess_dredg_bill_amt GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_assess_levy_bill_amt GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_end_bill_amount GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_bill_asst_dt DATE;
l_vessel_type VS_M_VESSELTYPE.VSL_TYPE_CD%TYPE;
l_pol_vessel TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_dredging_gl GN_M_GL.GL_CODE%TYPE;
l_crane_gl GN_M_GL.GL_CODE%TYPE;
l_endr_dredg_bill_amt NUMBER(16,2);
l_endr_levy_bill_amt NUMBER(16,2);
l_bill_amt_addl_pay_flag VARCHAR2 (1) := 'N';
l_bill_amt_refund_flag VARCHAR2 (1) := 'N';
l_dredg_addl_pay_flag VARCHAR2 (1) := 'N';
l_dredg_refund_flag VARCHAR2 (1) := 'N';
l_levy_addl_pay_flag VARCHAR2 (1) := 'N';
l_levy_refund_flag VARCHAR2 (1) := 'N';
l_end_service_type VARCHAR2 (3);
l_ass_service_type VARCHAR2 (3);
l_bill_asst_no VS_TH_BILL_ASST.BILL_ASST_NO%TYPE;

l_addl_normal_ass_amt VS_TD_BILL_ENDR.BASIC_AMT%TYPE;
l_addl_dredg_ass_amt VS_TD_BILL_ENDR.DREDGING_LEVY%TYPE;
l_addl_crane_ass_amt VS_TD_BILL_ENDR.EXMP_AMT%TYPE;

l_addl_normal_ass_st_amt VS_TD_BILL_ENDR.SERVICE_TAX%TYPE;
l_addl_dredg_ass_st_amt VS_TD_BILL_ENDR.SERVICE_TAX%TYPE;
l_addl_crane_ass_st_amt VS_TD_BILL_ENDR.SERVICE_TAX%TYPE;

l_addl_normal_ass_edu_cess VS_TD_BILL_ENDR.EDU_CESS%TYPE;
l_addl_dredg_ass_edu_cess VS_TD_BILL_ENDR.EDU_CESS%TYPE;
l_addl_crane_ass_edu_cess VS_TD_BILL_ENDR.EDU_CESS%TYPE;

l_addl_normal_ass_h_edu_cess VS_TD_BILL_ENDR.H_EDU_CESS%TYPE;
l_addl_dredg_ass_h_edu_cess VS_TD_BILL_ENDR.H_EDU_CESS%TYPE;
l_addl_crane_ass_h_edu_cess VS_TD_BILL_ENDR.H_EDU_CESS%TYPE;

l_addl_normal_ass_tds VS_TD_BILL_ENDR.TDS%TYPE;
l_addl_dredg_ass_tds VS_TD_BILL_ENDR.TDS%TYPE;
l_addl_crane_ass_tds VS_TD_BILL_ENDR.TDS%TYPE;

l_addl_normal_ass_grand_tot VS_TD_BILL_ENDR.GROSS_AMT%TYPE;
l_addl_dredg_ass_grand_tot VS_TD_BILL_ENDR.GROSS_AMT%TYPE;
l_addl_crane_ass_grand_tot VS_TD_BILL_ENDR.GROSS_AMT%TYPE;

l_ass_cnt number;
l_end_cnt number;
l_srl_no number;

l_addl_dredg_service_tax VS_TD_BILL_ENDR.SERVICE_TAX%TYPE;
l_addl_crane_service_tax VS_TD_BILL_ENDR.SERVICE_TAX%TYPE;
l_addl_normal_edu_cess VS_TD_BILL_ENDR.EDU_CESS%TYPE;
l_addl_dredg_edu_cess VS_TD_BILL_ENDR.EDU_CESS%TYPE;
l_addl_crane_edu_cess VS_TD_BILL_ENDR.EDU_CESS%TYPE;

l_addl_normal_h_edu_cess VS_TD_BILL_ENDR.H_EDU_CESS%TYPE;
l_addl_dredg_h_edu_cess VS_TD_BILL_ENDR.H_EDU_CESS%TYPE;
l_addl_crane_h_edu_cess VS_TD_BILL_ENDR.H_EDU_CESS%TYPE;

l_addl_normal_tdsval VS_TD_BILL_ENDR.TDS%TYPE;
l_addl_dredg_tdsval VS_TD_BILL_ENDR.TDS%TYPE;
l_addl_crane_tdsval VS_TD_BILL_ENDR.TDS%TYPE;

l_addl_normal_gross_amt VS_TD_BILL_ENDR.GROSS_AMT%TYPE;
l_addl_dredg_gross_amt VS_TD_BILL_ENDR.GROSS_AMT%TYPE;
l_addl_crane_gross_amt VS_TD_BILL_ENDR.GROSS_AMT%TYPE;

l_serv_req_id VS_TD_BILL_ASST.SERV_REQ_ID%TYPE;

l_vs_adv_assess_chg_flag varchar2(1) := 'N';
m number;
l_hdr_amt VS_TH_BILL_ASST.TOTAL_BILL_DUE_AMT%TYPE;
l_addl_pay_srl_no GN_END_ADDITIONAL_CFS_HIST.SRL_NO%TYPE;



l_bill_amt VS_TD_BILL_ENDR.BILL_AMT%TYPE;
l_addl_st VS_TD_BILL_ENDR.SERVICE_TAX%TYPE;
l_addl_tds VS_TD_BILL_ENDR.TDS%TYPE;
l_addl_edu_cess VS_TD_BILL_ENDR.EDU_CESS%TYPE;
l_addl_h_edu_cess VS_TD_BILL_ENDR.H_EDU_CESS%TYPE;
l_addl_gross_amt VS_TD_BILL_ENDR.GROSS_AMT%TYPE;

l_serv_amt VS_TD_BILL_ENDR.BILL_AMT%TYPE;
l_dl_amt VS_TD_BILL_ENDR.BILL_AMT%TYPE;
l_crane_amt VS_TD_BILL_ENDR.BILL_AMT%TYPE;

l_ass_service_cd VS_TD_BILL_ASST.SERVICE_CD%TYPE;

--added on 28-Jun-2013   --


l_adj_count             number;
l_adjust_cfs_tot_amt    number(14,2);
l_adjust_refund_tot_amt number(14,2);
l_dbn_crn_flag          varchar2(1);
l_adjust_cfs_refund_amt number(14,2);
l_ref_assessment_no     varchar2(20);
l_ref_assessment_date   date;
l_adj_gl_code           varchar2(10);
l_ref_endorsement_date  date;
l_adjust_srl_no         number(8);

l_adjust_cfs_amt        number(14,2);
l_adjust_cfs_st_amt     number(14,2);
l_adjust_cfs_edu_amt    number(14,2);
l_adjust_cfs_hedu_amt   number(14,2);
l_adjust_cfs_tds_amt    number(14,2);
--l_adjust_cfs_tot_amt
l_adjust_refund_amt     number(14,2);
l_adjust_refund_st_amt  number(14,2);
l_adjust_refund_edu_amt number(14,2);
l_adjust_refund_hedu_amt number(14,2);
l_adjust_refund_tds_amt number(14,2);
--l_adjust_refund_tot_amt 

l_adj_cfs_refund_amt        number(14,2);
l_adj_cfs_refund_st_amt     number(14,2);
l_adj_cfs_refund_edu_amt    number(14,2);
l_adj_cfs_refund_hedu_amt   number(14,2); 
l_adj_cfs_refund_tds_amt    number(14,2);

--- Addedd 0n 15-Jul-2013 ---

l_ass_berth_hire_hour               number(8);             
l_end_berth_hire_hour               number(8);      
l_resultant_berth_hire_hour         number(8);
l_end_rate                          VS_TD_BILL_ASST.RATE%type;  
l_hour_calc_st_dt                   date;                   
l_hour_calc_end_dt                  date;
l_loc_cd_to                         VS_TD_BILL_ENDR.LOC_CD_TO%type;
l_cnt_vs_td_service_plan            number;
l_addl_service_cd                   VS_TD_BILL_ENDR.service_cd%type;

l_curr_exchange_rate_val            GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%type;
l_addl_cnt                          number;

l_basic                             VS_TD_BILL_ENDR.BASIC_AMT%type;
l_DL                                VS_TD_BILL_ENDR.DREDGING_LEVY%type;
l_Crane                             VS_TD_BILL_ENDR.EXMP_AMT%type;
l_sum                               number;
l_sum_st                            VS_TD_BILL_ENDR.SERVICE_TAX%type;
l_sum_edu_cess                      VS_TD_BILL_ENDR.EDU_CESS%type;
l_sum_hedu_cess                     VS_TD_BILL_ENDR.H_EDU_CESS%type;                 
l_sum_tds                           VS_TD_BILL_ENDR.TDS%type;
l_gross                             VS_TD_BILL_ENDR.GROSS_AMT%type;
l_addl_gl_code                      VS_TD_BILL_ENDR.GL_CODE%type;

l_dl_gl_code                        VS_TD_BILL_ENDR.GL_CODE%type;
l_cr_gl_code                        VS_TD_BILL_ENDR.GL_CODE%type;

---added on 22-Aug-2013  
l_addl_gl_code_adj                  VS_TD_BILL_ENDR.GL_CODE%type;
l_ass_berth_hire_hour_adj               number(8);             
l_end_berth_hire_hour_adj               number(8);      
l_resul_berth_hire_hour_adj         number(8);
l_end_rate_adj                          VS_TD_BILL_ASST.RATE%type;  
l_hour_calc_st_dt_adj                   date;                   
l_hour_calc_end_dt_adj                  date;
l_loc_cd_to_adj                         VS_TD_BILL_ENDR.LOC_CD_TO%type;
l_cnt_vs_td_service_plan_adj            number;
l_addl_service_cd_adj                   VS_TD_BILL_ENDR.service_cd%type;

l_end_ex_rate                           VS_TD_BILL_ENDR.SER_WISE_EX_RATE%type;

l_negetive_refund                   number;

BEGIN

 SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC')
 INTO l_ass_service_type
 FROM dual;

 l_end_service_type := p_end_service_type;

 SELECT BILL_ENDR_DT,PARTY_CD,VESSEL_NO,STATUS_FOREIGN_COASTAL,CALINV_VCN,ZONE_ID,BILLING_MODE_FLAG
 INTO l_endorse_date,l_agent_cd,l_vessel_no,l_foreign_costal,l_h_vcn,l_zone_id,l_payment_mode
 FROM VS_TH_BILL_ENDR
 WHERE BILL_ENDR_NO = p_endorse_no;

 

 SELECT count(*) into l_ass_cnt
 FROM VS_TH_BILL_ASST a,VS_TD_BILL_ASST b
 WHERE SUBSTR(b.SERV_REQ_ID, -3) = l_ass_service_type
 AND A.BILL_ASST_NO = B.BILL_ASST_NO
 AND A.VESSEL_NO = p_vessel_no
 AND A.PARTY_CD = p_agent_cd;

 select count(*) into l_end_cnt
 from (SELECT count(*)
 FROM VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
 WHERE SUBSTR(a.BILL_ENDR_NO,-3) = l_end_service_type
 AND A.BILL_ENDR_NO = B.BILL_ENDR_NO
 AND A.VESSEL_NO = p_vessel_no
 AND A.PARTY_CD = p_agent_cd
 GROUP BY GL_CODE);

 if l_ass_cnt > l_end_cnt then
 l_srl_no := l_ass_cnt + 1;
 else
 l_srl_no := l_end_cnt + 1;
 end if;

/* Change on 21-April-2013 due to logic change by ML */
 /*BEGIN
 SELECT SUM(NVL(b.DREDGING_LEVY,0)), 
 case 
 when SUBSTR(b.SERV_REQ_ID, -3) in ('BHC') then
 sum(NVL(b.EXMP_AMT,0))
 else
 0
 end EXMP_AMT
 INTO l_assess_dredg_bill_amt,l_assess_levy_bill_amt
 FROM VS_TH_BILL_ASST a,VS_TD_BILL_ASST b
 WHERE SUBSTR(b.SERV_REQ_ID, -3) = l_ass_service_type
 AND A.BILL_ASST_NO = B.BILL_ASST_NO
 AND A.VESSEL_NO = p_vessel_no
 AND A.PARTY_CD = p_agent_cd
 GROUP BY SUBSTR(b.SERV_REQ_ID, -3);
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_assess_dredg_bill_amt := 0;
 l_assess_levy_bill_amt := 0;
 END;*/

/* Change on 21-April-2013 due to logic change by ML */

 /*BEGIN
 SELECT SUM(NVL(b.DREDGING_LEVY,0)),
 case 
 when SUBSTR(a.BILL_ENDR_NO,-3)in ('BHE') then
 sum(NVL(b.EXMP_AMT,0))
 else
 0
 end EXMP_AMT 
 INTO l_endr_dredg_bill_amt,l_endr_levy_bill_amt
 FROM VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
 WHERE SUBSTR(a.BILL_ENDR_NO,-3) = l_end_service_type
 AND A.BILL_ENDR_NO = B.BILL_ENDR_NO
 AND A.VESSEL_NO = p_vessel_no
 AND A.PARTY_CD = p_agent_cd
 GROUP BY SUBSTR(a.BILL_ENDR_NO,-3);
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_endr_dredg_bill_amt := 0;
 l_endr_levy_bill_amt := 0;
 END;*/

 --- Start for Dredging Levy GL code searching---

 SELECT VESSEL_TYPE INTO l_vessel_type FROM VS_VSINFO_ENDR_VW WHERE vessel_no = l_vessel_no;
/*
 BEGIN
 SELECT pval INTO l_pol_vessel
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'vs.serviceType.portDues.ot';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_pol_vessel := NULL;
 END;

 IF l_ass_service_type = 'BHC' THEN
 IF INSTR(l_pol_vessel,l_vessel_type||',') > 0 THEN
 IF l_foreign_costal = 'F' THEN
 l_dredging_gl := 'R447';
 ELSIF l_foreign_costal = 'C' THEN
 l_dredging_gl := 'R448';
 END IF;
 ELSE
 IF l_foreign_costal = 'F' THEN
 l_dredging_gl := 'R443';
 ELSIF l_foreign_costal = 'C' THEN
 l_dredging_gl := 'R444';
 END IF;
 END IF;
 ELSIF l_ass_service_type = 'PLT' THEN
 IF l_foreign_costal = 'F' THEN
 l_dredging_gl := 'R423';
 ELSIF l_foreign_costal = 'C' THEN
 l_dredging_gl := 'R424';
 END IF;
 ELSIF l_ass_service_type = 'PDS' THEN
 IF l_foreign_costal = 'F' THEN
 l_dredging_gl := 'R483';
 ELSIF l_foreign_costal = 'C' THEN
 l_dredging_gl := 'R484';
 END IF;
 END IF;
*/
 --- End for Dredging Levy GL code searching---

 --- Start for Crane GL code searching---
/*
 IF l_foreign_costal = 'F' THEN
 l_crane_gl := 'R252';
 ELSIF l_foreign_costal = 'C' THEN
 l_crane_gl := 'R253';
 END IF;*/

 --- End for Crane GL code searching---


 BEGIN
 SELECT AGENT_NM,SAP_PARTY_CODE INTO l_agent_customer_name,l_sap_party_code
 FROM PO_MH_AGENT
 WHERE PARTY_CD = l_agent_cd
 AND DEL_FLAG = 'N';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_agent_customer_name := NULL;
 l_sap_party_code := NULL;
 END;

 BEGIN
 SELECT DISTINCT CALINV_VCN,VESSEL_NO,VESSEL_NAME
 INTO l_vcn,l_vessel_no,l_vessel_name
 FROM VS_VSINFO_ENDR_VW
 WHERE CALINV_VCN = l_h_vcn;
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_vcn := NULL;
 l_vessel_no := NULL;
 l_vessel_name := NULL;
 END;

 BEGIN
 SELECT ACCOUNT_TYPE,ACCOUNT_NUMBER, BANK_NAME, BRANCH_NAME, MICR_CODE,
 PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME,PORT_MICR_CODE
 INTO l_agent_account_type,l_agent_account_number, l_agent_bank_name,l_agent_branch_name, l_agent_micr_code,
 l_port_account_type,l_port_account_number, l_port_bank_name,l_port_branch_name, l_port_micr_code
 FROM PO_MD_AGENT_BANK
 WHERE PARTY_CD = l_agent_cd
 AND AGENT_CATEGORY = 'ST'
 AND NVL(DEL_FLAG,'N') = 'N';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_agent_account_number := NULL;
 l_agent_bank_name := NULL;
 l_agent_branch_name := NULL;
 l_agent_micr_code := NULL;
 l_port_account_number := NULL;
 l_port_bank_name := NULL;
 l_port_branch_name := NULL;
 l_port_micr_code := NULL;
 END;

 BEGIN
 SELECT pval INTO l_only_service_tax
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.ass.onlyservicetax';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_only_service_tax := 0;
 END;
 BEGIN
 SELECT pval INTO l_edu_cess_st
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.ass.edu_cess_on_st';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_edu_cess_st := 0;
 END;
 BEGIN
 SELECT pval INTO l_higher_edu_cess_st
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.ass.higher_edu_cess_on_st';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_higher_edu_cess_st := 0;
 END;
 BEGIN
 SELECT pval INTO l_tdsval
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.tdsVal';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_tdsval := 0;
 END;

  IF p_end_service_type = 'PLE' THEN

 BEGIN
 SELECT distinct SERVICE_CD into l_ass_service_cd
 FROM VS_TH_BILL_ASST a,VS_TD_BILL_ASST b
 WHERE SUBSTR(b.SERV_REQ_ID, -3) = ( SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC') FROM dual)
 AND A.BILL_ASST_NO = B.BILL_ASST_NO
 AND A.VESSEL_NO = p_vessel_no
 AND A.PARTY_CD = p_agent_cd
 and rownum = 1;
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 
 SELECT distinct SERVICE_CD into l_ass_service_cd
 FROM VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
 WHERE SUBSTR(a.BILL_ENDR_NO,-3) = p_end_service_type
 AND A.BILL_ENDR_NO = B.BILL_ENDR_NO
 AND A.VESSEL_NO = p_vessel_no
 AND A.PARTY_CD = p_agent_cd
 and rownum = 1;
 END;
 ELSE
 BEGIN
 SELECT distinct SERVICE_CD into l_ass_service_cd
 FROM VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
 WHERE SUBSTR(a.BILL_ENDR_NO,-3) = p_end_service_type
 AND A.BILL_ENDR_NO = B.BILL_ENDR_NO
 AND A.VESSEL_NO = p_vessel_no
 AND A.PARTY_CD = p_agent_cd
 and rownum = 1;

 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_ass_service_cd := NULL;
 
 END;
 END IF; 


 for i in c_gl_amt
 loop

     l_ass_service_amount := CEIL(NVL(i.ass_service_amt,0));
     l_ass_normal_service_tax := ROUND(l_ass_service_amount * (l_only_service_tax /100));
     l_ass_normal_edu_cess := ROUND(l_ass_normal_service_tax * (l_edu_cess_st /100));
     l_ass_normal_h_edu_cess := ROUND(l_ass_normal_service_tax * (l_higher_edu_cess_st/100));
     l_ass_normal_tdsval := ROUND((l_ass_service_amount + l_ass_normal_service_tax + l_ass_normal_edu_cess + l_ass_normal_h_edu_cess) * (l_tdsval /100));
     l_ass_normal_gross_amt := l_ass_service_amount + l_ass_normal_service_tax + l_ass_normal_edu_cess + l_ass_normal_h_edu_cess;

     l_end_bill_amount := CEIL(NVL(i.end_service_amt,0));
     l_end_normal_service_tax := ROUND(l_end_bill_amount * (l_only_service_tax /100));
     l_end_normal_edu_cess := ROUND(l_end_normal_service_tax * (l_edu_cess_st /100));
     l_end_normal_h_edu_cess := ROUND(l_end_normal_service_tax * (l_higher_edu_cess_st/100));
     l_end_normal_tdsval := ROUND((l_end_bill_amount + l_end_normal_service_tax + l_end_normal_edu_cess + l_end_normal_h_edu_cess) * (l_tdsval /100));
     l_end_normal_gross_amt := l_end_bill_amount + l_end_normal_service_tax + l_end_normal_edu_cess + l_end_normal_h_edu_cess;

     /* Checking whether addl payment or refund or zero refund */

     IF i.service_refund < 0 THEN
     l_bill_amt_addl_pay_flag := 'Y';
     l_bill_amt_refund_flag := 'N';
     ELSE
     l_bill_amt_refund_flag := 'Y';
     l_bill_amt_addl_pay_flag := 'N';
     END IF;

     --- first service amount entry
     --- checking addl_pay, refund or zero -zero case
     IF l_bill_amt_refund_flag = 'Y' THEN

     SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN')
     INTO l_transaction_no
     FROM dual;

         INSERT INTO GN_TH_INVOICE
         (
         /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO,REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
         /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO,REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
         /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
         /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
         /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
         /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
         /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS,REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
         /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
         /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST,REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
         /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
         /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME,BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
         /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME,BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
         /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT,TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
         /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON,PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
         /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
         /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME,PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
         )
         VALUES
         (
         /*Line 1*/ l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL,NULL,
         /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,NULL,NULL,
         /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
         /*Line 4*/ NULL,NULL,NULL,
         /*Line 5*/ l_end_bill_amount,l_end_normal_service_tax,l_end_normal_edu_cess,l_end_normal_h_edu_cess,l_end_normal_tdsval,l_end_normal_gross_amt,
         /*Line 6*/ NULL,NULL,NULL,
         /*Line 7*/ (l_ass_service_amount - l_end_bill_amount), (l_ass_normal_service_tax- l_end_normal_service_tax),(l_ass_normal_edu_cess -l_end_normal_edu_cess),(l_ass_normal_h_edu_cess -l_end_normal_h_edu_cess),(l_ass_normal_tdsval - l_end_normal_tdsval),(l_ass_normal_gross_amt - l_end_normal_gross_amt),
         /*Line 8*/ NULL,NULL,NULL,
         /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
         /*Line 10*/ NULL,NULL,NULL,
         /*Line 11*/ /*l_payment_mode*/'E','ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
         /*Line 12*/ l_ass_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,nvl(i.end_gl_code,i.ass_gl_code),
         /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
         /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
         /*Line 15*/ NULL,p_zone_id,P_CREATED_BY, P_CREATED_ON,
         /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
         );

    ELSIF l_bill_amt_addl_pay_flag = 'Y' THEN

         SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN')
         INTO l_transaction_no
         FROM dual;

         INSERT INTO GN_TH_INVOICE
         (
         /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO,REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
         /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO,REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
         /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
         /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
         /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
         /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
         /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS,REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
         /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
         /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST,REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
         /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
         /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME,BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
         /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME,BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
         /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT,TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
         /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON,PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
         /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
         /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME,PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
         )
         VALUES
         (
         /*Line 1*/ l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL,NULL,
         /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,NULL,NULL,
         /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
         /*Line 4*/ NULL,NULL,NULL,
         /*Line 5*/ l_end_bill_amount,l_end_normal_service_tax,l_end_normal_edu_cess,l_end_normal_h_edu_cess,l_end_normal_tdsval,l_end_normal_gross_amt,
         /*Line 6*/ NULL,NULL,NULL,
         /*Line 7*/ 0,0,0,0,0,0,
         /*Line 8*/ NULL,NULL,NULL,
         /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
         /*Line 10*/ NULL,NULL,NULL,
         /*Line 11*/ /*l_payment_mode*/'P','ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
         /*Line 12*/ l_ass_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,nvl(i.end_gl_code,i.ass_gl_code),
         /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
         /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
         /*Line 15*/ NULL,p_zone_id,P_CREATED_BY, P_CREATED_ON,
         /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
         );

    END IF;

 end loop;

---###for DL calculation and posing Invoice table ---

for q in c_gl_amt
loop 

  select VS_ENDR_PROC_GL_CODE_FN (p_vessel_no,l_ass_service_type,q.end_f_c_flag,'D') into l_dl_gl_code from dual;
  

 /* Checking whether dredging charge is applicable or not */

 IF q.ass_dl_amt > 0 THEN 
    l_dredg_flag := 'Y';
 ELSIF q.end_dl_amt > 0 THEN 
    l_dredg_flag := 'Y';
 ELSE
    l_dredg_flag := 'N';
 END IF;



 IF (q.ass_dl_amt - q.end_dl_amt) < 0 THEN
    l_dredg_addl_pay_flag := 'Y';
 ELSE 
    l_dredg_refund_flag := 'Y';
 END IF;


 -- for Assessment Value
 -- Rounding logic for service (i.e. Rs. 11.01 means Rs. 12)

 l_ass_dredging_levy := CEIL(NVL(q.ass_dl_amt ,0));
 
 l_ass_dredg_service_tax := ROUND(l_ass_dredging_levy * (l_only_service_tax /100));

 l_ass_dredg_edu_cess := ROUND(l_ass_dredg_service_tax * (l_edu_cess_st /100));
 
  l_ass_dredg_h_edu_cess := ROUND(l_ass_dredg_service_tax * (l_higher_edu_cess_st/100)); 

 l_ass_dredg_tdsval := ROUND((l_ass_dredging_levy + l_ass_dredg_service_tax + l_ass_dredg_edu_cess + l_ass_dredg_h_edu_cess) * (l_tdsval /100));

 l_ass_dredg_gross_amt := l_ass_dredging_levy + l_ass_dredg_service_tax + l_ass_dredg_edu_cess + l_ass_dredg_h_edu_cess;

 -- for Endorsement value
 -- Rounding logic for service (i.e. Rs. 11.01 means Rs. 12)

 l_end_dredging_levy := CEIL(NVL(q.end_dl_amt,0)); 

 l_end_dredg_service_tax := ROUND(l_end_dredging_levy * (l_only_service_tax /100)); 

 l_end_dredg_edu_cess := ROUND(l_end_dredg_service_tax * (l_edu_cess_st /100)); 

 l_end_dredg_h_edu_cess := ROUND(l_end_dredg_service_tax * (l_higher_edu_cess_st/100)); 

 l_end_dredg_tdsval := ROUND((l_end_dredging_levy + l_end_dredg_service_tax + l_end_dredg_edu_cess + l_end_dredg_h_edu_cess) * (l_tdsval /100));

 l_end_dredg_gross_amt := l_end_dredging_levy + l_end_dredg_service_tax + l_end_dredg_edu_cess + l_end_dredg_h_edu_cess;

  IF l_dredg_flag = 'Y' THEN

     --- checking refund or zero -zero case
     IF l_dredg_refund_flag = 'Y' THEN
     
        
          SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN')
          INTO l_transaction_no_dredg
          FROM dual;
         
         
             INSERT INTO GN_TH_INVOICE
             (
             /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO,REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
             /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO,REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
             /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
             /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
             /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
             /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
             /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS,REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
             /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
             /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST,REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
             /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
             /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME,BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
             /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME,BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
             /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT,TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
             /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON,PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
             /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
             /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME,PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
             )
             VALUES
             (
             /*Line 1*/ l_transaction_no_dredg,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL,NULL,
             /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,NULL,NULL,
             /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
             /*Line 4*/ NULL,NULL,NULL,
             /*Line 5*/ l_end_dredging_levy,l_end_dredg_service_tax,l_end_dredg_edu_cess,l_end_dredg_h_edu_cess,l_end_dredg_tdsval,l_end_dredg_gross_amt,
             /*Line 6*/ NULL,NULL,NULL,
             /*Line 7*/ (l_ass_dredging_levy - l_end_dredging_levy), (l_ass_dredg_service_tax- l_end_dredg_service_tax),(l_ass_dredg_edu_cess -l_end_dredg_edu_cess),(l_ass_dredg_h_edu_cess -l_end_dredg_h_edu_cess),(l_ass_dredg_tdsval - l_end_dredg_tdsval),(l_ass_dredg_gross_amt - l_end_dredg_gross_amt),
             /*Line 8*/ NULL,NULL,NULL,
             /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
             /*Line 10*/ NULL,NULL,NULL,
             /*Line 11*/ /*l_payment_mode*/'E','ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
             /*Line 12*/ l_ass_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_dl_gl_code,--l_dredging_gl,
             /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
             /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
             /*Line 15*/ NULL,p_zone_id,p_created_by, p_created_on,
             /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
             );

    --- checking addl_pay
    ELSIF l_dredg_addl_pay_flag = 'Y' THEN
         
          SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN')
          INTO l_transaction_no_dredg
          FROM dual;
         

     INSERT INTO GN_TH_INVOICE
     (
     /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO,REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
     /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO,REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
     /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
     /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
     /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
     /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
     /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS,REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
     /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
     /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST,REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
     /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
     /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME,BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
     /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME,BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
     /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT,TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
     /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON,PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
     /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
     /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME,PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
     )
     VALUES
     (
     /*Line 1*/ l_transaction_no_dredg,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL,NULL,
     /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,NULL,NULL,
     /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
     /*Line 4*/ NULL,NULL,NULL,
     /*Line 5*/ l_end_dredging_levy,l_end_dredg_service_tax,l_end_dredg_edu_cess,l_end_dredg_h_edu_cess,l_end_dredg_tdsval,l_end_dredg_gross_amt,
     /*Line 6*/ NULL,NULL,NULL,
     /*Line 7*/ 0,0,0,0,0,0,
     /*Line 8*/ NULL,NULL,NULL,
     /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
     /*Line 10*/ NULL,NULL,NULL,
     /*Line 11*/ /*l_payment_mode*/ 'P','ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
     /*Line 12*/ l_ass_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_dl_gl_code,--l_dredging_gl,
     /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
     /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
     /*Line 15*/ NULL,p_zone_id,p_created_by, p_created_on,
     /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
     );
     END IF;
 else
     NULL;
 END IF;
 
 end loop;


--### for Crane calculation and posing Invoice table ---

for z in c_gl_amt
loop 

  select VS_ENDR_PROC_GL_CODE_FN (p_vessel_no,l_ass_service_type,z.end_f_c_flag,'C') into l_cr_gl_code from dual;

 /* Checking whether crane charge is applicable or not */

 IF l_ass_service_type = 'BHC' THEN
     IF z.ass_crane_amt > 0 THEN
        l_crane_flag := 'Y';
     ELSIF z.end_crane_amt > 0 THEN
        l_crane_flag := 'Y';
     ELSE
        l_crane_flag := 'N';
     END IF;
 ELSE
    l_crane_flag := 'N';
 END IF;

 IF (z.ass_crane_amt - z.end_crane_amt) < 0 THEN
    l_levy_addl_pay_flag := 'Y';
 ELSE
    l_levy_refund_flag := 'Y';
 END IF;


 -- for Assessment Value
 -- Rounding logic for service (i.e. Rs. 11.01 means Rs. 12)

     l_ass_exmp_amt := CEIL(NVL(z.ass_crane_amt ,0));

     l_ass_crane_service_tax := ROUND(l_ass_exmp_amt * (l_only_service_tax /100));
 
     l_ass_crane_edu_cess := ROUND(l_ass_crane_service_tax * (l_edu_cess_st /100));

     l_ass_crane_h_edu_cess := ROUND(l_ass_crane_service_tax * (l_higher_edu_cess_st/100));

     l_ass_crane_tdsval := ROUND((l_ass_exmp_amt + l_ass_crane_service_tax + l_ass_crane_edu_cess + l_ass_crane_h_edu_cess) * (l_tdsval /100));

     l_ass_crane_gross_amt := l_ass_exmp_amt + l_ass_crane_service_tax + l_ass_crane_edu_cess + l_ass_crane_h_edu_cess;


 -- for Endorsement value
 -- Rounding logic for service (i.e. Rs. 11.01 means Rs. 12)

     l_end_exmp_amt := CEIL(NVL(z.end_crane_amt ,0));

     l_end_crane_service_tax := ROUND(l_end_exmp_amt * (l_only_service_tax /100));

     l_end_crane_edu_cess := ROUND(l_end_crane_service_tax * (l_edu_cess_st /100));

     l_end_crane_h_edu_cess := ROUND(l_end_crane_service_tax * (l_higher_edu_cess_st/100));

     l_end_crane_tdsval := ROUND((l_end_exmp_amt + l_end_crane_service_tax + l_end_crane_edu_cess + l_end_crane_h_edu_cess) * (l_tdsval /100));

     l_end_crane_gross_amt := l_end_exmp_amt + l_end_crane_service_tax + l_end_crane_edu_cess + l_end_crane_h_edu_cess;

  

 IF l_crane_flag = 'Y' THEN

    --- checking refund or zero -zero case
    IF l_levy_refund_flag = 'Y' THEN

        
          SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN')
          INTO l_transaction_no_crane
          FROM dual;
             
         
         IF z.ass_crane_amt > 0 or z.end_crane_amt > 0 THEN

             INSERT INTO GN_TH_INVOICE
             (
             /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO,REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
             /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO,REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
             /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
             /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
             /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
             /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
             /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS,REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
             /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
             /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST,REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
             /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
             /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME,BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
             /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME,BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
             /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT,TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
             /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON,PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
             /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
             /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME,PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
             )
             VALUES
             (
             /*Line 1*/ l_transaction_no_crane,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL,NULL,
             /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,NULL,NULL,
             /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
             /*Line 4*/ NULL,NULL,NULL,
             /*Line 5*/ l_end_exmp_amt,l_end_crane_service_tax,l_end_crane_edu_cess,l_end_crane_h_edu_cess,l_end_crane_tdsval,l_end_crane_gross_amt,
             /*Line 6*/ NULL,NULL,NULL,
             /*Line 7*/ (l_ass_exmp_amt - l_end_exmp_amt), (l_ass_crane_service_tax -l_end_crane_service_tax),(l_ass_crane_edu_cess -l_end_crane_edu_cess),(l_ass_crane_h_edu_cess -l_end_crane_h_edu_cess),(l_ass_crane_tdsval - l_end_crane_tdsval),(l_ass_crane_gross_amt - l_end_crane_gross_amt),
             /*Line 8*/ NULL,NULL,NULL,
             /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
             /*Line 10*/ NULL,NULL,NULL,
             /*Line 11*/ /*l_payment_mode*/'E','ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
             /*Line 12*/ l_ass_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_cr_gl_code,--l_crane_gl,
             /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
             /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
             /*Line 15*/ NULL,p_zone_id,p_created_by, p_created_on,
             /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
             );
          END IF;
    --- checking addl_pay
    ELSIF l_levy_addl_pay_flag = 'Y' THEN

     
          SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN')
          INTO l_transaction_no_crane
          FROM dual;


         INSERT INTO GN_TH_INVOICE
         (
         /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO,REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
         /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO,REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
         /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
         /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
         /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
         /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
         /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS,REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
         /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
         /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST,REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
         /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
         /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME,BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
         /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME,BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
         /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT,TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
         /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON,PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
         /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
         /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME,PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
         )
         VALUES
         (
         /*Line 1*/ l_transaction_no_crane,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL,NULL,
         /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,NULL,NULL,
         /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
         /*Line 4*/ NULL,NULL,NULL,
         /*Line 5*/ l_end_exmp_amt,l_end_crane_service_tax,l_end_crane_edu_cess,l_end_crane_h_edu_cess,l_end_crane_tdsval,l_end_crane_gross_amt,
         /*Line 6*/ NULL,NULL,NULL,
         /*Line 7*/ 0, 0,0,0,0,0,
         /*Line 8*/ NULL,NULL,NULL,
         /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
         /*Line 10*/ NULL,NULL,NULL,
         /*Line 11*/ /*l_payment_mode*/'P','ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
         /*Line 12*/ l_ass_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_cr_gl_code,--l_crane_gl,
         /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
         /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
         /*Line 15*/ NULL,p_zone_id,p_created_by, p_created_on,
         /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
         );

    END IF;
      null;
 END IF;

 end loop;
 
 --- for update -ve refund amount  
 
 select count(*) into l_negetive_refund 
 from gn_th_invoice 
 where ref_endorsement_no = p_endorse_no 
 and ref_refund_amt < 0;
 
 if  l_negetive_refund > 0 then
 
     for a in (select transaction_no from gn_th_invoice 
                where ref_endorsement_no = p_endorse_no 
                and ref_refund_amt < 0) 
     loop
   
      update gn_th_invoice set
        REF_REFUND_AMT = 0,	
        REF_REFUND_ST = 0,		
        REF_REFUND_EDU_CESS	= 0,	
        REF_REFUND_H_EDU_CESS = 0,		
        REF_REFUND_TDS	= 0,	
        REF_REFUND_TOT_AMT	= 0
      where transaction_no = a.transaction_no;

 
     end loop;
 end if;
 --- for additional payment * Insert assessment table *


 for k in c_gl_amt
 loop
     if k.service_refund < 0 OR k.dl_refund < 0 OR k.crane_refund < 0 THEN
     l_vs_adv_assess_chg_flag := 'Y';
     end if;
 end loop;

 if l_vs_adv_assess_chg_flag = 'Y' then

     if p_zone_id = 'ZONE/1' then
         SELECT Gn_Tran_Primary_Key_Gen_Fn('VSL','VS_TH_BILL_ASST','BILL_ASST_NO',4,SYSDATE)
         INTO l_bill_asst_no
         FROM dual;
     elsif p_zone_id = 'ZONE/2' then
         SELECT Gn_Tran_Pk_Zoneb_Gen_Fn('VSL','VS_TH_BILL_ASST','BILL_ASST_NO',4,SYSDATE)
         INTO l_bill_asst_no
         FROM dual;
     end if;


     INSERT INTO VS_TH_BILL_ASST
     (BILL_ASST_NO, BILL_ASST_DT, VESSEL_NO, PARTY_CD,
     STATUS_FOREIGN_COASTAL,BILLING_MODE_FLAG,TOTAL_BILL_DUE_AMT,
     ZONE_ID, CALINV_VCN, ASST_REASST_FLAG,CREATED_BY, CREATED_ON)
     VALUES
     (l_bill_asst_no,SYSDATE,l_vessel_no,l_agent_cd,
     l_foreign_costal,/*l_payment_mode*/ 'P',0,
     l_zone_id,l_h_vcn,'A',p_created_by, p_created_on);

     m := 1;
     
     -- Added on dated 17-jul-2013 due to generate single CFS no for multiple records with different GL code for assessment detail table 
     
     if p_zone_id = 'ZONE/1' then
                 SELECT Gn_Tran_Primary_Key_Gen_Fn(l_ass_service_type,'VS_TD_SERVICE_PLAN','SERV_REQ_ID',4,SYSDATE)
                 INTO l_serv_req_id
                 FROM dual;
     elsif p_zone_id = 'ZONE/2' then
                 SELECT Gn_Tran_Pk_Zoneb_Gen_Fn(l_ass_service_type,'VS_TD_SERVICE_PLAN','SERV_REQ_ID',4,SYSDATE)
                 INTO l_serv_req_id
                 FROM dual;
     end if;

     for j in c_gl_amt
     loop
        IF j.service_refund < 0 OR j.dl_refund < 0 OR j.crane_refund < 0 THEN

         /* Service Requiest Id is generated from service plan table.
         VS_TD_SERVICE_PLAN.SERV_REQ_ID */


         /*SELECT Gn_Tran_Primary_Key_Gen_Fn(l_ass_service_type,'VS_TD_BILL_ASST','SERV_REQ_ID',4,SYSDATE)
         INTO l_serv_req_id
         FROM dual;*/
             
             -- commented on dated 17-jul-2013 due to generate single CFS no for multiple records with different GL code for assessment detail table 
             
            /* if p_zone_id = 'ZONE/1' then
                 SELECT Gn_Tran_Primary_Key_Gen_Fn(l_ass_service_type,'VS_TD_SERVICE_PLAN','SERV_REQ_ID',4,SYSDATE)
                 INTO l_serv_req_id
                 FROM dual;
             elsif p_zone_id = 'ZONE/2' then
                 SELECT Gn_Tran_Pk_Zoneb_Gen_Fn(l_ass_service_type,'VS_TD_SERVICE_PLAN','SERV_REQ_ID',4,SYSDATE)
                 INTO l_serv_req_id
                 FROM dual;
             end if;*/


             l_addl_normal_ass_amt  := CEIL(j.service_refund * (-1));
             l_addl_dredg_ass_amt   := CEIL(j.dl_refund * (-1));
             l_addl_crane_ass_amt   := CEIL(j.crane_refund * (-1));

             l_addl_normal_ass_st_amt := ROUND(l_addl_normal_ass_amt * (l_only_service_tax /100));
             l_addl_dredg_service_tax := ROUND(l_addl_dredg_ass_amt * (l_only_service_tax /100));
             l_addl_crane_service_tax := ROUND(l_addl_crane_ass_amt * (l_only_service_tax /100));

             ---Educational Cess
             l_addl_normal_edu_cess := ROUND(l_addl_normal_ass_st_amt * (l_edu_cess_st /100));
             l_addl_dredg_edu_cess := ROUND(l_addl_dredg_service_tax * (l_edu_cess_st /100));
             l_addl_crane_edu_cess := ROUND(l_addl_crane_service_tax * (l_edu_cess_st /100));

             ---Higher Educational Cess
             l_addl_normal_h_edu_cess := ROUND(l_addl_normal_ass_st_amt * (l_higher_edu_cess_st/100));
             l_addl_dredg_h_edu_cess := ROUND(l_addl_dredg_service_tax * (l_higher_edu_cess_st/100));
             l_addl_crane_h_edu_cess := ROUND(l_addl_crane_service_tax * (l_higher_edu_cess_st/100));

             --- TDS value
             l_addl_normal_tdsval := ROUND((l_addl_normal_ass_amt + l_addl_normal_ass_st_amt + l_addl_normal_edu_cess + l_addl_normal_h_edu_cess) * (l_tdsval /100));
             l_addl_dredg_tdsval := ROUND((l_addl_dredg_ass_amt + l_addl_dredg_service_tax + l_addl_dredg_edu_cess + l_addl_dredg_h_edu_cess) * (l_tdsval /100));
             l_addl_crane_tdsval := ROUND((l_addl_crane_ass_amt + l_addl_crane_service_tax + l_addl_crane_edu_cess + l_addl_crane_h_edu_cess) * (l_tdsval /100));

             --- Gross Amount

             l_addl_normal_gross_amt := l_addl_normal_ass_amt + l_addl_normal_ass_st_amt + l_addl_normal_edu_cess + l_addl_normal_h_edu_cess;
             l_addl_dredg_gross_amt := l_addl_dredg_ass_amt + l_addl_dredg_service_tax + l_addl_dredg_edu_cess + l_addl_dredg_h_edu_cess;
             l_addl_crane_gross_amt := l_addl_crane_ass_amt + l_addl_crane_service_tax + l_addl_crane_edu_cess + l_addl_crane_h_edu_cess;


            select count(*) into l_cnt_vs_td_service_plan
            from VS_TD_SERVICE_PLAN
            where SERV_REQ_ID = l_serv_req_id;
            
            if  l_cnt_vs_td_service_plan = 0 then
             INSERT INTO VS_TD_SERVICE_PLAN
             (CALINV_VCN, SERV_REQ_ID, SERV_REQ_AMENDMENT_NO, PARTY_CD, SERVICE_CD, STATUS_FOREIGN_COASTAL,
             BILL_ASST_NO, BILL_ASST_DT,TOTAL_QTY, UOM_CD, DEL_FLAG, CREATED_BY, CREATED_ON)
             VALUES
             (l_h_vcn,l_serv_req_id,0,l_agent_cd,l_ass_service_cd,l_foreign_costal,
             l_bill_asst_no,SYSDATE,null,null,'N',p_created_by, p_created_on);
            else
              null;
            end if;


             if j.service_refund < 0 and j.dl_refund >= 0 and j.crane_refund >= 0 then

                 l_bill_amt := l_addl_normal_ass_amt;
                 l_addl_st := l_addl_normal_ass_st_amt;
                 l_addl_tds := l_addl_normal_tdsval ;
                 l_addl_edu_cess := l_addl_normal_edu_cess ;
                 l_addl_h_edu_cess := l_addl_normal_h_edu_cess ;
                 l_addl_gross_amt := l_addl_normal_gross_amt ;

                 l_serv_amt := l_addl_normal_ass_amt;
                 l_dl_amt := 0;
                 l_crane_amt := 0;

             elsif j.service_refund >= 0 and j.dl_refund < 0 and j.crane_refund >= 0 then

                 l_bill_amt := l_addl_dredg_ass_amt;
                 l_addl_st := l_addl_dredg_service_tax ;
                 l_addl_tds := l_addl_dredg_tdsval ;
                 l_addl_edu_cess := l_addl_dredg_edu_cess ;
                 l_addl_h_edu_cess := l_addl_dredg_h_edu_cess ;
                 l_addl_gross_amt := l_addl_dredg_gross_amt ;

                 l_serv_amt := 0;
                 l_dl_amt := l_addl_dredg_ass_amt;
                 l_crane_amt := 0;

             elsif j.service_refund >= 0 and j.dl_refund >= 0 and j.crane_refund < 0 then

                 l_bill_amt := l_addl_crane_ass_amt;
                 l_addl_st := l_addl_crane_service_tax;
                 l_addl_tds := l_addl_crane_tdsval;
                 l_addl_edu_cess := l_addl_crane_edu_cess;
                 l_addl_h_edu_cess := l_addl_crane_h_edu_cess;
                 l_addl_gross_amt := l_addl_crane_gross_amt;

                 l_serv_amt := 0;
                 l_dl_amt := 0;
                 l_crane_amt := l_addl_crane_ass_amt;

             elsif j.service_refund < 0 and j.dl_refund < 0 and j.crane_refund >= 0 then

                 l_bill_amt := l_addl_normal_ass_amt + l_addl_dredg_ass_amt;
                 l_addl_st := l_addl_normal_ass_st_amt + l_addl_dredg_service_tax; 
                 l_addl_tds := l_addl_normal_tdsval + l_addl_dredg_tdsval ;
                 l_addl_edu_cess := l_addl_normal_edu_cess + l_addl_dredg_edu_cess ;
                 l_addl_h_edu_cess := l_addl_normal_h_edu_cess + l_addl_dredg_h_edu_cess ;
                 l_addl_gross_amt := l_addl_normal_gross_amt + l_addl_dredg_gross_amt ;

                 l_serv_amt := l_addl_normal_ass_amt;
                 l_dl_amt := l_addl_dredg_ass_amt;
                 l_crane_amt := 0;

             elsif j.service_refund < 0 and j.dl_refund >= 0 and j.crane_refund < 0 then

                 l_bill_amt := l_addl_normal_ass_amt + l_addl_crane_ass_amt;
                 l_addl_st := l_addl_normal_ass_st_amt + l_addl_crane_service_tax;
                 l_addl_tds := l_addl_normal_tdsval + l_addl_crane_tdsval;
                 l_addl_edu_cess := l_addl_normal_edu_cess + l_addl_crane_edu_cess;
                 l_addl_h_edu_cess := l_addl_normal_h_edu_cess + l_addl_crane_h_edu_cess;
                 l_addl_gross_amt := l_addl_normal_gross_amt + l_addl_crane_gross_amt;

                 l_serv_amt := l_addl_normal_ass_amt;
                 l_dl_amt := 0;
                 l_crane_amt := l_addl_crane_ass_amt;

             elsif j.service_refund >= 0 and j.dl_refund < 0 and j.crane_refund < 0 then

                 l_bill_amt := l_addl_dredg_ass_amt + l_addl_crane_ass_amt;
                 l_addl_st := l_addl_dredg_service_tax + l_addl_crane_service_tax;
                 l_addl_tds := l_addl_dredg_tdsval + l_addl_crane_tdsval;
                 l_addl_edu_cess := l_addl_dredg_edu_cess + l_addl_crane_edu_cess;
                 l_addl_h_edu_cess := l_addl_dredg_h_edu_cess + l_addl_crane_h_edu_cess;
                 l_addl_gross_amt := l_addl_dredg_gross_amt + l_addl_crane_gross_amt;

                 l_serv_amt := 0;
                 l_dl_amt := l_addl_dredg_ass_amt;
                 l_crane_amt := l_addl_crane_ass_amt;

             elsif j.service_refund < 0 and j.dl_refund < 0 and j.crane_refund < 0 then

                 l_bill_amt := l_addl_normal_ass_amt + l_addl_dredg_ass_amt + l_addl_crane_ass_amt;
                 l_addl_st := l_addl_normal_ass_st_amt + l_addl_dredg_service_tax + l_addl_crane_service_tax;
                 l_addl_tds := l_addl_normal_tdsval + l_addl_dredg_tdsval + l_addl_crane_tdsval;
                 l_addl_edu_cess := l_addl_normal_edu_cess + l_addl_dredg_edu_cess + l_addl_crane_edu_cess;
                 l_addl_h_edu_cess := l_addl_normal_h_edu_cess + l_addl_dredg_h_edu_cess + l_addl_crane_h_edu_cess;
                 l_addl_gross_amt := l_addl_normal_gross_amt + l_addl_dredg_gross_amt + l_addl_crane_gross_amt;

                 l_serv_amt := l_addl_normal_ass_amt;
                 l_dl_amt := l_addl_dredg_ass_amt;
                 l_crane_amt := l_addl_crane_ass_amt;

             end if;

--- Start ***** Added on 15-Jul-2013 

        begin
            SELECT distinct y.SERVICE_CD INTO l_addl_service_cd
            FROM VS_TD_BILL_ENDR y
            WHERE y.BILL_ENDR_NO = p_endorse_no
            AND GL_CODE = nvl(j.end_gl_code,j.ass_gl_code)
            AND (y.HOUR_CALC_ST_DT) in (select max(x.HOUR_CALC_ST_DT) from VS_TD_BILL_ENDR x 
            where x.BILL_ENDR_NO = y.BILL_ENDR_NO and x.HOUR_CALC_ST_DT is not null);
          exception when no_data_found then
                l_addl_service_cd := null;
        end;
        
    
         begin  
            select distinct nvl(y.rate,0) into l_end_rate
            from VS_TD_BILL_ENDR y
            where y.BILL_ENDR_NO = p_endorse_no
            and GL_CODE = nvl(j.end_gl_code,j.ass_gl_code)
            and (y.HOUR_CALC_ST_DT) in (select max(x.HOUR_CALC_ST_DT) from VS_TD_BILL_ENDR x 
           where x.BILL_ENDR_NO = y.BILL_ENDR_NO and x.HOUR_CALC_ST_DT is not null)
            and substr(y.ACTUAL_SERV_ID,-3) IN  
            (SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') FROM dual);
          exception when no_data_found then
            l_end_rate          := null;
          end;
          

          
         begin  
            select y.loc_cd_to into l_loc_cd_to  
            from VS_TD_BILL_ENDR y
            where y.BILL_ENDR_NO = p_endorse_no
            and GL_CODE = nvl(j.end_gl_code,j.ass_gl_code)    
            and (y.HOUR_CALC_ST_DT) in (select max(x.HOUR_CALC_ST_DT) from VS_TD_BILL_ENDR x 
            where x.BILL_ENDR_NO = y.BILL_ENDR_NO and x.HOUR_CALC_ST_DT is not null)
            and y.HOUR_CALC_ST_DT is not null            
            and substr(y.ACTUAL_SERV_ID,-3) IN  
            (SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') FROM dual);

            /*
            select y.loc_cd_to into l_loc_cd_to  
            from VS_TD_BILL_ENDR y
            where y.BILL_ENDR_NO = p_endorse_no
            and GL_CODE = nvl(j.end_gl_code,j.ass_gl_code)
            and substr(y.ACTUAL_SERV_ID,-3) IN  
            (SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') FROM dual);
            */
          exception when no_data_found then
            l_loc_cd_to         := null;
          end;

          if p_end_service_type not in ('PDE','PLE','POE')  then
          
              begin          
                select max(HOUR_CALC_END_DT) into l_hour_calc_end_dt
                from VS_TD_BILL_ENDR  
                where BILL_ENDR_NO = p_endorse_no
                and GL_CODE = nvl(j.end_gl_code,j.ass_gl_code) 
                and substr(ACTUAL_SERV_ID,-3) IN  
                (SELECT DECODE(p_end_service_type,'BHE','BHC','ANE','ANC','LGE','LGT','TGE','TUG','WTE','WTS') FROM dual);            
              exception when no_data_found then
                l_hour_calc_end_dt := null;
              end;
            
            if l_hour_calc_end_dt is not null then

              begin
                SELECT nvl(SUM(NVL(BERTH_HIRE_HOUR,0)),0) into l_ass_berth_hire_hour
                FROM VS_TD_BILL_ASST
                WHERE BILL_ASST_NO IN (SELECT BILL_ASST_NO FROM VS_TH_BILL_ASST WHERE VESSEL_NO = p_vessel_no)
                and GL_CODE = j.ass_gl_code
                AND SUBSTR(SERV_REQ_ID,-3) IN 
                (SELECT DECODE(p_end_service_type,'BHE','BHC','ANE','ANC','LGE','LGT','TGE','TUG','WTE','WTS') FROM dual);
              exception when no_data_found then
                l_ass_berth_hire_hour := 0;
              end;
              
              -- commented on 19-Aug-2013   
              /*
              begin
                select nvl(sum(NVL(BERTH_HIRE_HOUR,0)),0) into l_end_berth_hire_hour    
                from VS_TD_BILL_ENDR
                where (BILL_ENDR_NO,HOUR_CALC_END_DT) in (select x.BILL_ENDR_NO,max(x.HOUR_CALC_END_DT) from VS_TD_BILL_ENDR x 
                where x.BILL_ENDR_NO = BILL_ENDR_NO and x.HOUR_CALC_END_DT is not null
                group by x.BILL_ENDR_NO
                )
                and HOUR_CALC_END_DT is not null    
                and BILL_ENDR_NO = p_endorse_no
                and GL_CODE = j.end_gl_code
                and substr(ACTUAL_SERV_ID,-3) IN  
                (SELECT DECODE(p_end_service_type,'BHE','BHC','ANE','ANC','LGE','LGT','TGE','TUG','WTE','WTS') FROM dual);
              exception when no_data_found then
                l_end_berth_hire_hour := 0;
              end; */ 
              
              
              begin
                select nvl(sum(NVL(y.BERTH_HIRE_HOUR,0)),0) into l_end_berth_hire_hour    
                from VS_TD_BILL_ENDR y
                where y.HOUR_CALC_END_DT is not null    
                and y.BILL_ENDR_NO = p_endorse_no
                and GL_CODE = nvl(j.end_gl_code,j.ass_gl_code)
                and substr(y.ACTUAL_SERV_ID,-3) IN  
                (SELECT DECODE(p_end_service_type,'BHE','BHC','ANE','ANC','LGE','LGT','TGE','TUG','WTE','WTS') FROM dual);                           
              exception when no_data_found then
                l_end_berth_hire_hour := 0;
              end; 
             
                
                l_resultant_berth_hire_hour := l_end_berth_hire_hour - l_ass_berth_hire_hour;
                    
                select l_hour_calc_end_dt - (l_resultant_berth_hire_hour/24)   into l_hour_calc_st_dt from dual;
            
                /* Not to be populated if the resultant berth hire hour is zero or less than zero */
            
                if l_resultant_berth_hire_hour <= 0 then
                    l_hour_calc_st_dt               := null;
                    l_hour_calc_end_dt              := null;
                    l_resultant_berth_hire_hour     := null;
                end if;
            else
                l_hour_calc_st_dt               := null;
                l_hour_calc_end_dt              := null;
                l_resultant_berth_hire_hour     := null;
            end if;
         else         
         /* Not to be populated for Port Dues &  Pilotage */         
            l_hour_calc_st_dt               := null;
            l_hour_calc_end_dt              := null;
            l_resultant_berth_hire_hour     := null;         
         end if;
    
---End ****** Added on 15-Jul-2013 

             INSERT INTO VS_TD_BILL_ASST
             (BILL_ASST_NO, ASST_SL_NO, SERV_REQ_ID, SERV_REQ_AMENDMENT_NO, SERVICE_CD,
             BASIC_AMT, EXMP_AMT, LEVY_AMT, NOT_UTIL_AMT, CANCEL_AMT,
             BILL_AMT, BILL_PAID_AMT, BILL_DUE_AMT,
             CREATED_BY, CREATED_ON, PORT_CONV_FLAG,DREDGING_LEVY,
             SERVICE_TAX, TDS,
             EDU_CESS, H_EDU_CESS,
             GL_CODE,OUSTING_PRIO_CHRG, TRADE_NOTICE_EXMP_AMT, GROSS_AMT,
             BERTH_HIRE_HOUR,RATE,HOUR_CALC_ST_DT,HOUR_CALC_END_DT,LOC_CD_TO,FC_FLAG)
             VALUES
             (l_bill_asst_no,m,l_serv_req_id,0,l_addl_service_cd,
             l_serv_amt,l_crane_amt,0,0,0,
             l_bill_amt,0,l_bill_amt,
             p_created_by, p_created_on,NULL,l_dl_amt,
             l_addl_st,l_addl_tds,
             l_addl_edu_cess,l_addl_h_edu_cess,
             j.end_gl_code,0,0,l_addl_gross_amt,
             l_resultant_berth_hire_hour,l_end_rate,l_hour_calc_st_dt,l_hour_calc_end_dt,l_loc_cd_to,j.end_f_c_flag);

             m:= m + 1;
             SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_addl_pay_srl_no FROM GN_END_ADDITIONAL_CFS_HIST;
             INSERT INTO GN_END_ADDITIONAL_CFS_HIST VALUES (l_addl_pay_srl_no,p_endorse_no,l_serv_req_id,p_created_by, p_created_on);

        END IF;
       end loop;

         select sum(nvl(GROSS_AMT, 0))
         into l_hdr_amt
         from VS_TD_BILL_ASST
         where BILL_ASST_NO = l_bill_asst_no;

         update VS_TH_BILL_ASST set TOTAL_BILL_DUE_AMT = l_hdr_amt where BILL_ASST_NO = l_bill_asst_no;


 end if;
 
 
 
 -- added on 26-June-2013 (Business requirement -- for Adjustment Cases )    
 
    select count(*) into l_adj_count 
    from gn_th_invoice where REF_REFUND_TOT_AMT > 0 and ref_refund_no is null
    and ref_endorsement_no in (select endorsement_no from GN_END_ADDITIONAL_CFS_HIST)
    and ref_endorsement_no = p_endorse_no;
    


    if l_adj_count > 0 then

        select sum(nvl(ref_assess_amt,0)),sum(nvl(ref_assess_st,0)),sum(nvl(ref_assess_edu_cess,0)),
        sum(nvl(ref_assess_h_edu_cess,0)),sum(nvl(ref_assess_tds,0)),sum(nvl(ref_assess_tot_amt,0)) 
        into l_adjust_cfs_amt,l_adjust_cfs_st_amt,l_adjust_cfs_edu_amt,
        l_adjust_cfs_hedu_amt,l_adjust_cfs_tds_amt,l_adjust_cfs_tot_amt 
        from GN_TH_INVOICE
        where ref_cfs_no in (select distinct CFS_NO
        from GN_END_ADDITIONAL_CFS_HIST
        where ENDORSEMENT_NO in (select ref_endorsement_no from gn_th_invoice where REF_REFUND_TOT_AMT > 0 and ref_refund_no is null)
        and endorsement_no = p_endorse_no) and gl_code <> 'R748';

        select sum(nvl(ref_refund_amt,0)),sum(nvl(ref_refund_st,0)),sum(nvl(ref_refund_edu_cess,0)),
        sum(nvl(ref_refund_h_edu_cess,0)),sum(nvl(ref_refund_tds,0)),sum(nvl(ref_refund_tot_amt,0)) 
        into l_adjust_refund_amt,l_adjust_refund_st_amt,l_adjust_refund_edu_amt,
        l_adjust_refund_hedu_amt,l_adjust_refund_tds_amt,l_adjust_refund_tot_amt 
        from gn_th_invoice
        where ref_endorsement_no = p_endorse_no;

        if l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt = 0 then
           null;
        else
    
            if l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt > 0 then
               l_dbn_crn_flag               := 'D';
               l_adjust_cfs_refund_amt      := (l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt);
           
               l_adj_cfs_refund_amt         :=  l_adjust_cfs_amt  - l_adjust_refund_amt;
               l_adj_cfs_refund_st_amt      :=  l_adjust_cfs_st_amt  - l_adjust_refund_st_amt;
               l_adj_cfs_refund_edu_amt     :=  l_adjust_cfs_edu_amt  - l_adjust_refund_edu_amt;
               l_adj_cfs_refund_hedu_amt    :=  l_adjust_cfs_hedu_amt  - l_adjust_refund_hedu_amt;
               l_adj_cfs_refund_tds_amt     :=  l_adjust_cfs_tds_amt  - l_adjust_refund_tds_amt;
           
               for q in (select distinct CFS_NO
                        from GN_END_ADDITIONAL_CFS_HIST
                        where ENDORSEMENT_NO = p_endorse_no)
               loop
                    select distinct ref_assessment_no,ref_assessment_date/*,gl_code */
                    into l_ref_assessment_no,l_ref_assessment_date--,l_adj_gl_code 
                    from gn_th_invoice 
                    where ref_cfs_no = q.CFS_NO;
                
                    update gn_th_invoice set 
                    ref_assessment_no = l_ref_assessment_no,
                    ref_assessment_date = l_ref_assessment_date,
                    ref_cfs_no = q.CFS_NO,
                    currency_exchange_rate = l_adjust_cfs_refund_amt - l_adj_cfs_refund_tds_amt,
                    payment_mode = 'P'                                             
                    where ref_endorsement_no    = p_endorse_no;
                   -- and gl_code                 = l_adj_gl_code
                   -- and ref_refund_tot_amt      > 0;
               
                    update gn_th_invoice set                               
                    currency_exchange_rate = l_adjust_cfs_refund_amt - l_adj_cfs_refund_tds_amt
                    where ref_cfs_no = q.CFS_NO;
 
               end loop;
           
                    update gn_th_invoice set
                    -- After discussion with Suvashis , commented below 2 lines  
                    --ref_endorsement_no = null,
                    --ref_endorsement_date = null,
                    type_of_transaction ='A'                                       
                    where ref_endorsement_no    = p_endorse_no
                    and REF_REFUND_TOT_AMT > 0;
           
                SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_adjust_srl_no FROM VS_T_ADJUSTMENT_CFS_END;

                INSERT INTO VS_T_ADJUSTMENT_CFS_END VALUES (l_adjust_srl_no,p_vessel_no,p_agent_cd,p_zone_id,
                p_endorse_no,l_dbn_crn_flag,l_adjust_cfs_refund_amt,p_created_by, p_created_on,l_adj_cfs_refund_amt,
                l_adj_cfs_refund_st_amt,l_adj_cfs_refund_edu_amt,l_adj_cfs_refund_hedu_amt,l_adj_cfs_refund_tds_amt);
                
                --------------------- Added on 2-Aug-2013 -------------------
                
                select VS_ASS_END_ADJUST_FN(p_vessel_no,p_end_service_type,'Basic') into l_basic from dual;
                
                select VS_ASS_END_ADJUST_FN(p_vessel_no,p_end_service_type,'DL') into l_DL from dual;
                
                select VS_ASS_END_ADJUST_FN(p_vessel_no,p_end_service_type,'Crane') into l_Crane from dual;
                
                l_sum := l_basic + l_DL + l_Crane;
                
                l_sum_st        := round(l_sum * (l_only_service_tax/100));
                l_sum_edu_cess  := round(l_sum_st * (l_edu_cess_st/100));
                l_sum_hedu_cess := round(l_sum_st * (l_higher_edu_cess_st/100));
                l_sum_tds       := round((l_sum + l_sum_st + l_sum_edu_cess + l_sum_hedu_cess) * (l_tdsval/100));
                
                l_gross         := l_sum + l_sum_st + l_sum_edu_cess + l_sum_hedu_cess;

                begin  
                    select distinct GL_CODE into l_addl_gl_code_adj
                    from VS_TD_BILL_ENDR Y
                    where BILL_ENDR_NO = p_endorse_no
                    and (HOUR_CALC_ST_DT) in (select max(x.HOUR_CALC_ST_DT) from VS_TD_BILL_ENDR x 
                    where x.BILL_ENDR_NO = BILL_ENDR_NO and x.HOUR_CALC_ST_DT is not null)
                    and substr(ACTUAL_SERV_ID,-3) IN  
                    (SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') FROM dual);
                exception when no_data_found then
                        l_addl_gl_code_adj          := null;
                end;

 
          --- Added on 22-Aug-2013
 
                    begin
                        SELECT distinct y.SERVICE_CD INTO l_addl_service_cd_adj
                        FROM VS_TD_BILL_ENDR y
                        WHERE y.BILL_ENDR_NO = p_endorse_no
                        AND (y.HOUR_CALC_ST_DT) in (select max(x.HOUR_CALC_ST_DT) from VS_TD_BILL_ENDR x 
                        where x.BILL_ENDR_NO = y.BILL_ENDR_NO and x.HOUR_CALC_ST_DT is not null);
                        
                      exception when no_data_found then
                            l_addl_service_cd_adj := null;
                    end;
        
    
                     begin  
                        select distinct nvl(y.rate,0) into l_end_rate_adj
                        from VS_TD_BILL_ENDR y
                        where y.BILL_ENDR_NO = p_endorse_no
                        and (y.HOUR_CALC_ST_DT) in (select max(x.HOUR_CALC_ST_DT) from VS_TD_BILL_ENDR x 
                        where x.BILL_ENDR_NO = y.BILL_ENDR_NO and x.HOUR_CALC_ST_DT is not null)
                        and substr(y.ACTUAL_SERV_ID,-3) IN  
                        (SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') FROM dual);
                      exception when no_data_found then
                        l_end_rate_adj          := null;
                      end;
          

          
                     begin  
                        select y.loc_cd_to into l_loc_cd_to_adj  
                        from VS_TD_BILL_ENDR y
                        where (y.HOUR_CALC_ST_DT) in (select max(x.HOUR_CALC_ST_DT) from VS_TD_BILL_ENDR x 
                        where x.BILL_ENDR_NO = y.BILL_ENDR_NO and x.HOUR_CALC_ST_DT is not null)
                        and y.HOUR_CALC_ST_DT is not null    
                        and y.BILL_ENDR_NO = p_endorse_no
                        and substr(y.ACTUAL_SERV_ID,-3) IN  
                        (SELECT DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') FROM dual);
                      exception when no_data_found then
                        l_loc_cd_to_adj         := null;
                      end;

                      if p_end_service_type not in ('PDE','PLE','POE')  then
          
                          begin          
                            select max(HOUR_CALC_END_DT) into l_hour_calc_end_dt_adj
                            from VS_TD_BILL_ENDR  
                            where BILL_ENDR_NO = p_endorse_no 
                            and substr(ACTUAL_SERV_ID,-3) IN  
                            (SELECT DECODE(p_end_service_type,'BHE','BHC','ANE','ANC','LGE','LGT','TGE','TUG','WTE','WTS') FROM dual);            
                          exception when no_data_found then
                            l_hour_calc_end_dt_adj := null;
                          end;
            
                        if l_hour_calc_end_dt is not null then

                          begin
                            SELECT nvl(SUM(NVL(BERTH_HIRE_HOUR,0)),0) into l_ass_berth_hire_hour_adj
                            FROM VS_TD_BILL_ASST
                            WHERE BILL_ASST_NO IN (SELECT BILL_ASST_NO FROM VS_TH_BILL_ASST WHERE VESSEL_NO = p_vessel_no)
                            AND SUBSTR(SERV_REQ_ID,-3) IN 
                            (SELECT DECODE(p_end_service_type,'BHE','BHC','ANE','ANC','LGE','LGT','TGE','TUG','WTE','WTS') FROM dual);
                          exception when no_data_found then
                            l_ass_berth_hire_hour_adj := 0;
                          end;
              
             
              
                          begin
                            select nvl(sum(NVL(y.BERTH_HIRE_HOUR,0)),0) into l_end_berth_hire_hour_adj    
                            from VS_TD_BILL_ENDR y
                            where y.HOUR_CALC_END_DT is not null    
                            and y.BILL_ENDR_NO = p_endorse_no
                            and substr(y.ACTUAL_SERV_ID,-3) IN  
                            (SELECT DECODE(p_end_service_type,'BHE','BHC','ANE','ANC','LGE','LGT','TGE','TUG','WTE','WTS') FROM dual);                           
                          exception when no_data_found then
                            l_end_berth_hire_hour_adj := 0;
                          end; 
             
                
                            l_resul_berth_hire_hour_adj := l_end_berth_hire_hour_adj - l_ass_berth_hire_hour_adj;
                    
                            select l_hour_calc_end_dt_adj - (l_resul_berth_hire_hour_adj/24)   into l_hour_calc_st_dt_adj from dual;
            
                            /* Not to be populated if the resultant berth hire hour is zero or less than zero */
            
                            if l_resul_berth_hire_hour_adj <= 0 then
                                l_hour_calc_st_dt_adj               := null;
                                l_hour_calc_end_dt_adj              := null;
                                l_resul_berth_hire_hour_adj     := null;
                            end if;
                        else
                            l_hour_calc_st_dt_adj               := null;
                            l_hour_calc_end_dt_adj              := null;
                            l_resul_berth_hire_hour_adj     := null;
                        end if;
                     else         
                     /* Not to be populated for Port Dues &  Pilotage */         
                        l_hour_calc_st_dt_adj               := null;
                        l_hour_calc_end_dt_adj              := null;
                        l_resul_berth_hire_hour_adj     := null;         
                     end if;
 
 
 
          -- End 22-Aug-2013  
 
 
                select nvl(y.SER_WISE_EX_RATE,0) into l_end_ex_rate    
                from VS_TD_BILL_ENDR y
                where y.BILL_ENDR_NO = p_endorse_no             
                and (y.BILL_ENDR_NO,y.HOUR_CALC_END_DT) in (select x.BILL_ENDR_NO,max(x.HOUR_CALC_END_DT) from VS_TD_BILL_ENDR x 
                where x.BILL_ENDR_NO = y.BILL_ENDR_NO and x.HOUR_CALC_END_DT is not null   
                group by x.BILL_ENDR_NO
                );
                
                INSERT INTO VS_TD_BILL_ASST_ADJ
                 (BILL_ASST_NO, ASST_SL_NO, SERV_REQ_ID, SERV_REQ_AMENDMENT_NO, SERVICE_CD,
                 BASIC_AMT, EXMP_AMT, LEVY_AMT, NOT_UTIL_AMT, CANCEL_AMT,
                 BILL_AMT, BILL_PAID_AMT, BILL_DUE_AMT,
                 CREATED_BY, CREATED_ON, PORT_CONV_FLAG,DREDGING_LEVY,
                 SERVICE_TAX, TDS,
                 EDU_CESS, H_EDU_CESS,
                 GL_CODE,OUSTING_PRIO_CHRG, TRADE_NOTICE_EXMP_AMT, GROSS_AMT,
                 BERTH_HIRE_HOUR,RATE,HOUR_CALC_ST_DT,HOUR_CALC_END_DT,LOC_CD_TO,SER_WISE_EX_RATE)
                 VALUES
                 (l_bill_asst_no,1,l_serv_req_id,0,l_addl_service_cd_adj,
                 l_basic,l_Crane,0,0,0,
                 l_sum,0,l_sum,
                 p_created_by, p_created_on,NULL,l_DL,
                 l_sum_st,l_sum_tds,
                 l_sum_edu_cess,l_sum_Hedu_cess,
                 l_addl_gl_code_adj,0,0,l_gross,
                 l_resul_berth_hire_hour_adj,l_end_rate_adj,l_hour_calc_st_dt_adj,l_hour_calc_end_dt_adj,l_loc_cd_to_adj,l_end_ex_rate);
            
               --------------------- Added on 2-Aug-2013 -------------------

            elsif l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt < 0 then
               l_dbn_crn_flag           := 'C';
               l_adjust_cfs_refund_amt  := (l_adjust_refund_tot_amt - l_adjust_cfs_tot_amt);
           
               l_adj_cfs_refund_amt         :=  l_adjust_refund_amt - l_adjust_cfs_amt;
               l_adj_cfs_refund_st_amt      :=  l_adjust_refund_st_amt - l_adjust_cfs_st_amt;
               l_adj_cfs_refund_edu_amt     :=  l_adjust_refund_edu_amt - l_adjust_cfs_edu_amt;
               l_adj_cfs_refund_hedu_amt    :=  l_adjust_refund_hedu_amt - l_adjust_cfs_hedu_amt;
               l_adj_cfs_refund_tds_amt     :=  l_adjust_refund_tds_amt - l_adjust_cfs_tds_amt;
                      
               for r in (select distinct CFS_NO
                        from GN_END_ADDITIONAL_CFS_HIST
                        where ENDORSEMENT_NO = p_endorse_no)
               loop
                    select distinct ref_endorsement_date
                    into l_ref_endorsement_date
                    from gn_th_invoice 
                    where ref_endorsement_no = p_endorse_no;
                
                    /*select gl_code 
                    into l_adj_gl_code 
                    from gn_th_invoice 
                    where ref_cfs_no = r.CFS_NO;*/
                
                    update gn_th_invoice set 
                    ref_endorsement_no = p_endorse_no,
                    ref_endorsement_date = l_ref_endorsement_date                 
                    where ref_cfs_no            = r.CFS_NO;
                    --and gl_code                 = l_adj_gl_code
                    --and ref_assess_tot_amt      > 0;
                
                    update gn_th_invoice set 
                    currency_exchange_rate = l_adjust_cfs_refund_amt - l_adj_cfs_refund_tds_amt,
                    payment_mode = 'E',
                    type_of_transaction = 'E'                                             
                    where ref_endorsement_no = p_endorse_no;
               end loop;
           
                    update gn_th_invoice set 
                    ref_assessment_no = null,
                    ref_assessment_date = null,
                    ref_cfs_no =null                                      
                    where ref_endorsement_no    = p_endorse_no;
           
                SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_adjust_srl_no FROM VS_T_ADJUSTMENT_CFS_END;

                INSERT INTO VS_T_ADJUSTMENT_CFS_END VALUES (l_adjust_srl_no,p_vessel_no,p_agent_cd,p_zone_id,
                p_endorse_no,l_dbn_crn_flag,l_adjust_cfs_refund_amt,p_created_by, p_created_on,l_adj_cfs_refund_amt,
                l_adj_cfs_refund_st_amt,l_adj_cfs_refund_edu_amt,l_adj_cfs_refund_hedu_amt,l_adj_cfs_refund_tds_amt);

            end if;  
         end if;
    else
       --Added on 29-Jul-2013   
       --Start
       
       -- null;
        select count(*) into l_addl_cnt from GN_END_ADDITIONAL_CFS_HIST
        where  endorsement_no = p_endorse_no;
       
        if l_addl_cnt > 0 then
            select sum(nvl(REF_ASSESS_TOT_AMT,0)) - sum(nvl(REF_ASSESS_TDS,0)) into l_curr_exchange_rate_val
            from GN_TH_INVOICE where ref_cfs_no in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST
            where  endorsement_no = p_endorse_no);
            
            update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_exchange_rate_val
            where ref_cfs_no in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST
            where  endorsement_no = p_endorse_no);
        else
            select sum(nvl(REF_REFUND_TOT_AMT,0)) - sum(nvl(REF_REFUND_TDS,0)) into l_curr_exchange_rate_val
            from GN_TH_INVOICE where ref_endorsement_no = p_endorse_no;
            
            update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_exchange_rate_val
            where ref_endorsement_no = p_endorse_no;
        end if;
       
       --Added on 29-Jul-2013   
       --End
       
    end if;
    commit;
END VS_TH_BILL_ENDR_INV_PROC; 
/

