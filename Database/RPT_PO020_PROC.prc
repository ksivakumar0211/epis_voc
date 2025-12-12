CREATE OR REPLACE PROCEDURE           "RPT_PO020_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2,
p_to_date             varchar2 )
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_PO020_TEMP
  where Trans_YEAR between p_from_date and p_to_date
  ORDER BY SL_NO;

end ; 
/

