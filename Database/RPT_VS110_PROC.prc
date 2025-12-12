CREATE OR REPLACE PROCEDURE "RPT_VS110_PROC" (
P_RECORDSET   OUT SYS_REFCURSOR,
p_from_date   IN  VARCHAR2,
p_to_date     IN  VARCHAR2,
p_report_type IN  VARCHAR2  
)
is
begin

 OPEN P_RECORDSET FOR
  select report_type,vessel_no, vessel_name, man_loc_cd,

work_completed_time, rediness_time,vessel_delay,

penal_hrs,vacated_time,port_delay

from

(

select 'All' report_type,vessel_no, vessel_name, man_loc_cd,

to_char(work_comp_time,'dd-mm-rrrr hh24:mi') work_completed_time,

to_char(rediness_time,'dd-mm-rrrr hh24:mi') rediness_time,

(rediness_time - work_comp_time)*24 vessel_delay,

(rediness_time - work_comp_time)*24 penal_hrs,

to_char(vacated_time,'dd-mm-rrrr hh24:mi') vacated_time,

(vacated_time - rediness_time)*24 port_delay

from

(

select certf.VESSEL_NO, certf.VESSEL_NAME, loc.MAN_LOC_CD,

(select max(PO_TH_LOGSHEET_TR.WORK_FINISH_TIME) from PO_TH_LOGSHEET_TR where vcn = vw.CALINV_VCN) work_comp_time,

certf.READINESS_TIME rediness_time,

certf.BERTH_VACATE_DT vacated_time

from VS_T_OW_PILOTAGE_CERTF certf, VS_T_SAIL_OUT vw, vs_mh_locmaster loc

where certf.VESSEL_NO = vw.VESSEL_NO

and certf.FROM_LOCATION_CD = loc.LOCATION_CD

and vw.SAILED_DATE between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')

order by certf.BERTH_VACATE_DT

)

union

select 'Port delay > 4 Hrs' report_type,vessel_no, vessel_name, man_loc_cd,

to_char(work_comp_time,'dd-mm-rrrr hh24:mi') work_completed_time,

to_char(rediness_time,'dd-mm-rrrr hh24:mi') rediness_time,

(rediness_time - work_comp_time)*24 vessel_delay,

(rediness_time - work_comp_time)*24 penal_hrs,

to_char(vacated_time,'dd-mm-rrrr hh24:mi') vacated_time,

(vacated_time - rediness_time)*24 port_delay

from

(

select certf.VESSEL_NO, certf.VESSEL_NAME, loc.MAN_LOC_CD,

(select max(PO_TH_LOGSHEET_TR.WORK_FINISH_TIME) from PO_TH_LOGSHEET_TR where vcn = vw.CALINV_VCN) work_comp_time,

certf.READINESS_TIME rediness_time,

certf.BERTH_VACATE_DT vacated_time

from VS_T_OW_PILOTAGE_CERTF certf, VS_T_SAIL_OUT vw, vs_mh_locmaster loc

where certf.VESSEL_NO = vw.VESSEL_NO

and certf.FROM_LOCATION_CD = loc.LOCATION_CD

and vw.SAILED_DATE between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')

order by certf.BERTH_VACATE_DT

)

where (vacated_time - rediness_time)*24 > 4

union

select 'Vessel Delay > 4 Hrs' report_type,vessel_no, vessel_name, man_loc_cd,

to_char(work_comp_time,'dd-mm-rrrr hh24:mi') work_completed_time,

to_char(rediness_time,'dd-mm-rrrr hh24:mi') rediness_time,

(rediness_time - work_comp_time)*24 vessel_delay,

(rediness_time - work_comp_time)*24 penal_hrs,

to_char(vacated_time,'dd-mm-rrrr hh24:mi') vacated_time,

(vacated_time - rediness_time)*24 port_delay

from

(

select certf.VESSEL_NO, certf.VESSEL_NAME, loc.MAN_LOC_CD,

(select max(PO_TH_LOGSHEET_TR.WORK_FINISH_TIME) from PO_TH_LOGSHEET_TR where vcn = vw.CALINV_VCN) work_comp_time,

certf.READINESS_TIME rediness_time,

certf.BERTH_VACATE_DT vacated_time

from VS_T_OW_PILOTAGE_CERTF certf, VS_T_SAIL_OUT vw, vs_mh_locmaster loc

where certf.VESSEL_NO = vw.VESSEL_NO

and certf.FROM_LOCATION_CD = loc.LOCATION_CD

and vw.SAILED_DATE between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')

order by certf.BERTH_VACATE_DT

)

where (rediness_time - work_comp_time)*24 > 4

)

where report_type = p_report_type;
end ; 
/

