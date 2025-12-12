CREATE OR REPLACE PROCEDURE "RPT_CT005_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_to_year           varchar2 default null,
p_from_year             varchar2 default null
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_CT005_TEMP
   where to_date(YEAR,'RRRR') between to_date(p_from_year,'RRRR') and to_date(p_to_year,'RRRR')
  ORDER BY coastal_overseas DESC;
 
end; 
/

