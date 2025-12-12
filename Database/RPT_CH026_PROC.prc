CREATE OR REPLACE PROCEDURE "RPT_CH026_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR)
--p_date               varchar2 default null,
--p_shift              varchar2 default null)
is

begin
OPEN P_RECORDSET FOR 
  select * from RPT_CH026_TEMP
  end; 
/

