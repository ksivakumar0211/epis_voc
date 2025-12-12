CREATE OR REPLACE PROCEDURE "RPT_PO314_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_period           varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_PO314_TEMP
  where period=p_period
  ORDER BY SL;
  end ; 
/

