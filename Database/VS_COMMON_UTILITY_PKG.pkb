CREATE OR REPLACE PACKAGE BODY "VS_COMMON_UTILITY_PKG" AS
/*******************************************************************************
 File name: VS_COMMON_UTILITY_PKG.pkb
 Description: this file contains Vessel module related procedure and function definations
 Version log
Version date(mm/dd/yyyy) developer cr#/release description
------- --------------- -------- ----------- -------------
1.0 27-Oct-2012 Subhabrata Development Initial Creation
*******************************************************************************/
-- global declaration AS
procedure prc_pilot_act_deten_insert--DURING PILOT CERTIFICATION ACTUAL AND DETENTION RECORDS MODIFICATION
(
p_calinv_vcn varchar2,
p_pilot_board_dt varchar2,
p_deten_from_dt varchar2 default null,
p_deten_upto_dt varchar2 default null,
p_created_by varchar2
)
is
f_deten_from_dt date ;
f_deten_upto_dt date ;
--ex_plan_not_found exception;
--l_plan_count number:=0;
--l_actual_count number:=0;
--l_actual_hdr_count number:=0;
l_den_hdr_cnt number:=0;
l_dtn_id varchar2(20);
l_slno number:=0;
l_actual_service_ID varchar2(20);
l_serv_req_id vs_td_service_plan.serv_req_id%type;
begin
NULL;
/*select count(*) into l_actual_count
 from vs_td_service_plan p
 where serv_req_id like '%PLT'
 and CALINV_VCN=f_calinv_vcn 
 and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date
 and serv_req_amendment_no = (select max(serv_req_amendment_no) from vs_td_service_plan
 where serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date)
 and (serv_req_id,serv_req_amendment_no) in (select serv_req_id,serv_req_amendment_no from vs_td_service_actual where serv_req_id =p.SERV_REQ_ID and CALINV_VCN=f_calinv_vcn );
 po_error_trap('f_pilot_board_dt '||f_pilot_board_dt||' f_calinv_vcn '||f_calinv_vcn||'p_deten_from_dt '||p_deten_from_dt||'p_deten_to_dt '||p_deten_upto_dt);
 
 if l_actual_count = 0 then
 select count(*) into l_plan_count
 from vs_td_service_plan p
 where serv_req_id like '%PLT'
 and CALINV_VCN=f_calinv_vcn 
 and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date
 and serv_req_amendment_no = (select max(serv_req_amendment_no) from vs_td_service_plan
 where serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date);
 --and (serv_req_id,serv_req_amendment_no) not in (select serv_req_id,serv_req_amendment_no from vs_td_service_actual where serv_req_id =p.SERV_REQ_ID and CALINV_VCN=f_calinv_vcn );
 
 
 if l_plan_count = 0 then
 raise ex_plan_not_found;
 else
 select count(*) into l_actual_hdr_count
 from vs_th_service_actual
 where calinv_vcn=f_calinv_vcn;
 if l_actual_hdr_count =0 then
 insert into --ACTUAL HEADER RECORD INSERT
 vs_th_service_actual
 select
 calinv_vcn,
 vessel_no,
 vsl_type_cd,
 asst_sl,
 re_asst_sl,
 f_created_by,
 sysdate,
 null,
 null,
 zone_id
 from vs_th_service_plan
 where calinv_vcn=f_calinv_vcn;
 end if;
 
 l_actual_service_ID:=func_gen_actual_serv_id('PLT');
 
 insert into vs_td_service_actual --ACTUAL DETAILS RECORD INSERT
 select
 calinv_vcn,
 l_actual_service_ID ,
 to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi'),
 party_cd,
 serv_req_id,
 serv_req_amendment_no,
 service_cd,
 status_foreign_coastal,
 ref_serv_req_id,
 total_qty,
 uom_cd,
 status_flag,
 null bill_endr_no,
 null bill_endr_dt,
 del_flag,
 rate_cd,
 no_of_tug_barge,
 port_conv_flag,
 loc_cat_cd1,
 loc_cat_cd2,
 location_cd1,
 location_cd2,
 remarks,
 cold_move_flag,
 berth_type_flag,
 port_premisis_flag,
 owned_by_port_flag,
 ballast_reship_unship_flag,
 cargo_tonnage,
 deck_cargo_tonnage,
 last_visit_dt,
 towage_flag,
 wharf_crane_avl_flag,
 nw_period_hday_flag,
 priority_vessel_no,
 null not_utilized_flag,
 f_created_by,
 sysdate,
 null,
 null,
 start_date,
 end_date,
 more_than_10ton_flag,
 harbour_type,
 null idel_from_period,
 null idel_to_period
 from vs_td_service_plan
 where serv_req_id like '%PLT'
 and CALINV_VCN=f_calinv_vcn 
 and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date
 and serv_req_amendment_no = (select max(serv_req_amendment_no) from vs_td_service_plan
 where serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date);
 end if;
 end if;
 begin
 select p.serv_req_id into l_serv_req_id
 from vs_td_service_plan p
 where p.serv_req_id like '%PLT'
 and p.CALINV_VCN=p_calinv_vcn 
 and p.SERV_REQ_AMENDMENT_NO =
 (SELECT MAX(C.SERV_REQ_AMENDMENT_NO) FROM VS_TD_SERVICE_PLAN C 
 WHERE C.SERV_REQ_ID = p.serv_req_id AND C.CALINV_VCN =p.CALINV_VCN)
 and rownum = 1;
 exception
 when no_data_found then
 raise_application_error(-20000,'Planning not found for this service ..do the plan before this entry');
 end;
 
 
 if p_deten_from_dt is not null and p_deten_upto_dt is not null then
 f_deten_from_dt :=to_date(p_deten_from_dt,'DD-MM-RRRR HH24:MI') ;
 f_deten_upto_dt :=to_date(p_deten_upto_dt,'DD-MM-RRRR HH24:MI') ;
 
 select count(*)
 into l_den_hdr_cnt
 from vs_th_detention
 where (vessel_no,party_code) in (select vessel_no,party_code
 from vs_th_service_plan h,vs_td_service_plan d
 where 
 h.calinv_vcn=d.calinv_vcn
 and d.CALINV_VCN=p_calinv_vcn 
 and d.serv_req_id = l_serv_req_id
 and d.SERV_REQ_AMENDMENT_NO =
 (SELECT MAX(C.SERV_REQ_AMENDMENT_NO) FROM VS_TD_SERVICE_PLAN C 
 WHERE C.SERV_REQ_ID = d.serv_req_id AND C.CALINV_VCN =d.CALINV_VCN));
 h.calinv_vcn=d.calinv_vcn
 and h.calinv_vcn=f_calinv_vcn
 and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date
 and serv_req_amendment_no = (select max(serv_req_amendment_no) from vs_td_service_plan
 where serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date)) ;

 
 if l_den_hdr_cnt = 0 then
 begin
 select 'DND/'||lpad(to_char(max(to_number(substr(dtn_id,5,6))+1)),6,'0')
 into l_dtn_id
 from
 vs_th_detention;
 exception when others
 then
 l_dtn_id:='DND/000001';
 end;
 insert into vs_th_detention ---DETENTION HEADER RECORD INSERT
 select
 l_dtn_id,
 vessel_no,
 d.party_cd,
 (f_deten_upto_dt-f_deten_from_dt)*24,
 'N',
 zone_id,
 p_created_by,
 sysdate,
 null,
 null
 from vs_th_service_plan h,vs_td_service_plan d
 where h.calinv_vcn=d.calinv_vcn
 and d.CALINV_VCN=p_calinv_vcn 
 and d.serv_req_id = l_serv_req_id
 and d.SERV_REQ_AMENDMENT_NO =
 (SELECT MAX(C.SERV_REQ_AMENDMENT_NO) FROM VS_TD_SERVICE_PLAN C 
 WHERE C.SERV_REQ_ID = d.serv_req_id AND C.CALINV_VCN =d.CALINV_VCN);
 
 and h.calinv_vcn=f_calinv_vcn and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date
 and serv_req_amendment_no = (select max(serv_req_amendment_no) from vs_td_service_plan
 where serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date);

 insert into
 vs_td_detention ---DETENTION DETAILS RECORD INSERT
 select
 l_dtn_id,
 1,
 (select min(dtn_cd) from vs_m_detention where service_cd= 'S/11'),
 f_deten_from_dt,
 f_deten_upto_dt,
 'N' ,
 p_created_by,
 sysdate,
 null,
 null,
 d.serv_req_id,
 d.serv_req_amendment_no,
 null
 from vs_td_service_plan d
 where 
 d.CALINV_VCN=p_calinv_vcn 
 and d.serv_req_id = l_serv_req_id
 and d.SERV_REQ_AMENDMENT_NO =
 (SELECT MAX(C.SERV_REQ_AMENDMENT_NO) FROM VS_TD_SERVICE_PLAN C 
 WHERE C.SERV_REQ_ID = d.serv_req_id AND C.CALINV_VCN =d.CALINV_VCN);
 
 serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn
 and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date
 and serv_req_amendment_no = (select max(serv_req_amendment_no) from vs_td_service_plan
 where serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date);
 else
 select dtn_id
 into l_dtn_id
 from vs_th_detention
 where vessel_no = (select distinct vessel_no from vs_th_service_plan h where h.calinv_vcn=p_calinv_vcn);

 select max(sl_no)+1
 into l_slno
 from vs_td_detention
 where dtn_id=l_dtn_id;

 insert into ---DETENTION DETAILS RECORD INSERT
 vs_td_detention
 select
 l_dtn_id,
 l_slno,
 (select min(dtn_cd) from vs_m_detention where service_cd= 'S/11'),
 f_deten_from_dt,
 f_deten_upto_dt,
 'N' ,
 p_created_by,
 sysdate,
 null,
 null,
 d.serv_req_id,
 d.serv_req_amendment_no,
 null
 from vs_td_service_plan d
 where 
 d.CALINV_VCN=p_calinv_vcn 
 and d.serv_req_id = l_serv_req_id
 and d.SERV_REQ_AMENDMENT_NO =
 (SELECT MAX(C.SERV_REQ_AMENDMENT_NO) FROM VS_TD_SERVICE_PLAN C 
 WHERE C.SERV_REQ_ID = d.serv_req_id AND C.CALINV_VCN =d.CALINV_VCN);
 
 serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn
 and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date
 and serv_req_amendment_no = (select max(serv_req_amendment_no) from vs_td_service_plan
 where serv_req_id like '%PLT' and CALINV_VCN=f_calinv_vcn and to_date(f_pilot_board_dt,'dd/mm/rrrr hh24:mi') between start_date and end_date);
 
 update vs_th_detention ---DETENTION HEADER RECORD TOTAL DETENTION TIME UPDATE
 set total_dtn_time=nvl(total_dtn_time,0)+(f_deten_upto_dt-f_deten_from_dt)*24
 where vessel_no = (select distinct vessel_no from vs_th_service_plan h where h.calinv_vcn=p_calinv_vcn);
 end if;
 end if;
 
 
commit;
po_error_trap('Process Successful ');
raise_application_error(-20002,'Process successful');
/*exception
when ex_plan_not_found then
 raise_application_error(-20000,'Planning not found for this service ..do the plan before this entry');
when others then
rollback;
 raise_application_error(-20001,'Error in process'||SQLERRM);*/
end;
function func_gen_actual_serv_id(p_prefix varchar2)--AUTOGENERATION OF ACTUAL SERVICE ID
return varchar2 is
 l_cfs_no vs_td_service_actual.actual_serv_id%type;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 begin
 p_gen_date :=sysdate;
 l_Cfs_No := 'XXX';
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 begin
 select lpad((nvl(max(to_number(substr(vs_td_service_actual.actual_serv_id ,7,4))),0) + 1),4,0)
 into l_srl_no
 from vs_td_service_actual
 where substr(vs_td_service_actual.actual_serv_id, 1,5) = l_ret_year;
 exception
 when others then
 raise_application_error(-20000,'Error in process'||SQLERRM);
 l_srl_no := '0001';
 end;
 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;
 return (l_Cfs_No);
 end func_gen_actual_serv_id;
procedure po_error_trap(f_msg varchar2)
is
pragma AUTONOMOUS_TRANSACTION;
begin
 insert into PO_ERROR_LOG values(f_msg);
commit;
exception when others then
rollback;
end; 
END EPISVOC.VS_COMMON_UTILITY_PKG; 
/

