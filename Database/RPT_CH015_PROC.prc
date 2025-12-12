CREATE OR REPLACE PROCEDURE           "RPT_CH015_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
p_report_date     varchar2)
is
begin
 OPEN P_RECORDSET FOR 
  select * from RPT_CH015_TEMP
  where REPORT_DATE = to_date(p_report_date,'DD-MM-RRRR')  
  ORDER BY SRL_NO;
end ; 
/

