CREATE OR REPLACE PROCEDURE "RPT_VS091_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null,
p_dtn_cd              varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
 Select ( Select dtnm.DTN_DETAIL from VS_M_DETENTION dtnm where dtnm.DTN_CD = dt.DTN_CD) as DTN_DESC,
dh.VESSEL_NO, vw.MT_MV||' '||initcap(vw.VESSEL_NAME) as VSL_NAME,
(Select loc.MAN_LOC_CD
from VS_TD_BERTH_ACTUAL ba, VS_MH_LOCMASTER loc
where ba.LOC_CD_TO = loc.LOCATION_CD and ba.VESSEL_NO = dh.VESSEL_NO and ba.SHIFTING_SL_NO = 1) as BERTH,
initcap(vw.CARGO_DESC) CARGO_DESC, to_char(dt.START_TIME,'dd-mm-rrrr hh24:mi') as FROM_TIME,
to_char(dt.END_TIME,'dd-mm-rrrr hh24:mi') as TO_TIME,
round((dt.END_TIME - dt.START_TIME)*24,0) as DTN_HOUR,mod((dt.END_TIME - dt.START_TIME)*24,1)*60 DTN_MINUTE
   from
VS_TH_DETENTION dh, VS_TD_DETENTION dt, VS_VSINFO_VW vw
where dh.DTN_ID = dt.DTN_ID
and dh.VESSEL_NO = vw.VESSEL_NO
and to_date(vw.SAILED_DT,'dd-mm-rrrr') between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
and dt.DTN_CD = decode(p_dtn_cd,'All',dt.DTN_CD,p_dtn_cd)
order by dt.DTN_CD, dh.VESSEL_NO;

end ; 
/

