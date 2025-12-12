CREATE OR REPLACE TRIGGER EPISVOC."RO_T_RAIL_CHARGE_ASS_TGR" AFTER INSERT ON EPISVOC.RO_T_RAIL_CHARGE_ASS FOR EACH ROW
DECLARE
l_transaction_no                                            GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_agent_customer_name                                    PO_MH_AGENT.AGENT_NM%TYPE;
l_sap_party_code                                        PO_MH_AGENT.SAP_PARTY_CODE%TYPE;
l_vessel_no                                                VS_VSINFO_VW.VESSEL_NO%TYPE;
l_vessel_name                                            VS_VSINFO_VW.VESSEL_NAME%TYPE;
l_vcn                                                    VS_VSINFO_VW.CALINV_VCN%TYPE;
l_agent_account_type                                  PO_MD_AGENT_BANK.ACCOUNT_TYPE%TYPE;
l_agent_account_number                                    PO_MD_AGENT_BANK.ACCOUNT_NUMBER%TYPE;
l_agent_bank_name                                        PO_MD_AGENT_BANK.BANK_NAME%TYPE;
l_agent_branch_name                                        PO_MD_AGENT_BANK.BRANCH_NAME%TYPE;
l_agent_micr_code                                        PO_MD_AGENT_BANK.MICR_CODE%TYPE;
l_port_account_type                                      PO_MD_AGENT_BANK.PORT_ACCOUNT_TYPE%TYPE;
l_port_account_number                                    PO_MD_AGENT_BANK.PORT_ACCOUNT_NUMBER%TYPE;
l_port_bank_name                                        PO_MD_AGENT_BANK.PORT_BANK_NAME%TYPE;
l_port_branch_name                                        PO_MD_AGENT_BANK.PORT_BRANCH_NAME%TYPE;
l_port_micr_code                                        PO_MD_AGENT_BANK.PORT_MICR_CODE%TYPE;
l_ro_service_cd                                            TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_only_service_tax                                      TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_edu_cess_st                                          TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_higher_edu_cess_st                                  TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_amt                                                  EQ_TD_EQUIP_HIRE_ASS.AMT%TYPE;
l_tot_service_tax_amt                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_less_tds_amt                                          EQ_TD_EQUIP_HIRE_ASS.LESS_TDS_AMT%TYPE;
l_total_amt                                              EQ_TD_EQUIP_HIRE_ASS.TOTAL_AMT%TYPE;
l_only_service_tax_amt                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_ref_assess_edu_cess                                   EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_ref_assess_h_edu_cess                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%TYPE;
l_param_val_private                                      GN_T_GL_PARAM_MAP.PARAM_VALUE%TYPE;
l_param_val_loco                                      GN_T_GL_PARAM_MAP.PARAM_VALUE%TYPE;
l_gl_code                                              GN_T_GL_PARAM_MAP.GL_CODE%TYPE;
l_pval                                                  TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_param_val                                                GN_T_GL_PARAM_MAP.PARAM_VALUE%TYPE;
l_tds_per                                             TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_ref_less_tds                                        EQ_TD_EQUIP_HIRE_ASS.LESS_TDS_AMT%TYPE;
l_gross_amt                                           EQ_TD_EQUIP_HIRE_ASS.TOTAL_AMT%TYPE;
l_transaction_no_penalty                                    GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_penalty_gl_code                                               TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_agent_category                                        PO_MD_AGENT_BANK.AGENT_CATEGORY%TYPE;

