CREATE OR REPLACE PROCEDURE "RPT_VS115_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_zone_id                 IN          varchar2

)
is
begin
OPEN P_RECORDSET FOR
select TO_CHAR(x.commence_dt,'DD/MM/RRRR HH24:MI') ltd_dt, x.vessel_nm, x.cargo_desc, x.cargo_tonnage,
x.arr_draft, x.ltd_qty,
(select sum(qty_mt) from vs_logsheet_cargo_vw logsh
where logsh.vcn = x.calinv_vcn and logsh.logsheet_date = trunc(x.commence_dt) and logsh.location !='loc/65'  ) berth_qty,
--round(x.ltd_qty/round(x.dt_diff),2) avg_output
case when round(x.dt_diff) < 1
then round(x.ltd_qty)
else round(x.ltd_qty/round(x.dt_diff),2) 
end avg_output
from
(
select a.commence_dt, vw.calinv_vcn, initcap(vw.vessel_name) vessel_nm, initcap(vw.cargo_desc) cargo_desc, vw.cargo_tonnage,
greatest(vw.draft_fwd, vw.draft_aft) arr_draft, sum(b.cargo_tonnage) ltd_qty, (a.completion_dt - a.commence_dt) dt_diff
from vs_th_service_lighterage a,vs_td_service_lighterage b, vs_vsinfo_vw vw
where a.vessel_no = b.vessel_no
and a.vessel_no = vw.vessel_no
and b.vessel_no = vw.vessel_no
and a.commence_dt between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date ,'dd-mm-rrrr')
and nvl(a.ZONE_ID,'ZONE/1') = p_zone_id
group by a.commence_dt, vw.calinv_vcn, vw.vessel_name, vw.cargo_desc, vw.cargo_tonnage,greatest(vw.draft_fwd, vw.draft_aft),(a.completion_dt - a.commence_dt)
) x
order by ltd_dt, vessel_nm,cargo_desc;

end; 
/

