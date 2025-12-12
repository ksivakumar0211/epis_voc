CREATE OR REPLACE PROCEDURE "RPT_PO028_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_yr           varchar2 default null,
p_to_yr             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
select * from RPT_PO028_TEMP 
where X_AXIS 
between p_from_yr And p_to_yr;

end ; 
/

