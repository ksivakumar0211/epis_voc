CREATE OR REPLACE PROCEDURE "RPT_PO052_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_FROM_DATE       varchar2 default null,
P_TO_DATE         varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_PO052_TEMP T
  where TO_DATE(T.BERTH_DATE,'DD-MM-RRRR') BETWEEN TO_DATE(P_FROM_DATE,'DD-MM-RRRR') 
  AND TO_DATE(P_TO_DATE,'DD-MM-RRRR');
 
end ; 
/

