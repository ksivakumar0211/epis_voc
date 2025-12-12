CREATE OR REPLACE PROCEDURE           "RPT_PO010_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
f_month                       varchar2 default null,
f_year                      varchar2 default null,
f_commodity_type             varchar2 )
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_PO010_TEMP
  where MONTH= f_month and YEAR=f_year and COMMODITY_TYPE = f_commodity_type
  ORDER BY SL_NO;

end ; 
/

