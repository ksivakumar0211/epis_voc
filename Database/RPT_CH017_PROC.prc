CREATE OR REPLACE PROCEDURE           "RPT_CH017_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
p_month          varchar2,
p_year           varchar2    )
is
begin
 OPEN P_RECORDSET FOR 
  select * from RPT_CH017_TEMP
  where  MONTH = p_month
  and YEAR = p_year
  ORDER BY SRL_NO;
end ; 
/

