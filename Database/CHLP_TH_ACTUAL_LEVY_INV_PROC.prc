CREATE OR REPLACE PROCEDURE "CHLP_TH_ACTUAL_LEVY_INV_PROC" (
p_endorse_no CHLP_TH_ACTUAL_LEVY.TRAN_NO%TYPE,
p_agent_cd CHLP_TH_ADV_LEVY_CHG.STEVEDORE_AGENT%TYPE,
p_vcn CHLP_TH_ADV_LEVY_CHG.VCN%TYPE,
p_zone_id varchar2,--CHLP_TH_ADV_LEVY_CHG.ZONE_ID%TYPE,
p_created_by CHLP_TH_ADV_LEVY_CHG.CREATED_BY%TYPE,
p_created_on CHLP_TH_ADV_LEVY_CHG.CREATED_ON%TYPE
) IS
cursor c_gl_amt is
select tran_no,ass_type,ass_gl_code,ass_service_amt,
cargo_cd, op_area_code, qty_of_cargo, shipping_agent, type_of_operation, sp_operation, neture_of_cargo,ass_rate, ass_qty,
levy_cd ,end_type,end_gl_code,end_service_amt,
end_rate, end_act_qty,service_refund
from
(
select x.tran_no,x.ass_type,x.ass_gl_code,x.ass_service_amt,
x.CARGO_CD, x.OP_AREA_CODE, x.QTY_OF_CARGO, x.SHIPPING_AGENT, x.TYPE_OF_OPERATION, x.SP_OPERATION, x.NETURE_OF_CARGO,x.ass_rate, x.ass_qty,
y.levy_cd ,y.end_type,y.end_gl_code,y.end_service_amt,
y.end_rate, y.end_act_qty,
(nvl(x.ass_service_amt,0) - nvl(y.end_service_amt,0)) service_refund
from
(SELECT a.tran_no, b.TYPE ass_type,GL_CODE ass_gl_code,
a.CARGO_CD, a.OP_AREA_CODE, a.QTY_OF_CARGO, a.SHIPPING_AGENT, a.TYPE_OF_OPERATION, a.SP_OPERATION, a.NETURE_OF_CARGO,
b.RATE ass_rate, b.QTY_OF_CARGO ass_qty,
SUM(NVL(b.AMT,0)) ass_service_amt
FROM CHLP_TH_ADV_LEVY_CHG a,CHLP_TD_ADV_LEVY_CHG b
WHERE A.TRAN_NO = B.TRAN_NO
AND A.VCN = p_vcn
AND A.STEVEDORE_AGENT = p_agent_cd
GROUP BY a.tran_no ,b.TYPE,b.GL_CODE,a.CARGO_CD, a.OP_AREA_CODE, a.QTY_OF_CARGO, a.SHIPPING_AGENT, a.TYPE_OF_OPERATION, a.SP_OPERATION, a.NETURE_OF_CARGO,
b.RATE, b.QTY_OF_CARGO) X,
(SELECT a.LEVY_CD,b.TYPE end_type,GL_CODE end_gl_code,
b.RATE end_rate, b.ACT_QTY end_act_qty,
SUM(NVL(b.AMT,0)) end_service_amt
FROM CHLP_TH_ACTUAL_LEVY a,CHLP_TD_ACTUAL_LEVY b
WHERE A.TRAN_NO = B.TRAN_NO
and a.LEVY_CD in (select tran_no from CHLP_TH_ADV_LEVY_CHG where VCN = p_vcn AND STEVEDORE_AGENT = p_agent_cd)
GROUP BY a.LEVY_CD,b.TYPE ,b.GL_CODE,b.RATE , b.ACT_QTY) Y
where x.tran_no = y.levy_cd (+)
and x.ass_gl_code = y.end_gl_code (+)
UNION
select x.tran_no,x.ass_type,x.ass_gl_code,x.ass_service_amt,
x.CARGO_CD, x.OP_AREA_CODE, x.QTY_OF_CARGO, x.SHIPPING_AGENT, x.TYPE_OF_OPERATION, x.SP_OPERATION, x.NETURE_OF_CARGO,x.ass_rate, x.ass_qty,
y.levy_cd ,y.end_type,y.end_gl_code,y.end_service_amt,
y.end_rate, y.end_act_qty,
(nvl(x.ass_service_amt,0) - nvl(y.end_service_amt,0)) service_refund
from
(SELECT a.tran_no, b.TYPE ass_type,GL_CODE ass_gl_code,
a.CARGO_CD, a.OP_AREA_CODE, a.QTY_OF_CARGO, a.SHIPPING_AGENT, a.TYPE_OF_OPERATION, a.SP_OPERATION, a.NETURE_OF_CARGO,
b.RATE ass_rate, b.QTY_OF_CARGO ass_qty,
SUM(NVL(b.AMT,0)) ass_service_amt
FROM CHLP_TH_ADV_LEVY_CHG a,CHLP_TD_ADV_LEVY_CHG b
WHERE A.TRAN_NO = B.TRAN_NO
AND A.VCN = p_vcn
AND A.STEVEDORE_AGENT = p_agent_cd
GROUP BY a.tran_no ,b.TYPE,b.GL_CODE,a.CARGO_CD, a.OP_AREA_CODE, a.QTY_OF_CARGO, a.SHIPPING_AGENT, a.TYPE_OF_OPERATION, a.SP_OPERATION, a.NETURE_OF_CARGO,
b.RATE, b.QTY_OF_CARGO) X,
(SELECT a.LEVY_CD,b.TYPE end_type,GL_CODE end_gl_code,
b.RATE end_rate, b.ACT_QTY end_act_qty,
SUM(NVL(b.AMT,0)) end_service_amt
FROM CHLP_TH_ACTUAL_LEVY a,CHLP_TD_ACTUAL_LEVY b
WHERE A.TRAN_NO = B.TRAN_NO
and a.LEVY_CD in (select tran_no from CHLP_TH_ADV_LEVY_CHG where VCN = p_vcn AND STEVEDORE_AGENT = p_agent_cd)
GROUP BY a.LEVY_CD,b.TYPE ,b.GL_CODE,b.RATE , b.ACT_QTY) Y
where x.tran_no (+) = y.levy_cd
and x.ass_gl_code(+) = y.end_gl_code
)
where substr(levy_cd,1,19) = substr(p_endorse_no,1,19);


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
l_agent_cd CHLP_TH_ADV_LEVY_CHG.STEVEDORE_AGENT%TYPE := p_agent_cd;
l_payment_mode CHLP_TH_ADV_LEVY_CHG.PAYMENT_MODE%TYPE;
l_only_service_tax TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_higher_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_tdsval TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_ass_normal_service_tax GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_ass_normal_edu_cess GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_ass_normal_h_edu_cess GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_ass_normal_tdsval GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_ass_normal_gross_amt GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_ass_service_amount GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_end_normal_service_tax GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_end_normal_edu_cess GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_end_normal_h_edu_cess GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_end_normal_tdsval GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_end_normal_gross_amt GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_end_bill_amount GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_bill_amt_addl_pay_flag VARCHAR2 (1) := 'N';
l_bill_amt_refund_flag VARCHAR2 (1) := 'N';
l_addl_normal_ass_amt CHLP_TD_ADV_LEVY_CHG.AMT%TYPE;
l_addl_normal_ass_st_amt CHLP_TD_ADV_LEVY_CHG.S_TAX%TYPE;
l_addl_normal_edu_cess CHLP_TD_ADV_LEVY_CHG.EDU_CESS%TYPE;
l_addl_normal_h_edu_cess CHLP_TD_ADV_LEVY_CHG.H_EDU_CESS%TYPE;
l_addl_normal_tdsval CHLP_TD_ADV_LEVY_CHG.TDS%TYPE;
l_addl_normal_gross_amt CHLP_TH_ADV_LEVY_CHG.AMT%TYPE;
l_date DATE;
l_addl_cargo_qty CHLP_TH_ACTUAL_LEVY.ACT_QTY%TYPE;
l_addl_tran_no CHLP_TH_ADV_LEVY_CHG.TRAN_NO%TYPE;

