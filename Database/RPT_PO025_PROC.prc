CREATE OR REPLACE PROCEDURE           "RPT_PO025_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_PO025_TEMP
  where Trans_year between p_from_date and p_to_date
  ORDER BY SL_NO;
 
end ; 
/

