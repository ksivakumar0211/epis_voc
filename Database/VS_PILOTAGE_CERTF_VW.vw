CREATE OR REPLACE FORCE VIEW EPISVOC.VS_PILOTAGE_CERTF_VW
(VESSEL_NO, VS_NM, LOA, DRAFT, BERTH_CODE, 
 MOV_DT, TYPE_OF_MVT, PILOT_CD, PILOT, PILOT_BOARDING, 
 PILOT_DISEMBARK, COLD_MOVE_FLAG, DRAUGHT_FWD, DRAUGHT_AFT, PILOT_TYPE)
AS 
(
Select vs.VESSEL_NO, to_char(vs.MT_MV||' '|| initcap(vs.VESSEL_NAME)) as VS_NM, vs.LOA_METER as LOA, greatest(iw.DRAUGHT_FWD,iw.DRAUGHT_AFT)  as DRAFT, 
(select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where  loc.LOCATION_CD = iw.TO_LOCATION_CD) as BERTH_CODE, 
to_date(iw.PILOT_BOARD_DT, 'dd-mm-rrrr') as MOV_DT, 'Inward' as TYPE_OF_MVT,
iw.PILOT_CD,
(select to_char('Capt.'||' '||initcap(plt.PILOT_NM)) from VS_M_PILOT plt where  plt.PILOT_CD = iw.PILOT_CD) as PILOT, 
to_char(iw.PILOT_BOARD_DT, 'hh24:mi') as PILOT_BOARDING, 
to_char(iw.PILOT_WORK_COMPL_DT, 'hh24:mi')  as PILOT_DISEMBARK,
iw.COLD_MOVE_FLAG, iw.DRAUGHT_FWD, iw.DRAUGHT_AFT,
(select MAN_CODE from VS_M_PILOT plt where  plt.PILOT_CD = iw.PILOT_CD) as PILOT_TYPE
from VS_T_IW_PILOTAGE_CERTF iw, VS_VSINFO_RPTVW vs
where iw.VESSEL_NO = vs.VESSEL_NO
)
union
(
Select vs.VESSEL_NO, to_char(vs.MT_MV||' '|| initcap(vs.VESSEL_NAME)) as VS_NM, vs.LOA_METER as LOA, greatest(iw.DRAUGHT_FWD,iw.DRAUGHT_AFT) as DRAFT, 
(select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where  loc.LOCATION_CD = iw.TO_LOCATION_CD) as BERTH_CODE, 
to_date(iw.PILOT_BOARD_DT, 'dd-mm-rrrr') as MOV_DT, 'Shifting' as TYPE_OF_MVT,
iw.PILOT_CD,
(select to_char('Capt.'||' '||initcap(plt.PILOT_NM)) from VS_M_PILOT plt where  plt.PILOT_CD = iw.PILOT_CD) as PILOT, 
to_char(iw.PILOT_BOARD_DT, 'hh24:mi') as PILOT_BOARDING, 
to_char(iw.PILOT_WORK_COMPL_DT, 'hh24:mi')  as PILOT_DISEMBARK,
iw.COLD_MOVE_FLAG, iw.DRAUGHT_FWD, iw.DRAUGHT_AFT,
(select MAN_CODE from VS_M_PILOT plt where  plt.PILOT_CD = iw.PILOT_CD) as PILOT_TYPE
from VS_T_SHIFT_PILOTAGE_CERTF iw, VS_VSINFO_RPTVW vs
where iw.VESSEL_NO = vs.VESSEL_NO
)
union
(
Select vs.VESSEL_NO, to_char(vs.MT_MV||' '|| initcap(vs.VESSEL_NAME)) as VS_NM, vs.LOA_METER as LOA, greatest(iw.DRAUGHT_FWD,iw.DRAUGHT_AFT) as DRAFT, 
(select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where  loc.LOCATION_CD = iw.TO_LOCATION_CD) as BERTH_CODE, 
to_date(iw.PILOT_BOARD_DT, 'dd-mm-rrrr') as MOV_DT, 'Outward' as TYPE_OF_MVT,
iw.PILOT_CD,
(select to_char('Capt.'||' '||initcap(plt.PILOT_NM)) from VS_M_PILOT plt where  plt.PILOT_CD = iw.PILOT_CD) as PILOT, 
to_char(iw.PILOT_BOARD_DT, 'hh24:mi') as PILOT_BOARDING, 
to_char(iw.PILOT_DISEM_DT, 'hh24:mi')  as PILOT_DISEMBARK,
iw.COLD_MOVE_FLAG, iw.DRAUGHT_FWD, iw.DRAUGHT_AFT,
(select MAN_CODE from VS_M_PILOT plt where  plt.PILOT_CD = iw.PILOT_CD) as PILOT_TYPE
from VS_T_OW_PILOTAGE_CERTF iw, VS_VSINFO_RPTVW vs
where iw.VESSEL_NO = vs.VESSEL_NO
)
order by MOV_DT
/



