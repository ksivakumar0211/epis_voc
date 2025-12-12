CREATE OR REPLACE PROCEDURE "RPT_VS044_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null
)
is
begin

 OPEN P_RECORDSET FOR
 select ROWNUM SL_NO,BANK_NAME BANK_CODE, substr(REF_CFS_NO,12,3) as SERVICE, (Select AGENT_NM 
 from PO_MH_AGENT where PARTY_CD = AGENT_CUSTOMER_ID) as AGENT_CODE,
 to_char(TRANSACTION_DT,'dd-mm-rrrr') TRANS_DATE, REF_CFS_NO CFS_NO,
 VESSEL_NO, REF_ASSESS_AMT AMOUNT
 from GN_TH_INVOICE
 where REF_ASSESSMENT_NO like '%VSL'
 and TYPE_OF_TRANSACTION ='A'
 and TRANSACTION_DT between to_date(p_from_date,'dd-mm-rrrr') and 
 to_date(p_to_date,'dd-mm-rrrr')
 order by BANK_NAME, SERVICE,TRANSACTION_DT,REF_CFS_NO,AMOUNT;
end; 
/

