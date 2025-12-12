CREATE OR REPLACE PROCEDURE "RPT_CN022_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from RPT_CN022
  where SAILED_DATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

end ; 
/

