CREATE OR REPLACE PROCEDURE "RPT_PO229_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_rep_date varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
    OPEN P_RECORDSET FOR
   select *
from RPT_PO229_TEMP where STORAGE_YEAR like p_rep_date;

 end; 
/

