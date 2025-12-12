CREATE OR REPLACE PROCEDURE "VS_TH_MISC_END_INV_PROC" (
p_marine_trafic_flag VS_TH_MISC_END.MARINE_TRAFIC_FLAG%TYPE,
p_endr_no VS_TH_MISC_END.ENDR_NO%TYPE,
p_endorse_date VS_TH_MISC_END.ENDORSE_DATE%TYPE,
p_vessel_no VS_TH_MISC_END.VESSEL_NO%TYPE,
p_agent_cd VS_TH_MISC_END.AGENT_CD%TYPE,
p_agent_category VARCHAR2,
p_zone_id VS_TH_MISC_END.ZONE_ID%TYPE,
p_created_by VS_TH_MISC_END.created_by%TYPE,
p_created_on VS_TH_MISC_END.created_on%TYPE
) IS
cursor c_cfs_end_gl_amt is
select x.ass_misc_cfs_no,x.ass_gl_code ,x.ass_amt ,x.ass_st,x.ass_edu_cess,
x.ass_h_edu_cess,x.ass_tds,x.ass_tot_amt,
y.end_misc_cfs_no,y.end_gl_code ,y.end_amt ,y.end_st,y.end_edu_cess,
y.end_h_edu_cess,y.end_tds,y.end_tot_amt,
(x.ass_amt - y.end_amt) refund_service_amt ,
(x.ass_st - y.end_st) refund_st_amt,
(x.ass_edu_cess - y.end_edu_cess) refund_edu_cess,
(x.ass_h_edu_cess - y.end_h_edu_cess) refund_h_edu_cess,
(x.ass_tds - y.end_tds) refund_tds,
(x.ass_tot_amt - y.end_tot_amt) refund_tot_amt
from
(SELECT MISC_CFS_NO ass_misc_cfs_no,GL_CODE ass_gl_code ,sum(nvl(SERVICE_AMT,0)) ass_amt ,sum(nvl(ST_AMT,0)) ass_st,sum(nvl(EDU_CESS,0)) ass_edu_cess,
sum(nvl(H_EDU_CESS,0)) ass_h_edu_cess,sum(nvl(TDS,0)) ass_tds,sum(nvl(TOT_AMT,0)- nvl(PENALTY_AMOUNT,0)) ass_tot_amt
FROM VS_T_MISC_ASS
WHERE MISC_CFS_NO in (select MISC_CFS_NO from VS_TD_MISC_END WHERE ENDR_NO = p_endr_no)
group by MISC_CFS_NO,GL_CODE) X,
(SELECT MISC_CFS_NO end_misc_cfs_no,GL_CODE end_gl_code ,sum(nvl(SERVICE_AMT,0)) end_amt ,sum(nvl(ST_AMT,0)) end_st,sum(nvl(EDU_CESS,0)) end_edu_cess,
sum(nvl(H_EDU_CESS,0)) end_h_edu_cess,sum(nvl(TDS,0)) end_tds,sum(nvl(TOT_AMT,0)) end_tot_amt
FROM VS_TD_MISC_END
WHERE ENDR_NO = p_endr_no
group by MISC_CFS_NO,gl_code) Y
WHERE x.ass_misc_cfs_no = y.end_misc_cfs_no
AND x.ass_gl_code = y.end_gl_code;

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
l_endorse_date VS_TH_MISC_END.ENDORSE_DATE%TYPE;
l_h_vcn VS_VSINFO_ENDR_VW.CALINV_VCN%TYPE;
l_agent_cd VS_TH_MISC_END.AGENT_CD%TYPE;
l_addl_bill_misc_no VS_T_MISC_ASS.MISC_CFS_NO%TYPE;
l_refund_no GN_TH_INVOICE.REF_REFUND_NO%TYPE;
l_ass_amt VS_T_MISC_ASS.SERVICE_AMT%type;
l_ass_st VS_T_MISC_ASS.ST_AMT%type;
l_ass_edu_cess VS_T_MISC_ASS.EDU_CESS%type;
l_ass_h_edu_cess VS_T_MISC_ASS.H_EDU_CESS%type;
l_ass_tds VS_T_MISC_ASS.TDS%type;
l_ass_tot_amt VS_T_MISC_ASS.TOT_AMT%type;
l_end_amt VS_TD_BILL_MISC_end.AMT%type;
l_end_st VS_TD_MISC_END.ST_AMT%type;
l_end_edu_cess VS_TD_MISC_END.EDU_CESS%type;
l_end_h_edu_cess VS_TD_MISC_END.H_EDU_CESS%type;
l_end_tds VS_TD_MISC_END.TDS%type;
l_end_tot_amt VS_TD_MISC_END.TOT_AMT%type;
l_refund_amt VS_TD_MISC_END.SERVICE_AMT%type;
l_refund_st VS_TD_MISC_END.ST_AMT%type;
l_refund_edu_cess VS_TD_MISC_END.EDU_CESS%type;
l_refund_h_edu_cess VS_TD_MISC_END.H_EDU_CESS%type;
l_refund_tds VS_TD_MISC_END.TDS%type;
l_refund_tot_amt VS_TD_MISC_END.TOT_AMT%type;
l_addl_amt VS_TD_MISC_END.SERVICE_AMT%type;
l_addl_st VS_TD_MISC_END.ST_AMT%type;
l_addl_edu_cess VS_TD_MISC_END.EDU_CESS%type;
l_addl_h_edu_cess VS_TD_MISC_END.H_EDU_CESS%type;
l_addl_tds VS_TD_MISC_END.TDS%type;
l_addl_tot_amt VS_TD_MISC_END.TOT_AMT%type;
l_gl_code VS_TD_MISC_END.GL_CODE%TYPE;
l_payment_mode VS_TH_MISC_END.BILLING_MODE_FLAG%TYPE;
l_addl_pay_srl_no GN_END_ADDITIONAL_CFS_HIST.SRL_NO%TYPE;

