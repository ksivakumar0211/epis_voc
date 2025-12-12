CREATE OR REPLACE PROCEDURE "RPT_VS007_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_FROM_YEAR     VARCHAR2,
P_TO_YEAR       VARCHAR2,
p_zone_id       VARCHAR2
)
is
begin

 OPEN P_RECORDSET FOR
    select MAN_LOC_CD berth, xdate dt,null vessel_nm,null cargo,null berthing_date,null vacated_date,null cargo_qty,null occupied_hrs,
    ((TO_DATE(P_TO_YEAR,'DD/MM/RRRR') - TO_DATE(P_FROM_YEAR,'DD/MM/RRRR')) + 1) *24 calc_field,
    vs_datediff_in_hhmi_fn(TO_DATE(P_TO_YEAR, 'dd-mm-rrrr'),TO_DATE(P_FROM_YEAR,'dd-mm-rrrr')) tot_occupied_hrs
    from(select x.xdate,y.MAN_LOC_CD,y.LOCATION_NAME from (select xdate from (
        select LAST_DAY(ADD_MONTHS(TO_DATE(P_FROM_YEAR,'DD/MM/RRRR'),-1))+1 + rownum -1 xdate
        from all_objects a)where xdate BETWEEN TO_DATE (P_FROM_YEAR,'dd-mm-rrrr') AND TO_DATE (P_TO_YEAR, 'dd-mm-rrrr')) x,
    (select b.MAN_LOC_CD,b.LOCATION_NAME from VS_MH_LOCMASTER b where b.BERTH_FLAG = 'Y' and b.DEL_FLAG = 'N') y
    )
 where xdate BETWEEN TO_DATE (P_FROM_YEAR,'dd-mm-rrrr') AND TO_DATE (P_TO_YEAR, 'dd-mm-rrrr')and (xdate,MAN_LOC_CD) not in
 (SELECT DISTINCT TRUNC (a.start_dt) dt,loc.MAN_LOC_CD
  FROM TABLE (vs_day_wise_berth_info) a, vs_vsinfo_vw vw,vs_mh_locmaster loc,vs_logsheet_cargo_vw b
  WHERE a.vessel_no = vw.vessel_no
  AND vw.calinv_vcn = b.vcn
  and loc.DEL_FLAG = 'N'
  and a.to_location_cd = b.LOCATION
  and trunc(a.start_dt) = b.LOGSHEET_DATE
  AND a.to_location_cd = loc.location_cd
  AND a.start_dt BETWEEN TO_DATE (P_FROM_YEAR,'dd-mm-rrrr')
  AND TO_DATE (P_TO_YEAR, 'dd-mm-rrrr')
  AND NVL (vw.zone_id, 'ZONE/1') = p_zone_id
  )
  union
  SELECT DISTINCT loc.man_loc_cd berth,TRUNC (a.start_dt) dt,INITCAP (vw.vessel_name) vessel_nm,
  INITCAP (b.cargo_cd_desc) cargo,TO_CHAR (vw.berthing_date,'dd-mm-rrrr hh24:mi') berthing_date,
  (SELECT TO_CHAR (ac.actual_time_out,'dd-mm-rrrr hh24:mi')
  FROM vs_td_berth_actual ac WHERE ac.vessel_no = a.vessel_no
  AND ac.movement_type = 'O') vacated_date,b.qty_mt cargo_qty,vs_datediff_in_hhmi_fn (a.end_date, a.start_dt) occupied_hrs,
  ((TO_DATE(P_TO_YEAR,'DD/MM/RRRR') - TO_DATE(P_FROM_YEAR,'DD/MM/RRRR')) + 1) *24 calc_field,
  vs_datediff_in_hhmi_fn(TO_DATE(P_TO_YEAR, 'dd-mm-rrrr'),TO_DATE(P_FROM_YEAR,'dd-mm-rrrr')) tot_occupied_hrs
  FROM TABLE (vs_day_wise_berth_info) a, vs_vsinfo_vw vw,vs_mh_locmaster loc,vs_logsheet_cargo_vw b
  WHERE a.vessel_no = vw.vessel_no AND vw.calinv_vcn = b.vcn
  and loc.DEL_FLAG = 'N'
  and a.to_location_cd = b.LOCATION and trunc(a.start_dt) = b.LOGSHEET_DATE
  AND a.to_location_cd = loc.location_cd AND a.start_dt BETWEEN TO_DATE (P_FROM_YEAR,'dd-mm-rrrr')
  AND TO_DATE (P_TO_YEAR, 'dd-mm-rrrr')AND NVL (vw.zone_id, 'ZONE/1') = p_zone_id
  ORDER BY berth, dt, vessel_nm;



 /* select MAN_LOC_CD berth, xdate dt,null vessel_nm,null cargo,null berthing_date,null vacated_date,null cargo_qty,null occupied_hrs
from(select x.xdate,y.MAN_LOC_CD,y.LOCATION_NAME
from
(select xdate from
(
select LAST_DAY(ADD_MONTHS(TO_DATE(P_FROM_YEAR,'DD/MM/RRRR'),-1))+1 + rownum -1 xdate
from all_objects a
)
where xdate BETWEEN TO_DATE (P_FROM_YEAR,'dd-mm-rrrr') AND TO_DATE (P_TO_YEAR, 'dd-mm-rrrr')) x,
(select b.MAN_LOC_CD,b.LOCATION_NAME from VS_MH_LOCMASTER b where b.BERTH_FLAG = 'Y') y
)
where xdate BETWEEN TO_DATE (P_FROM_YEAR,'dd-mm-rrrr') AND TO_DATE (P_TO_YEAR, 'dd-mm-rrrr')
and (xdate,MAN_LOC_CD) not in
( SELECT DISTINCT TRUNC (a.start_dt) dt,loc.MAN_LOC_CD
FROM TABLE (vs_day_wise_berth_info) a,vs_vsinfo_vw vw,vs_mh_locmaster loc,vs_logsheet_cargo_vw b
WHERE a.vessel_no = vw.vessel_no
AND vw.calinv_vcn = b.vcn
and a.to_location_cd = b.LOCATION
and trunc(a.start_dt) = b.LOGSHEET_DATE
AND a.to_location_cd = loc.location_cd
AND a.start_dt BETWEEN TO_DATE (P_FROM_YEAR,'dd-mm-rrrr')
AND TO_DATE (P_TO_YEAR, 'dd-mm-rrrr')
AND NVL (vw.zone_id, 'ZONE/1') = p_zone_id
)union
SELECT DISTINCT loc.man_loc_cd berth,
TRUNC (a.start_dt) dt,INITCAP (vw.vessel_name) vessel_nm,INITCAP (b.cargo_cd_desc) cargo,
TO_CHAR (vw.berthing_date,'dd-mm-rrrr hh24:mi') berthing_date,
(SELECT TO_CHAR (ac.actual_time_out,'dd-mm-rrrr hh24:mi')
FROM vs_td_berth_actual ac
WHERE ac.vessel_no = a.vessel_no
AND ac.movement_type = 'O') vacated_date,
b.qty_mt cargo_qty,vs_datediff_in_hhmi_fn (a.end_date, a.start_dt) occupied_hrs
FROM TABLE (vs_day_wise_berth_info) a,vs_vsinfo_vw vw,vs_mh_locmaster loc,
vs_logsheet_cargo_vw b
WHERE a.vessel_no = vw.vessel_no
AND vw.calinv_vcn = b.vcn
and a.to_location_cd = b.LOCATION
and trunc(a.start_dt) = b.LOGSHEET_DATE
AND a.to_location_cd = loc.location_cd
AND a.start_dt BETWEEN TO_DATE (P_FROM_YEAR,
'dd-mm-rrrr')
AND TO_DATE (P_TO_YEAR, 'dd-mm-rrrr')
AND NVL (vw.zone_id, 'ZONE/1') = p_zone_id
ORDER BY berth, dt, vessel_nm;*/

end ; 
/