l_chlp_th_adv_levy_chg_flag varchar2 (1) := 'N';
l_cargo_cd CHLP_TH_ADV_LEVY_CHG.CARGO_CD%TYPE;
l_op_area_code CHLP_TH_ADV_LEVY_CHG.OP_AREA_CODE%TYPE;
l_shipping_agent CHLP_TH_ADV_LEVY_CHG.SHIPPING_AGENT%TYPE;
l_type_of_operation CHLP_TH_ADV_LEVY_CHG.TYPE_OF_OPERATION%TYPE;
l_sp_operation CHLP_TH_ADV_LEVY_CHG.SP_OPERATION%TYPE;
l_neture_of_cargo CHLP_TH_ADV_LEVY_CHG.NETURE_OF_CARGO%TYPE;

l_hdr_qty_of_cargo CHLP_TH_ADV_LEVY_CHG.QTY_OF_CARGO%TYPE;
l_hdr_amt CHLP_TH_ADV_LEVY_CHG.AMT%TYPE;

l_cfs_no CHLP_TH_ADV_LEVY_CHG.CFS_NO%TYPE;
l_addl_pay_srl_no GN_END_ADDITIONAL_CFS_HIST.SRL_NO%TYPE;
l_agent_cat PO_MD_AGENT_BANK.AGENT_CATEGORY%TYPE;

