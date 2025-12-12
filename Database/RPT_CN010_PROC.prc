CREATE OR REPLACE PROCEDURE "RPT_CN010_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_date               varchar2 default null,
p_subreport_id  number)
is

begin

if p_subreport_id=1 then
OPEN P_RECORDSET FOR 
  select * from RPT_CN010_TEMP
  where TO_DATE(R_DATE,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
  ORDER BY SL_NO;

elsif p_subreport_id=2 then
OPEN P_RECORDSET FOR 
  select * from RPT_CN010_TEMP_1
  where TO_DATE(R_DATE,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
  ORDER BY SL_NO;

elsif p_subreport_id=3 then
OPEN P_RECORDSET FOR 
  select * from RPT_CN010_TEMP_2
  where TO_DATE(R_DATE,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
  ORDER BY SL_NO;

elsif p_subreport_id=4 then
OPEN P_RECORDSET FOR 
  select * from RPT_CN010_TEMP_3
  where TO_DATE(R_DATE,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
  ORDER BY SL_NO;  
end if;
  end; 
/

