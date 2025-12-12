CREATE OR REPLACE PROCEDURE           "RPT_CT004_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_year varchar2
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_CT004_TEMP
  where FIN_YEAR_CUR=p_year
  order by COUNTRY_PORT;
end ; 
/

