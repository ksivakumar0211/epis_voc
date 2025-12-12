CREATE OR REPLACE PROCEDURE "RPT_VS250_ABSTRACT_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_zone_id                IN          varchar2    default  null,
p_foreign_coastal        IN          varchar2    default  null,
p_berth                    IN          varchar2    default  null
)
is
begin

OPEN P_RECORDSET FOR
select status_foreign_coastal,berth, service_month, count(vessel_no) no_of_vessel, sum(grt) tot_grt,
sum(pilotage) tot_pilotage, sum(port_dues) tot_port_dues, sum(berth_hire) tot_berth_hire,
sum(pilotage+port_dues+berth_hire) tot_service,
sum(pilotage_dl+port_dues_dl+berth_hire_dl) tot_dl,
sum(pilotage_st+port_dues_st+berth_hire_st) tot_st,
sum(gross_tot) gross_tot
from
(
select status_foreign_coastal,(berth||'    '||berth_desc) berth, service_month, vessel_nm, vessel_no, mov_service, berth_hours, grt,
sum(pilotage) pilotage, sum(pilotage_dl) pilotage_dl, sum(pilotage_st) pilotage_st,
sum(port_dues) as port_dues, sum(port_dues_dl) port_dues_dl, sum(port_dues_st) port_dues_st,
sum(berth_hire) berth_hire, sum(berth_hire_dl) berth_hire_dl, sum(berth_hire_st) berth_hire_st,
sum(port_dues+port_dues_dl+port_dues_st+pilotage+pilotage_dl+pilotage_st+berth_hire+berth_hire_dl+berth_hire_st) gross_tot
from
(
select x.status_foreign_coastal,x.berth, berth_desc, x.service_month,
 (select min(mvw.movement_type) from vs_berth_wise_vsl_mov_vw mvw where mvw.vessel_no = x.vessel_no and mvw.berth_to = x.berth) mov_service,
x.vessel_nm, x.vessel_no,
(select sum(td.BERTH_HIRE_HOUR) from VS_TH_BILL_ENDR th, VS_TD_BILL_ENDR td where th.BILL_ENDR_NO= td.BILL_ENDR_NO
and th.VESSEL_NO = x.vessel_no
and substr(td.BILL_ENDR_NO,-3) = 'BHE'
) berth_hours,
x.grt,
case when service = 'PLE' and gl_code in ('R421','R422','R425','R426')
then (tot_amt-tot_st)
else 0
end pilotage,
case when gl_code in ('R423','R424')
then (tot_amt-tot_st)
else 0
end pilotage_dl,
case when gl_code in ('R421','R422','R425','R426','R423','R424')
then tot_st
else 0
end pilotage_st,
case when gl_code in ('R481','R482','R485')
then (tot_amt-tot_st)
else 0
end port_dues,
case when gl_code in ('R483','R484')
then (tot_amt-tot_st)
else 0
end port_dues_dl,
case when gl_code in ('R481','R482','R485','R483','R484')
then tot_st
else 0
end port_dues_st,
case when gl_code in ('R441','R442','R445','R446','R252','R253')
then (tot_amt-tot_st)
else 0
end berth_hire,
case when gl_code in ('R443','R444','R447','R448')
then (tot_amt-tot_st)
else 0
end berth_hire_dl,
case when gl_code in ('R441','R442','R445','R446','R252','R253','R443','R444','R447','R448')
then tot_st
else 0
end berth_hire_st
from
(
select  vw.status_foreign_coastal,vw.berthing_berth_code berth, initcap(mst.location_name) berth_desc, to_char(vw.BERTHING_DATE,'rrrr/mm') service_month,
initcap(inv.vessel_name) vessel_nm, inv.vessel_no vessel_no, vw.grt_mt grt,
substr(inv.ref_endorsement_no ,-3) service, inv.gl_code gl_code,
sum(nvl(inv.ref_actual_tot_amt,0)) tot_amt,
sum(nvl(inv.ref_actual_st,0)+nvl(inv.ref_actual_edu_cess,0)+nvl(inv.ref_actual_h_edu_cess,0)) tot_st
from gn_th_invoice inv, vs_vsinfo_vw vw, vs_mh_locmaster mst
where inv.vessel_no = vw.vessel_no
and vw.berthing_berth_code = mst.man_loc_cd
and vw.berthing_date between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
and vw.status_foreign_coastal = decode(p_foreign_coastal,'All',vw.status_foreign_coastal,p_foreign_coastal) --All, F, C
and vw.berthing_berth_code = decode(p_berth,'All',vw.berthing_berth_code,p_berth) --Manual Berth Code
and nvl(inv.zone_id,'ZONE/1') = p_zone_id
and vw.cargo_desc  like '%COAL%'
and inv.agent_category = 'ST'
and substr(inv.ref_endorsement_no,-3) in ('PDE','PLE','BHE')
and inv.type_of_transaction = 'E'
and nvl(inv.payment_realised_flag,'Y') = 'Y'
group by vw.status_foreign_coastal,vw.berthing_berth_code, mst.location_name, to_char(vw.BERTHING_DATE,'rrrr/mm'), inv.vessel_no, inv.vessel_name,
vw.grt_mt,substr(inv.ref_endorsement_no,-3), inv.gl_code
order by berth, service_month, vessel_nm, vessel_no, grt, service, gl_code
)x
) y
group by status_foreign_coastal,berth, berth_desc, service_month, vessel_nm, vessel_no, mov_service, berth_hours, grt
order by status_foreign_coastal,berth, service_month, vessel_nm, vessel_no, mov_service, berth_hours, grt
)
group by status_foreign_coastal,berth, service_month
order by status_foreign_coastal,berth, service_month;
end; 
/

