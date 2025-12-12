CREATE OR REPLACE PROCEDURE "RPT_IPA007_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

-- OPEN P_RECORDSET FOR
--  select * from IPA_SHIFTING_TEMP
 -- where TO_DATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
 
 
 OPEN P_RECORDSET FOR
 select to_char(trunc(a.CREATED_ON),'dd/mm/yyyy') todate,6 port_code, substr(b.vessel_no,2,1)||substr(b.vessel_no,-4) SHIP_NO,b.vessel_name NAME_SHIP,
1 sno, to_char(trunc(a.PILOT_BOARD_DT),'dd/mm/yyyy') PB_DATE,to_char(a.PILOT_BOARD_DT,'hh24:mi') PB_TIME,
to_char(trunc(a.VESSEL_VACATE_DT),'dd/mm/yyyy') BV_DATE,to_char(a.VESSEL_VACATE_DT,'hh24:mi')BV_TIME,
(select MAN_LOC_CD from VS_MH_LOCMASTER x where x.LOCATION_CD=a.FROM_LOCATION_CD) BERTH_NO_V,to_char(trunc(a.VESSEL_SECURED_DT),'dd/mm/yyyy') B_DATE,to_char(a.VESSEL_SECURED_DT,'hh24:mi')B_TIME,
(select MAN_LOC_CD from VS_MH_LOCMASTER x where x.LOCATION_CD=a.TO_LOCATION_CD) BERTH_NO_B,to_char(trunc(a.PILOT_WORK_COMPL_DT),'dd/mm/yyyy') PD_DATE, to_char(a.PILOT_WORK_COMPL_DT,'hh24:mi')PD_time,
PO_GET_IPA_INFO_FN('VS_M_PILOT','PILOT_CD','IPA_PILOT_CD',a.PILOT_CD) PILOT_CODE,PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug2(c.SHIFT_PILOTAGE_CERTF_NO,1)) tug1,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug2(c.SHIFT_PILOTAGE_CERTF_NO,2)) tug2,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug2(c.SHIFT_PILOTAGE_CERTF_NO,3)) tug3,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug2(c.SHIFT_PILOTAGE_CERTF_NO,4)) tug4,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug2(c.SHIFT_PILOTAGE_CERTF_NO,5)) tug5,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug2(c.SHIFT_PILOTAGE_CERTF_NO,6)) tug6,a.REMARKS REAS_SHIFT,a.SHIFTING_SL_NO SHIFT_CODE,'N' DELETED
from VS_T_SHIFT_PILOTAGE_CERTF a, vs_vsinfo_vw b,VS_TD_SHIFT_PILOTAGE_CERTF c
where a.VESSEL_NO=b.VESSEL_NO and
a.SHIFT_PILOTAGE_CERTF_NO = c.SHIFT_PILOTAGE_CERTF_NO
and 
a.CREATED_ON between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

end ; 
/

