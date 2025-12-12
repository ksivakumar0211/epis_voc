CREATE OR REPLACE TRIGGER EPISVOC.PO_T_REMITTANCE_CR_TGR after insert ON EPISVOC.PO_T_REMITTANCE_CR FOR EACH ROW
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
l_ro_service_cd                                          TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_only_service_tax                                       TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_edu_cess_st                                            TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_higher_edu_cess_st                                     TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_amt                                                    EQ_TD_EQUIP_HIRE_ASS.AMT%type;
l_tot_service_tax_amt                                    EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_less_tds_amt                                           EQ_TD_EQUIP_HIRE_ASS.LESS_TDS_AMT%type;
l_total_amt                                              EQ_TD_EQUIP_HIRE_ASS.TOTAL_AMT%type;
l_only_service_tax_amt                                   EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_ref_assess_edu_cess                                    EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_ref_assess_h_edu_cess                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
l_cnfasc_doc_no                                          PO_TH_CNFASC_PCS.CNFASC_DOCUMENT_NUMBER%type;

cursor c1 is
select 
GL_CODE income_code,
sum(AMOUNT) AMOUNT,
sum(ST_AMOUNT) ST_AMOUNT,
sum(TOT_AMOUNT) tot_amt
from PO_T_GATEPASS_LICENSE_CR b,PO_M_GATE_PASS_SOR_CR c
where TRUNC(b.CFS_DATE)=TRUNC(:new.REMITTANCE_RUN_DATE)
and b.PASSRATE_CODE=c.RATE_ID
and b.LOCATION=:new.LOCATION
group by GL_CODE,b.LOCATION;


BEGIN
  


for i in c1
loop

select GN_INVOICE_NO_GEN_FUNC(to_date(nvl(:new.REMITTANCE_RUN_DATE,sysdate),'dd/mm/rrrr'),'TRN') into l_transaction_no
  from dual;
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
/*Line 1*/     l_transaction_no,sysdate,null,null,null,null,:new.REMITTANCE_RUN_DATE, nvl(:new.REMITTANCE_RUN_DATE,sysdate),
/*Line 2*/     :new.REMITTANCE_RUN_ID,0,null,null,null,null,
/*Line 3*/     i.AMOUNT,i.ST_AMOUNT,0,0,0, i.tot_amt,
/*Line 4*/     null,null,null, /* to be done in after SIT  */
/*Line 5*/     null,null,null,null,null,null,
/*Line 6*/     null,null,null, /* to be done in after SIT  */
/*Line 7*/     null,null,null,null,null,null,
/*Line 8*/     null,null,null, /* to be done in after SIT  */
/*Line 9*/     null,null,null,null,null,null,null,null,
/*Line 10*/ null,null,null, /* to be done in after SIT  */
/*Line 11*/ 'S','CH',null,null,null,null,
/*Line 12*/ l_ro_service_cd,null,null,null,null,null,i.income_code,
/*Line 13*/ null,null,null,'A',null,
/*Line 14*/ null,'Y',sysdate,sysdate,null,
/*Line 15*/ null,null,:new.CREATED_BY, :new.CREATED_ON,
/*Line 16*/ 'CH',null,null,null,null
);
end loop;

END;
/




