CREATE OR REPLACE TRIGGER EPISVOC.PO_T_GATEPASS_LICENSE_TGR AFTER INSERT ON EPISVOC.PO_T_GATEPASS_LICENSE_CR FOR EACH ROW
DECLARE
l_transaction_no                                            GN_TH_INVOICE.TRANSACTION_NO%type;
l_agent_customer_name                                    PO_MH_AGENT.AGENT_NM%type;
l_sap_party_code                                        PO_MH_AGENT.SAP_PARTY_CODE%type;
l_vessel_no                                                VS_VSINFO_VW.VESSEL_NO%type;
l_vessel_name                                            VS_VSINFO_VW.VESSEL_NAME%type;
l_vcn                                                    VS_VSINFO_VW.CALINV_VCN%type;
l_agent_account_type                                  PO_MD_AGENT_BANK.ACCOUNT_TYPE%type;
l_agent_account_number                                    PO_MD_AGENT_BANK.ACCOUNT_NUMBER%type;
l_agent_bank_name                                        PO_MD_AGENT_BANK.BANK_NAME%type;
l_agent_branch_name                                        PO_MD_AGENT_BANK.BRANCH_NAME%type;
l_agent_micr_code                                        PO_MD_AGENT_BANK.MICR_CODE%type;
l_port_account_type                                      PO_MD_AGENT_BANK.PORT_ACCOUNT_TYPE%type;
l_port_account_number                                    PO_MD_AGENT_BANK.PORT_ACCOUNT_NUMBER%type;
l_port_bank_name                                        PO_MD_AGENT_BANK.PORT_BANK_NAME%type;
l_port_branch_name                                        PO_MD_AGENT_BANK.PORT_BRANCH_NAME%type;
l_port_micr_code                                        PO_MD_AGENT_BANK.PORT_MICR_CODE%type;
l_ro_service_cd                                            TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_tot_assess_amt        number(14,5):=0;
l_only_service_tax      number(14,5):=0;
l_edu_cess_st           number(14,5):=0;
l_higher_edu_cess_st    number(14,5):=0;
l_only_service_tax_amt  number(14,5):=0;
l_ref_assess_edu_cess   number(14,5):=0;
l_ref_assess_h_edu_cess number(14,5):=0;
l_tds_pct               number(14,2):=0;
v_service_tax_amt       number(14,2):=0;
v_tds_amount            number(14,2):=0;
v_total_assess_amount   number(14,2):=0;
l_gl_code               varchar2(5);    

BEGIN

 IF :NEW.MODE_OF_PAYMENT = 'P' THEN
  select GN_INVOICE_NO_GEN_FUNC(to_date(nvl(:new.CFS_DATE,sysdate),'dd/mm/rrrr'),'TRN') into l_transaction_no
  from dual;

  begin
    select AGENT_NM,PARTY_CD into l_agent_customer_name,l_sap_party_code
    from PO_MH_AGENT
    where PARTY_CD = :new.AGENT_CD
    and DEL_FLAG = 'N';
    exception
      when no_data_found then
        l_agent_customer_name := null;
        l_sap_party_code := null;
  end;

--  begin
--    select distinct CALINV_VCN,VESSEL_NO,VESSEL_NAME into l_vcn,l_vessel_no,l_vessel_name
--    from VS_VSINFO_ENDR_VW
--    where VESSEL_NO = :new.VESSEL_NO;
--    exception
--      when no_data_found then
--        l_vcn := null;
--        l_vessel_no := null;
--        l_vessel_name := null;
--    end;

    begin
        select ACCOUNT_TYPE,ACCOUNT_NUMBER, BANK_NAME, BRANCH_NAME, MICR_CODE,
        PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME,  PORT_MICR_CODE
        into l_agent_account_type,l_agent_account_number, l_agent_bank_name, l_agent_branch_name, l_agent_micr_code,
        l_port_account_type,l_port_account_number, l_port_bank_name, l_port_branch_name, l_port_micr_code
        from PO_MD_AGENT_BANK
        where PARTY_CD = :new.AGENT_CD
        and AGENT_CATEGORY = 'CH'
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
    begin
     select pval into l_tds_pct
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.tdsVal';
     exception
     when no_data_found then
     l_higher_edu_cess_st := 0;
    end;

    l_tot_assess_amt:=ceil(:new.AMOUNT);
    l_only_service_tax_amt := (l_tot_assess_amt * (l_only_service_tax/100));
    l_only_service_tax_amt :=round(l_only_service_tax_amt);
    l_ref_assess_edu_cess   := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
    l_ref_assess_edu_cess   :=round(l_ref_assess_edu_cess);
    l_ref_assess_h_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
    l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess);


    if l_tot_assess_amt>0 then
    if l_only_service_tax_amt < 1 then
     l_only_service_tax_amt:=1;
    end if;
    if l_ref_assess_edu_cess < 1 then
    l_ref_assess_edu_cess:=1;
    end if;
    if l_ref_assess_h_edu_cess < 1 then
    l_ref_assess_h_edu_cess:=1;
    end if;
    end if;

    v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)),2);
    v_tds_amount      :=round((((l_tot_assess_amt+v_service_tax_amt) * l_tds_pct)/100),2);
    v_tds_amount:=round(v_tds_amount);
    --v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt)-(v_tds_amount);
    v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt);

   begin
    
    select GL_CODE
    into l_gl_code
    from PO_M_GATE_PASS_SOR_CR
    where RATE_ID=:new.PASSRATE_CODE;
    
   end;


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
    VALUES    --RO_T_RAIL_CHARGE_ASS
    (
    /*Line 1*/     l_transaction_no,sysdate,null,null,null,null,:new.CFS_NO, nvl(:new.CFS_DATE,sysdate),
    /*Line 2*/     :new.CFS_NO,0,null,null,null,null,
    /*Line 3*/     :new.AMOUNT,l_only_service_tax_amt,l_ref_assess_edu_cess,l_ref_assess_h_edu_cess,v_tds_amount, :new.TOT_AMOUNT,
    /*Line 4*/     null,null,null, /* to be done in after SIT  */
    /*Line 5*/     null,null,null,null,null,null,
    /*Line 6*/     null,null,null, /* to be done in after SIT  */
    /*Line 7*/     null,null,null,null,null,null,
    /*Line 8*/     null,null,null, /* to be done in after SIT  */
    /*Line 9*/     null,null,null,null,null,null,null,null,
    /*Line 10*/ null,null,null, /* to be done in after SIT  */
    /*Line 11*/ :new.MODE_OF_PAYMENT,'CH',l_sap_party_code,l_agent_customer_name,l_sap_party_code,l_agent_customer_name,
    /*Line 12*/ l_ro_service_cd,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_gl_code,
    /*Line 13*/ l_port_account_number,null,null,'A',null,
    /*Line 14*/ null,null,null,null,null,
    /*Line 15*/ null,:new.zone_id,:new.CREATED_BY, :new.CREATED_ON,
    /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
    );

 END IF;

END;
/




