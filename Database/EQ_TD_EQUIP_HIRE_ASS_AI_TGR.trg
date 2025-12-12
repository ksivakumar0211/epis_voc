CREATE OR REPLACE TRIGGER EPISVOC."EQ_TD_EQUIP_HIRE_ASS_AI_TGR" AFTER INSERT ON EPISVOC.EQ_TD_EQUIP_HIRE_ASS FOR EACH ROW
DECLARE
l_transaction_no                                         GN_TH_INVOICE.TRANSACTION_NO%type;
l_agent_customer_name                                    PO_MH_AGENT.AGENT_NM%type;
l_sap_party_code                                         PO_MH_AGENT.SAP_PARTY_CODE%type;
l_vessel_no                                              VS_VSINFO_VW.VESSEL_NO%type;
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
l_eq_service_cd                                          TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_only_service_tax                                       TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_edu_cess_st                                               TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_higher_edu_cess_st                                       TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_amt                                                       EQ_TD_EQUIP_HIRE_ASS.AMT%type;
l_tot_service_tax_amt                                       EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_less_tds_amt                                           EQ_TD_EQUIP_HIRE_ASS.LESS_TDS_AMT%type;
l_total_amt                                              EQ_TD_EQUIP_HIRE_ASS.TOTAL_AMT%type;
l_only_service_tax_amt                                   EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_ref_assess_edu_cess                                    EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_ref_assess_h_edu_cess                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_imp_exp_trans_flag                                       EQ_TH_EQUIP_HIRE_ASS.IMP_EXP_TRANS_FLAG%type;
l_foreign_costal                                           EQ_TH_EQUIP_HIRE_ASS.FOREIGN_COSTAL%type;
l_resource_indent_id                                       EQ_TH_EQUIP_HIRE_ASS.RESOURCE_INDENT_ID%type;
l_h_vcn                                                  EQ_TH_EQUIP_HIRE_ASS.VCN%type;
l_agent_cd                                               EQ_TH_EQUIP_HIRE_ASS.AGENT_CD%type;
l_zone_id                                                   EQ_TH_EQUIP_HIRE_ASS.ZONE_ID%type;
l_payment_mode                                           EQ_TH_EQUIP_HIRE_ASS.PAYMENT_MODE%type;
l_rate_code                                                 EQ_TD_EQUIP_HIRE_ASS.RATE_CODE%type;
l_gl_code                                                 EQ_M_RATE.GL_CODE%type;
l_penalty_gl_code                                        TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_transaction_no_penalty                                 GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_agent_category                                         EQ_TH_RESOURCE_INDENT.AGENT_CATEGORY%TYPE;
l_subtype                                                EQ_TD_RES_INDENT_EQUIP.SUB_TYPE_CD%TYPE;
l_sys_subtype                                            TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;

