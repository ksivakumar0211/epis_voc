CREATE OR REPLACE PROCEDURE           "RPT_CH018_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
p_month          varchar2,
p_year           varchar2    )
is
begin
 OPEN P_RECORDSET FOR 
  select * from RPT_CH018_TEMP
  where  MONTH_NAME = p_month
  and YEAR_NO = p_year
  ORDER BY SRL_NO;
end ; 
/

