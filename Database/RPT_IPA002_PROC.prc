CREATE OR REPLACE PROCEDURE "RPT_IPA002_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin


--OPEN P_RECORDSET FOR
  --select * from IPA_ARR_RPT_TEMP
  --where TODATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');




 OPEN P_RECORDSET FOR
 select to_char(trunc(b.BERTHING_DATE),'dd/mm/yyyy') TODATE, 6 PORT_CODE, substr(a.vessel_no,2,1)||substr(a.vessel_no,-4) SHIP_NO,to_char(trunc(a.VESSEL_ALONG_BERTH_DT),'dd/mm/yyyy') ARR_DATE,
to_char(a.VESSEL_ALONG_BERTH_DT,'hh24:mi') ARR_TIME, to_char(trunc(a.PILOT_BOARD_DT),'dd/mm/yyyy') PILOT_DATE, to_char(a.PILOT_BOARD_DT,'hh24:mi') PILOT_TIME,
to_char(trunc(b.ANC_DIRECT_BERTH_DT),'dd/mm/yyyy') ANCHR_DATE, to_char(a.ANCH_WEIGH_DT,'hh24:mi') ANCHR_TIME, to_char(trunc(a.VESSEL_ALONG_BERTH_DT),'dd/mm/yyyy')BERTH_DATE,
to_char(a.VESSEL_ALONG_BERTH_DT,'hh24:mi') BERTH_TIME, (select MAN_LOC_CD from VS_MH_LOCMASTER x where x.LOCATION_CD=a.TO_LOCATION_CD) BERTH_CODE,PO_GET_IPA_INFO_FN('VS_M_PILOT','PILOT_CD','IPA_PILOT_CD', a.PILOT_CD) PILOT_CODE,PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD', get_tug(c.IW_PILOTAGE_CERTF_NO,1)) tug1,PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD', get_tug(c.IW_PILOTAGE_CERTF_NO,2)) tug2,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD', get_tug(c.IW_PILOTAGE_CERTF_NO,3)) tug3,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD', get_tug(c.IW_PILOTAGE_CERTF_NO,4)) tug4,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD', get_tug(c.IW_PILOTAGE_CERTF_NO,5)) tug5,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD', get_tug(c.IW_PILOTAGE_CERTF_NO,6)) tug6,a.DRAUGHT_AFT DRAFT_AFT,a.DRAUGHT_FWD DRAFT_FWD,'WK' BERTH_IDEN,a.DEL_FLAG DELETEDD
from VS_T_IW_PILOTAGE_CERTF a, vs_vsinfo_vw b, vs_td_iw_pilotage_certf c
where a.vessel_no = b.vessel_no
and a.IW_PILOTAGE_CERTF_NO = c.IW_PILOTAGE_CERTF_NO
and to_date(b.BERTHING_DATE,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr'); 

end ; 
/

