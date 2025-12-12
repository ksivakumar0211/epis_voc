CREATE OR REPLACE TRIGGER EPISVOC."PO_TH_ASSESSMENT_TGR" AFTER UPDATE OF STATUS_FLAG ON EPISVOC.PO_TH_ASSESSMENT FOR EACH ROW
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
l_only_service_tax                                      TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_edu_cess_st                                          TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_higher_edu_cess_st                                  TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_amt                                                  EQ_TD_EQUIP_HIRE_ASS.AMT%type;
l_tot_service_tax_amt                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_less_tds_amt                                          EQ_TD_EQUIP_HIRE_ASS.LESS_TDS_AMT%type;
l_total_amt                                              EQ_TD_EQUIP_HIRE_ASS.TOTAL_AMT%type;
l_only_service_tax_amt                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_ref_assess_edu_cess                                   EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_ref_assess_h_edu_cess                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_cnfasc_doc_no                                         PO_TH_CNFASC_PCS.CNFASC_DOCUMENT_NUMBER%type;
l_transaction_no_penalty                                GN_TH_INVOICE.TRANSACTION_NO%type;
l_penalty_gl_code                                       VARCHAR2(4);
l_deposit_flag                                          VARCHAR2(4);
l_pay_status_flag                                       NUMBER:= 1;     

BEGIN
IF :new.REF_ASSESS_TOT_AMT IS NOT NULL THEN

