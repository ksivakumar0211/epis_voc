CREATE OR REPLACE PROCEDURE "RPT_CH028_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_CH028_TEMP t
  order by t.SL_NO;
  
end ; 
/

