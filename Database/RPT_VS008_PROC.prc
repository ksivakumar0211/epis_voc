CREATE OR REPLACE PROCEDURE "RPT_VS008_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_year           varchar2 default null,
p_to_year             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_VS008_TEMP where T_YEAR between p_from_year and  p_to_year;

end ; 
/

