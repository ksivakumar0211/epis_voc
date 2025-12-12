CREATE OR REPLACE PROCEDURE           "RPT_VS029_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_date                  varchar2    default  null
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_VS029_TEMP
   where to_date(ST_DATE,'dd/mm/rrrr')=to_date(p_date,'dd/mm/rrrr');
end; 
/

