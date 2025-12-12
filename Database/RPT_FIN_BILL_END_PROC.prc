CREATE OR REPLACE PROCEDURE "RPT_FIN_BILL_END_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_vessel_no             IN          varchar2    default  null,
p_agent                 IN          varchar2    default  null
)
is
begin
 OPEN P_RECORDSET FOR
  select distinct SERV_TYPE,BILL_NO,BILL_DT,CFS_NO,0 REF_ASSESS_TOT_AMT,    EDI_NO,    REFUND_BILL_NO,
  REFUND_BILL_DT,    REFUND_EDI,    VESSEL_NO,    PARTY_CODE
  from
  (
  select 
  (select SERVICE_TYPE_DESC from vs_m_servicetype where SERVICE_TYPE_CD=
  (select SERVICE_TYPE_CD from VS_M_SERVICES s where s.SERVICE_CD=b.SERVICE_CODE)) SERV_TYPE,
  BILL_NO,  
  (select BILL_DT from GN_TH_BILL where TRANSACTION_NO=b.TRANSACTION_NO) BILL_DT,  
  REF_CFS_NO CFS_NO,REF_ASSESS_TOT_AMT ,   
  (select EDI_CODE from GN_T_EDI_MSG where REF_NO=REF_CFS_NO)EDI_NO,   
  REF_REFUND_NO REFUND_BILL_NO,
  REF_REFUND_DATE REFUND_BILL_DT,
  (select EDI_CODE from GN_T_EDI_MSG where REF_NO=REF_ENDORSEMENT_NO) REFUND_EDI,    
  VESSEL_NO,    
  AGENT_CUSTOMER_ID PARTY_CODE
  from     
  gn_th_invoice b
  where VESSEL_NO= p_vessel_no
  and AGENT_CUSTOMER_ID= p_agent
  )
  order by 1;
end; 
/

