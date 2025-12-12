CREATE OR REPLACE PROCEDURE "RPT_DATEWISE_TONN_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date varchar2,
p_to_date varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin

 OPEN P_RECORDSET FOR
  select 0
 from dual;

end; 
/

