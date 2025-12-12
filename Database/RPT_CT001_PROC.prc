CREATE OR REPLACE PROCEDURE           "RPT_CT001_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_start_year         number, 
p_end_year           number, 
p_sub_report_id      varchar2)
is
begin
 OPEN P_RECORDSET FOR 
  select * from RPT_CT001_TEMP
  where year_range between  p_start_year and p_end_year
  ORDER BY SUB_REPORT_ID desc,SRL_NO;
end ; 
/

