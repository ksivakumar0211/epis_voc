CREATE OR REPLACE PROCEDURE "EQ_TH_ENDORSE_HIRE_INV_PROC" (
p_endorse_no EQ_TH_ENDORSE_HIRE.endorse_no%TYPE,
p_endorse_date EQ_TH_ENDORSE_HIRE.endorse_date%TYPE,
p_agent_cd EQ_TH_ENDORSE_HIRE.agent_cd%TYPE,
p_zone_id EQ_TH_ENDORSE_HIRE.zone_id%TYPE,
p_ass_amount EQ_TH_ENDORSE_HIRE.assessed_tot_amt%TYPE,
p_ass_ser_tax_amount EQ_TH_ENDORSE_HIRE.assessed_tot_ser_tax%TYPE,
p_ass_tds EQ_TH_ENDORSE_HIRE.assessed_tot_tds%TYPE,
p_act_amount EQ_TH_ENDORSE_HIRE.actual_tot_amt%TYPE,
p_act_ser_tax_amount EQ_TH_ENDORSE_HIRE.actual_tot_ser_tax%TYPE,
p_act_tds EQ_TH_ENDORSE_HIRE.actual_tot_tds%TYPE,
p_created_by EQ_TH_ENDORSE_HIRE.created_by%TYPE,
p_created_on EQ_TH_ENDORSE_HIRE.created_on%TYPE
) IS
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
l_eq_service_cd TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_only_service_tax TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_higher_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_amt EQ_TD_EQUIP_HIRE_ASS.AMT%TYPE;
l_tot_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_less_tds_amt EQ_TD_EQUIP_HIRE_ASS.LESS_TDS_AMT%TYPE;
l_total_amt EQ_TD_EQUIP_HIRE_ASS.TOTAL_AMT%TYPE;
l_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_ref_assess_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_ref_assess_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_cfs_no EQ_TH_EQUIP_HIRE_ASS.CFS_NO%TYPE;
l_cfs_date EQ_TH_EQUIP_HIRE_ASS.CFS_DATE%TYPE;
l_imp_exp_trans_flag EQ_TH_EQUIP_HIRE_ASS.IMP_EXP_TRANS_FLAG%TYPE;
l_foreign_costal EQ_TH_EQUIP_HIRE_ASS.FOREIGN_COSTAL%TYPE;
l_resource_indent_id EQ_TH_EQUIP_HIRE_ASS.RESOURCE_INDENT_ID%TYPE;
l_h_vcn EQ_TH_EQUIP_HIRE_ASS.VCN%TYPE;
l_agent_cd EQ_TH_EQUIP_HIRE_ASS.AGENT_CD%TYPE;
l_zone_id EQ_TH_EQUIP_HIRE_ASS.ZONE_ID%TYPE;
l_payment_mode EQ_TH_EQUIP_HIRE_ASS.PAYMENT_MODE%TYPE;
l_end_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_end_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_end_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_ref_assess_dd_cash_chq_flg GN_TH_INVOICE.REF_ASSESS_DD_CASH_CHQ_FLG%TYPE;
l_ref_assess_inst_no GN_TH_INVOICE.REF_ASSESS_INST_NO%TYPE;
l_ref_assess_inst_date GN_TH_INVOICE.REF_ASSESS_INST_DATE%TYPE;
l_endorse_date EQ_TH_ENDORSE_HIRE.ENDORSE_DATE%TYPE;
l_refund_amt EQ_TD_REFUND.REFUND_AMT%TYPE;
l_refund_tds_amt EQ_TD_ENDORSE_HIRE.ACT_TDS%TYPE;
l_refund_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_refund_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_refund_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_rate_code EQ_TD_EQUIP_HIRE_ASS.RATE_CODE%TYPE;
l_gl_code EQ_M_RATE.GL_CODE%TYPE;
l_equip_vehicle_flag EQ_TH_EQUIP_HIRE_ASS.EQUIP_VEHICLE_FLAG%TYPE;
l_outside_port_flag EQ_TH_EQUIP_HIRE_ASS.OUTSIDE_PORT_FLAG%TYPE;
l_equip_srl_no EQ_TD_EQUIP_HIRE_ASS.EQUIP_SRL_NO%TYPE;
l_equip_type_cd EQ_TD_EQUIP_HIRE_ASS.EQUIP_TYPE_CD%TYPE;
l_rate_value EQ_TD_EQUIP_HIRE_ASS.RATE_VALUE%TYPE;
l_ass_grand_total EQ_TH_ENDORSE_HIRE.ASSESSED_TOT_AMT%TYPE;
l_end_grand_total EQ_TH_ENDORSE_HIRE.ASSESSED_TOT_AMT%TYPE;
l_addl_eq_hire_assm_id EQ_TH_EQUIP_HIRE_ASS.EQ_HIRE_ASSM_ID%TYPE;
l_addl_cfs_no EQ_TD_EQUIP_HIRE_ASS.CFS_NO%TYPE;
l_addl_ass_edu_cess RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%TYPE;
l_addl_ass_h_edu_cess RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%TYPE;
l_addl_ass_tds_amt RO_T_RAIL_CHARGE_ASS.LESS_TDS_AMT%TYPE;
l_addl_ass_grand_total RO_T_RAIL_CHARGE_ASS.GRAND_AMT%TYPE;
l_addl_ass_only_st_amt RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%TYPE;
l_addl_ass_amt RO_T_RAIL_CHARGE_ASS.TOT_AMT%TYPE;
l_refund_grand_total EQ_TH_ENDORSE_HIRE.ASSESSED_TOT_AMT%TYPE;
l_refund_no GN_TH_INVOICE.REF_REFUND_NO%TYPE;
l_agent_category EQ_TH_RESOURCE_INDENT.AGENT_CATEGORY%TYPE;
l_subtype EQ_TD_RES_INDENT_EQUIP.SUB_TYPE_CD%TYPE;
l_sys_subtype TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;

