CREATE OR REPLACE PROCEDURE "RPT_PO118_SERVICE_TAX_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
select CFSNO,to_date(cfs_date,'dd/mm/rrrr hh:mi:ss PM') CFS_DATE,IA_EA,RATE,ASSESSED_AMOUNT,ASSESSED_ST,ASSESSED_TOTAL,ENDORSEMENT_NO,
ENDORSED_WHARFAGE,ENDORSED_ST,ENDORSED_TOTAL,REFUND_NO,REFUND_WHARFAGE,REFUND_ST,REFUND_TOTAL
from PO_CARGO_CHARGES_RPT_TEMP 
where to_date(to_date(cfs_date,'dd/mm/rrrr hh:mi:ss PM'),'dd/mm/rrrr') 
between to_date(to_date(p_from_date,'dd/mm/rrrr'),'dd/mm/rrrr') and to_date(to_date(p_to_date,'dd/mm/rrrr'),'dd/mm/rrrr');

end ; 
/

