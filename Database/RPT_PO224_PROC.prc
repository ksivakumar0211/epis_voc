CREATE OR REPLACE PROCEDURE "RPT_PO224_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_as_on_year          varchar2  default null
)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_PO224_TEMP
  where CURRENT_YEAR = p_as_on_year ;
end ; 
/