l_curr_excahnge_rate_val                              GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%TYPE;
l_addl_cnt                                            NUMBER;
BEGIN

  SELECT GN_INVOICE_NO_GEN_FUNC(TO_DATE(NVL(:NEW.cfs_date,SYSDATE),'dd/mm/rrrr'),'TRN') INTO l_transaction_no
  FROM dual;

    BEGIN
       SELECT pval INTO l_pval FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'ro.ass.agentCd';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
      RAISE_APPLICATION_ERROR(-20001,'Agent Code is not present in the System Parameters...');
    END;
  BEGIN
     SELECT pval INTO l_penalty_gl_code
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'gn.penalty.glcode';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_penalty_gl_code := NULL;
  END;

  IF l_pval = :NEW.AGENT_CD THEN
    l_param_val := 'SPIC';
  ELSE
         IF :NEW.PRIVATE_FLAG = 'Y' THEN
           l_param_val :=  'PRIVATE';
       ELSE
          IF :NEW.LOCO_FLAG = 'Y' THEN
            l_param_val :=  'WITH LOCO';
          ELSIF :NEW.LOCO_FLAG  = 'N' THEN
            l_param_val :=  'WITHOUT LOCO';
          END IF;
       END IF;
   END IF;

  SELECT func_get_gl_code(l_param_val) INTO l_gl_code FROM dual;

  BEGIN
    SELECT AGENT_NM,NVL(SAP_PARTY_CODE,PARTY_CD) INTO l_agent_customer_name,l_sap_party_code
    FROM PO_MH_AGENT
    WHERE PARTY_CD = :NEW.agent_cd
   -- AND AGENT_CATEGORY = :NEW.agent_category
    AND DEL_FLAG = 'N';
    EXCEPTION
      WHEN NO_DATA_FOUND THEN
        l_agent_customer_name := NULL;
        l_sap_party_code := NULL;
  END;

  BEGIN
    SELECT DISTINCT CALINV_VCN,VESSEL_NO,VESSEL_NAME INTO l_vcn,l_vessel_no,l_vessel_name
    FROM VS_VSINFO_ENDR_VW
    WHERE VESSEL_NO = :NEW.VESSEL_NO;
    EXCEPTION
      WHEN NO_DATA_FOUND THEN
        l_vcn := NULL;
        l_vessel_no := NULL;
        l_vessel_name := NULL;
    END;



    BEGIN
        SELECT ACCOUNT_TYPE,ACCOUNT_NUMBER, BANK_NAME, BRANCH_NAME, MICR_CODE,
        PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME,  PORT_MICR_CODE,AGENT_CATEGORY
        INTO l_agent_account_type,l_agent_account_number, l_agent_bank_name, l_agent_branch_name, l_agent_micr_code,
        l_port_account_type,l_port_account_number, l_port_bank_name, l_port_branch_name, l_port_micr_code,l_agent_category
        FROM PO_MD_AGENT_BANK
        WHERE PARTY_CD = :NEW.agent_cd
        AND AGENT_CATEGORY =:NEW.agent_category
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
        l_agent_category  := NULL;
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

    BEGIN
     SELECT pval INTO l_tds_per
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'eq.tdsVal';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_higher_edu_cess_st := 0;
    END;

    l_only_service_tax_amt  := ROUND((:NEW.TOT_AMT * (l_only_service_tax/100)));
    l_ref_assess_edu_cess   := ROUND((l_only_service_tax_amt * (l_edu_cess_st/100)));
    l_ref_assess_h_edu_cess := ROUND((l_only_service_tax_amt * (l_higher_edu_cess_st/100)));
    l_ref_less_tds          := :NEW.LESS_TDS_AMT;
    l_gross_amt             := ((:NEW.TOT_AMT + l_only_service_tax_amt + l_ref_assess_edu_cess + l_ref_assess_h_edu_cess) /*- l_ref_less_tds*/ ); --+ :NEW.PENALTY_AMT;