--added on 02-July-2013 
l_adj_count number;
l_adjust_cfs_tot_amt number(14,2);
l_adjust_refund_tot_amt number(14,2);
l_dbn_crn_flag varchar2(1);
l_adjust_cfs_refund_amt number(14,2);
l_ref_assessment_no varchar2(20);
l_ref_assessment_date date;
l_adj_gl_code varchar2(10);
l_ref_endorsement_date date;
l_adjust_srl_no number(8); 

l_adjust_cfs_amt number(14,2);
l_adjust_cfs_st_amt number(14,2);
l_adjust_cfs_edu_amt number(14,2);
l_adjust_cfs_hedu_amt number(14,2);
l_adjust_cfs_tds_amt number(14,2);
--l_adjust_cfs_tot_amt
l_adjust_refund_amt number(14,2);
l_adjust_refund_st_amt number(14,2);
l_adjust_refund_edu_amt number(14,2);
l_adjust_refund_hedu_amt number(14,2);
l_adjust_refund_tds_amt number(14,2);
--l_adjust_refund_tot_amt 

l_adj_cfs_refund_amt number(14,2);
l_adj_cfs_refund_st_amt number(14,2);
l_adj_cfs_refund_edu_amt number(14,2);
l_adj_cfs_refund_hedu_amt number(14,2); 
l_adj_cfs_refund_tds_amt number(14,2); 


l_curr_exchange_rate_val GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%TYPE;
l_addl_cnt number;
 
