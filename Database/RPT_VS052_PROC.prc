CREATE OR REPLACE PROCEDURE "RPT_VS052_PROC" (
P_RECORDSET     OUT     SYS_REFCURSOR,
p_from_date             varchar2,
p_to_date               varchar2,
p_berth                 varchar2,
p_zone_id               varchar2
)
is
begin

    OPEN P_RECORDSET FOR
    select distinct  (a.loc_cd_to||'    '||initcap(mst.location_name)) berth, decode(b.status_foreign_coastal,'F','Foreign','C','Coastal') foreign_coastal, 
    to_char(a.hour_calc_st_dt,'rrrr/mm') berth_hire_month,
    b.vessel_no, inv.vessel_name, initcap(inv.agent_customer_name) agent_nm, 
    to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi') start_time, 
    to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi') end_time,
    b.grt_mt,a.berth_hire_hour, b.exchange_sl_no, 
    (select min(mvw.MOVEMENT_TYPE) from VS_BERTH_WISE_VSL_MOV_VW mvw where mvw.VESSEL_NO = b.vessel_no and mvw.BERTH_TO = a.loc_cd_to) service,
    a.rate,
         CASE 
         WHEN a.service_cd = 'S/9' then 
         case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then 
         nvl(a.basic_amt,'0') 
         else 
         ceil(nvl(a.basic_amt,'0')) 
         end 
         ELSE 
         case when nvl(a.levy_amt,'0') > 0 then 
         nvl((a.basic_amt - a.exmp_amt),'0') 
         else 
         ceil(nvl((a.basic_amt - a.exmp_amt),'0')) 
         end 
         END basic_amt, 
         a.dredging_levy, 
         CASE 
         WHEN a.service_cd = 'S/9' 
         THEN nvl(a.levy_amt,'0') 
         ELSE 0 
         END tanker_charge, 
         CASE 
         WHEN a.service_cd = 'S/9' 
         THEN nvl(a.exmp_amt,'0') 
         ELSE 0 
         END cranage_charges, 
         CASE 
         WHEN a.service_cd = 'S/9' 
         THEN 
         nvl(a.ousting_prio_chrg,'0') 
         ELSE 
         nvl(a.levy_amt,'0') 
         END addl_charges , (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, 
         a.gross_amt  
         FROM vs_td_bill_endr a, vs_th_bill_endr b, gn_th_invoice inv, vs_mh_locmaster mst
         WHERE a.bill_endr_no = b.bill_endr_no 
         and   a.bill_endr_no = inv.REF_ENDORSEMENT_NO
         and   b.BILL_ENDR_NO = inv.REF_ENDORSEMENT_NO
         and   mst.MAN_LOC_CD = a.LOC_CD_TO
         and b.BILL_ENDR_NO like '%BHE'
         and a.hour_calc_st_dt between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
         and nvl(b.ZONE_ID,'ZONE/1') = p_zone_id --Zone id
         and a.loc_cd_to = decode(p_berth,'All',a.loc_cd_to,p_berth) --Manual Berth Code 
         order by berth, foreign_coastal, berth_hire_month, b.vessel_no, agent_nm, start_time;         
end; 
/

