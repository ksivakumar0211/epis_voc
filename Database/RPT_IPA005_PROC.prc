CREATE OR REPLACE PROCEDURE "RPT_IPA005_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

-- OPEN P_RECORDSET FOR
--  select * from IPA_DEPART_TEMP
 -- where TO_DATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
 
 OPEN P_RECORDSET FOR
 select (select to_char(ACTUAL_TIME_OUT,'dd/mm/rrrr')
from vs_td_berth_actual
where movement_type='O'
and vessel_no=a.VESSEL_NO) TO_DATE, 6 port_code,  substr(b.vessel_no,2,1)||substr(b.vessel_no,-4) SHIP_NO,
to_char(trunc(a.PILOT_BOARD_DT),'dd/mm/yyyy')PB_DATE,to_char(PILOT_BOARD_DT,'hh24:mi')PB_time,
to_char(trunc(a.BERTH_VACATE_DT),'dd/mm/yyyy')BV_DATE, to_char(BERTH_VACATE_DT,'hh24:mi')BV_time,
(select MAN_LOC_CD from VS_MH_LOCMASTER x where x.LOCATION_CD=a.FROM_LOCATION_CD) BERTH_NO,to_char(trunc(a.PILOT_DISEM_DT),'dd/mm/yyyy') PD_DATE,to_char(PILOT_DISEM_DT,'hh24:mi')PD_time,
PO_GET_IPA_INFO_FN('VS_M_PILOT','PILOT_CD','IPA_PILOT_CD',a.PILOT_CD) PILOT_CODE,PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug1(c.OW_PILOTAGE_CERTF_NO ,1)) tug1,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug1(c.OW_PILOTAGE_CERTF_NO ,2)) tug2,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug1(c.OW_PILOTAGE_CERTF_NO ,3)) tug3,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug1(c.OW_PILOTAGE_CERTF_NO ,4)) tug4,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug1(c.OW_PILOTAGE_CERTF_NO ,5)) tug5,
PO_GET_IPA_INFO_FN('VS_M_TUG','TUG_CD','IPA_TUG_CD',get_tug1(c.OW_PILOTAGE_CERTF_NO ,6)) tug6,a.DRAUGHT_AFT DRAFT_AFT,a.DRAUGHT_FWD DRAFT_FWD,'N' DELETED
from VS_T_OW_PILOTAGE_CERTF a,vs_vsinfo_vw b,VS_TD_OW_PILOTAGE_CERTF c
where a.VESSEL_NO = b.VESSEL_NO    
and a.OW_PILOTAGE_CERTF_NO = c.OW_PILOTAGE_CERTF_NO 
and 
  (select to_date(ACTUAL_TIME_OUT,'dd/mm/rrrr')
from vs_td_berth_actual
where movement_type='O'
and vessel_no=a.VESSEL_NO) between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');    

end ; 
/