BEGIN
 l_endorse_date := p_endorse_date;
 l_agent_cd := p_agent_cd; 
 
 begin
 select BILLING_MODE_FLAG into l_payment_mode
 from VS_TH_MISC_END
 where ENDR_NO = p_endr_no;
 exception
 when no_data_found then
 l_payment_mode := 'E';
 end;
 
 begin
 SELECT AGENT_NM,SAP_PARTY_CODE INTO l_agent_customer_name,l_sap_party_code
 FROM PO_MH_AGENT
 WHERE PARTY_CD = l_agent_cd
 AND DEL_FLAG = 'N';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_agent_customer_name := NULL;
 l_sap_party_code := NULL;
 end;
 
 begin
 SELECT DISTINCT CALINV_VCN,VESSEL_NO,VESSEL_NAME INTO l_vcn,l_vessel_no,l_vessel_name
 FROM VS_VSINFO_ENDR_VW
 WHERE VESSEL_NO = p_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_vcn := NULL;
 l_vessel_no := NULL;
 l_vessel_name := NULL;
 end;
 
 begin
 SELECT ACCOUNT_TYPE,ACCOUNT_NUMBER, BANK_NAME, BRANCH_NAME, MICR_CODE,
 PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME, PORT_MICR_CODE
 INTO l_agent_account_type,l_agent_account_number, l_agent_bank_name, l_agent_branch_name, l_agent_micr_code,
 l_port_account_type,l_port_account_number, l_port_bank_name, l_port_branch_name, l_port_micr_code
 FROM PO_MD_AGENT_BANK
 WHERE PARTY_CD = l_agent_cd
 AND AGENT_CATEGORY = p_agent_category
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
 end;

 
 for i in c_cfs_end_gl_amt
 loop


 if i.end_tot_amt > i.ass_tot_amt then

 l_refund_amt :=0;
 l_refund_st :=0;
 l_refund_edu_cess :=0;
 l_refund_h_edu_cess :=0;
 l_refund_tds :=0;
 l_refund_tot_amt :=0;

 l_addl_amt := i.end_amt - i.ass_amt;
 l_addl_st := i.end_st - i.ass_st;
 l_addl_edu_cess := i.end_edu_cess - i.ass_edu_cess;
 l_addl_h_edu_cess := i.end_h_edu_cess - i.ass_h_edu_cess;
 l_addl_tds := i.end_tds - i.ass_tds;
 l_addl_tot_amt := i.end_tot_amt - i.ass_tot_amt;

 
 if p_zone_id = 'ZONE/1' then
 SELECT Gn_Tran_Primary_Key_Gen_Fn('MSC','VS_T_MISC_ASS','MISC_CFS_NO',4,SYSDATE)
 INTO l_addl_bill_misc_no
 FROM dual;
 elsif p_zone_id = 'ZONE/2' then
 SELECT Gn_Tran_Pk_Zoneb_Gen_Fn('MSC','VS_T_MISC_ASS','MISC_CFS_NO',4,SYSDATE)
 INTO l_addl_bill_misc_no
 FROM dual;
 end if;

 INSERT INTO VS_T_MISC_ASS
 (MARINE_TRAFIC_FLAG, MISC_CFS_NO, MISC_CFS_DT, VESSEL_NO, AGENT_CD, AGENT_CAT, PAYMENT_MODE_FLAG,
 ENDOR_APPLI_FLAG, ST_APPLI_FLAG, TDS_APPLI_FLAG, GL_CODE, SERVICE_AMT, PENALTY_AMOUNT,
 SERVICE_DT, ST_AMT, EDU_CESS, H_EDU_CESS, TDS, TOT_AMT, REMARKS, ZONE_ID, CREATED_BY, CREATED_ON)
 VALUES
 (p_marine_trafic_flag,l_addl_bill_misc_no,sysdate,p_vessel_no,p_agent_cd,p_agent_category,l_payment_mode,
 'Y',DECODE(l_addl_st,0,'N','Y'),DECODE(l_addl_tds,0,'N','Y'),i.ass_gl_code,l_addl_amt,0,
 null,l_addl_st,l_addl_edu_cess,l_addl_h_edu_cess,l_addl_tds,l_addl_tot_amt,'Additional Payment',p_zone_id,p_created_by, p_created_on);

 SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_addl_pay_srl_no FROM GN_END_ADDITIONAL_CFS_HIST;
 INSERT INTO GN_END_ADDITIONAL_CFS_HIST VALUES (l_addl_pay_srl_no,p_endr_no,l_addl_bill_misc_no,p_created_by, p_created_on);


 INSERT INTO VS_TD_MISC_END
 (ENDR_NO, MISC_CFS_NO, ST_APPLI_FLAG, TDS_APPLI_FLAG, SERVICE_AMT, ST_AMT, TOT_AMT,
 CREATED_BY, CREATED_ON, SERVICE_DT, REMARKS,TDS, EDU_CESS, H_EDU_CESS, GL_CODE)
 VALUES
 (p_endr_no,l_addl_bill_misc_no,DECODE(l_addl_st,0,'N','Y'),DECODE(l_addl_tds,0,'N','Y'),l_addl_amt,l_addl_st,l_addl_tot_amt,
 p_created_by,p_created_on,NULL,'Additional Payment',l_addl_tds,l_addl_edu_cess,l_addl_h_edu_cess,i.ass_gl_code);

 SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN') INTO l_transaction_no FROM dual;

 INSERT INTO GN_TH_INVOICE(
 /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO, REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
 /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO, REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
 /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS, REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
 /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
 /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS, REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
 /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
 /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS, REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
 /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
 /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST, REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
 /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
 /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME, BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
 /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME, BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
 /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT, TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
 /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON, PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
 /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
 /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME, PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
 )
 VALUES
 (
 /*Line 1*/ l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL,NULL,
 /*Line 2*/ null,null,p_endr_no,l_endorse_date,NULL,NULL,
 /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 4*/ NULL,NULL,NULL,
 /*Line 5*/ i.end_amt, i.end_st,i.end_edu_cess,i.end_h_edu_cess,i.end_tds, i.end_tot_amt,
 /*Line 6*/ NULL,NULL,NULL,
 /*Line 7*/ l_refund_amt,l_refund_st,l_refund_edu_cess,l_refund_h_edu_cess,l_refund_tds,l_refund_tot_amt,
 /*Line 8*/ NULL,NULL,NULL,
 /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 10*/ NULL,NULL,NULL,
 /*Line 11*/ l_payment_mode,p_agent_category,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
 /*Line 12*/ null,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,i.ass_gl_code,
 /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
 /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
 /*Line 15*/ NULL,p_zone_id,p_created_by, p_created_on,
 /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
 );
 else
 l_refund_amt := i.ass_amt - i.end_amt;
 l_refund_st := i.ass_st - i.end_st;
 l_refund_edu_cess := i.ass_edu_cess - i.end_edu_cess;
 l_refund_h_edu_cess := i.ass_h_edu_cess - i.end_h_edu_cess;
 l_refund_tds := i.ass_tds - i.end_tds;
 l_refund_tot_amt := i.ass_tot_amt - i.end_tot_amt;


 SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN') INTO l_transaction_no FROM dual;
 l_refund_no := NULL;

 INSERT INTO GN_TH_INVOICE(
 /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO, REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
 /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO, REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
 /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS, REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
 /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
 /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS, REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
 /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
 /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS, REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
 /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
 /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST, REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
 /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
 /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME, BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
 /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME, BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
 /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT, TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
 /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON, PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
 /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
 /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME, PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
 )
 VALUES
 (
 /*Line 1*/ l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL,NULL,
 /*Line 2*/ null,null,p_endr_no,l_endorse_date,l_refund_no,NULL,
 /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 4*/ NULL,NULL,NULL,
 /*Line 5*/ i.end_amt, i.end_st,i.end_edu_cess,i.end_h_edu_cess,i.end_tds, i.end_tot_amt,
 /*Line 6*/ NULL,NULL,NULL,
 /*Line 7*/ l_refund_amt,l_refund_st,l_refund_edu_cess,l_refund_h_edu_cess,l_refund_tds,l_refund_tot_amt,
 /*Line 8*/ NULL,NULL,NULL,
 /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 10*/NULL,NULL,NULL,
 /*Line 11*/ l_payment_mode,p_agent_category,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
 /*Line 12*/ null,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,i.ass_gl_code,
 /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
 /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
 /*Line 15*/ NULL,p_zone_id,p_created_by, p_created_on,
 /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
 );
 end if;
 end loop;
 
 
 -- added on 02-July-2013 (Business requirement ) 
 
 select count(*) into l_adj_count 
 from gn_th_invoice where REF_REFUND_TOT_AMT > 0 and ref_refund_no is null
 and ref_endorsement_no in (select endorsement_no from GN_END_ADDITIONAL_CFS_HIST)
 and ref_endorsement_no = p_endr_no;

 if l_adj_count > 0 then
 
 select sum(nvl(ref_assess_amt,0)),sum(nvl(ref_assess_st,0)),sum(nvl(ref_assess_edu_cess,0)),
 sum(nvl(ref_assess_h_edu_cess,0)),sum(nvl(ref_assess_tds,0)),sum(nvl(ref_assess_tot_amt,0)) 
 into l_adjust_cfs_amt,l_adjust_cfs_st_amt,l_adjust_cfs_edu_amt,
 l_adjust_cfs_hedu_amt,l_adjust_cfs_tds_amt,l_adjust_cfs_tot_amt 
 from GN_TH_INVOICE
 where ref_cfs_no in (select CFS_NO
 from GN_END_ADDITIONAL_CFS_HIST
 where ENDORSEMENT_NO in (select ref_endorsement_no from gn_th_invoice where REF_REFUND_TOT_AMT > 0 and ref_refund_no is null)
 and endorsement_no = p_endr_no)
 and gl_code <> 'R748';

 select sum(nvl(ref_refund_amt,0)),sum(nvl(ref_refund_st,0)),sum(nvl(ref_refund_edu_cess,0)),
 sum(nvl(ref_refund_h_edu_cess,0)),sum(nvl(ref_refund_tds,0)),sum(nvl(ref_refund_tot_amt,0)) 
 into l_adjust_refund_amt,l_adjust_refund_st_amt,l_adjust_refund_edu_amt,
 l_adjust_refund_hedu_amt,l_adjust_refund_tds_amt,l_adjust_refund_tot_amt 
 from gn_th_invoice
 where ref_endorsement_no = p_endr_no;
 
 
 if l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt = 0 then
 null;
 else
 
 if l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt > 0 then
 l_dbn_crn_flag := 'D';
 l_adjust_cfs_refund_amt := (l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt);
 
 
 l_adj_cfs_refund_amt := l_adjust_cfs_amt - l_adjust_refund_amt;
 l_adj_cfs_refund_st_amt := l_adjust_cfs_st_amt - l_adjust_refund_st_amt;
 l_adj_cfs_refund_edu_amt := l_adjust_cfs_edu_amt - l_adjust_refund_edu_amt;
 l_adj_cfs_refund_hedu_amt := l_adjust_cfs_hedu_amt - l_adjust_refund_hedu_amt;
 l_adj_cfs_refund_tds_amt := l_adjust_cfs_tds_amt - l_adjust_refund_tds_amt;
 
 for q in (select CFS_NO
 from GN_END_ADDITIONAL_CFS_HIST
 where ENDORSEMENT_NO = p_endr_no)
 loop
 select ref_assessment_no,ref_assessment_date,gl_code 
 into l_ref_assessment_no,l_ref_assessment_date,l_adj_gl_code 
 from gn_th_invoice 
 where ref_cfs_no = q.CFS_NO;
 
 update gn_th_invoice set 
 ref_assessment_no = l_ref_assessment_no,
 ref_assessment_date = l_ref_assessment_date,
 ref_cfs_no = q.CFS_NO,
 payment_mode = 'P' 
 where ref_endorsement_no = p_endr_no;
 --and gl_code = l_adj_gl_code;
 
 update gn_th_invoice set 
 currency_exchange_rate = l_adjust_cfs_refund_amt - l_adj_cfs_refund_tds_amt
 where ref_cfs_no = q.CFS_NO;
 
 end loop;
 
 update gn_th_invoice set
 --After Discussion with Suvashis , commented below 2 lines 
 --ref_endorsement_no = null,
 --ref_endorsement_date = null,
 type_of_transaction ='A' 
 where ref_endorsement_no = p_endr_no
 and REF_REFUND_TOT_AMT > 0;
 
 
 SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_adjust_srl_no FROM VS_T_ADJUSTMENT_CFS_END;

 INSERT INTO VS_T_ADJUSTMENT_CFS_END VALUES (l_adjust_srl_no,p_vessel_no,p_agent_cd,p_zone_id,
 p_endr_no,l_dbn_crn_flag,l_adjust_cfs_refund_amt,p_created_by, p_created_on,l_adj_cfs_refund_amt,
 l_adj_cfs_refund_st_amt,l_adj_cfs_refund_edu_amt,l_adj_cfs_refund_hedu_amt,l_adj_cfs_refund_tds_amt); 

 elsif l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt < 0 then
 l_dbn_crn_flag := 'C';
 l_adjust_cfs_refund_amt := (l_adjust_refund_tot_amt - l_adjust_cfs_tot_amt);
 
 l_adj_cfs_refund_amt := l_adjust_refund_amt - l_adjust_cfs_amt;
 l_adj_cfs_refund_st_amt := l_adjust_refund_st_amt - l_adjust_cfs_st_amt;
 l_adj_cfs_refund_edu_amt := l_adjust_refund_edu_amt - l_adjust_cfs_edu_amt;
 l_adj_cfs_refund_hedu_amt := l_adjust_refund_hedu_amt - l_adjust_cfs_hedu_amt;
 l_adj_cfs_refund_tds_amt := l_adjust_refund_tds_amt - l_adjust_cfs_tds_amt;
 
 
 for r in (select CFS_NO
 from GN_END_ADDITIONAL_CFS_HIST
 where ENDORSEMENT_NO = p_endr_no)
 loop
 select distinct ref_endorsement_date
 into l_ref_endorsement_date
 from gn_th_invoice 
 where ref_endorsement_no = p_endr_no;
 
 update gn_th_invoice set 
 ref_endorsement_no = p_endr_no,
 ref_endorsement_date = l_ref_endorsement_date
 --currency_exchange_rate = l_adjust_cfs_refund_amt,
 --payment_mode = 'E' 
 where ref_cfs_no = r.CFS_NO;
 
 update gn_th_invoice set
 currency_exchange_rate = l_adjust_cfs_refund_amt - l_adj_cfs_refund_tds_amt,
 payment_mode = 'E',
 type_of_transaction = 'E' 
 where ref_endorsement_no = p_endr_no;
 
 
 end loop;
 
 update gn_th_invoice set 
 ref_assessment_no = null,
 ref_assessment_date = null,
 ref_cfs_no =null 
 where ref_endorsement_no = p_endr_no;
 
 SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_adjust_srl_no FROM VS_T_ADJUSTMENT_CFS_END;

 INSERT INTO VS_T_ADJUSTMENT_CFS_END VALUES (l_adjust_srl_no,p_vessel_no,p_agent_cd,p_zone_id,
 p_endr_no,l_dbn_crn_flag,l_adjust_cfs_refund_amt,p_created_by, p_created_on,l_adj_cfs_refund_amt,
 l_adj_cfs_refund_st_amt,l_adj_cfs_refund_edu_amt,l_adj_cfs_refund_hedu_amt,l_adj_cfs_refund_tds_amt); 

 end if; 
 end if;
 else

 --Added on 29-Jul-2013 
 --Start
 
 -- null;
 select count(*) into l_addl_cnt from GN_END_ADDITIONAL_CFS_HIST
 where endorsement_no = p_endr_no;
 
 if l_addl_cnt > 0 then
 select sum(nvl(REF_ASSESS_TOT_AMT,0)) - sum(nvl(REF_ASSESS_TDS,0)) into l_curr_exchange_rate_val
 from GN_TH_INVOICE where ref_cfs_no in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST
 where endorsement_no = p_endr_no);
 
 update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_exchange_rate_val
 where ref_cfs_no in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST
 where endorsement_no = p_endr_no);
 else
 select sum(nvl(REF_REFUND_TOT_AMT,0)) - sum(nvl(REF_REFUND_TDS,0)) into l_curr_exchange_rate_val
 from GN_TH_INVOICE where ref_endorsement_no = p_endr_no;
 
 update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_exchange_rate_val
 where ref_endorsement_no = p_endr_no;
 end if;
 
 --Added on 29-Jul-2013 
 --End



 end if;
 
 COMMIT;

END EPISVOC.VS_TH_MISC_END_INV_PROC; 
/

