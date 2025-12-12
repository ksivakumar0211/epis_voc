CREATE OR REPLACE FORCE VIEW EPISVOC.VS_STAT_LOGSHEET_CAR_CAT_VW
(VESSEL_NO, VESSEL_TYPE, VCN, CARGO_CATEGORY, QTY_MT, 
 IMP_COMM_DT, IMP_COMP_DT, EXP_COMM_DT, EXP_COMP_DT, IA_EA_FLAG, 
 CARGO_DESC)
AS 
select vessel_no, VESSEL_TYPE, VCN,cargo_category,SUM(QTY_MT) QTY_MT,
NVL((select to_char(IMPORT_CARGO_COMMENCE_DATE,'dd/mm/rrrr hh24:mi')
from  
PO_T_VESSEL_COMPLITION_CR
where VESSEL_NO=a.VESSEL_NO),
to_char(min(a.WORK_COMMENCE_TIME),'dd/mm/rrrr hh24:mi')) as imp_comm_dt,
  NVL((select to_char(IMP_COMP_DATE,'dd/mm/rrrr hh24:mi')
from  
PO_T_VESSEL_COMPLITION_CR
where VESSEL_NO=a.VESSEL_NO),
to_char(max(a.WORK_FINISH_TIME),'dd/mm/rrrr hh24:mi')) as imp_comp_dt,
 NVL((select to_char(EXPORT_CARGO_COMMENCE_DATE,'dd/mm/rrrr hh24:mi')
from  
PO_T_VESSEL_COMPLITION_CR
where VESSEL_NO=a.VESSEL_NO),
to_char(min(a.WORK_COMMENCE_TIME),'dd/mm/rrrr hh24:mi')) as exp_comm_dt,
  NVL((select to_char(EXP_COMP_DATE,'dd/mm/rrrr hh24:mi')
from  
PO_T_VESSEL_COMPLITION_CR
where VESSEL_NO=a.VESSEL_NO),
to_char(max(a.WORK_FINISH_TIME),'dd/mm/rrrr hh24:mi')) as exp_comp_dt,
Nvl(SHIP_OPERATION_TYPE,'Both') IA_EA_FLAG,
NVL(CARGO_DESC,'General Cargo') CARGO_DESC
from(
select vw.vessel_no, vw.VESSEL_TYPE, VCN,decode(SHIFT_CRANE_DERRIK,'P','L',decode(SLING_GRAB,'B','B','D','D','B')) cargo_category,nvl(QTY_MT,0) QTY_MT,
WORK_FINISH_TIME,WORK_COMMENCE_TIME,Nvl(SHIP_OPERATION_TYPE,'Both') SHIP_OPERATION_TYPE,vw.CARGO_DESC
   from PO_TH_LOGSHEET_TR a,
   PO_TD_LOGSHEET_CAR_TR b, vs_vsinfo_vw vw
   where  a.LOG_SHEET_NO= b.LOG_SHEET_NO
   and vw.CALINV_VCN = a.VCN
   and a.LOG_SHEET_NO not in (select pas.LOG_SHEET_NO from PO_TD_LOGSHEET_PSNGR_TR pas)
  -- and nvl(a.ZONE_ID,'ZONE/1') ='ZONE/1'
   union
   select vw.vessel_no, vw.VESSEL_TYPE, VCN,'C' cargo_category,(IA_TOTAL+EA_TOTAL+(2*RA_TOTAL)) QTY_MT,
 WORK_FINISH_TIME,WORK_COMMENCE_TIME,SHIP_OPERATION_TYPE  ,'Container' CARGO_DESC
   from PO_TH_LOGSHEET_TR a,
   PO_TD_LOGSHEET_CONT_SUMM_TR b, vs_vsinfo_vw vw
   where  a.LOG_SHEET_NO= b.LOG_SHEET_NO  
   and vw.CALINV_VCN = a.VCN
   and a.LOG_SHEET_NO not in (select pas.LOG_SHEET_NO from PO_TD_LOGSHEET_PSNGR_TR pas)
  -- and nvl(a.ZONE_ID,'ZONE/1') ='ZONE/1'
) a 
group by vessel_no, VESSEL_TYPE, VCN,cargo_category,SHIP_OPERATION_TYPE,CARGO_DESC
/



