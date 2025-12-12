CREATE OR REPLACE PROCEDURE "RPT_VS113_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_zone_id                 IN          varchar2    ,
p_berth                 IN          varchar2

)
is
begin
OPEN P_RECORDSET FOR
Select berth, berth_hire_month, vessel_nm, vessel_no, service, start_time, end_time, draught_fwd, draught_aft,
berth_hire_hour, grt_mt, exchange_sl_no,
pilotage_rs,
case when exchange_sl_no !=0
then round(pilotage_rs/exchange_sl_no)
else 0
end pilotage_doller,
port_dues_rs,
case when exchange_sl_no !=0
then round(port_dues_rs/exchange_sl_no)
else 0
end port_dues_doller,
berth_hire_rs,
case when exchange_sl_no !=0
then round(berth_hire_rs/exchange_sl_no)
else 0
end berth_hire_doller,
(pilotage_rs+port_dues_rs+berth_hire_rs) total_rs,
case when exchange_sl_no !=0
then round((pilotage_rs+port_dues_rs+berth_hire_rs)/exchange_sl_no)
else 0
end total_doller
from
(select distinct  (a.loc_cd_to||'    '||initcap(mst.location_name)) berth,
to_char(a.hour_calc_st_dt,'Month,yyyy') berth_hire_month, initcap(inv.vessel_name) vessel_nm,
 b.vessel_no,
 (select min(mvw.movement_type) from vs_berth_wise_vsl_mov_vw mvw where mvw.vessel_no = b.vessel_no and mvw.berth_to = a.loc_cd_to) service,
 to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi') start_time,
 to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi') end_time,
 arr.draught_fwd, arr.draught_aft, a.berth_hire_hour, b.grt_mt, b.exchange_sl_no,
 (select sum(na.gross_amt - (na.service_tax + na.edu_cess + na.h_edu_cess)) from
 vs_td_bill_endr na, vs_th_bill_endr nb
 where na.bill_endr_no = nb.bill_endr_no
 and nb.BILL_ENDR_NO like '%PLE'
 and nb.vessel_no = b.vessel_no) pilotage_rs,
 (select sum(na.gross_amt - (na.service_tax + na.edu_cess + na.h_edu_cess)) from
 vs_td_bill_endr na, vs_th_bill_endr nb
 where na.bill_endr_no = nb.bill_endr_no
 and nb.BILL_ENDR_NO like '%PDE'
 and nb.vessel_no = b.vessel_no) port_dues_rs,
(a.gross_amt - (a.service_tax + a.edu_cess + a.h_edu_cess)) berth_hire_rs
         FROM vs_td_bill_endr a, vs_th_bill_endr b, gn_th_invoice inv,
         vs_mh_locmaster mst, VS_T_VESSEL_ARRIVAL arr
         WHERE a.bill_endr_no = b.bill_endr_no
         and   a.bill_endr_no = inv.REF_ENDORSEMENT_NO
         and   b.BILL_ENDR_NO = inv.REF_ENDORSEMENT_NO
         and   mst.MAN_LOC_CD = a.LOC_CD_TO
         and b.VESSEL_NO = arr.VESSEL_NO
         and inv.VESSEL_NO = arr.VESSEL_NO
         and b.BILL_ENDR_NO like '%BHE'
         and a.hour_calc_st_dt between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
         and nvl(b.ZONE_ID,'ZONE/1') = p_zone_id
         and a.loc_cd_to = decode(p_berth,'All',a.loc_cd_to,p_berth) --Manual Berth Code
         order by berth, berth_hire_month, b.vessel_no, start_time)
 order by berth, berth_hire_month, vessel_nm, vessel_no, service, start_time;


end; 
/

