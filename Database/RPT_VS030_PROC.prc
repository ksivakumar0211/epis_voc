CREATE OR REPLACE PROCEDURE           "RPT_VS030_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null             
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_VS030_TEMP
   where to_date(P_DATE,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
end; 
/