l_curr_excahnge_rate_val                                 GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%TYPE;
l_addl_cnt                                               NUMBER;
BEGIN

  select IMP_EXP_TRANS_FLAG, FOREIGN_COSTAL, RESOURCE_INDENT_ID, VCN, AGENT_CD,ZONE_ID,PAYMENT_MODE
  into   l_imp_exp_trans_flag, l_foreign_costal, l_resource_indent_id, l_h_vcn, l_agent_cd,l_zone_id,l_payment_mode
  from EQ_TH_EQUIP_HIRE_ASS
  where EQ_HIRE_ASSM_ID = :new.EQ_HIRE_ASSM_ID;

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
      where RATE_CD = :new.RATE_CODE;
     exception
     when no_data_found then
      l_gl_code := null;
    END;

  end if;


  BEGIN
     SELECT pval INTO l_penalty_gl_code
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'gn.penalty.glcode';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_penalty_gl_code := NULL;
  END;

 begin
  select AGENT_CATEGORY into l_agent_category
  from EQ_TH_RESOURCE_INDENT
  where RESOURCE_INDENT_ID =  l_resource_indent_id;
  exception
  when no_data_found then
  l_agent_category := 'CH';
 end;
  select GN_INVOICE_NO_GEN_FUNC(to_date(nvl(:new.cfs_date,sysdate),'dd/mm/rrrr'),'TRN') into l_transaction_no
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
    select distinct CALINV_VCN,VESSEL_NO,VESSEL_NAME into l_vcn,l_vessel_no,l_vessel_name
    from VS_VSINFO_ENDR_VW
    where CALINV_VCN = l_h_vcn;
    exception
      when no_data_found then
        l_vcn := null;
        l_vessel_no := null;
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

    begin
     select pval into l_eq_service_cd
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.ass.serviceCd';
     exception
     when no_data_found then
     l_eq_service_cd := null;
    end;

    begin
     select pval into l_only_service_tax
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.ass.onlyservicetax';
     exception
     when no_data_found then
     l_only_service_tax := 0;
    end;
    begin
     select pval into l_edu_cess_st
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.ass.edu_cess_on_st';
     exception
     when no_data_found then
     l_edu_cess_st := 0;
    end;
    begin
     select pval into l_higher_edu_cess_st
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.ass.higher_edu_cess_on_st';
     exception
     when no_data_found then
     l_higher_edu_cess_st := 0;
    end;


    l_only_service_tax_amt  := ROUND(:new.AMT * (l_only_service_tax/100));
    l_ref_assess_edu_cess   := ROUND(l_only_service_tax_amt * (l_edu_cess_st/100));
    l_ref_assess_h_edu_cess := ROUND(l_only_service_tax_amt * (l_higher_edu_cess_st/100));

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
    /*Line 1*/     l_transaction_no,sysdate,l_vcn,l_vessel_no,l_vessel_name,null,:new.EQ_HIRE_ASSM_ID,nvl(:new.cfs_date,sysdate),
    /*Line 2*/     :new.cfs_no,0,null,null,null,null,
    /*Line 3*/     :new.AMT,l_only_service_tax_amt,l_ref_assess_edu_cess,l_ref_assess_h_edu_cess,:new.LESS_TDS_AMT,(:new.AMT + l_only_service_tax_amt + l_ref_assess_edu_cess + l_ref_assess_h_edu_cess /*- :new.LESS_TDS_AMT*/) ,
    /*Line 4*/     null,null,null,
    /*Line 5*/     null,null,null,null,null,null,
    /*Line 6*/     null,null,null,
    /*Line 7*/     null,null,null,null,null,null,
    /*Line 8*/     null,null,null,
    /*Line 9*/     null,null,null,null,null,null,null,null,
    /*Line 10*/    null,null,null,
    /*Line 11*/    l_payment_mode,l_agent_category,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,
    /*Line 12*/    l_eq_service_cd,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_gl_code,
    /*Line 13*/    l_port_account_number,null,null,'A',null,
    /*Line 14*/    null,null,null,null,null,
    /*Line 15*/    null,l_zone_id,:new.CREATED_BY, :new.CREATED_ON,
    /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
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
        /*Line 1*/     l_transaction_no_penalty,SYSDATE,l_vcn,l_vessel_no,l_vessel_name,NULL,:new.EQ_HIRE_ASSM_ID,nvl(:new.cfs_date,sysdate),
        /*Line 2*/     :NEW.CFS_NO,0,NULL,NULL,NULL,NULL,
        /*Line 3*/     NVL(:NEW.PENALTY_AMT,0), 0, 0, 0, 0, NVL(:NEW.PENALTY_AMT,0),
        /*Line 4*/     NULL,NULL,NULL,
        /*Line 5*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 6*/     NULL,NULL,NULL,
        /*Line 7*/     NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 8*/     NULL,NULL,NULL,
        /*Line 9*/     NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
        /*Line 10*/    NULL,NULL,NULL,
        /*Line 11*/    l_payment_mode,l_agent_category,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,nvl(l_sap_party_code,l_agent_cd),l_agent_customer_name,
        /*Line 12*/    l_eq_service_cd,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_penalty_gl_code,
        /*Line 13*/    l_port_account_number,null,null,'A',null,
        /*Line 14*/    null,null,null,null,null,
        /*Line 15*/    null,l_zone_id,:new.CREATED_BY, :new.CREATED_ON,
        /*Line 16*/    l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
        );
    END IF;

     -- Added on 29-Jul-2013   
    --Start
    select count(*) into l_addl_cnt from GN_END_ADDITIONAL_CFS_HIST
    where  cfs_no = :new.cfs_no;
        
    if l_addl_cnt = 0 then            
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




