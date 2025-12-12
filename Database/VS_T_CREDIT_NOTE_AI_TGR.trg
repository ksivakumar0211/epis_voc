CREATE OR REPLACE TRIGGER EPISVOC.VS_T_CREDIT_NOTE_AI_TGR AFTER INSERT ON EPISVOC.VS_T_CREDIT_NOTE FOR EACH ROW
DECLARE
l_transaction_no                                         GN_TH_INVOICE.TRANSACTION_NO%type;
l_agent_customer_name                                    PO_MH_AGENT.AGENT_NM%type;
l_sap_party_code                                         PO_MH_AGENT.SAP_PARTY_CODE%type;
l_vessel_name                                            VS_VSINFO_VW.VESSEL_NAME%type;
l_vcn                                                    VS_VSINFO_VW.CALINV_VCN%type;
l_agent_account_type                                     PO_MD_AGENT_BANK.ACCOUNT_TYPE%type;
l_agent_account_number                                   PO_MD_AGENT_BANK.ACCOUNT_NUMBER%type;
l_agent_bank_name                                        PO_MD_AGENT_BANK.BANK_NAME%type;
l_agent_branch_name                                      PO_MD_AGENT_BANK.BRANCH_NAME%type;
l_agent_micr_code                                        PO_MD_AGENT_BANK.MICR_CODE%type;
l_port_account_type                                      PO_MD_AGENT_BANK.PORT_ACCOUNT_TYPE%type;
l_port_account_number                                    PO_MD_AGENT_BANK.PORT_ACCOUNT_NUMBER%type;
l_port_bank_name                                         PO_MD_AGENT_BANK.PORT_BANK_NAME%type;
l_port_branch_name                                       PO_MD_AGENT_BANK.PORT_BRANCH_NAME%type;
l_port_micr_code                                         PO_MD_AGENT_BANK.PORT_MICR_CODE%type;
l_h_vcn                                                  EQ_TH_EQUIP_HIRE_ASS.VCN%type;
l_agent_cd                                               EQ_TH_EQUIP_HIRE_ASS.AGENT_CD%type;
l_zone_id                                                EQ_TH_EQUIP_HIRE_ASS.ZONE_ID%type;
l_payment_mode                                           EQ_TH_EQUIP_HIRE_ASS.PAYMENT_MODE%type;
l_assess_date                                            EQ_TH_ENDORSE_HIRE.ENDORSE_DATE%type;
l_vessel_no                                              VS_TH_BILL_MISC_ASS.VESSEL_NO%type;
l_agent_category                                         PO_MD_AGENT_BANK.AGENT_CATEGORY%type;
l_transaction_no_stamp                                   GN_TH_INVOICE.TRANSACTION_NO%type;
l_stamp_charge_value                                     GN_M_ADJUST_PARAMS.PVAL%TYPE;
l_stamp_charge_gl_code                                   GN_M_ADJUST_PARAMS.PVAL%TYPE;                                   
BEGIN

              l_agent_cd                 := :new.PARTY_CD;
              l_agent_category           := :new.AGENT_CATEGORY;
              l_vessel_no                := :new.VESSEL_NO;
              l_zone_id                  := :new.ZONE_ID;
              l_payment_mode             := 'E';

              select GN_INVOICE_NO_GEN_FUNC(to_date(nvl(:new.CREDIT_NOTE_DATE,sysdate),'dd/mm/rrrr'),'TRN') into l_transaction_no
              from dual;  
              
               SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 1),7,'0000000')||'/TRN'
               INTO l_transaction_no_stamp
               FROM dual;

              begin
                select AGENT_NM,SAP_PARTY_CODE into l_agent_customer_name,l_sap_party_code
                from PO_MH_AGENT
                where PARTY_CD = l_agent_cd
                and DEL_FLAG = 'N';
                exception
                  when no_data_found then
                    l_agent_customer_name := null;
                    l_sap_party_code := null;
              end;

              begin
                select distinct CALINV_VCN,VESSEL_NAME into l_vcn,l_vessel_name
                from VS_VSINFO_ENDR_VW
                where VESSEL_NO = l_vessel_no;
                exception
                  when no_data_found then
                    l_vcn := null;
                    l_vessel_name := null;
              end;

            begin
                select ACCOUNT_TYPE,ACCOUNT_NUMBER, BANK_NAME, BRANCH_NAME, MICR_CODE,
                PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME,  PORT_MICR_CODE
                into l_agent_account_type,l_agent_account_number, l_agent_bank_name, l_agent_branch_name, l_agent_micr_code,
                l_port_account_type,l_port_account_number, l_port_bank_name, l_port_branch_name, l_port_micr_code
                from PO_MD_AGENT_BANK
                where PARTY_CD = l_agent_cd
                and AGENT_CATEGORY = l_agent_category
                and NVL(DEL_FLAG,'N') = 'N';
            exception
              when no_data_found then
                l_agent_account_number := null;
                l_agent_bank_name := null;
                l_agent_branch_name := null;
                l_agent_micr_code := null;
                l_port_account_number := null;
                l_port_bank_name := null;
                l_port_branch_name := null;
                l_port_micr_code := null;
            end;

        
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
            /*Line 1*/  l_transaction_no,sysdate,l_vcn,l_vessel_no,l_vessel_name,null,:NEW.CREDIT_NOTE_NO,:NEW.CREDIT_NOTE_DATE,
           -- /*Line 2*/  :NEW.CREDIT_NOTE_NO,null,null,null,:new.REFUND_ORDER_NO,:new.CREDIT_NOTE_DATE,
            /*Line 2*/  :NEW.CREDIT_NOTE_NO,null,:NEW.CREDIT_NOTE_NO,:new.CREDIT_NOTE_DATE,:new.REFUND_ORDER_NO,:new.CREDIT_NOTE_DATE,
            /*Line 3*/  null,null,null,null,null,null,
            /*Line 4*/  null,null,null,
            /*Line 5*/  null,null,null,null,null,null,
            /*Line 6*/  null,null,null,
            /*Line 7*/  :new.CREDIT_NOTE_AMT,:new.ST_AMT,:new.EDU_CESS,:new.H_EDU_CESS,:new.TDS_AMT,:new.GRAND_TOT_AMT,
            /*Line 8*/  null,null,null,
            /*Line 9*/  null,null,null,null,null,null,null,null,
            /*Line 10*/ null,null,null,
            /*Line 11*/ l_payment_mode,l_agent_category,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,
            /*Line 12*/ null,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,:new.GL_CODE,
            /*Line 13*/ l_port_account_number,null,null,'E',null,
            /*Line 14*/ null,null,null,null,null,
            /*Line 15*/ null,l_zone_id,:new.CREATED_BY, :new.CREATED_ON,
            /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
            );




    BEGIN
        SELECT pval INTO l_stamp_charge_value
        FROM GN_M_ADJUST_PARAMS
        WHERE pkey = 'gn.refundStampCharge.Value'
        AND TRUNC(TO_DATE(NVL(:NEW.CREDIT_NOTE_DATE,SYSDATE),'dd/mm/rrrr')) 
        BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR'));
    EXCEPTION
    WHEN NO_DATA_FOUND THEN
       l_stamp_charge_value := 0;
    END;
     
    BEGIN
     
        SELECT pval INTO l_stamp_charge_gl_code
        FROM GN_M_ADJUST_PARAMS
        WHERE pkey = 'gn.refundStampCharge.Glcode'
        AND TRUNC(TO_DATE(NVL(:NEW.CREDIT_NOTE_DATE,SYSDATE),'dd/mm/rrrr')) 
        BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR'));

    EXCEPTION
    WHEN NO_DATA_FOUND THEN
       l_stamp_charge_gl_code := null;
    END;


       if :new.GRAND_TOT_AMT >= 5001 then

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
             /*Line 1*/ l_transaction_no_stamp,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:NEW.CREDIT_NOTE_NO,:NEW.CREDIT_NOTE_DATE,
            -- /*Line 2*/ :NEW.CREDIT_NOTE_NO,null,null,null,:new.REFUND_ORDER_NO,:new.CREDIT_NOTE_DATE,
             /*Line 2*/ :NEW.CREDIT_NOTE_NO,null,:NEW.CREDIT_NOTE_NO,:new.CREDIT_NOTE_DATE,:new.REFUND_ORDER_NO,:new.CREDIT_NOTE_DATE,
             /*Line 3*/ l_stamp_charge_value,0,0,0,0,l_stamp_charge_value,
             /*Line 4*/ NULL,NULL,NULL,
             /*Line 5*/ NULL,NULL,NULL,NULL,NULL,NULL,
             /*Line 6*/ NULL,NULL,NULL,
             /*Line 7*/ NULL, NULL,NULL,NULL,NULL,NULL,
             /*Line 8*/ NULL,NULL,NULL,
             /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
             /*Line 10*/ NULL,NULL,NULL,
             /*Line 11*/ l_payment_mode,l_agent_category,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,
             /*Line 12*/ null,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_stamp_charge_gl_code,
             /*Line 13*/ l_port_account_number,null,null,'E',null,
             /*Line 14*/ null,null,null,null,null,
             /*Line 15*/ null,l_zone_id,:new.CREATED_BY, :new.CREATED_ON,
              /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
             );

            update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = NVL(:new.GRAND_TOT_AMT,0) - NVL(:NEW.TDS_AMT,0) - l_stamp_charge_value
            where REF_CFS_NO = :NEW.CREDIT_NOTE_NO;
      else
            update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = NVL(:new.GRAND_TOT_AMT,0) - NVL(:NEW.TDS_AMT,0) 
            where REF_CFS_NO = :NEW.CREDIT_NOTE_NO;
      end if;
END;
/




