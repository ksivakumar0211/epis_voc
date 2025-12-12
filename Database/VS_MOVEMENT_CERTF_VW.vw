CREATE OR REPLACE FORCE VIEW EPISVOC.VS_MOVEMENT_CERTF_VW
(SL, PILOT_CD, PILOT, MOV, LOA_METER, 
 MT_MV, VESSEL_NO, VESSEL_NAME, BERTH_FROM, BERTH_TO, 
 CERTF_TYPE, PILOT_BOARD_DT, OUT_TIME, IN_TIME, PILOT_WORK_COMPL_DT, 
 COLD_MOVE, DRAUGHT_TEN, DETEN_FROM_DT, DETEN_UPTO_DT, REF_VSL_NO, 
 REF_VESSEL_NAME, CREATED_ON, REMARKS, BOARD_DT)
AS 
Select to_char(iw.SHIFTING_SL_NO) as SL, iw.PILOT_CD, (Select plt.PILOT_NM from VS_M_PILOT plt where plt.PILOT_CD = iw.PILOT_CD) as PILOT, 'Inward' as MOV, vw.LOA_METER, vw.MT_MV, iw.VESSEL_NO, iw.VESSEL_NAME,
 (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = FROM_LOCATION_CD) as BERTH_FROM, 
 (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = TO_LOCATION_CD) as BERTH_TO, 
 decode(iw.CERTF_TYPE_FLAG,'N','Normal','D','Detention','C','Cancellation') as CERTF_TYPE, 
 to_char(iw.PILOT_BOARD_DT,'dd-mm-rrrr HH24:MI') as PILOT_BOARD_DT,
 to_char(iw.ANCH_WEIGH_DT,'dd-mm-rrrr HH24:MI') as OUT_TIME, to_char(iw.VESSEL_ALONG_BERTH_DT,'dd-mm-rrrr HH24:MI') as IN_TIME, 
 to_char(iw.PILOT_WORK_COMPL_DT,'dd-mm-rrrr HH24:MI') as PILOT_WORK_COMPL_DT, 
 decode(iw.COLD_MOVE_FLAG,'C','Yes',' ') as COLD_MOVE,
 case when greatest(iw.DRAUGHT_FWD,iw.DRAUGHT_AFT) >= 10.9 then 'Yes' else '' end as DRAUGHT_TEN,
 to_char(iw.DETEN_FROM_DT,'dd-mm-rrrr HH24:MI') as DETEN_FROM_DT, to_char(iw.DETEN_UPTO_DT,'dd-mm-rrrr HH24:MI') as DETEN_UPTO_DT, 
 (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO) as REF_VSL_NO, 
 (select to_char(endrvw.MT_MV ||' ' ||initcap(endrvw.VESSEL_NAME)) from VS_VSINFO_ENDR_VW endrvw where endrvw.VESSEL_NO =  
 (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO)) as REF_VESSEL_NAME  , 
 iw.CREATED_ON as CREATED_ON,
 initcap(iw.REMARKS) REMARKS, iw.PILOT_BOARD_DT  
 from VS_T_IW_PILOTAGE_CERTF iw, VS_VSINFO_VW vw
 where iw.VESSEL_NO = vw.VESSEL_NO 
 --where iw.VESSEL_NO = '+vesselNo+' 
 union 
 Select to_char(iw.SHIFTING_SL_NO) as SL, iw.PILOT_CD, (Select plt.PILOT_NM from VS_M_PILOT plt where plt.PILOT_CD = iw.PILOT_CD) as PILOT, 'Shifting' as MOV, vw.LOA_METER, vw.MT_MV, iw.VESSEL_NO,  iw.VESSEL_NAME,
 (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = FROM_LOCATION_CD) as BERTH_FROM, 
 (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = TO_LOCATION_CD) as BERTH_TO, 
 decode(iw.CERTF_TYPE_FLAG,'N','Normal','D','Detention','C','Cancellation') as CERTF_TYPE, 
 to_char(iw.PILOT_BOARD_DT,'dd-mm-rrrr HH24:MI') as PILOT_BOARD_DT,
 to_char(iw.VESSEL_VACATE_DT,'dd-mm-rrrr HH24:MI') as OUT_TIME, to_char(iw.VESSEL_SECURED_DT,'dd-mm-rrrr HH24:MI') as IN_TIME, 
 to_char(iw.PILOT_WORK_COMPL_DT,'dd-mm-rrrr HH24:MI') as PILOT_WORK_COMPL_DT, 
 decode(iw.COLD_MOVE_FLAG,'C','Yes',' ') as COLD_MOVE, 
 case when greatest(iw.DRAUGHT_FWD,iw.DRAUGHT_AFT) >= 10.9 then 'Yes' else '' end as DRAUGHT_TEN,
 to_char(iw.DETEN_FROM_DT,'dd-mm-rrrr HH24:MI') as DETEN_FROM_DT, to_char(iw.DETEN_UPTO_DT,'dd-mm-rrrr HH24:MI') DETEN_UPTO_DT,
 (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO) as REF_VSL_NO, 
 (select to_char(endrvw.MT_MV ||' ' ||initcap(endrvw.VESSEL_NAME)) from VS_VSINFO_ENDR_VW endrvw where endrvw.VESSEL_NO =  
 (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO)) as REF_VESSEL_NAME  , 
 iw.CREATED_ON as CREATED_ON,
 initcap(iw.REMARKS) REMARKS, iw.PILOT_BOARD_DT 
 from VS_T_SHIFT_PILOTAGE_CERTF iw, VS_VSINFO_VW vw 
 where iw.VESSEL_NO = vw.VESSEL_NO 
 --where iw.VESSEL_NO = '+vesselNo+'  
 union 
 Select to_char(iw.SHIFTING_SL_NO) as SL, iw.PILOT_CD, (Select plt.PILOT_NM from VS_M_PILOT plt where plt.PILOT_CD = iw.PILOT_CD) as PILOT, 'Outward'as MOV, vw.LOA_METER, vw.MT_MV,  iw.VESSEL_NO,  iw.VESSEL_NAME, 
 (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = FROM_LOCATION_CD) as BERTH_FROM, 
 (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = TO_LOCATION_CD) as BERTH_TO, 
 decode(iw.CERTF_TYPE_FLAG,'N','Normal','D','Detention','C','Cancellation') as CERTF_TYPE, 
 to_char(iw.PILOT_BOARD_DT,'dd-mm-rrrr HH24:MI') as PILOT_BOARD_DT,
 to_char(iw.BERTH_VACATE_DT,'dd-mm-rrrr HH24:MI') as OUT_TIME,to_char(ba.ACTUAL_TIME_IN,'dd-mm-rrrr HH24:MI') as IN_TIME, 
 to_char(iw.PILOT_DISEM_DT,'dd-mm-rrrr HH24:MI') as PILOT_WORK_COMPL_DT, 
 decode(iw.COLD_MOVE_FLAG,'C','Yes',' ') as COLD_MOVE, 
 case when greatest(iw.DRAUGHT_FWD,iw.DRAUGHT_AFT) >= 10.9 then 'Yes' else '' end as DRAUGHT_TEN,
 to_char(iw.DETEN_FROM_DT,'dd-mm-rrrr HH24:MI') as DETEN_FROM_DT, to_char(iw.DETEN_UPTO_DT,'dd-mm-rrrr HH24:MI') as DETEN_UPTO_DT ,
 (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO) as REF_VSL_NO, 
 (select to_char(endrvw.MT_MV ||' ' ||initcap(endrvw.VESSEL_NAME)) from VS_VSINFO_ENDR_VW endrvw where endrvw.VESSEL_NO =  
 (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO)) as REF_VESSEL_NAME  , 
 iw.CREATED_ON as CREATED_ON,
 initcap(iw.REMARKS) REMARKS, iw.PILOT_BOARD_DT 
 from VS_T_OW_PILOTAGE_CERTF iw, VS_TD_BERTH_ACTUAL ba, VS_VSINFO_VW vw 
 where iw.VESSEL_NO =ba.VESSEL_NO 
 and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO 
 and iw.VESSEL_NO = vw.VESSEL_NO 
 and ba.VESSEL_NO = vw.VESSEL_NO 
 and ba.MOVEMENT_TYPE ='O' 
-- and iw.VESSEL_NO = '+vesselNo+' 
 order by SL, BERTH_TO, CREATED_ON
/



