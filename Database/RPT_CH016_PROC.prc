CREATE OR REPLACE PROCEDURE           "RPT_CH016_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
p_start_date        varchar2)
is
begin
 OPEN P_RECORDSET FOR 
  select * from RPT_CH016_TEMP
  where START_DATE = to_date(p_start_date,'DD-MM-RRRR') 
  ORDER BY SRL_NO;
end ; 
/

