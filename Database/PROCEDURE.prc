CREATE OR REPLACE EPISVOC.PROCEDURE           "PROCEDURE" RPT_CH012_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_period           varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_CH012_TEMP
  where period in to_date(p_period ,'dd/mm/rrrr')
  ORDER BY SLNO;

  end ;
/