l_curr_exchange_rate_val GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%TYPE;
l_addl_cnt number;


l_ref_cfs_no_upd GN_TH_INVOICE.REF_CFS_NO%TYPE; 
l_adj_count NUMBER;
l_adjust_cfs_tds_amt NUMBER;
l_adjust_cfs_tot_amt NUMBER; 
l_adjust_refund_tds_amt NUMBER; 
l_adjust_refund_tot_amt NUMBER; 
l_curr_exchange NUMBER;
l_curr_exchange_tds NUMBER; 
l_ref_assessment_no GN_TH_INVOICE.REF_ASSESSMENT_NO%TYPE; 
l_ref_assessment_date GN_TH_INVOICE.REF_ASSESSMENT_DATE%TYPE; 
BEGIN


BEGIN
 SELECT DISTINCT CALINV_VCN,VESSEL_NO,VESSEL_NAME
 INTO l_vcn,l_vessel_no,l_vessel_name
 FROM VS_VSINFO_ENDR_VW
 WHERE CALINV_VCN = p_vcn;
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_vcn := NULL;
 l_vessel_no := NULL;
 l_vessel_name := NULL;
 END;

 SELECT TRAN_DT,PAYMENT_MODE,AGENT_CATEGORY
 INTO l_date,l_payment_mode,l_agent_cat
 FROM CHLP_TH_ADV_LEVY_CHG
 WHERE TRAN_NO in (select LEVY_CD from CHLP_TH_ACTUAL_LEVY where TRAN_NO = p_endorse_no)
 and VCN = p_vcn
 AND STEVEDORE_AGENT = p_agent_cd;


 BEGIN
 SELECT AGENT_NM,SAP_PARTY_CODE INTO l_agent_customer_name,l_sap_party_code
 FROM PO_MH_AGENT
 WHERE PARTY_CD = p_agent_cd
 AND DEL_FLAG = 'N';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_agent_customer_name := NULL;
 l_sap_party_code := NULL;
 END;


 BEGIN
 SELECT ACCOUNT_TYPE,ACCOUNT_NUMBER, BANK_NAME, BRANCH_NAME, MICR_CODE,
 PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME,PORT_MICR_CODE
 INTO l_agent_account_type,l_agent_account_number, l_agent_bank_name,l_agent_branch_name, l_agent_micr_code,
 l_port_account_type,l_port_account_number, l_port_bank_name,l_port_branch_name, l_port_micr_code
 FROM PO_MD_AGENT_BANK
 WHERE PARTY_CD = p_agent_cd
 AND AGENT_CATEGORY = l_agent_cat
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

 --- checking addl_pay, refund or zero -zero case
 IF l_bill_amt_refund_flag = 'Y' THEN

 SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_date,SYSDATE),'dd/mm/rrrr'),'TRN')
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
 /*Line 2*/ NULL,NULL,p_endorse_no,l_date,NULL,NULL,
 /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 4*/ NULL,NULL,NULL,
 /*Line 5*/ l_end_bill_amount,l_end_normal_service_tax,l_end_normal_edu_cess,l_end_normal_h_edu_cess,l_end_normal_tdsval,l_end_normal_gross_amt,
 /*Line 6*/ NULL,NULL,NULL,
 /*Line 7*/ (l_ass_service_amount - l_end_bill_amount), (l_ass_normal_service_tax- l_end_normal_service_tax),(l_ass_normal_edu_cess -l_end_normal_edu_cess),(l_ass_normal_h_edu_cess -l_end_normal_h_edu_cess),(l_ass_normal_tdsval - l_end_normal_tdsval),(l_ass_normal_gross_amt - l_end_normal_gross_amt),
 /*Line 8*/ NULL,NULL,NULL,
 /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 10*/ NULL,NULL,NULL,
 /*Line 11*/ l_payment_mode,l_agent_cat,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
 /*Line 12*/ NULL,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,i.end_gl_code,
 /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
 /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
 /*Line 15*/ NULL,NULL,P_CREATED_BY, P_CREATED_ON,
 /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
 );

 ELSIF l_bill_amt_addl_pay_flag = 'Y' THEN

 SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_date,SYSDATE),'dd/mm/rrrr'),'TRN')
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
 /*Line 2*/ NULL,NULL,p_endorse_no,l_date,NULL,NULL,
 /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 4*/ NULL,NULL,NULL,
 /*Line 5*/ l_end_bill_amount,l_end_normal_service_tax,l_end_normal_edu_cess,l_end_normal_h_edu_cess,l_end_normal_tdsval,l_end_normal_gross_amt,
 /*Line 6*/ NULL,NULL,NULL,
 /*Line 7*/ 0,0,0,0,0,0,
 /*Line 8*/ NULL,NULL,NULL,
 /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 10*/ NULL,NULL,NULL,
 /*Line 11*/ l_payment_mode,l_agent_cat,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
 /*Line 12*/ NULL,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,i.end_gl_code,
 /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
 /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
 /*Line 15*/ NULL,NULL,P_CREATED_BY, P_CREATED_ON,
 /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
 );

 END IF;

 end loop;


 --- for additional payment * Insert assessment table *

 for k in c_gl_amt
 loop
 if k.service_refund < 0 then
 l_chlp_th_adv_levy_chg_flag := 'Y';
 l_cargo_cd := nvl(k.cargo_cd,l_cargo_cd);
 l_op_area_code := nvl(k.op_area_code,l_op_area_code);
 l_shipping_agent := nvl(k.shipping_agent,l_shipping_agent);
 l_type_of_operation := nvl(k.type_of_operation,l_type_of_operation);
 l_sp_operation := nvl(k.sp_operation,l_sp_operation);
 l_neture_of_cargo := nvl(k.neture_of_cargo,l_neture_of_cargo);

 end if;
 end loop;

 if l_chlp_th_adv_levy_chg_flag = 'Y' then

 SELECT CHLP_TRAN_NO_GEN_FN('CHLP_TH_ADV_LEVY_CHG','TRAN_NO',l_vessel_no,substr(p_endorse_no,12,1),'CHDA')
 INTO l_addl_tran_no
 FROM dual;

 /* Added due to inclusion of CFS No */
 SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('CHD','CHLP_TH_ADV_LEVY_CHG','CFS_NO',4,sysdate)
 INTO l_cfs_no
 FROM dual;

 INSERT INTO CHLP_TH_ADV_LEVY_CHG
 (TRAN_NO, TRAN_DT, STEVEDORE_AGENT, VCN, CARGO_CD, OP_AREA_CODE, QTY_OF_CARGO, AMT,
 SHIPPING_AGENT,TYPE_OF_OPERATION, SP_OPERATION, NETURE_OF_CARGO, PAYMENT_MODE,AGENT_CATEGORY,CREATED_BY, CREATED_ON,CFS_NO)
 VALUES
 (l_addl_tran_no,SYSDATE,p_agent_cd,p_vcn,l_cargo_cd,l_op_area_code,null,null,
 l_shipping_agent,l_type_of_operation, l_sp_operation, l_neture_of_cargo,l_payment_mode,l_agent_cat,p_created_by,p_created_on,l_cfs_no);

 for j in c_gl_amt
 loop
 IF j.service_refund < 0 THEN
 l_addl_cargo_qty := nvl(j.end_act_qty,0) - nvl(j.ass_qty,0);

 l_addl_normal_ass_amt := j.service_refund * (-1);
 l_addl_normal_ass_st_amt := ROUND(l_addl_normal_ass_amt * (l_only_service_tax /100));
 l_addl_normal_edu_cess := ROUND(l_addl_normal_ass_st_amt * (l_edu_cess_st /100));
 l_addl_normal_h_edu_cess := ROUND(l_addl_normal_ass_st_amt * (l_higher_edu_cess_st/100));
 l_addl_normal_tdsval := ROUND((l_addl_normal_ass_amt + l_addl_normal_ass_st_amt + l_addl_normal_edu_cess + l_addl_normal_h_edu_cess) * (l_tdsval /100));
 l_addl_normal_gross_amt := l_addl_normal_ass_amt + l_addl_normal_ass_st_amt + l_addl_normal_edu_cess + l_addl_normal_h_edu_cess;

 INSERT INTO CHLP_TD_ADV_LEVY_CHG
 (TRAN_NO, GL_CODE, RATE, QTY_OF_CARGO,
 AMT,S_TAX, EDU_CESS, H_EDU_CESS, TDS,
 TYPE, PAYMENT_MODE, CREATED_BY, CREATED_ON)
 VALUES
 (l_addl_tran_no,j.end_gl_code,nvl(j.end_rate,j.ass_rate), l_addl_cargo_qty, --j.end_act_qty,
 l_addl_normal_ass_amt,l_addl_normal_ass_st_amt,l_addl_normal_edu_cess,l_addl_normal_h_edu_cess,l_addl_normal_tdsval,
 j.end_type,l_payment_mode,p_created_by,p_created_on);
 
 SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_addl_pay_srl_no FROM GN_END_ADDITIONAL_CFS_HIST;
 INSERT INTO GN_END_ADDITIONAL_CFS_HIST VALUES (l_addl_pay_srl_no,p_endorse_no,l_cfs_no,p_created_by, p_created_on);

 END IF;
 end loop;


 select sum(nvl(QTY_OF_CARGO,0)), sum(nvl(AMT,0))
 into l_hdr_qty_of_cargo,l_hdr_amt
 from CHLP_TD_ADV_LEVY_CHG
 where TRAN_NO = l_addl_tran_no;

 update CHLP_TH_ADV_LEVY_CHG set QTY_OF_CARGO = l_hdr_qty_of_cargo, AMT = l_hdr_amt where TRAN_NO = l_addl_tran_no;
 end if;

 
 
 
 
 select count(*) into l_adj_count 
 from gn_th_invoice where REF_REFUND_TOT_AMT > 0 and ref_refund_no is null
 and ref_endorsement_no in (select endorsement_no from GN_END_ADDITIONAL_CFS_HIST)
 and ref_endorsement_no = p_endorse_no;
 
 
 if l_adj_count > 0 then

 select sum(nvl(ref_assess_tds,0)),sum(nvl(ref_assess_tot_amt,0)) 
 into l_adjust_cfs_tds_amt,l_adjust_cfs_tot_amt 
 from GN_TH_INVOICE
 where ref_cfs_no in (select distinct CFS_NO
 from GN_END_ADDITIONAL_CFS_HIST
 where ENDORSEMENT_NO in (select ref_endorsement_no 
 from gn_th_invoice 
 where REF_REFUND_TOT_AMT > 0 
 and ref_refund_no is null)
 and endorsement_no = p_endorse_no) 
 and gl_code <> 'R748';

 select sum(nvl(ref_refund_tds,0)),sum(nvl(ref_refund_tot_amt,0)) 
 into l_adjust_refund_tds_amt,l_adjust_refund_tot_amt 
 from gn_th_invoice
 where ref_endorsement_no = p_endorse_no;
 
 if l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt = 0 then
 
 l_curr_exchange := 0;
 l_curr_exchange_tds := 0;
 
 elsif l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt > 0 then

 l_curr_exchange := (l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt);
 l_curr_exchange_tds := (l_adjust_cfs_tds_amt - l_adjust_refund_tds_amt);
 
 elsif l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt < 0 then
 
 l_curr_exchange := ( l_adjust_refund_tot_amt - l_adjust_cfs_tot_amt);
 l_curr_exchange_tds := (l_adjust_refund_tds_amt - l_adjust_cfs_tds_amt);
 end if;
 
 
 
 select distinct ref_cfs_no,ref_assessment_no,ref_assessment_date
 into l_ref_cfs_no_upd,l_ref_assessment_no,l_ref_assessment_date
 from gn_th_invoice 
 where ref_cfs_no in (select distinct CFS_NO
 from GN_END_ADDITIONAL_CFS_HIST
 where ENDORSEMENT_NO = p_endorse_no);
 
 update gn_th_invoice set 
 ref_assessment_no = l_ref_assessment_no,
 ref_assessment_date = l_ref_assessment_date,
 ref_cfs_no = l_ref_cfs_no_upd,
 currency_exchange_rate = l_curr_exchange - l_curr_exchange_tds,
 payment_mode = 'P' 
 where ref_endorsement_no = p_endorse_no;

 
 update gn_th_invoice set 
 currency_exchange_rate = l_curr_exchange - l_curr_exchange_tds
 where ref_cfs_no = l_ref_cfs_no_upd;
 
 else
 
 --Added on 29-Jul-2013 
 --Start
 
 -- null; 
 
 select count(*) into l_addl_cnt from GN_END_ADDITIONAL_CFS_HIST
 where endorsement_no = p_endorse_no;
 
 if l_addl_cnt > 0 then
 select sum(nvl(REF_ASSESS_TOT_AMT,0)) - sum(nvl(REF_ASSESS_TDS,0)) into l_curr_exchange_rate_val
 from GN_TH_INVOICE where ref_cfs_no in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST
 where endorsement_no = p_endorse_no);
 
 update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_exchange_rate_val
 where ref_cfs_no in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST
 where endorsement_no = p_endorse_no);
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

END EPISVOC.CHLP_TH_ACTUAL_LEVY_INV_PROC; 
/