IF :NEW.STATUS_FLAG = 'S' THEN
 IF :NEW.PAYMENT_MODE = 'P' THEN
  IF :NEW.CARGO_CONT_TYPE = 'CON' THEN
    SELECT PO_PROCESS_PKG.GEN_PO_CNFASC_NO() INTO l_cnfasc_doc_no FROM DUAL ;

  INSERT INTO PO_TH_CNFASC_PCS
  VALUES
  ( l_cnfasc_doc_no,
  0 ,
  'F',
  :new.VCN,
  :new.BILL_NO,
  :new.REF_ASSESSMENT_DATE,
  ADD_MONTHS(SYSDATE,12),
  'W' ,
  'INR',
  0 ,
  (select b.AGENT_CATEGORY from PO_MH_AGENT a, PO_MD_AGENT_BANK b
  where a.PARTY_CD=b.PARTY_CD and b.AGENT_CATEGORY='CH'
  and a.PARTY_CD=:new.BILL_TO_PARTY_ID ) ,
  (select substr(AGENT_NM,1,16) from PO_MH_AGENT where PARTY_CD=:new.BILL_TO_PARTY_ID ) ,
  (select substr(AGENT_NM,1,16) from PO_MH_AGENT where PARTY_CD=:new.BILL_TO_PARTY_ID ) ,
  (select substr(AGENT_NM,1,16) from PO_MH_AGENT where PARTY_CD=:new.BILL_TO_PARTY_ID ) ,
  :new.REF_ASSESS_AMT ,
  0 ,
  :new.REF_ASSESS_ST,
  :new.REF_ASSESS_EDU_CESS,
  :new.REF_ASSESS_H_EDU_CESS,
  0 ,
  :new.REF_ASSESS_AMT+:new.REF_ASSESS_ST+:new.REF_ASSESS_EDU_CESS+:new.REF_ASSESS_H_EDU_CESS,
  2.25,
  :new.REF_ASSESS_TDS,
  :new.REF_ASSESS_TOT_AMT,
  (select PORT_MICR_CODE from PO_MH_AGENT a, PO_MD_AGENT_BANK b
  where a.PARTY_CD=b.PARTY_CD
  and a.PARTY_CD=:new.BILL_TO_PARTY_ID and b.AGENT_CATEGORY='CH'),
  null ,
  (select PORT_ACCOUNT_NUMBER from PO_MH_AGENT a, PO_MD_AGENT_BANK b
  where a.PARTY_CD=b.PARTY_CD
  and a.PARTY_CD=:new.BILL_TO_PARTY_ID and b.AGENT_CATEGORY='CH'),
  (select ACCOUNT_NUMBER from PO_MH_AGENT a, PO_MD_AGENT_BANK b
  where a.PARTY_CD=b.PARTY_CD
  and a.PARTY_CD=:new.BILL_TO_PARTY_ID and b.AGENT_CATEGORY='CH'),
  null ,
  sysdate ,
  sysdate ,
  'S' ,
  'Y' ,
  'Y' ,
  :new.CREATED_BY,
  :new.CREATED_ON ,
  null,
  null ,
  :new.ZONE_ID,
  null,
  null
  );
 BEGIN
 INSERT INTO PO_TD_CNFASC_CARGO_PCS
 select
  REF_ASSESSMENT_DTL_NO CNFASC_CARGO_NUMBER,
  l_cnfasc_doc_no CNFASC_DOCUMENT_NUMBER,
  0 CNFASC_AMENDMENT_NUMBER,
  'F' RECORD_TYPE,
  REF_ASSESSMENT_DTL_NO RECORD_NUMBER,
  'W' SERVICE_TYPE,
  NULL SUB_SERVICE_TYPE,
  QUANTITY_WEIGHT QUANTITY_WEIGHT1,
  (SELECT UOM_DESC FROM VS_M_UOM WHERE UOM_CD=QUANTITY_UOM) UOM1,
  QTY_TONS QUANTITY_WEIGHT2,
  'MT' UOM2,
  FOB_CIF CARGO_VALUE_CIF_FOB,
  NULL NO_OF_PACKAGE,
  NULL TYPE_OF_PACKAGE,
  NULL WEIGHT_DEMURRAGE,
  NULL UOM_DEMURRAGE,
  NULL DATE_DEMURRAGE_PAID,
  ROUND((ASSESS_AMT/QTY_TONS),2) RATE,
  NULL VESSEL_DISCHARGE_COMPLETION,
  NULL GENERAL_LANDING_DATE,
  NULL LAST_FREE_DATE,
  ASSESS_AMT SERVICE_AMOUNT,
  0 REBATE_RATE,
  0 REBATE_TOT_AMOUNT,
  0 WHARFAGE_ENTRY_NO,
  ASSESS_AMT SERVICE_AMOUNT_AFTER_REBATE,
  CREATED_BY,
  CREATED_ON,
  MODIFIED_BY,
  MODIFIED_ON
  FROM
  PO_TD_ASSESSMENT
  WHERE REF_ASSESSMENT_NO=:new.REF_ASSESSMENT_NO
  and REF_CFS_NO=:new.REF_CFS_NO;
  EXCEPTION WHEN OTHERS THEN
  RAISE_APPLICATION_ERROR(-20000,SQLERRM);
  end;
  END IF;
 END IF;
  select GN_INVOICE_NO_GEN_FUNC(to_date(nvl(:new.REF_ASSESSMENT_DATE,sysdate),'dd/mm/rrrr'),'TRN') into l_transaction_no
  from dual;

  begin
    select AGENT_NM,PARTY_CD into l_agent_customer_name,l_sap_party_code
    from PO_MH_AGENT
    where PARTY_CD = :new.BILL_TO_PARTY_ID
    and DEL_FLAG = 'N';
    exception
      when no_data_found then
        l_agent_customer_name := null;
        l_sap_party_code := null;
  end;

  begin
    select distinct CALINV_VCN,VESSEL_NO,VESSEL_NAME into l_vcn,l_vessel_no,l_vessel_name
    from VS_VSINFO_ENDR_VW
    where VESSEL_NO = :new.VESSEL_NO;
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
        where PARTY_CD = :new.BILL_TO_PARTY_ID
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

 /*   begin
     select pval into l_ro_service_cd
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'ro.ass.serviceCd';
     exception
     when no_data_found then
     l_ro_service_cd := null;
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


    l_only_service_tax_amt := (:new.REF_ASSESS_AMT * (l_only_service_tax/100));
    l_ref_assess_edu_cess   := ((:new.REF_ASSESS_AMT * (l_only_service_tax/100)) * l_edu_cess_st)/100;
    l_ref_assess_h_edu_cess := ((:new.REF_ASSESS_AMT * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;

*/

