CREATE OR REPLACE PROCEDURE "RPT_AVG_GANG_SHIFT_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_yr           varchar2 default null,
p_to_yr             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from AVG_GANG_SHIFT_OUTPUT_TEMP
  where YEAR between p_from_yr and p_to_yr ;

end ; 
/

