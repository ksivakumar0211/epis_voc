CREATE OR REPLACE PROCEDURE "RPT_PO230_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_fin_yr varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
    OPEN P_RECORDSET FOR
   select *
from RPT_PO230_TEMP where FIN_YEAR like p_fin_yr;

 end; 
/