l_pay_status_flag:=null;
/*
begin
  select DEPOSIT_FLAG
  into l_deposit_flag
  from PO_T_WHARFAGE_CHARGE_CR
  where REF_CFS_NO=:new.REF_CFS_NO;
exception when others then
 l_pay_status_flag:=null;
end;

if l_deposit_flag = 'Y' then
 l_pay_status_flag := 'Y'; 
end if;
*/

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
/*Line 1*/     l_transaction_no,sysdate,l_vcn,l_vessel_no,l_vessel_name,null,:new.REF_ASSESSMENT_NO, nvl(:new.REF_ASSESSMENT_DATE,sysdate),
/*Line 2*/     :new.REF_CFS_NO,0,null,null,null,null,
/*Line 3*/     :new.REF_ASSESS_AMT,:new.REF_ASSESS_ST,:new.ref_assess_edu_cess,:new.ref_assess_h_edu_cess,:new.REF_ASSESS_TDS, :new.REF_ASSESS_TOT_AMT,
/*Line 4*/     null,null,null, /* to be done in after SIT  */
/*Line 5*/     null,null,null,null,null,null,
/*Line 6*/     null,null,null, /* to be done in after SIT  */
/*Line 7*/     null,null,null,null,null,null,
/*Line 8*/     null,null,null, /* to be done in after SIT  */
/*Line 9*/     null,null,null,null,null,null,null,null,
/*Line 10*/ null,null,null, /* to be done in after SIT  */
/*Line 11*/ :new.PAYMENT_MODE,'CH',l_sap_party_code,l_agent_customer_name,l_sap_party_code,l_agent_customer_name,
/*Line 12*/ l_ro_service_cd,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,:new.GL_CODE,
/*Line 13*/ l_port_account_number,:new.REF_ASSESS_TOT_AMT-:new.REF_ASSESS_TDS,null,'A',null,
/*Line 14*/ null,l_pay_status_flag,null,null,null,
/*Line 15*/ null,:new.zone_id,:new.CREATED_BY, :new.CREATED_ON,
/*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
);


if nvl(:new.PENALITY_AMT,0) > 0 then

  SELECT SUBSTR(l_transaction_no,1,6)||LPAD((TO_NUMBER(SUBSTR(l_transaction_no,7,7)) + 1),7,'0000000')||'/TRN'
         INTO l_transaction_no_penalty
         FROM dual;
  
    BEGIN
     SELECT pval INTO l_penalty_gl_code
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'gn.penalty.glcode';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_penalty_gl_code := NULL;
  END;
  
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
/*Line 1*/     l_transaction_no_penalty,sysdate,l_vcn,l_vessel_no,l_vessel_name,null,:new.REF_ASSESSMENT_NO, nvl(:new.REF_ASSESSMENT_DATE,sysdate),
/*Line 2*/     :new.REF_CFS_NO,0,null,null,null,null,
/*Line 3*/     NVL(CEIL(:NEW.PENALITY_AMT),0),0,0,0,0, NVL(CEIL(:NEW.PENALITY_AMT),0),
/*Line 4*/     null,null,null, /* to be done in after SIT  */
/*Line 5*/     null,null,null,null,null,null,
/*Line 6*/     null,null,null, /* to be done in after SIT  */
/*Line 7*/     null,null,null,null,null,null,
/*Line 8*/     null,null,null, /* to be done in after SIT  */
/*Line 9*/     null,null,null,null,null,null,null,null,
/*Line 10*/ null,null,null, /* to be done in after SIT  */
/*Line 11*/ :new.PAYMENT_MODE,'CH',l_sap_party_code,l_agent_customer_name,l_sap_party_code,l_agent_customer_name,
/*Line 12*/ l_ro_service_cd,null,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_penalty_gl_code,
/*Line 13*/ l_port_account_number,:new.REF_ASSESS_TOT_AMT-:new.REF_ASSESS_TDS,null,'A',null,
/*Line 14*/ null,null,null,null,null,
/*Line 15*/ null,:new.zone_id,:new.CREATED_BY, :new.CREATED_ON,
/*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name, l_port_micr_code, l_port_account_type
);


end if;


END IF;
ELSE
 RAISE_APPLICATION_ERROR('-20000','Zero Value Assessment Cannot Be Generated');
END IF;

END;
/




