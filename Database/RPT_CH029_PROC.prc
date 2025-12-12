CREATE OR REPLACE PROCEDURE "RPT_CH029_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_CH029_TEMP t
  order by t.SL_NO;
  
end ; 
/

