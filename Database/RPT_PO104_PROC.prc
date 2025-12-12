CREATE OR REPLACE PROCEDURE "RPT_PO104_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
P_date          varchar2,
P_CATEGORY          varchar2,
P_PAYMENT_STATUS           varchar2,
--P_Type_of_payment    varchar2 
p_payment_mode    varchar2 
)
is
--Daily Collection Report
-- where clause modified on 23.05.2013 by prosenjit, as instructed by Subhabrata da. 
begin
 OPEN P_RECORDSET FOR 
select PAYMENT_MODE,BANK_NAME,CFS_NO,REF_CFS_DATE ,AGENT_NAME,INSTRUMENT_NO Payment_ref_no, 
INSTRUMENT_DATE Payment_date,GL_CODE,AMOUNT
from
GN_PAYMENT_STATUS_VW 
where
to_date(REF_CFS_DATE,'dd/mm/rrrr')=to_date(p_date,'dd/mm/rrrr') 
and CATEGORY=NVL(p_CATEGORY,CATEGORY) 
and PAYMENT_STATUS=NVL(p_PAYMENT_STATUS,PAYMENT_STATUS) 
and --Type_of_payment=NVL(p_Type_of_payment,Type_of_payment) 
PAYMENT_MODE=NVL(p_payment_mode,PAYMENT_MODE)
order by PAYMENT_MODE,BANK_NAME,REF_CFS_DATE ;
end ; 
/

