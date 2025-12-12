CREATE OR REPLACE FORCE VIEW EPISVOC.PO_VSL_CARGO_CATEGORY_VW
(VCN, CARGO_CATEGORY, QTY_MT)
AS 
select VCN,cargo_category,SUM(QTY_MT) QTY_MT
from(
select VCN,decode(SHIFT_CRANE_DERRIK,'P','L',decode(SLING_GRAB,'B','B','D','D','B')) cargo_category,nvl(QTY_MT,0) QTY_MT
   from PO_TH_LOGSHEET_TR a,
   PO_TD_LOGSHEET_CAR_TR b
   where  a.LOG_SHEET_NO= b.LOG_SHEET_NO
   union
   select VCN,'C' cargo_category,(IA_TOTAL+EA_TOTAL+RA_TOTAL) QTY_MT
   from PO_TH_LOGSHEET_TR a,
   PO_TD_LOGSHEET_CONT_SUMM_TR b
   where  a.LOG_SHEET_NO= b.LOG_SHEET_NO  
) group by VCN,cargo_category
/



