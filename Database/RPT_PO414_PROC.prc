CREATE OR REPLACE PROCEDURE "RPT_PO414_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

-- OPEN P_RECORDSET FOR
--  select * from RPT_PO414_TEMP where TDATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
--  order by decode(IMP_EXP, 'Import', 1, 2);
  
  OPEN P_RECORDSET FOR
  select VESSEL_NO,VESSEL_NAME,IMP_EXP,nvl(CARGONAME,' ') CARGONAME,GRT,BERTH_HR,sum(TONNAGE) TONNAGE,round(GRT/decode(sum(TONNAGE),0,1,sum(TONNAGE))) AVG_PRCL_SIZE,GRT AVG_GRT,TDATE
  from(
  select 
  a.VESSEL_NO VESSEL_NO,        
  a.VESSEL_NAME VESSEL_NAME,        
  IA_EA_FLAG IMP_EXP, 
  a.CARGO_DESC CARGONAME ,  
  GRT_MT GRT, 
  round((a.SAILED_DT-BERTHING_DATE)/24) BERTH_HR,
  ACTUAL_QTY_MT TONNAGE,
  0 AVG_PRCL_SIZE,
  0 AVG_GRT,   
  a.SAILED_DT TDATE     
  from GN_ASSESS_ENDR_BILL_VW a,vs_vsinfo_vw b
  where a.vessel_no=b.vessel_no
  and to_date(a.SAILED_DT,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
  )
  group by VESSEL_NO,VESSEL_NAME,IMP_EXP,CARGONAME,GRT,BERTH_HR,TDATE ;
  
  
end ; 
/

