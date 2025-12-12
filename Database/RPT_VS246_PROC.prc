CREATE OR REPLACE PROCEDURE "RPT_VS246_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_zone_id                IN          varchar2    default  null
)
is
begin

OPEN P_RECORDSET FOR
SELECT  DECODE (loc.cargo_category,
                 'B', 'Break Bulk',
                 'D', 'Dry Bulk',
                 'C', 'Container',
                 'L', 'Liquid Bulk'
                ) cargo_category,
vw.vessel_no, initcap(vw.vessel_name) vessel_nm,
to_char(vw.anc_direct_berth_dt,'dd-mm-rr hh24:mi') anchorage_dt,
to_char(vw.berthing_date ,'dd-mm-rr hh24:mi') berth_dt,
(select to_char(ac.actual_time_out,'dd-mm-rr hh24:mi') from vs_td_berth_actual ac
where ac.vessel_no = vw.vessel_no and ac.movement_type = 'O') vacated_dt,
to_char(vw.sailed_dt ,'dd-mm-rr hh24:mi') sailed_dt,
to_char(to_date(loc.imp_comm_dt,'dd-mm-rr hh24:mi'),'dd-mm-rr hh24:mi') imp_comm_dt,
to_char(to_date(loc.imp_comp_dt,'dd-mm-rr hh24:mi'),'dd-mm-rr hh24:mi')  imp_comp_dt,
to_char(to_date(loc.exp_comm_dt,'dd-mm-rr hh24:mi'),'dd-mm-rr hh24:mi')  exp_comm_dt,
to_char(to_date(loc.exp_comp_dt,'dd-mm-rr hh24:mi'),'dd-mm-rr hh24:mi')  exp_comp_dt,
initcap(loc.cargo_desc) cargo,
loc.ia_ea_flag,
loc.qty_mt
from
vs_stat_logsheet_car_cat_vw loc, vs_vsinfo_vw vw
where loc.vessel_no = vw.vessel_no
and vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
and nvl(vw.ZONE_ID,'ZONE/1') = p_zone_id
order by cargo_category, vw.vessel_no;
end; 
/

