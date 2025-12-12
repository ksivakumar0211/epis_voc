CREATE OR REPLACE PROCEDURE "RPT_PO119_SERVICE_CARGO_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
select SERVICE,CFSNO,to_date(cfs_date,'dd/mm/rrrr hh:mi:ss PM') CFS_DATE,IA_EA,VESSEL_NO,CARGO,QUANTITY_IN_MT
from PO_CARGO_CHARGES_RPT_TEMP 
where to_date(to_date(cfs_date,'dd/mm/rrrr hh:mi:ss PM'),'dd/mm/rrrr') 
between to_date(to_date(p_from_date,'dd/mm/rrrr'),'dd/mm/rrrr') and to_date(to_date(p_to_date,'dd/mm/rrrr'),'dd/mm/rrrr');

end ; 
/

