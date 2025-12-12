CREATE OR REPLACE PROCEDURE           "RPT_CH013_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
p_date          varchar2)
is
begin
 OPEN P_RECORDSET FOR 
  select * from RPT_CH013_TEMP
  where REP_DATE = to_date(p_date,'DD-MM-RRRR') 
  ORDER BY SRL_NO;
end ; 
/

