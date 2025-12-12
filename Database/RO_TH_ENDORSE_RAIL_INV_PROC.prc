CREATE OR REPLACE PROCEDURE "RO_TH_ENDORSE_RAIL_INV_PROC" (
p_endr_bill_no RO_TH_ENDORSE_RAIL.ENDR_BILL_NO%TYPE,
p_endorse_date RO_TH_ENDORSE_RAIL.ENDORSE_DATE%TYPE,
p_agent_cd RO_TH_ENDORSE_RAIL.AGENT_CD%TYPE,
p_zone_id RO_TH_ENDORSE_RAIL.ZONE_ID%TYPE,
p_assessed_tot_amt RO_TH_ENDORSE_RAIL.ASSESSED_TOT_AMT%TYPE,
p_assessed_tot_ser_tax RO_TH_ENDORSE_RAIL.ASSESSED_TOT_SER_TAX%TYPE,
p_assessed_tot_tds RO_TH_ENDORSE_RAIL.ASSESSED_TOT_TDS%TYPE,
p_actual_tot_amt RO_TH_ENDORSE_RAIL.ACTUAL_TOT_AMT%TYPE,
p_actual_tot_ser_tax RO_TH_ENDORSE_RAIL.ACTUAL_TOT_SER_TAX%TYPE,
p_actual_tot_tds RO_TH_ENDORSE_RAIL.ACTUAL_TOT_TDS%TYPE,
p_created_by RO_TH_ENDORSE_RAIL.CREATED_BY%TYPE,
p_created_on RO_TH_ENDORSE_RAIL.CREATED_ON%TYPE,
p_agent_category RO_TH_ENDORSE_RAIL.AGENT_CATEGORY%TYPE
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
l_ro_service_cd TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_only_service_tax TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_higher_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_ass_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_ass_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_ass_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_end_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_end_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_end_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_gl_code GN_T_GL_PARAM_MAP.GL_CODE%TYPE;
l_pval TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_param_val GN_T_GL_PARAM_MAP.PARAM_VALUE%TYPE;
l_endorse_date RO_TH_ENDORSE_RAIL.ENDORSE_DATE%TYPE;
l_agent_cd RO_TH_ENDORSE_RAIL.AGENT_CD%TYPE;
l_zone_id RO_TH_ENDORSE_RAIL.ZONE_ID%TYPE;
l_cfs_no RO_T_RAIL_CHARGE_ASS.CFS_NO%TYPE;
l_cfs_date RO_T_RAIL_CHARGE_ASS.CFS_DATE%TYPE;
l_private_flag RO_T_RAIL_CHARGE_ASS.PRIVATE_FLAG%TYPE;
l_loco_flag RO_T_RAIL_CHARGE_ASS.LOCO_FLAG%TYPE;
l_payment_mode RO_T_RAIL_CHARGE_ASS.PAYMENT_MODE%TYPE;
l_ref_assess_dd_cash_chq_flg GN_TH_INVOICE.REF_ASSESS_DD_CASH_CHQ_FLG%TYPE;
l_ref_assess_inst_no GN_TH_INVOICE.REF_ASSESS_INST_NO%TYPE;
l_ref_assess_inst_date GN_TH_INVOICE.REF_ASSESS_INST_DATE%TYPE;
l_refund_amt EQ_TD_REFUND.REFUND_AMT%TYPE;
l_refund_tds_amt EQ_TD_ENDORSE_HIRE.ACT_TDS%TYPE;
l_refund_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_refund_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_refund_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_ass_grant_total RO_TH_ENDORSE_RAIL.TOT_REFUND_AMT%TYPE;
l_end_grant_total RO_TH_ENDORSE_RAIL.TOT_REFUND_AMT%TYPE;
l_refund_grand_total RO_TH_ENDORSE_RAIL.TOT_REFUND_AMT%TYPE;
l_addl_ass_only_st_amt RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%TYPE;
l_addl_ass_amt RO_T_RAIL_CHARGE_ASS.TOT_AMT%TYPE;
l_cargo_cont_flag RO_T_RAIL_CHARGE_ASS.CARGO_CONT_FLAG%TYPE;
l_cargo_cd RO_T_RAIL_CHARGE_ASS.CARGO_CD%TYPE;
cargo_qty RO_T_RAIL_CHARGE_ASS.CARGO_QTY%TYPE;
l_no_loaded_20 RO_T_RAIL_CHARGE_ASS.no_loaded_20%TYPE;
l_no_loaded_above_20 RO_T_RAIL_CHARGE_ASS.no_loaded_above_20%TYPE;
l_no_empty_20 RO_T_RAIL_CHARGE_ASS.no_empty_20%TYPE;
l_no_empty_above_20 RO_T_RAIL_CHARGE_ASS.no_empty_above_20%TYPE;
l_asst_bill_no RO_T_RAIL_CHARGE_ASS.ASST_BILL_NO%TYPE;
l_addl_ass_edu_cess RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%TYPE;
l_addl_ass_h_edu_cess RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%TYPE;
l_addl_ass_tds_amt RO_T_RAIL_CHARGE_ASS.LESS_TDS_AMT%TYPE;
l_addl_ass_grand_total RO_T_RAIL_CHARGE_ASS.GRAND_AMT%TYPE;
l_refund_no GN_TH_INVOICE.REF_REFUND_NO%TYPE;
l_addl_pay_srl_no GN_END_ADDITIONAL_CFS_HIST.SRL_NO%TYPE;
l_agent_category PO_MD_AGENT_BANK.AGENT_CATEGORY%TYPE;
l_service_date date;

l_curr_exchange_rate_val GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%TYPE;
l_addl_cnt NUMBER;
BEGIN

 l_endorse_date := p_ENDORSE_DATE;
 l_agent_cd := p_AGENT_CD;
 l_zone_id := p_ZONE_ID;
 l_agent_category := p_AGENT_CATEGORY;

 l_transaction_no := NULL;

 SELECT CFS_NO,CFS_DATE, PRIVATE_FLAG, LOCO_FLAG, PAYMENT_MODE,VESSEL_NO,
 CARGO_CONT_FLAG, CARGO_CD,CARGO_QTY, NO_LOADED_20, NO_LOADED_ABOVE_20, NO_EMPTY_20, NO_EMPTY_ABOVE_20,SERVICE_DATE
 INTO l_cfs_no,l_cfs_date,l_private_flag,l_loco_flag,l_payment_mode,l_vessel_no,
 l_cargo_cont_flag, l_cargo_cd,cargo_qty, l_no_loaded_20, l_no_loaded_above_20, l_no_empty_20, l_no_empty_above_20,l_service_date
 FROM RO_T_RAIL_CHARGE_ASS
 WHERE ASST_BILL_NO = (SELECT ASST_BILL_NO FROM RO_TD_ENDORSE_RAIL
 WHERE ENDR_BILL_NO = p_ENDR_BILL_NO AND ROWNUM = 1);

 BEGIN
 SELECT pval INTO l_pval FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'ro.ass.agentCd';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 RAISE_APPLICATION_ERROR(-20001,'Agent Code is not present in the System Parameters...');
 END;

 IF l_pval = l_agent_cd THEN
 l_param_val := 'SPIC';
 ELSE
 IF l_private_flag = 'Y' THEN
 l_param_val := 'PRIVATE';
 ELSE
 IF l_loco_flag = 'Y' THEN
 l_param_val := 'WITH LOCO';
 ELSIF l_loco_flag = 'N' THEN
 l_param_val := 'WITHOUT LOCO';
 END IF;
 END IF;
 END IF;

 SELECT Func_Get_Gl_Code(l_param_val) INTO l_gl_code FROM dual;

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
 SELECT DISTINCT CALINV_VCN,VESSEL_NAME INTO l_vcn,l_vessel_name
 FROM VS_VSINFO_ENDR_VW
 WHERE VESSEL_NO = l_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_vcn := NULL;
 l_vessel_name := NULL;
 END;

 BEGIN
 SELECT ACCOUNT_TYPE,ACCOUNT_NUMBER, BANK_NAME, BRANCH_NAME, MICR_CODE,
 PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME, PORT_MICR_CODE,AGENT_CATEGORY
 INTO l_agent_account_type,l_agent_account_number, l_agent_bank_name, l_agent_branch_name, l_agent_micr_code,
 l_port_account_type,l_port_account_number, l_port_bank_name, l_port_branch_name, l_port_micr_code,l_agent_category
 FROM PO_MD_AGENT_BANK
 WHERE PARTY_CD = l_agent_cd
 AND AGENT_CATEGORY = l_agent_category -- IN ('CH','SV')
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
 l_agent_category := NULL;
 END;

 BEGIN
 SELECT pval INTO l_ro_service_cd
 FROM TC_GN_M_SYSTEMPARAMS
 WHERE pkey = 'ro.ass.serviceCd';
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_ro_service_cd := NULL;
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


 l_ass_only_service_tax_amt := ROUND(p_ASSESSED_TOT_AMT * (l_only_service_tax/100));
 l_ass_edu_cess := ROUND(l_ass_only_service_tax_amt * (l_edu_cess_st/100));
 l_ass_h_edu_cess := ROUND(l_ass_only_service_tax_amt * (l_higher_edu_cess_st/100));

 l_ass_grant_total := p_assessed_tot_amt + p_assessed_tot_ser_tax /*- p_assessed_tot_tds*/;

 l_end_only_service_tax_amt := ROUND(p_ACTUAL_TOT_AMT * (l_only_service_tax/100));
 l_end_edu_cess := ROUND(l_end_only_service_tax_amt * (l_edu_cess_st/100));
 l_end_h_edu_cess := ROUND(l_end_only_service_tax_amt * (l_higher_edu_cess_st/100));

 l_end_grant_total := p_actual_tot_amt + p_actual_tot_ser_tax /*- p_actual_tot_tds*/;

 IF l_end_grant_total > l_ass_grant_total THEN
 SELECT Gn_Tran_Primary_Key_Gen_Fn('RLY','RO_T_RAIL_CHARGE_ASS','ASST_BILL_NO',4,l_endorse_date)
 INTO l_asst_bill_no FROM dual;

 l_addl_ass_amt := p_actual_tot_amt - p_assessed_tot_amt ;
 l_addl_ass_only_st_amt := l_end_only_service_tax_amt - l_ass_only_service_tax_amt ;
 l_addl_ass_edu_cess := l_end_edu_cess - l_ass_edu_cess ;
 l_addl_ass_h_edu_cess := l_end_h_edu_cess - l_ass_h_edu_cess;
 l_addl_ass_tds_amt := p_actual_tot_tds - p_assessed_tot_tds ;

 l_addl_ass_grand_total := l_addl_ass_amt + (p_actual_tot_ser_tax - p_assessed_tot_ser_tax) /*- l_addl_ass_tds_amt*/;

 INSERT INTO RO_T_RAIL_CHARGE_ASS(ASST_BILL_NO, CFS_NO, CFS_DATE, VESSEL_NO,
 PRIVATE_FLAG, LOCO_FLAG, LOCO_IND_NO, AGENT_CD, CARGO_CONT_FLAG, CARGO_CD,
 CARGO_QTY, NO_LOADED_20, NO_LOADED_ABOVE_20, NO_EMPTY_20, NO_EMPTY_ABOVE_20,
 TOT_AMT, SERVICE_TAX_AMT, LESS_TDS_AMT, PER_PENALTY, PENALTY_AMT, GRAND_AMT,
 AUTHORIZED_BY, INCOME_CODE, ZONE_ID, CREATED_BY, CREATED_ON,
 PAYMENT_MODE, SERVICE_DATE,AGENT_CATEGORY) VALUES
 (l_asst_bill_no,l_asst_bill_no,SYSDATE,l_vessel_no,
 l_private_flag,l_loco_flag,NULL,l_agent_cd,l_cargo_cont_flag, l_cargo_cd,
 NULL, l_no_loaded_20, l_no_loaded_above_20, l_no_empty_20, l_no_empty_above_20,
 l_addl_ass_amt, (p_ACTUAL_TOT_SER_TAX - p_ASSESSED_TOT_SER_TAX),l_addl_ass_tds_amt,NULL,NULL,l_addl_ass_grand_total,
 NULL,NULL,p_zone_id,p_created_by , p_CREATED_ON,
 /*l_payment_mode*/'P',l_service_date,l_agent_category);



 SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_addl_pay_srl_no FROM GN_END_ADDITIONAL_CFS_HIST;
 INSERT INTO GN_END_ADDITIONAL_CFS_HIST VALUES (l_addl_pay_srl_no,p_endr_bill_no,l_asst_bill_no,p_created_by, p_created_on);



 INSERT INTO RO_TD_ENDORSE_RAIL (ENDR_BILL_NO, ASST_BILL_NO, VESSEL_NO, CARGO_CD, CARGO_CONT_FLAG,
 ASS_LOADED_20, ASS_LOADED_ABOVE_20, ASS_EMPTY_20, ASS_EMPTY_ABOVE_20, ASS_CARGO_QTY,
 ASS_AMT, ASS_ST_AMT, ASS_TDS_AMT,
 ACT_LOADED_20, ACT_LOADED_ABOVE_20, ACT_EMPTY_20, ACT_EMPTY_ABOVE_20,
 ACT_CARGO_QTY, ACT_AMT, ACT_ST_AMT, ACT_TDS_AMT,
 REFUND_AMT, ENDORSED, CREATED_BY, CREATED_ON, TOT_ASS_AMT, TOT_ACT_AMT, PAYMENT_MODE)
 VALUES
 (p_endr_bill_no,l_asst_bill_no,l_vessel_no,l_cargo_cd,l_cargo_cont_flag,
 l_no_loaded_20, l_no_loaded_above_20, l_no_empty_20, l_no_empty_above_20,NULL,
 l_addl_ass_amt ,(p_actual_tot_ser_tax - p_assessed_tot_ser_tax),l_addl_ass_tds_amt,
 l_no_loaded_20, l_no_loaded_above_20, l_no_empty_20, l_no_empty_above_20,
 NULL,0,0,0,
 l_addl_ass_grand_total,'Y',p_created_by, p_created_on,l_addl_ass_grand_total,0, 'P'--l_payment_mode
 );

 UPDATE RO_TH_ENDORSE_RAIL
 SET ASSESSED_TOT_AMT = ACTUAL_TOT_AMT,
 ASSESSED_TOT_SER_TAX = ACTUAL_TOT_SER_TAX,
 ASSESSED_TOT_TDS = ACTUAL_TOT_TDS,
 ASSESSED_AMT = ACTUAL_AMT,
 TOT_REFUND_AMT = 0
 WHERE ENDR_BILL_NO = p_endr_bill_no;

 l_refund_amt := 0;
 l_refund_tds_amt := 0;
 l_refund_only_service_tax_amt := 0;
 l_refund_edu_cess := 0 ;
 l_refund_h_edu_cess := 0;
 ELSE

 l_refund_amt := p_assessed_tot_amt - p_actual_tot_amt;
 l_refund_only_service_tax_amt := l_ass_only_service_tax_amt - l_end_only_service_tax_amt;
 l_refund_edu_cess := l_ass_edu_cess - l_end_edu_cess ;
 l_refund_h_edu_cess := l_ass_h_edu_cess - l_end_h_edu_cess ;
 l_refund_tds_amt := p_assessed_tot_tds - p_actual_tot_tds;

 l_refund_grand_total := l_refund_amt + (p_ASSESSED_TOT_SER_TAX - p_ACTUAL_TOT_SER_TAX) /*- l_refund_tds_amt*/;

 END IF;

 IF l_end_grant_total > l_ass_grant_total THEN

 SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN') INTO l_transaction_no FROM dual;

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
 /*Line 1*/ l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL, NULL,
 /*Line 2*/ NULL,NULL,p_ENDR_BILL_NO,l_endorse_date,NULL,NULL,
 /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 4*/ NULL,NULL,NULL,
 /*Line 5*/ p_ACTUAL_TOT_AMT,l_end_only_service_tax_amt,l_end_edu_cess,l_end_h_edu_cess,p_ACTUAL_TOT_TDS,l_end_grant_total ,
 /*Line 6*/ NULL,NULL,NULL,
 /*Line 7*/ l_refund_amt,l_refund_only_service_tax_amt,l_refund_edu_cess,l_refund_h_edu_cess,l_refund_tds_amt,l_refund_grand_total,
 /*Line 8*/ NULL,NULL,NULL,
 /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 10*/ NULL,NULL,NULL,
 /*Line 11*/ /*l_payment_mode*/'P',l_agent_category,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
 /*Line 12*/ l_ro_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_gl_code,
 /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
 /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
 /*Line 15*/ NULL,l_zone_id,p_CREATED_BY, p_CREATED_ON,
 /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
 );

 ELSE
 SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN') INTO l_transaction_no FROM dual;

 IF l_end_grant_total < l_ass_grant_total THEN
 l_refund_no := NULL;
 END IF;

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
 /*Line 1*/ l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,NULL, NULL,
 /*Line 2*/ NULL,NULL,p_ENDR_BILL_NO,l_endorse_date,l_refund_no,SYSDATE,
 /*Line 3*/ NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 4*/ NULL,NULL,NULL,
 /*Line 5*/ p_ACTUAL_TOT_AMT,l_end_only_service_tax_amt,l_end_edu_cess,l_end_h_edu_cess,p_ACTUAL_TOT_TDS,l_end_grant_total ,
 /*Line 6*/ NULL,NULL,NULL,
 /*Line 7*/ l_refund_amt,l_refund_only_service_tax_amt,l_refund_edu_cess,l_refund_h_edu_cess,l_refund_tds_amt,l_refund_grand_total,
 /*Line 8*/ NULL,NULL,NULL,
 /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
 /*Line 10*/ NULL,NULL,NULL,
 /*Line 11*/ /*l_payment_mode*/'E',l_agent_category,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
 /*Line 12*/ l_ro_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_gl_code,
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
 where endorsement_no = p_endr_bill_no;
 
 if l_addl_cnt > 0 then
 select sum(nvl(REF_ASSESS_TOT_AMT,0)) - sum(nvl(REF_ASSESS_TDS,0)) into l_curr_exchange_rate_val
 from GN_TH_INVOICE where ref_cfs_no in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST
 where endorsement_no = p_endr_bill_no);
 
 update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_exchange_rate_val
 where ref_cfs_no in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST
 where endorsement_no = p_endr_bill_no);
 else
 select sum(nvl(REF_REFUND_TOT_AMT,0)) - sum(nvl(REF_REFUND_TDS,0)) into l_curr_exchange_rate_val
 from GN_TH_INVOICE where ref_endorsement_no = p_endr_bill_no;
 
 update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_exchange_rate_val
 where ref_endorsement_no = p_endr_bill_no;
 end if;
 
 --Added on 29-Jul-2013 
 --End 
 
 COMMIT;
END EPISVOC.Ro_Th_Endorse_Rail_Inv_Proc; 
/