INSERT INTO GN_TH_INVOICE
(
/*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO, REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
/*Line 2*/     REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO, REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
/*Line 3*/     REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS, REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
/*Line 4*/     REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
/*Line 5*/     REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS, REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
/*Line 6*/     REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
/*Line 7*/     REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS, REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
/*Line 8*/     REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
/*Line 9*/     REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST, REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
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
/*Line 1*/     l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.ASST_BILL_NO, NVL(:NEW.cfs_date,SYSDATE),
/*Line 2*/     :NEW.cfs_no,0,NULL,NULL,NULL,NULL,
/*Line 3*/     :NEW.TOT_AMT,l_only_service_tax_amt,l_ref_assess_edu_cess,l_ref_assess_h_edu_cess,l_ref_less_tds, l_gross_amt,
/*Line 4*/     NULL,NULL,NULL,
/*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
/*Line 6*/     NULL,NULL,NULL,
/*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
/*Line 8*/     NULL,NULL,NULL,
/*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
/*Line 10*/ NULL,NULL,NULL, /* to be done in after SIT  */
/*Line 11*/ :NEW.PAYMENT_MODE,l_agent_category,NVL(l_sap_party_code,:NEW.AGENT_CD),l_agent_customer_name,NVL(l_sap_party_code,:NEW.AGENT_CD),l_agent_customer_name,
/*Line 12*/ l_ro_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_gl_code,
/*Line 13*/ l_port_account_number,NULL,NULL,'A',NULL,
/*Line 14*/ NULL,NULL,NULL,NULL,NULL,
/*Line 15*/ NULL,:NEW.zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
/*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
);

    IF NVL(:NEW.PENALTY_AMT,0) > 0 THEN

         SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 1),7,'0000000')||'/TRN'
         INTO l_transaction_no_penalty
         FROM dual;

        INSERT INTO GN_TH_INVOICE
        (
        /*Line 1*/  TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO, REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
        /*Line 2*/  REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO, REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
        /*Line 3*/  REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS, REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
        /*Line 4*/  REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
        /*Line 5*/  REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS, REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
        /*Line 6*/  REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
        /*Line 7*/  REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS, REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
        /*Line 8*/  REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
        /*Line 9*/  REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST, REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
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
        /*Line 1*/     l_transaction_no_penalty,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.ASST_BILL_NO, NVL(:NEW.cfs_date,SYSDATE),
        /*Line 2*/     :NEW.CFS_NO,0,NULL,NULL,NULL,NULL,
        /*Line 3*/     NVL(:NEW.PENALTY_AMT,0), 0, 0, 0, 0, NVL(:NEW.PENALTY_AMT,0),
        /*Line 4*/     NULL,NULL,NULL,
        /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 6*/     NULL,NULL,NULL,
        /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 8*/     NULL,NULL,NULL,
        /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 10*/    NULL,NULL,NULL,
        /*Line 11*/ :NEW.PAYMENT_MODE,l_agent_category,NVL(l_sap_party_code,:NEW.AGENT_CD),l_agent_customer_name,NVL(l_sap_party_code,:NEW.AGENT_CD),l_agent_customer_name,
        /*Line 12*/ l_ro_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_penalty_gl_code,
        /*Line 13*/ l_port_account_number,NULL,NULL,'A',NULL,
        /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
        /*Line 15*/ NULL,:NEW.zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
        /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
        );
    END IF;


IF :NEW.LOCO_IND_NO IS NOT NULL THEN
   UPDATE RO_T_LOCO_REQUISITION SET ASST_BILL_DONE_FLAG = 'Y' WHERE LOCO_IND_NO = :NEW.LOCO_IND_NO;
END IF;


-- Added on 29-Jul-2013   
    --Start 
    
    select count(*) into l_addl_cnt from GN_END_ADDITIONAL_CFS_HIST
    where  cfs_no = :new.CFS_NO;
        
    if  l_addl_cnt = 0 then      
        select sum(nvl(REF_ASSESS_TOT_AMT,0)) - sum(nvl(REF_ASSESS_TDS,0)) into l_curr_excahnge_rate_val
        from GN_TH_INVOICE 
        where ref_cfs_no = :new.CFS_NO
        and type_of_transaction = 'A';
        
        
    
        update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_excahnge_rate_val
        where ref_cfs_no = :new.CFS_NO
        and type_of_transaction = 'A';        
    end if;    
    --end 
    --Added on 29-Jul-2013   

END;
/




