CREATE OR REPLACE PROCEDURE "RPT_PO317_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_PO317_TEMP
  order by LINE_NO;
end ; 
/

