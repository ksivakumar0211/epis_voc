CREATE OR REPLACE PROCEDURE "RPT_PO228_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_as_on_date          varchar2  default null
)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_PO228_TEMP
  where to_Date(T_YEAR,'dd-mm-rrrr') = to_Date(p_as_on_date,'dd-mm-rrrr') ;
end ; 
/

