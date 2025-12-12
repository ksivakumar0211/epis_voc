CREATE OR REPLACE PROCEDURE "RPT_VS005_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_to_year           varchar2 default null,
p_from_year         varchar2 default null
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_VS005_TEMP
  where to_date(YEAR,'YYYY') between to_date(p_from_year,'YYYY') and to_date(p_to_year,'YYYY');
 
end ; 
/

