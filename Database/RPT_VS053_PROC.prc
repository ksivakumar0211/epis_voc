CREATE OR REPLACE PROCEDURE           "RPT_VS053_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date                 varchar2    default  null,
p_to_date                        varchar2    default  null
)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_VS053_TEMP
   where to_date(DATE_TIME,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
   ORDER BY VESEL_NO;
end; 
/

