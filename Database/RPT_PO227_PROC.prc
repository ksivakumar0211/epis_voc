CREATE OR REPLACE PROCEDURE "RPT_PO227_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_as_on_date          varchar2  default null
)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_PO227_TEMP_1
  where to_Date(T_DATE,'dd-mm-rrrr') = to_Date(p_as_on_date,'dd-mm-rrrr') ;
end ; 
/

