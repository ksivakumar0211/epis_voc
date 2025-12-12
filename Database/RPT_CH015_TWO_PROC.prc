CREATE OR REPLACE PROCEDURE           "RPT_CH015_TWO_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
p_report_date     varchar2)
is
begin
 OPEN P_RECORDSET FOR 
  select * from RPT_CH015_TEMP2
  where REPORT_DATE = to_date(p_report_date,'DD-MM-RRRR')  
  ORDER BY TYPE_OF_LEVY;
end ; 
/

