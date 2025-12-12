CREATE OR REPLACE PROCEDURE "RPT_VS114_PROC" (
P_RECORDSET     OUT     SYS_REFCURSOR,
p_start_dt      IN      VARCHAR2,
p_end_dt        IN      VARCHAR2,
p_zone_id       IN      VARCHAR2
)
is
begin

    OPEN P_RECORDSET FOR        
        select berth, avail,  round((occupency),2) occupency, 
        round(((round((occupency),2)/avail)*100),2) occupency_per,  
        max_loa, max_grt, max_nrt, max_dwt
        from
        (
        select berth, avail,  
        max(x.max_loa) max_loa,
        max(x.max_grt) max_grt,
        max(x.max_nrt) max_nrt,
        max(x.max_dwt) max_dwt,
        sum(max_date-min_date) occupency
        from 
        (
        select distinct loc.man_loc_cd berth, (to_date(p_end_dt,'dd-mm-rrrr') - to_date(p_start_dt,'dd-mm-rrrr'))+1 avail,
        max(vw.loa_meter) over(partition by a.to_location_cd,trunc(a.start_dt) order by trunc(a.start_dt)) max_loa,
        max(vw.grt_mt) over(partition by a.to_location_cd,trunc(a.start_dt) order by trunc(a.start_dt)) max_grt,
        max(vw.nrt_mt) over(partition by a.to_location_cd,trunc(a.start_dt) order by trunc(a.start_dt)) max_nrt,
        max(vw.dwt_mt) over(partition by a.to_location_cd,trunc(a.start_dt) order by trunc(a.start_dt)) max_dwt,
        --trunc(a.start_dt) dt, a.start_dt, a.end_date,
        min(a.start_dt) over(partition by a.to_location_cd,trunc(a.start_dt) order by a.start_dt) min_date,
        max(a.end_date) over(partition by a.to_location_cd,trunc(a.start_dt) order by a.end_date desc) max_date
         from table(vs_day_wise_berth_info) a, vs_vsinfo_vw vw, vs_mh_locmaster loc
        where a.vessel_no = vw.vessel_no
        and a.to_location_cd = loc.location_cd
        and a.start_dt between to_date(p_start_dt,'dd-mm-rrrr') and  to_date(p_end_dt,'dd-mm-rrrr')
        and nvl(vw.zone_id,'ZONE/1') = p_zone_id
        order by berth
        ) x
        group by berth, avail 
        ) y
        order by berth;         
end; 
/

