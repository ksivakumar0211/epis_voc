CREATE OR REPLACE PROCEDURE "RPT_VS006_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null,
p_subreport_id           number)
is
begin
if p_subreport_id = 1 then
 OPEN P_RECORDSET FOR
 select * from RPT_VS006_TEMP_1 where to_date(T_YEAR,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and  to_date(p_to_date,'dd/mm/rrrr');
elsif p_subreport_id = 2 then
  OPEN P_RECORDSET FOR
  select * from RPT_VS006_TEMP_2 where to_date(T_YEAR,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and  to_date(p_to_date,'dd/mm/rrrr');
elsif p_subreport_id = 3 then
  OPEN P_RECORDSET FOR
  select * from RPT_VS006_TEMP_3 where to_date(T_YEAR,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and  to_date(p_to_date,'dd/mm/rrrr');
end if;
end; 
/

