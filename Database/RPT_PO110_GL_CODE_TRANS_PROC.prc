CREATE OR REPLACE PROCEDURE "RPT_PO110_GL_CODE_TRANS_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2,
p_to_date             varchar2,
p_gl_code             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  select * from PO_CARGO_CHARGES_RPT_TEMP
  where to_date(to_date(cfs_date,'dd/mm/rrrr hh:mi:ss PM'),'dd/mm/rrrr') 
  between to_date(to_date(p_from_date,'dd/mm/rrrr'),'dd/mm/rrrr') 
  and to_date(to_date(p_to_date,'dd/mm/rrrr'),'dd/mm/rrrr')
  and gl_code = p_gl_code;

end ; 
/

