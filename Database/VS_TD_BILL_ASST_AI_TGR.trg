CREATE OR REPLACE TRIGGER EPISVOC."VS_TD_BILL_ASST_AI_TGR" AFTER INSERT ON EPISVOC.VS_TD_BILL_ASST FOR EACH ROW
DECLARE
l_transaction_no                                         GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_agent_customer_name                                    PO_MH_AGENT.AGENT_NM%TYPE;
l_sap_party_code                                         PO_MH_AGENT.SAP_PARTY_CODE%TYPE;
l_vessel_no                                              VS_VSINFO_VW.VESSEL_NO%TYPE;
l_vessel_name                                            VS_VSINFO_VW.VESSEL_NAME%TYPE;
l_vcn                                                    VS_VSINFO_VW.CALINV_VCN%TYPE;
l_agent_account_type                                     PO_MD_AGENT_BANK.ACCOUNT_TYPE%TYPE;
l_agent_account_number                                   PO_MD_AGENT_BANK.ACCOUNT_NUMBER%TYPE;
l_agent_bank_name                                        PO_MD_AGENT_BANK.BANK_NAME%TYPE;
l_agent_branch_name                                      PO_MD_AGENT_BANK.BRANCH_NAME%TYPE;
l_agent_micr_code                                        PO_MD_AGENT_BANK.MICR_CODE%TYPE;
l_port_account_type                                      PO_MD_AGENT_BANK.PORT_ACCOUNT_TYPE%TYPE;
l_port_account_number                                    PO_MD_AGENT_BANK.PORT_ACCOUNT_NUMBER%TYPE;
l_port_bank_name                                         PO_MD_AGENT_BANK.PORT_BANK_NAME%TYPE;
l_port_branch_name                                       PO_MD_AGENT_BANK.PORT_BRANCH_NAME%TYPE;
l_port_micr_code                                         PO_MD_AGENT_BANK.PORT_MICR_CODE%TYPE;
l_imp_exp_trans_flag                                     EQ_TH_EQUIP_HIRE_ASS.IMP_EXP_TRANS_FLAG%TYPE;
l_foreign_costal                                         EQ_TH_EQUIP_HIRE_ASS.FOREIGN_COSTAL%TYPE;
l_h_vcn                                                  EQ_TH_EQUIP_HIRE_ASS.VCN%TYPE;
l_agent_cd                                               EQ_TH_EQUIP_HIRE_ASS.AGENT_CD%TYPE;
l_zone_id                                                EQ_TH_EQUIP_HIRE_ASS.ZONE_ID%TYPE;
l_payment_mode                                           EQ_TH_EQUIP_HIRE_ASS.PAYMENT_MODE%TYPE;
l_bill_asst_dt                                           DATE;
l_asst_reasst_flag                                       VS_TH_BILL_ASST.ASST_REASST_FLAG%TYPE;
l_only_service_tax                                       TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_edu_cess_st                                            TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_higher_edu_cess_st                                     TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_tdsval                                                 TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_bill_amount                                            GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_normal_service_tax                                     GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_dredg_service_tax                                      GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_crane_service_tax                                      GN_TH_INVOICE.REF_ASSESS_ST%TYPE;
l_normal_edu_cess                                        GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_dredg_edu_cess                                         GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_crane_edu_cess                                         GN_TH_INVOICE.REF_ASSESS_EDU_CESS%TYPE;
l_normal_h_edu_cess                                      GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_dredg_h_edu_cess                                       GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_crane_h_edu_cess                                       GN_TH_INVOICE.REF_ASSESS_H_EDU_CESS%TYPE;
l_normal_tdsval                                          GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_dredg_tdsval                                           GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_crane_tdsval                                           GN_TH_INVOICE.REF_ASSESS_TDS%TYPE;
l_normal_gross_amt                                       GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_dredg_gross_amt                                        GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_crane_gross_amt                                        GN_TH_INVOICE.REF_ASSESS_TOT_AMT%TYPE;
l_transaction_no_dredg                                   GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_transaction_no_crane                                   GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_crane_flag                                             VARCHAR2(1):= 'N';
l_service_amount                                         GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_dredging_levy                                          GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_exmp_amt                                               GN_TH_INVOICE.REF_ASSESS_AMT%TYPE;
l_vessel_type                                            VS_M_VESSELTYPE.VSL_TYPE_CD%TYPE;
l_pol_vessel                                             TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_dredging_gl                                            GN_M_GL.GL_CODE%TYPE;
l_crane_gl                                               GN_M_GL.GL_CODE%TYPE;
l_transaction_no_penal                                   GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_penalty_gl_code                                        GN_M_GL.GL_CODE%TYPE;
l_curr_exchange_rate_val                                 GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%TYPE;
l_addl_cnt                                               number;

