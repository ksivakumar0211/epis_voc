CREATE OR REPLACE PROCEDURE           "RPT_VS247_ABSTRACT_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_zone_id                IN          varchar2    default  null,
p_berth                    IN          varchar2    default  null,
p_foreign_coastal        IN          varchar2    default  null
)
is
begin

OPEN P_RECORDSET FOR
Select berth, berth_hire_month, count(vessel_no) no_of_vessel,sum(nvl(grt_mt,0)),
sum(pilotage) pilotage_tot,
sum(port_dues) port_dues_tot,
sum(berth_hire) berth_hire_tot,
(sum(pilotage)+sum(port_dues)+sum(berth_hire)) total,
(sum(pilotage_dl)+sum(port_dues_dl)+sum(berth_hire_dl)) total_dl,
(sum(pilotage)+sum(pilotage_dl)+sum(port_dues)+sum(port_dues_dl)+sum(berth_hire)+sum(berth_hire_dl)) gross_total
from
(
select distinct  (a.loc_cd_to||'    '||initcap(mst.location_name)) berth,
to_char(a.hour_calc_st_dt,'rrrr/mm') berth_hire_month, initcap(inv.vessel_name) vessel_nm,
 b.vessel_no,
 (select min(mvw.movement_type) from vs_berth_wise_vsl_mov_vw mvw where mvw.vessel_no = b.vessel_no and mvw.berth_to = a.loc_cd_to) service,
 to_char(a.hour_calc_st_dt,'dd-mm-rr hh24:mi') start_time,
 to_char(a.hour_calc_end_dt,'dd-mm-rr hh24:mi') end_time,
 arr.draught_fwd, arr.draught_aft, a.berth_hire_hour, b.grt_mt, b.exchange_sl_no,
 (select sum(na.gross_amt - na.dredging_levy - (na.service_tax + na.edu_cess + na.h_edu_cess)) from
 vs_td_bill_endr na, vs_th_bill_endr nb
 where na.bill_endr_no = nb.bill_endr_no
 and nb.BILL_ENDR_NO like '%PLE'
 and nb.vessel_no = b.vessel_no) pilotage,
  (select sum(na.dredging_levy) from
 vs_td_bill_endr na, vs_th_bill_endr nb
 where na.bill_endr_no = nb.bill_endr_no
 and nb.BILL_ENDR_NO like '%PLE'
 and nb.vessel_no = b.vessel_no) pilotage_dl,
 (select sum(na.gross_amt - na.dredging_levy  - (na.service_tax + na.edu_cess + na.h_edu_cess)) from
 vs_td_bill_endr na, vs_th_bill_endr nb
 where na.bill_endr_no = nb.bill_endr_no
 and nb.BILL_ENDR_NO like '%PDE'
 and nb.vessel_no = b.vessel_no) port_dues,
  (select sum( na.dredging_levy) from
 vs_td_bill_endr na, vs_th_bill_endr nb
 where na.bill_endr_no = nb.bill_endr_no
 and nb.BILL_ENDR_NO like '%PDE'
 and nb.vessel_no = b.vessel_no) port_dues_dl,
(a.gross_amt - a.dredging_levy - (a.service_tax + a.edu_cess + a.h_edu_cess)) berth_hire,
(a.dredging_levy) berth_hire_dl
         FROM vs_td_bill_endr a, vs_th_bill_endr b, gn_th_invoice inv,
         vs_mh_locmaster mst, VS_T_VESSEL_ARRIVAL arr
         WHERE a.bill_endr_no = b.bill_endr_no
         and   a.bill_endr_no = inv.REF_ENDORSEMENT_NO
         and   b.BILL_ENDR_NO = inv.REF_ENDORSEMENT_NO
         and   mst.MAN_LOC_CD = a.LOC_CD_TO
         and b.VESSEL_NO = arr.VESSEL_NO
         and inv.VESSEL_NO = arr.VESSEL_NO
         and b.BILL_ENDR_NO like '%BHE'
         and b.STATUS_FOREIGN_COASTAL = p_foreign_coastal
         and a.hour_calc_st_dt between to_date(p_from_date,'dd-mm-rr') and to_date(p_to_date,'dd-mm-rr')
         and nvl(b.ZONE_ID,'ZONE/1') = p_zone_id --Zone id
         and a.loc_cd_to = decode(p_berth,'All',a.loc_cd_to,p_berth) --Manual Berth Code
         order by berth, berth_hire_month, b.vessel_no, start_time
 )
 group by berth, berth_hire_month
 order by berth, berth_hire_month ;
end; 
/

