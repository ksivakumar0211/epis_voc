CREATE OR REPLACE PROCEDURE "RPT_GN017_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_DATE     VARCHAR2
)
is
begin

 OPEN P_RECORDSET FOR
  select
  1 SET_NO      ,
  PARTY_NAME  ,
  BANK_NAME   ,
  TYPE        ,
  NUM         ,
  DT,
  VESSEL_NO   ,
  DOC_NO      ,
  AMOUNT      ,
  AMOUNT1     ,
  TDS,
  TOT_AMT,        
  GL_CODE
from (
  select
  1 SET_NO      ,
  PARTY_NAME  ,
  BANK_NAME   ,
  TYPE        ,
  NUM         ,
  DT          ,
  VESSEL_NO   ,
  DOC_NO      ,
  SUM(AMOUNT) AMOUNT  ,
  SUM(AMOUNT1) AMOUNT1 ,
  SUM(TDS) TDS,        
  SUM(TOT_AMT) TOT_AMT, 
  GL_CODE
from (   
select 1 set_no,AGENT_NAME PARTY_NAME,
BANK_NAME,
PAYMENT_MODE TYPE,
INSTRUMENT_NO NUM,
to_char(INSTRUMENT_DATE,'dd/mm/rrrr') DT,
VESSEL_NO VESSEL_NO,
CFS_NO DOC_NO,
REF_ASSESS_AMT AMOUNT,
REF_ASSESS_ST  AMOUNT1,
TDS,
AMOUNT TOT_AMT ,
GL_CODE        
from GN_PAYMENT_STATUS_VW a
where TO_DATE(REF_CFS_DATE,'DD-MM-RRRR')=  to_date(P_DATE,'DD-MM-RRRR')
and AGENT_NAME is not null
order by BANK_NAME,TO_DATE(REF_CFS_DATE,'DD-MM-RRRR'))
group by SET_NO      ,
  PARTY_NAME  ,
  BANK_NAME  ,
  TYPE        ,
  NUM         ,
  DT          ,
  VESSEL_NO   ,
  DOC_NO,
  GL_CODE
);

end ; 
/