BEGIN

  SELECT BILL_ASST_DT, VESSEL_NO, PARTY_CD, STATUS_FOREIGN_COASTAL, BILLING_MODE_FLAG, ZONE_ID, CALINV_VCN, ASST_REASST_FLAG
  INTO  l_bill_asst_dt, l_vessel_no,l_agent_cd,l_foreign_costal, l_payment_mode, l_zone_id, l_h_vcn,l_asst_reasst_flag
  FROM VS_TH_BILL_ASST
  WHERE BILL_ASST_NO = :NEW.BILL_ASST_NO;


  --- Start for Dredging Levy GL code searching---
  SELECT VESSEL_TYPE INTO l_vessel_type FROM VS_VSINFO_ENDR_VW WHERE vessel_no = l_vessel_no;

    BEGIN
     SELECT pval INTO l_pol_vessel
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'vs.serviceType.portDues.ot';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_pol_vessel := NULL;
    END;

   if :new.FC_FLAG is null then
   
        IF SUBSTR(:NEW.SERV_REQ_ID,-3) = 'BHC' THEN
            IF INSTR(l_pol_vessel,l_vessel_type||',')  > 0 THEN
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
        ELSIF SUBSTR(:NEW.SERV_REQ_ID,-3) = 'PLT' THEN
               IF l_foreign_costal = 'F' THEN
                     l_dredging_gl := 'R423';
               ELSIF l_foreign_costal = 'C' THEN
                  l_dredging_gl := 'R424';
               END IF;
        ELSIF SUBSTR(:NEW.SERV_REQ_ID,-3) = 'PDS' THEN
               IF l_foreign_costal = 'F' THEN
                     l_dredging_gl := 'R483';
               ELSIF l_foreign_costal = 'C' THEN
                  l_dredging_gl := 'R484';
               END IF;
        END IF;

      --- End for Dredging Levy GL code searching---

      --- Start for Crane GL code searching---

         IF l_foreign_costal = 'F' THEN
                 l_crane_gl := 'R252';
           ELSIF l_foreign_costal = 'C' THEN
              l_crane_gl := 'R253';
         END IF;

  --- End for Crane GL code searching---
  else
    
    select VS_ENDR_PROC_GL_CODE_FN (l_vessel_no,SUBSTR(:NEW.SERV_REQ_ID,-3),:new.FC_FLAG,'D') into l_dredging_gl from dual;
    select VS_ENDR_PROC_GL_CODE_FN (l_vessel_no,SUBSTR(:NEW.SERV_REQ_ID,-3),:new.FC_FLAG,'C') into l_crane_gl from dual;
  end if;
  ---Start GL code for Penalty 
  
  BEGIN
     SELECT pval INTO l_penalty_gl_code
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'gn.penalty.glcode';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_penalty_gl_code := NULL;
  END;
  
  ---End GL code for Penalty 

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

    -- Rounding logic for service (i.e. Rs. 11.01 means Rs. 12)

    l_service_amount          := CEIL(NVL(:NEW.BILL_AMT,0));
    l_dredging_levy           := CEIL(NVL(:NEW.DREDGING_LEVY,0));
    l_exmp_amt                := CEIL(NVL(:NEW.EXMP_AMT ,0));
    
    /* Change on dated 21-April-2013  */
    
    if SUBSTR(:NEW.SERV_REQ_ID,-3) = 'BHC' THEN
        l_bill_amount           := l_service_amount - l_dredging_levy - l_exmp_amt;
    elsif SUBSTR(:NEW.SERV_REQ_ID,-3) in ('PLT','PDS') THEN
        l_bill_amount           := l_service_amount - l_dredging_levy;
    else
        l_bill_amount           := l_service_amount;
    end if; 
    
    ---service tax

    l_normal_service_tax  := ROUND(l_bill_amount * (l_only_service_tax /100));

    l_dredg_service_tax  := ROUND(l_dredging_levy * (l_only_service_tax /100));

    l_crane_service_tax  := ROUND(l_exmp_amt * (l_only_service_tax /100));

    ---Educational Cess

    l_normal_edu_cess  := ROUND(l_normal_service_tax * (l_edu_cess_st /100));

    l_dredg_edu_cess  := ROUND(l_dredg_service_tax * (l_edu_cess_st /100));

    l_crane_edu_cess  := ROUND(l_crane_service_tax * (l_edu_cess_st /100));

  ---Higher Educational Cess

    l_normal_h_edu_cess  := ROUND(l_normal_service_tax * (l_higher_edu_cess_st /100));

    l_dredg_h_edu_cess  := ROUND(l_dredg_service_tax * (l_higher_edu_cess_st /100));

    l_crane_h_edu_cess  := ROUND(l_crane_service_tax * (l_higher_edu_cess_st /100));

