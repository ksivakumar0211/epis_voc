CREATE OR REPLACE PROCEDURE "RPT_SHIPS_HANDLED_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_year           varchar2 default null,
p_to_year             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_SHIPS_HANDLED_TEMP
  where PERIOD between p_from_year and p_to_year;

end ; 
/

