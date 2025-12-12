CREATE OR REPLACE PROCEDURE "RPT_PO221_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_year           varchar2 default null
)
is
begin

 OPEN P_RECORDSET FOR
  select a.FOREGN_COSTAL_SL_NO,a.FOREIGN_COASTAL,a.DESTINATION,
  nvl(a.DRY_BULK,0) DRY_BULK, nvl(a.break_bulk,0) break_bulk,
  nvl(a.LIQUID_BULK,0) LIQUID_BULK, nvl(a.CONTAINERS,0) CONTAINERS,
  nvl(a.OTHER_FIELDS,0) OTHER_FIELDS, a.FINANCIAL_YEAR
   from RPT_PO221_TEMP a
  where FINANCIAL_YEAR = p_year ;

end ; 
/

