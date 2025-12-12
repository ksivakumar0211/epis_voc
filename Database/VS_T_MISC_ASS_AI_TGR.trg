CREATE OR REPLACE TRIGGER EPISVOC."VS_T_MISC_ASS_AI_TGR" AFTER INSERT ON EPISVOC.VS_T_MISC_ASS FOR EACH ROW
DECLARE
l_transaction_no                                         GN_TH_INVOICE.TRANSACTION_NO%type;
l_transaction_no_penalty                                 GN_TH_INVOICE.TRANSACTION_NO%type;
l_agent_customer_name                                    PO_MH_AGENT.AGENT_NM%type;
l_sap_party_code                                         PO_MH_AGENT.SAP_PARTY_CODE%type;
l_vessel_name                                            VS_VSINFO_ENDR_VW.VESSEL_NAME%type;
l_vcn                                                    VS_VSINFO_ENDR_VW.CALINV_VCN%type;
l_agent_account_type                                       PO_MD_AGENT_BANK.ACCOUNT_TYPE%type;
l_agent_account_number                                   PO_MD_AGENT_BANK.ACCOUNT_NUMBER%type;
l_agent_bank_name                                        PO_MD_AGENT_BANK.BANK_NAME%type;
l_agent_branch_name                                      PO_MD_AGENT_BANK.BRANCH_NAME%type;
l_agent_micr_code                                        PO_MD_AGENT_BANK.MICR_CODE%type;
l_port_account_type                                      PO_MD_AGENT_BANK.PORT_ACCOUNT_TYPE%type;
l_port_account_number                                    PO_MD_AGENT_BANK.PORT_ACCOUNT_NUMBER%type;
l_port_bank_name                                         PO_MD_AGENT_BANK.PORT_BANK_NAME%type;
l_port_branch_name                                       PO_MD_AGENT_BANK.PORT_BRANCH_NAME%type;
l_port_micr_code                                         PO_MD_AGENT_BANK.PORT_MICR_CODE%type;
l_agent_cd                                               VS_T_MISC_ASS.AGENT_CD%type;
l_zone_id                                                   VS_T_MISC_ASS.ZONE_ID%type;
l_payment_mode                                           VS_T_MISC_ASS.PAYMENT_MODE_FLAG%type;
l_assess_date                                            VS_T_MISC_ASS.MISC_CFS_DT%type;
l_vessel_no                                                 VS_T_MISC_ASS.VESSEL_NO%type;
l_agent_category                                         varchar2(10);
l_penalty_gl_code                                         VS_T_MISC_ASS.GL_CODE%type;

l_curr_excahnge_rate_val                                GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%TYPE;
l_addl_cnt                                              number;
BEGIN
  l_assess_date      := :new.MISC_CFS_DT;
  l_agent_cd         := :new.AGENT_CD;
  l_vessel_no         := :new.VESSEL_NO;
  l_zone_id             := :new.ZONE_ID;
  l_payment_mode     := :new.PAYMENT_MODE_FLAG;
  l_agent_category   := :new.AGENT_CAT;

  BEGIN
     SELECT pval INTO l_penalty_gl_code
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'gn.penalty.glcode';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_penalty_gl_code := NULL;
  END;

  select GN_INVOICE_NO_GEN_FUNC(to_date(nvl(l_assess_date,sysdate),'dd/mm/rrrr'),'TRN') into l_transaction_no
  from dual;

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
        /*Line 1*/  l_transaction_no,sysdate,l_vcn,l_vessel_no,l_vessel_name,null,:new.MISC_CFS_NO,nvl(l_assess_date,sysdate),
        /*Line 2*/  :new.MISC_CFS_NO,0,null,null,null,null,
        /*Line 3*/  :new.SERVICE_AMT,:new.ST_AMT,:new.EDU_CESS,:new.H_EDU_CESS,:new.TDS,:new.TOT_AMT - NVL(:NEW.PENALTY_AMOUNT,0),
        /*Line 4*/  null,null,null,
        /*Line 5*/  null,null,null,null,null,null,
        /*Line 6*/  null,null,null,
        /*Line 7*/  null,null,null,null,null,null,
        /*Line 8*/  null,null,null,
        /*Line 9*/  null,null,null,null,null,null,null,null,
        /*Line 10*/ null,null,null,
        /*Line 11*/ l_payment_mode,l_agent_category,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,
        /*Line 12*/ null,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,:new.GL_CODE,
        /*Line 13*/ l_port_account_number,null,null,'A',null,
        /*Line 14*/ null,null,null,null,null,
        /*Line 15*/ null,l_zone_id,:new.CREATED_BY, :new.CREATED_ON,
        /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
        );

   IF :new.GL_CODE LIKE 'L%' THEN
     NULL;
   ELSE

        IF NVL(:NEW.PENALTY_AMOUNT,0) > 0 THEN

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
            /*Line 1*/     l_transaction_no_penalty,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:new.MISC_CFS_NO,nvl(l_assess_date,sysdate),
            /*Line 2*/     :new.MISC_CFS_NO,0,null,null,null,null,
            /*Line 3*/     NVL(:NEW.PENALTY_AMOUNT,0), 0, 0, 0, 0, NVL(:NEW.PENALTY_AMOUNT,0),
            /*Line 4*/     NULL,NULL,NULL,
            /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 6*/     NULL,NULL,NULL,
            /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 8*/     NULL,NULL,NULL,
            /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
            /*Line 10*/    NULL,NULL,NULL,
            /*Line 11*/ l_payment_mode,l_agent_category,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
            /*Line 12*/ null,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_penalty_gl_code,
            /*Line 13*/ l_port_account_number,NULL,NULL,'A',NULL,
            /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
            /*Line 15*/ NULL,l_zone_id,:NEW.CREATED_BY, :NEW.CREATED_ON,
            /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
            );
        END IF;
    END IF;
    
     -- Added on 29-Jul-2013   
    --Start  
    
    select count(*) into l_addl_cnt from GN_END_ADDITIONAL_CFS_HIST
    where  cfs_no = :new.MISC_CFS_NO;
        
    if l_addl_cnt = 0 then     
        select sum(nvl(REF_ASSESS_TOT_AMT,0)) - SUM(NVL(REF_ASSESS_TDS,0)) into l_curr_excahnge_rate_val
        from GN_TH_INVOICE 
        where ref_cfs_no = :new.MISC_CFS_NO
        and type_of_transaction = 'A';
    
        update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_excahnge_rate_val
        where ref_cfs_no = :new.MISC_CFS_NO
        and type_of_transaction = 'A';    
     end if;
     
    --end 
    --Added on 29-Jul-2013  

END;
/




