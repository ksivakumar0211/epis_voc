CREATE OR REPLACE FORCE VIEW EPISVOC.VS_STAT_PRE_BERTHING_DETEN_VW
(PORT_NONPORT_AC, DTN_DESC, CARGO_CATEGORY, CARGO_CAT_DESC, VESSEL_NO, 
 VSL_NAME, CARGO_DESC, NRT_MT, GRT_MT, DWT_MT, 
 SAILED_DT, ANCHORAGE_DT, REG_DT, BERTH, FROM_TIME, 
 TO_TIME, DTN_TIME, DTN_TIME_IN_FORMAT)
AS 
Select 
( Select decode(dtnm.PORT_CONV_FLAG,'Y','Port Ac','N','Non Port Ac') from VS_M_DETENTION dtnm where dtnm.DTN_CD = dt.DTN_CD) as PORT_NONPORT_AC,
( Select dtnm.DTN_DETAIL from VS_M_DETENTION dtnm where dtnm.DTN_CD = dt.DTN_CD) as DTN_DESC,
lsheet.CARGO_CATEGORY, lsheet.cargo_cat_desc,
dh.VESSEL_NO, vw.MT_MV||' '||vw.VESSEL_NAME as VSL_NAME, 
lsheet.CARGO_DESC, vw.NRT_MT, vw.GRT_MT, vw.DWT_MT, vw.SAILED_DT, vw.ANCHORAGE_DT, vw.REG_DT,
(Select loc.MAN_LOC_CD 
from VS_TD_BERTH_ACTUAL ba, VS_MH_LOCMASTER loc 
where ba.LOC_CD_TO = loc.LOCATION_CD and ba.VESSEL_NO = dh.VESSEL_NO and ba.SHIFTING_SL_NO = 1) as BERTH,
to_char(dt.START_TIME,'dd-mm-rrrr hh24:mi') as FROM_TIME,
to_char(dt.END_TIME,'dd-mm-rrrr hh24:mi') as TO_TIME, 
(dt.END_TIME - dt.START_TIME)*24 as DTN_TIME,
to_hhmi(round((dt.END_TIME-dt.START_TIME)*24*60)) DTN_TIME_IN_FORMAT
   from 
VS_TH_DETENTION dh, VS_TD_DETENTION dt, VS_VSINFO_VW vw, VS_STAT_VSINFO_VSLCAT_VW lsheet
where dh.DTN_ID = dt.DTN_ID
and dh.VESSEL_NO = vw.VESSEL_NO
and vw.VESSEL_NO = lsheet.VESSEL_NO
and dh.VESSEL_NO = lsheet.VESSEL_NO
--and vw.SAILED_DT between to_date('01-01-2013','dd-mm-rrrr') and to_date('01-06-2013','dd-mm-rrrr')
--and dt.DTN_CD like '%?%'
order by PORT_NONPORT_AC, dt.DTN_CD, lsheet.CARGO_CATEGORY, dh.VESSEL_NO
/