l_addl_pay_srl_no GN_END_ADDITIONAL_CFS_HIST.SRL_NO%TYPE;


l_addl_cnt NUMBER;
 
l_curr_exchange_rate_val NUMBER;
 

BEGIN
 l_endorse_date := p_endorse_date;
 l_agent_cd := p_agent_cd;
 
 l_zone_id := p_zone_id;

 SELECT a.PAYMENT_MODE,a.VCN, a.IMP_EXP_TRANS_FLAG,a.FOREIGN_COSTAL,a.RESOURCE_INDENT_ID,a.EQUIP_VEHICLE_FLAG,a.OUTSIDE_PORT_FLAG,
 b.EQUIP_SRL_NO,b.CFS_NO, b.CFS_DATE, b.RATE_CODE,b.EQUIP_TYPE_CD, b.RATE_VALUE
 INTO l_payment_mode,l_h_vcn,l_imp_exp_trans_flag,l_foreign_costal,l_resource_indent_id,l_equip_vehicle_flag,l_outside_port_flag,
 l_equip_srl_no,l_cfs_no, l_cfs_date,l_rate_code,l_equip_type_cd,l_rate_value
 FROM EQ_TH_EQUIP_HIRE_ASS a,EQ_TD_EQUIP_HIRE_ASS b
 WHERE a.EQ_HIRE_ASSM_ID = b.EQ_HIRE_ASSM_ID
 AND a.EQ_HIRE_ASSM_ID = (SELECT EQ_HIRE_ASSM_ID FROM EQ_TD_ENDORSE_HIRE
 WHERE ENDORSE_NO = p_ENDORSE_NO AND ROWNUM = 1);

 begin
 select AGENT_CATEGORY into l_agent_category
 from EQ_TH_RESOURCE_INDENT
 where RESOURCE_INDENT_ID = l_resource_indent_id;
 exception
 when no_data_found then
 l_agent_category := 'CH';
 end;



 begin
 select SUB_TYPE_CD into l_subtype
 from EQ_TD_RES_INDENT_EQUIP
 where RESOURCE_INDENT_ID = l_resource_indent_id
 and rownum = 1;
 exception
 when no_data_found then
 l_subtype := null;
 end;

 BEGIN
 SELECT pval INTO l_sys_subtype
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.equipSubtype';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_sys_subtype := NULL;
 END;

 if l_subtype = l_sys_subtype then

 BEGIN
 SELECT pval INTO l_gl_code
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.hookCrane.glCode';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_gl_code := NULL;
 END;

 else

 BEGIN
 select GL_CODE into l_gl_code from EQ_M_RATE
 where RATE_CD = l_rate_code;
 exception
 when no_data_found then
 l_gl_code := null;
 END;

 end if;



 SELECT GN_INVOICE_NO_GEN_FUNC(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN') INTO l_transaction_no
 FROM dual;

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
 SELECT DISTINCT CALINV_VCN,VESSEL_NO,VESSEL_NAME INTO l_vcn,l_vessel_no,l_vessel_name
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
 PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME, PORT_MICR_CODE
 INTO l_agent_account_type,l_agent_account_number, l_agent_bank_name, l_agent_branch_name, l_agent_micr_code,
 l_port_account_type,l_port_account_number, l_port_bank_name, l_port_branch_name, l_port_micr_code
 FROM PO_MD_AGENT_BANK
 WHERE PARTY_CD = l_agent_cd
 AND AGENT_CATEGORY = l_agent_category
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
 SELECT pval INTO l_eq_service_cd
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'eq.ass.serviceCd';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_eq_service_cd := NULL;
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

 l_only_service_tax_amt := ROUND(p_ass_amount * (l_only_service_tax/100));
 l_ref_assess_edu_cess := ROUND(l_only_service_tax_amt * (l_edu_cess_st/100));
 l_ref_assess_h_edu_cess := ROUND(l_only_service_tax_amt * (l_higher_edu_cess_st/100));

 l_ass_grand_total := p_ass_amount + p_ass_ser_tax_amount; /*- p_ass_tds;*/

 l_end_only_service_tax_amt := ROUND(p_act_amount * (l_only_service_tax/100));
 l_end_edu_cess := ROUND(l_end_only_service_tax_amt * (l_edu_cess_st/100));
 l_end_h_edu_cess := ROUND(l_end_only_service_tax_amt * (l_higher_edu_cess_st/100));

 l_end_grand_total := p_act_amount + p_act_ser_tax_amount;/* - p_act_tds;*/

 l_refund_amt := p_ass_amount - p_act_amount;
 l_refund_tds_amt := p_ass_tds - p_act_tds;
 l_refund_only_service_tax_amt := l_only_service_tax_amt - l_end_only_service_tax_amt;
 l_refund_edu_cess := l_ref_assess_edu_cess - l_end_edu_cess ;
 l_refund_h_edu_cess := l_ref_assess_h_edu_cess - l_end_h_edu_cess ;


 IF l_end_grand_total > l_ass_grand_total THEN
 SELECT Gn_Tran_Primary_Key_Gen_Fn('EQH','EQ_TH_EQUIP_HIRE_ASS','EQ_HIRE_ASSM_ID',4,SYSDATE)
 INTO l_addl_eq_hire_assm_id
 FROM dual;

 SELECT Gn_Tran_Primary_Key_Gen_Fn('EQH','EQ_TD_EQUIP_HIRE_ASS','CFS_NO',4,SYSDATE)
 INTO l_addl_cfs_no
 FROM dual;

 l_addl_ass_amt := p_act_amount - p_ass_amount;
 l_addl_ass_only_st_amt := l_end_only_service_tax_amt - l_only_service_tax_amt;
 l_addl_ass_edu_cess := l_end_edu_cess - l_ref_assess_edu_cess;
 l_addl_ass_h_edu_cess := l_end_h_edu_cess - l_ref_assess_h_edu_cess;
 l_addl_ass_tds_amt := p_act_tds - p_ass_tds;
 l_addl_ass_grand_total := l_addl_ass_amt + (p_act_ser_tax_amount - p_ass_ser_tax_amount); /*- l_addl_ass_tds_amt;*/

 INSERT INTO EQ_TH_EQUIP_HIRE_ASS
 (EQ_HIRE_ASSM_ID, IMP_EXP_TRANS_FLAG,FOREIGN_COSTAL, RESOURCE_INDENT_ID, VCN, AGENT_CD,
 EQUIP_VEHICLE_FLAG, OUTSIDE_PORT_FLAG,GRAND_AMT, ZONE_ID, CREATED_BY, CREATED_ON,PAYMENT_MODE)
 VALUES
 (l_addl_eq_hire_assm_id,l_imp_exp_trans_flag,l_foreign_costal,l_resource_indent_id,l_h_vcn,l_agent_cd,
 l_equip_vehicle_flag,l_outside_port_flag,l_addl_ass_grand_total,p_zone_id,p_created_by , p_created_on,'P'/*'E'*/);

 INSERT INTO EQ_TD_EQUIP_HIRE_ASS
 (EQ_HIRE_ASSM_ID, HIRE_ASSM_SRL_NO, CFS_NO, CFS_DATE, RESOURCE_INDENT_ID,
 EQUIP_SRL_NO, EQUIP_TYPE_CD, AMT, SERVICE_TAX_AMT, LESS_TDS_AMT, TOTAL_AMT,
 RATE_CODE, RATE_VALUE, CREATED_BY, CREATED_ON)
 VALUES
 (l_addl_eq_hire_assm_id,1,l_addl_cfs_no, SYSDATE,l_resource_indent_id,
 l_equip_srl_no,l_equip_type_cd,l_addl_ass_amt,(p_act_ser_tax_amount - p_ass_ser_tax_amount),l_addl_ass_tds_amt,l_addl_ass_grand_total,
 l_rate_code,l_rate_value,p_created_by , p_created_on);


 SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_addl_pay_srl_no FROM GN_END_ADDITIONAL_CFS_HIST;
 INSERT INTO GN_END_ADDITIONAL_CFS_HIST VALUES (l_addl_pay_srl_no,p_endorse_no,l_addl_cfs_no,p_created_by, p_created_on);


 INSERT INTO EQ_TD_ENDORSE_HIRE
 (ENDORSE_NO, EQ_HIRE_ASSM_ID, CFS_NO,ASS_AMOUNT,
 ASS_ST,ASS_TDS,ACT_AMOUNT, ACT_ST, ACT_TDS,ENDORSED,CREATED_BY,CREATED_ON,VCN, PAYMENT_MODE)
 VALUES
 (p_endorse_no,l_addl_eq_hire_assm_id,l_addl_cfs_no,l_addl_ass_amt,
 (p_act_ser_tax_amount - p_ass_ser_tax_amount),l_addl_ass_tds_amt,0,0,0,'Y',p_created_by , p_created_on,l_h_vcn,'P'/*'E'*/);

 UPDATE EQ_TH_ENDORSE_HIRE
 SET ASSESSED_TOT_AMT = ACTUAL_TOT_AMT,
 ASSESSED_TOT_SER_TAX = ACTUAL_TOT_SER_TAX,
 ASSESSED_TOT_TDS = ACTUAL_TOT_TDS,
 TOT_REFUND_AMT = 0
 WHERE ENDORSE_NO = p_endorse_no;

 l_refund_amt := 0;
 l_refund_tds_amt := 0;
 l_refund_only_service_tax_amt := 0;
 l_refund_edu_cess := 0 ;
 l_refund_h_edu_cess := 0;
 l_refund_grand_total := 0;
 ELSE

 l_refund_amt := p_ass_amount - p_act_amount;
 l_refund_tds_amt := p_ass_tds - p_act_tds;
 l_refund_only_service_tax_amt := l_only_service_tax_amt - l_end_only_service_tax_amt;
 l_refund_edu_cess := l_ref_assess_edu_cess - l_end_edu_cess ;
 l_refund_h_edu_cess := l_ref_assess_h_edu_cess - l_end_h_edu_cess ;

 l_refund_grand_total := l_refund_amt + l_refund_only_service_tax_amt + l_refund_edu_cess + l_refund_h_edu_cess;
 
 --(p_ass_ser_tax_amount - p_act_ser_tax_amount); /*- l_refund_tds_amt;*/

 END IF;


 IF l_end_grand_total > l_ass_grand_total THEN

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
 /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,NULL,NULL,
 /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 4*/ NULL,NULL,NULL,
 /*Line 5*/ p_act_amount, l_end_only_service_tax_amt,l_end_edu_cess,l_end_h_edu_cess,p_act_tds, l_end_grand_total,
 /*Line 6*/ NULL,NULL,NULL,
 /*Line 7*/ l_refund_amt,l_refund_only_service_tax_amt,l_refund_edu_cess,l_refund_h_edu_cess,l_refund_tds_amt,l_refund_grand_total,
 /*Line 8*/ NULL,NULL,NULL,
 /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 10*/ NULL,NULL,NULL,
 /*Line 11*/ /*l_payment_mode*/'P',l_agent_category,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
 /*Line 12*/ l_eq_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_gl_code/* Now GL_CODE comes from rate master */,
 /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
 /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
 /*Line 15*/ NULL,l_zone_id,p_created_by, p_created_on,
 /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
 );

 ELSE

 SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN') INTO l_transaction_no FROM dual;

 l_refund_no := NULL;


 INSERT INTO GN_TH_INVOICE
 (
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
 /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,l_refund_no,SYSDATE,
 /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 4*/ NULL,NULL,NULL,
 /*Line 5*/ p_act_amount,l_end_only_service_tax_amt,l_end_edu_cess,l_end_h_edu_cess,p_act_tds,l_end_grand_total ,
 /*Line 6*/ NULL,NULL,NULL,
 /*Line 7*/ l_refund_amt,l_refund_only_service_tax_amt,l_refund_edu_cess,l_refund_h_edu_cess,l_refund_tds_amt,l_refund_grand_total,
 /*Line 8*/ NULL,NULL,NULL,
 /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 10*/ NULL,NULL,NULL,
 /*Line 11*/ /*l_payment_mode*/'E',l_agent_category,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
 /*Line 12*/ l_eq_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_gl_code,
 /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
 /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
 /*Line 15*/ NULL,l_zone_id,p_CREATED_BY, p_CREATED_ON,
 /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
 );


 END IF;
 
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
 
 

 COMMIT;

END EPISVOC.Eq_Th_Endorse_Hire_Inv_Proc; 
/

