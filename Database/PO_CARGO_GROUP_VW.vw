CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CARGO_GROUP_VW
(DESCRIPT, SHORT_NAME)
AS 
select descript ,short_name  
from po_m_tabdet_pcs  
where tabtype='CC'
/



