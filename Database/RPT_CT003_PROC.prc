CREATE OR REPLACE PROCEDURE           "RPT_CT003_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_start_year         number, 
p_end_year           number)
is
begin
 OPEN P_RECORDSET FOR 
  select * from RPT_CT003_TEMP
  where year_range between  p_start_year and p_end_year
  ORDER BY SRL_NO;
end ; 
/

