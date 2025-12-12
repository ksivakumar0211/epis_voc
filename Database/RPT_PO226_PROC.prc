CREATE OR REPLACE PROCEDURE "RPT_PO226_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_as_on_year          varchar2  default null
)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_PO226_TEMP
  where CURRENT_YEAR = p_as_on_year ;
end ; 
/