--- TDS value

    l_normal_tdsval  := ROUND((l_bill_amount + l_normal_service_tax + l_normal_edu_cess + l_normal_h_edu_cess) * (l_tdsval /100));

    l_dredg_tdsval  := ROUND((l_dredging_levy + l_dredg_service_tax + l_dredg_edu_cess + l_dredg_h_edu_cess) * (l_tdsval /100));

    l_crane_tdsval  := ROUND((l_exmp_amt + l_crane_service_tax + l_crane_edu_cess + l_crane_h_edu_cess) * (l_tdsval /100));

--- Gross Amount

    l_normal_gross_amt  := l_bill_amount + l_normal_service_tax + l_normal_edu_cess + l_normal_h_edu_cess ;--- l_normal_tdsval;

    l_dredg_gross_amt  := l_dredging_levy + l_dredg_service_tax + l_dredg_edu_cess + l_dredg_h_edu_cess;-- - l_dredg_tdsval;

    l_crane_gross_amt  := l_exmp_amt + l_crane_service_tax + l_crane_edu_cess + l_crane_h_edu_cess;-- - l_crane_tdsval;

    IF SUBSTR(:NEW.SERV_REQ_ID,-3) = 'BHC' THEN
          IF NVL(:NEW.EXMP_AMT,0) > 0 THEN
             l_crane_flag := 'Y';
          ELSE
             l_crane_flag := 'N';
          END IF;
    ELSE
         l_crane_flag := 'N';
    END IF;
    
   --   if l_bill_amount > 0 then

         SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_bill_asst_dt,SYSDATE),'dd/mm/rrrr'),'TRN')
         INTO l_transaction_no
         FROM dual;

        --- FOR NORMAL
        
        
       if SUBSTR(:NEW.SERV_REQ_ID,-3) = 'PDS' then
        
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
            /*Line 1*/     l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.BILL_ASST_NO,NVL(l_bill_asst_dt,SYSDATE),
            /*Line 2*/     :NEW.SERV_REQ_ID, :NEW.SERV_REQ_AMENDMENT_NO,NULL,NULL,NULL,NULL,
            /*Line 3*/     l_bill_amount,l_normal_service_tax,l_normal_edu_cess,l_normal_h_edu_cess,l_normal_tdsval,l_normal_gross_amt ,
            /*Line 4*/     NULL,NULL,NULL,
            /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 6*/     NULL,NULL,NULL,
            /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 8*/     NULL,NULL,NULL,
            /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 10*/    NULL,NULL,NULL,
            /*Line 11*/    l_payment_mode,'ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
            /*Line 12*/    :NEW.SERVICE_CD,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,:NEW.GL_CODE,
            /*Line 13*/    l_port_account_number,NULL,NULL,'A',NULL,
            /*Line 14*/    NULL,NULL,NULL,NULL,NULL,
            /*Line 15*/    NULL,l_zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
            /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
            );
       else
       
          if l_bill_amount > 0 then
        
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
            /*Line 1*/     l_transaction_no,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.BILL_ASST_NO,NVL(l_bill_asst_dt,SYSDATE),
            /*Line 2*/     :NEW.SERV_REQ_ID, :NEW.SERV_REQ_AMENDMENT_NO,NULL,NULL,NULL,NULL,
            /*Line 3*/     l_bill_amount,l_normal_service_tax,l_normal_edu_cess,l_normal_h_edu_cess,l_normal_tdsval,l_normal_gross_amt ,
            /*Line 4*/     NULL,NULL,NULL,
            /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 6*/     NULL,NULL,NULL,
            /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 8*/     NULL,NULL,NULL,
            /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 10*/    NULL,NULL,NULL,
            /*Line 11*/    l_payment_mode,'ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
            /*Line 12*/    :NEW.SERVICE_CD,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,:NEW.GL_CODE,
            /*Line 13*/    l_port_account_number,NULL,NULL,'A',NULL,
            /*Line 14*/    NULL,NULL,NULL,NULL,NULL,
            /*Line 15*/    NULL,l_zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
            /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
            );
          end if;
       
       
        end if;

    IF NVL(:NEW.DREDGING_LEVY,0) > 0 AND l_crane_flag = 'N' THEN

           SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 1),7,'0000000')||'/TRN'
         INTO l_transaction_no_dredg
         FROM dual;
      -- FOR DREDGING LEVY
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
        /*Line 1*/     l_transaction_no_dredg,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.BILL_ASST_NO,NVL(l_bill_asst_dt,SYSDATE),
        /*Line 2*/     :NEW.SERV_REQ_ID, :NEW.SERV_REQ_AMENDMENT_NO,NULL,NULL,NULL,NULL,
        /*Line 3*/     l_dredging_levy,l_dredg_service_tax,l_dredg_edu_cess,l_dredg_h_edu_cess,l_dredg_tdsval,l_dredg_gross_amt ,
        /*Line 4*/     NULL,NULL,NULL,
        /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 6*/     NULL,NULL,NULL,
        /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 8*/     NULL,NULL,NULL,
        /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 10*/    NULL,NULL,NULL,
        /*Line 11*/    l_payment_mode,'ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
        /*Line 12*/    :NEW.SERVICE_CD,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_dredging_gl,
        /*Line 13*/    l_port_account_number,NULL,NULL,'A',NULL,
        /*Line 14*/    NULL,NULL,NULL,NULL,NULL,
        /*Line 15*/    NULL,l_zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
        /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
        );

    END IF;

    IF l_crane_flag = 'Y' AND NVL(:NEW.DREDGING_LEVY,0) = 0 THEN


             SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 1),7,'0000000')||'/TRN'
             INTO l_transaction_no_crane
             FROM dual;


         -- FOR CRANE AMOUNT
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
            /*Line 1*/     l_transaction_no_crane,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.BILL_ASST_NO,NVL(l_bill_asst_dt,SYSDATE),
            /*Line 2*/     :NEW.SERV_REQ_ID, :NEW.SERV_REQ_AMENDMENT_NO,NULL,NULL,NULL,NULL,
            /*Line 3*/     l_exmp_amt,l_crane_service_tax,l_crane_edu_cess,l_crane_h_edu_cess,l_crane_tdsval,l_crane_gross_amt ,
            /*Line 4*/     NULL,NULL,NULL,
            /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 6*/     NULL,NULL,NULL,
            /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 8*/     NULL,NULL,NULL,
            /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 10*/    NULL,NULL,NULL,
            /*Line 11*/    l_payment_mode,'ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
            /*Line 12*/    :NEW.SERVICE_CD,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_crane_gl,
            /*Line 13*/    l_port_account_number,NULL,NULL,'A',NULL,
            /*Line 14*/    NULL,NULL,NULL,NULL,NULL,
            /*Line 15*/    NULL,l_zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
            /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
            );
    END IF;


    IF l_crane_flag = 'Y' AND NVL(:NEW.DREDGING_LEVY,0) > 0 THEN

         SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 1),7,'0000000')||'/TRN'
         INTO l_transaction_no_dredg
         FROM dual;

           SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 2),7,'0000000')||'/TRN'
         INTO l_transaction_no_crane
         FROM dual;

        -- FOR DREDGING LEVY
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
        /*Line 1*/     l_transaction_no_dredg,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.BILL_ASST_NO,NVL(l_bill_asst_dt,SYSDATE),
        /*Line 2*/     :NEW.SERV_REQ_ID, :NEW.SERV_REQ_AMENDMENT_NO,NULL,NULL,NULL,NULL,
        /*Line 3*/     l_dredging_levy,l_dredg_service_tax,l_dredg_edu_cess,l_dredg_h_edu_cess,l_dredg_tdsval,l_dredg_gross_amt ,
        /*Line 4*/     NULL,NULL,NULL,
        /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 6*/     NULL,NULL,NULL,
        /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 8*/     NULL,NULL,NULL,
        /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 10*/    NULL,NULL,NULL,
        /*Line 11*/    l_payment_mode,'ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
        /*Line 12*/    :NEW.SERVICE_CD,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_dredging_gl,
        /*Line 13*/    l_port_account_number,NULL,NULL,'A',NULL,
        /*Line 14*/    NULL,NULL,NULL,NULL,NULL,
        /*Line 15*/    NULL,l_zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
        /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
        );
     -- FOR CRANE AMOUNT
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
        /*Line 1*/     l_transaction_no_crane,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.BILL_ASST_NO,NVL(l_bill_asst_dt,SYSDATE),
        /*Line 2*/     :NEW.SERV_REQ_ID, :NEW.SERV_REQ_AMENDMENT_NO,NULL,NULL,NULL,NULL,
        /*Line 3*/     l_exmp_amt,l_crane_service_tax,l_crane_edu_cess,l_crane_h_edu_cess,l_crane_tdsval,l_crane_gross_amt ,
        /*Line 4*/     NULL,NULL,NULL,
        /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 6*/     NULL,NULL,NULL,
        /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 8*/     NULL,NULL,NULL,
        /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 10*/    NULL,NULL,NULL,
        /*Line 11*/    l_payment_mode,'ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
        /*Line 12*/    :NEW.SERVICE_CD,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_crane_gl,
        /*Line 13*/    l_port_account_number,NULL,NULL,'A',NULL,
        /*Line 14*/    NULL,NULL,NULL,NULL,NULL,
        /*Line 15*/    NULL,l_zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
        /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
        );
    END IF;

    IF l_crane_flag = 'N' AND NVL(:NEW.DREDGING_LEVY,0) = 0 THEN
             NULL;
    END IF;
    
    
 -- FOR PENALTY AMOUNT 

  IF NVL(:NEW.PENALTY_AMT,0) > 0 THEN
    IF NVL(:NEW.DREDGING_LEVY,0) > 0 AND l_crane_flag = 'N' THEN
        SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 2),7,'0000000')||'/TRN'
        INTO l_transaction_no_penal
        FROM dual;
    ELSIF l_crane_flag = 'Y' AND NVL(:NEW.DREDGING_LEVY,0) = 0 THEN
        SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 2),7,'0000000')||'/TRN'
        INTO l_transaction_no_penal
        FROM dual;
    ELSIF l_crane_flag = 'Y' AND NVL(:NEW.DREDGING_LEVY,0) > 0 THEN
        SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 3),7,'0000000')||'/TRN'
        INTO l_transaction_no_penal
        FROM dual;
     ELSIF l_crane_flag = 'N' AND NVL(:NEW.DREDGING_LEVY,0) = 0 THEN
        SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 1),7,'0000000')||'/TRN'
        INTO l_transaction_no_penal
        FROM dual;     
     END IF;
  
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
        /*Line 1*/     l_transaction_no_penal,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.BILL_ASST_NO,NVL(l_bill_asst_dt,SYSDATE),
        /*Line 2*/     :NEW.SERV_REQ_ID, :NEW.SERV_REQ_AMENDMENT_NO,NULL,NULL,NULL,NULL,
        /*Line 3*/     :NEW.PENALTY_AMT,0,0,0,0,:NEW.PENALTY_AMT,
        /*Line 4*/     NULL,NULL,NULL,
        /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 6*/     NULL,NULL,NULL,
        /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 8*/     NULL,NULL,NULL,
        /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 10*/    NULL,NULL,NULL,
        /*Line 11*/    l_payment_mode,'ST',NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
        /*Line 12*/    :NEW.SERVICE_CD,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_penalty_gl_code,
        /*Line 13*/    l_port_account_number,NULL,NULL,'A',NULL,
        /*Line 14*/    NULL,NULL,NULL,NULL,NULL,
        /*Line 15*/    NULL,l_zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
        /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
        ); 
 
    ELSE
      NULL;
    END IF; 
    
    -- Added on 29-Jul-2013   
    --Start  
    
    select count(*) into l_addl_cnt from GN_END_ADDITIONAL_CFS_HIST
    where  CFS_NO = :new.SERV_REQ_ID;
        
    if l_addl_cnt = 0 then          
        select sum(nvl(REF_ASSESS_TOT_AMT,0)) - sum(nvl(REF_ASSESS_TDS,0)) into l_curr_exchange_rate_val
        from GN_TH_INVOICE 
        where ref_cfs_no = :new.SERV_REQ_ID
        and type_of_transaction = 'A';
    
        update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_exchange_rate_val
        where ref_cfs_no = :new.SERV_REQ_ID 
        and type_of_transaction = 'A'; 
    end if;   
    --end 
    --Added on 29-Jul-2013   

END;
/




