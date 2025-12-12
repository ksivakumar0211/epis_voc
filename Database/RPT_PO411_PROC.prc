CREATE OR REPLACE PROCEDURE "RPT_PO411_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

-- OPEN P_RECORDSET FOR
--  select * from CARGOWISE_MT_CHRG_TEMP
--  where SAILING_DATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
  
  OPEN P_RECORDSET FOR
  select 
  nvl(a.CARGO_DESC,' ') CARGO      ,        
  a.VESSEL_NAME VESSEL_NAME,        
  a.VESSEL_NO VESSEL_NO  ,        
  GRT_MT GRT        ,        
  REF_ACTUAL_TOT_AMT BILL_AMOUNT,        
  a.SAILED_DT SAILING_DATE,       
  IA_EA_FLAG IE          ,       
  CONSIGNEE_EXPORTER CONSIGNEE   ,       
  ACTUAL_QTY_MT QTY         ,       
  FILED_QUANTITY_MT AMOUNT      ,       
  0 IE_TOTAL    ,       
  0 VESSEL_WISE_TOTAL,  
  0 CARGO_WISE_TOTAL   
  from GN_ASSESS_ENDR_BILL_VW a,vs_vsinfo_vw b
  where a.vessel_no=b.vessel_no
  and to_date(a.SAILED_DT,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
  

end; 
/

