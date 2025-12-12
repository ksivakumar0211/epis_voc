CREATE OR REPLACE PROCEDURE "RPT_CARGO_CHRGES_REFUND_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2,
p_to_date             varchar2
)
is
begin

 OPEN P_RECORDSET FOR
  select CFSNO,CFS_DATE,CARGO,REFUND_NO,REFUND_DATE,REFUND_QTY_MT,REFUND_QTY_UOM,REFUND_FOB,REFUND_WHARFAGE,REFUND_ST,REFUND_ED_CESS,REFUND_H_CESS,REFUND_TOTAL 
  from PO_CARGO_CHARGES_RPT_TEMP
  where to_date(to_date(REFUND_DATE,'dd/mm/rrrr hh:mi:ss PM'),'dd/mm/rrrr') 
  between to_date(to_date(p_from_date,'dd/mm/rrrr'),'dd/mm/rrrr') 
  and to_date(to_date(p_to_date,'dd/mm/rrrr'),'dd/mm/rrrr');

end ; 
/

