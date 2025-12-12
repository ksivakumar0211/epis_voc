CREATE OR REPLACE PROCEDURE "RPT_CH012_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_period           varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_CH012_TEMP
  where to_char(period,'mm/rrrr') =p_period
  ORDER BY SLNO;
  end ; 
/

