CREATE OR REPLACE PACKAGE BODY "PO_PROCESS_PKG" AS

/*******************************************************************************
 file name: PO_PROCESS_PKG.pkb

 description: this file contains PO process related procedure and functions

 version log 

version date(mm/dd/yyyy) developer cr#/release description
------- --------------- -------- ----------- -------------
1.0 25-jul-2012 Subhabrata-Supratim Development Initial Creation
2.0 24-Nov-2012 Subhabrata UT and SIT solutions
3.0 28-Nov-2012 Subhabrata UAT phase
4.0 01-Dec-2012 Subhabrata UAT phase modification for Demand note schedule logic and wharfage based on Log sheet ,Rental
5.0 13-Dec-2012 Subhabrata UAT observations resolution Rental,Free period ,Rounding logic
6.0 23-apr-2013 Subhabrata UAT resolutions on-site
*******************************************************************************/

-- global declaration

l_max_addi_srl_no number:=0;
function func_get_unit_conv_factor (from_unit_cd varchar2,
 to_unit_cd varchar2)
return number
is

v_conv_factor number(14,5);
l_from_unit varchar2(10);
l_to_unit varchar2(10);
begin
 begin
 select upper(trim(UOM_DESC)) into l_from_unit from vs_m_uom where UOM_CD=from_unit_cd;
 select upper(trim(UOM_DESC)) into l_to_unit from vs_m_uom where UOM_CD=to_unit_cd;

 select nvl(remarks,1)
 into v_conv_factor
 from po_m_tabdet_pcs
 where upper(trim(tabtype)) = l_from_unit and upper(trim(DESCRIPT)) = l_to_unit;

 exception when others then
 v_conv_factor:=1;
 end;
return v_conv_factor;
end;
function func_get_unit_conv_factor (from_unit_cd varchar2 default null,
 to_unit_cd varchar2 default null,
 f_cargo_cd varchar2)
return number
is

v_conv_factor number(14,5);
l_from_unit varchar2(10);
l_to_unit varchar2(10);
begin
 begin
 
 begin
 select NVL(CONV_FACTOR,1) 
 into v_conv_factor 
 from vs_m_cargomst where CARGO_CD=f_cargo_cd;
 exception when others then
 v_conv_factor:=1;
 end;

-- select upper(trim(UOM_DESC)) into l_from_unit from vs_m_uom where UOM_CD=from_unit_cd;
-- select upper(trim(UOM_DESC)) into l_to_unit from vs_m_uom where UOM_CD=to_unit_cd;

-- select nvl(remarks,1)
-- into v_conv_factor
-- from po_m_tabdet_pcs
-- where upper(trim(tabtype)) = l_from_unit and upper(trim(DESCRIPT)) = l_to_unit;

 exception when others then
 v_conv_factor:=1;
 end;
return v_conv_factor;
end;

function po_wharfage_rate (p_cargo_cd varchar2,
 p_uom_cd varchar2,
 p_foreign_coastal_flag varchar2,
 p_zone_id varchar2,
 p_wharfage_qty number,
 p_fob_cif_value number,
 p_trans_date date)
return number
is

 v_wharfage_rate number(12,2):=0;
 v_wharfage_amt number(12,2):=0;
 v_uom_desc varchar2(10);
 v_sor_uom_desc varchar2(10);
 v_sor_uom_cd varchar2(10);
 v_conv_factor number(14,5):=1;
 v_wharfage_qty number(15,2):=0;
 v_advelorum_flag varchar2(1);
 v_unsp_rate number(15,2):=42; 
 v_unsp_pct number(15,2):=0.3;
 v_wharfage_amt_a number(12,2):=0;
 v_wharfage_amt_b number(12,2):=0;
 l_unsp_rate number(15,2):=42; 
 l_unsp_pct number(15,2):=0.3;

begin

 begin
 select rate, uom_cd,advelorum_flag
 into v_wharfage_rate, v_sor_uom_cd,v_advelorum_flag
 from po_m_wharfage_sor
 where cargo_cd = p_cargo_cd
 and foreign_coastal_flag = p_foreign_coastal_flag
 and zone_id = p_zone_id
 and NVL(ACTIVE_DEACTIVE_FLAG,'Y')='Y'
 and p_trans_date between effective_from and nvl (effective_to,p_trans_date);


 exception
 when no_data_found then
 v_wharfage_rate:=0;
 when others then
 --pt_trap_exception(8,sysdate, ' from_date',sqlerrm);
 v_wharfage_rate:=0;
 v_sor_uom_cd :=null;
 end;
 --pt_trap_exception(8,sysdate, ' b4',v_wharfage_rate);
 
 
 if v_advelorum_flag = 'N' then
 if v_wharfage_rate <> 0 then

 if nvl(v_sor_uom_cd,'0') <> p_uom_cd then
 v_conv_factor:=func_get_unit_conv_factor(p_uom_cd,v_sor_uom_cd);
 v_wharfage_qty:=ROUNDPOINT5(p_wharfage_qty)*v_conv_factor;
 else
 v_wharfage_qty:=ROUNDPOINT5(p_wharfage_qty);
 end if;

 v_wharfage_amt:= (v_wharfage_qty)*v_wharfage_rate;
 else --unspecified cargo rate calculation 
 
 begin
 select short_name into l_unsp_rate 
 from po_m_tabdet_pcs
 where tabtype='USC' and DESCRIPT=decode(p_zone_id,'ZONE/1','A','B')||p_foreign_coastal_flag||'M'; 
 exception when others then
 l_unsp_rate:=v_unsp_rate;
 end;
 
 begin
 select short_name into l_unsp_pct 
 from po_m_tabdet_pcs
 where tabtype='USC' and DESCRIPT=decode(p_zone_id,'ZONE/1','A','B')||p_foreign_coastal_flag||'V'; 
 exception when others then
 l_unsp_pct:= v_unsp_pct;
 end; 
 
 v_unsp_rate:=l_unsp_rate;
 v_unsp_pct:=l_unsp_pct;

 if nvl(v_sor_uom_cd,'0') <> p_uom_cd then
 v_conv_factor:=func_get_unit_conv_factor(p_uom_cd,v_sor_uom_cd);
 v_wharfage_qty:=ROUNDPOINT5(p_wharfage_qty)*v_conv_factor;
 else
 v_wharfage_qty:=ROUNDPOINT5(p_wharfage_qty);
 end if;
 v_wharfage_amt_a:=(v_wharfage_qty)*v_unsp_rate ;
 v_wharfage_amt_b:=ceil(((p_fob_cif_value*v_unsp_pct)/100));
 v_wharfage_amt:= greatest(v_wharfage_amt_a,v_wharfage_amt_b); 
 --unspecified cargo rate calculation 
 end if;
 else 
 --pt_trap_exception(8,sysdate, ' after',v_wharfage_rate);
 v_wharfage_amt:=ceil(((p_fob_cif_value*v_wharfage_rate)/100));
 end if;

--return v_wharfage_amt;

if v_wharfage_amt > 0 and v_wharfage_amt <= 50 then 
 return greatest(v_wharfage_amt,50);
else 
 return v_wharfage_amt;
end if;


exception when others then
--pt_trap_exception(8,sysdate, ' excp',sqlerrm);
 return 50;
end po_wharfage_rate;

function CT_wharfage_rate(f_length_in_foot number,f_origin varchar2,f_zone varchar2,f_LOADING_STATUS varchar2)
return number is
l_rate number(12,2);
begin
 begin
 select RATE
 into l_rate
 from CT_M_SOR36_WHARFAGE_CHARGES
 where CT_LENGTH_IN_FOOT=f_LENGTH_IN_FOOT
 and ORIGIN=f_ORIGIN
 and zone=f_zone
 and LOADING_STATUS=f_LOADING_STATUS
 and del_flag='N';
 exception when others then
 l_rate:=0;
 end;
return l_rate;
exception when others then
return 0;
end;
function CT_wharfage_GL_code(f_length_in_foot number,f_origin varchar2,f_zone varchar2,f_LOADING_STATUS varchar2)
return varchar2 is
l_gl_code varchar2(4);
l_gl_param varchar2(100);
begin
 begin
 select GL_VALUE
 into l_gl_param
 from CT_M_SOR36_WHARFAGE_CHARGES
 where CT_LENGTH_IN_FOOT=f_LENGTH_IN_FOOT
 and ORIGIN=f_ORIGIN
 and zone=f_zone
 and LOADING_STATUS=f_LOADING_STATUS
 and del_flag='N';
 exception when others then
 l_gl_param:=null;
 end;

 select FUNC_GET_GL_CODE(l_gl_param)
 into l_gl_code
 from dual;

return l_gl_code;
exception when others then
return null;
end;

function func_get_permit_rate (permit_type_id varchar2,
 operation_code varchar2,
 permit_category varchar2,
 permit_area_id varchar2 default null,
 p_trans_date date)
return number is

rate1 number(12,2);

begin

select rate
into rate1
from po_m_permit_licence_toll_sor
where frequency_type = permit_type_id
and operation_type = operation_code
and document_category = permit_category
and nvl(area,permit_area_id) = permit_area_id
and to_date(p_trans_date,'dd/mm/rrrr') between to_date(effective_from,'dd/mm/rrrr') and nvl (to_date(effective_to,'dd/mm/rrrr'),to_date(p_trans_date,'dd/mm/rrrr'));

return rate1;
exception when others then
return 0;
end;

function func_get_free_period (f_cargo_code varchar2 default null,
 f_application_type varchar2 default null,
 f_free_period_cargo_group varchar2 default null,
 f_zone_id varchar2 default null
 )
return number is

l_free_period_days number(6,2);

begin

 select MAX(FREE_PERIOD_DAYS) x
 into l_free_period_days
 from PO_M_FREE_PERIOD_SOR
 where FREE_PERIOD_CARGO_CD=NVL(f_free_period_cargo_group,FREE_PERIOD_CARGO_CD)
 and NVL(APPLICATION_TYPE,f_application_type)=f_application_type
 and NVL(ACTIVE_DEACTIVE_FLAG,'Y')='Y'
 and NVL(ZONE_ID,NVL(f_zone_id,'1'))=NVL(f_zone_id,'1')
 and NVL(CARGO_CD,NVL(f_cargo_code,'1'))=NVL(f_cargo_code,'1')
 and NVL(CARGO_INCLUDE_EXCLUDE_FLAG,'I')='I';




 return l_free_period_days;
exception
when others then
 return 0;
end;

function func_get_demurrage_rate (p_cargo_cd varchar2 ,
 p_application_type varchar2,
 p_location_code varchar2 default null,
 p_foreign_coastal_flag varchar2,
 p_uom_cd varchar2,
 p_zone_id varchar2,
 p_trans_date date,
 p_days number
 )
return number is

v_conv_factor number(14,5):=1;
v_sor_uom_cd varchar2(10);
v_advelorum_flag number:=0;
v_demurrage_rate number(20,5);

begin

 begin
 select uom_cd,advelorum_flag
 into v_sor_uom_cd,v_advelorum_flag
 from po_m_wharfage_sor
 where cargo_cd = p_cargo_cd
 and foreign_coastal_flag = p_foreign_coastal_flag
 and zone_id = p_zone_id
 and NVL(ACTIVE_DEACTIVE_FLAG,'Y')='Y'
 and p_trans_date between effective_from and nvl (effective_to,p_trans_date);

 exception
 when others then
 v_sor_uom_cd :=null;
 end;

 begin
 select RATE
 into v_demurrage_rate
 from PO_M_DEMURRAGE_SOR
 where APPLICATION_TYPE=p_application_type
 and NVL(ACTIVE_DEACTIVE_FLAG,'Y')='Y'
 and NVL(ZONE_ID,NVL(p_zone_id,'1'))=NVL(p_zone_id,'1')
 and NVL(LOCATION_CODE,NVL(p_location_code,'1'))=NVL(p_location_code,'1')
 and NVL(LOC_INCLUDE_EXCLUDE_FLAG,'I')='I'
 and NVL(ACTIVE_DEACTIVE_FLAG,'Y')='Y'
 and p_trans_date between effective_from and nvl (effective_to,p_trans_date)
 and p_days between LOW_LIMIT and HIGH_LIMIT;

 v_conv_factor:=func_get_unit_conv_factor(p_uom_cd,v_sor_uom_cd);
 v_demurrage_rate :=v_demurrage_rate * v_conv_factor;
 return v_demurrage_rate;
 exception
 when others then
 v_demurrage_rate :=0;
 return v_demurrage_rate;
 end;
end;

function func_get_demurrage_amount (p_cargo_cd varchar2 ,
 p_application_type varchar2,
 p_location_code varchar2 default null,
 p_foreign_coastal_flag varchar2,
 p_uom_cd varchar2,
 p_zone_id varchar2,
 p_trans_date date,
 p_from_date date,
 p_to_date date
 )
return number is

 v_demurrage_rate number(15,2);
 v_operation_duration number(4);
 v_free_period_days number(4);
 v_total_effective_days number(4);
 v_temp_day number;
 v_demurrage_amt number(15,2);

 begin
 v_operation_duration:=p_to_date-p_from_date;
 v_free_period_days:=func_get_free_period(p_cargo_cd,p_application_type,NULL,p_zone_id);
 v_total_effective_days:=v_operation_duration-v_free_period_days;

 v_temp_day:=1;
 while v_temp_day<=v_total_effective_days
 loop
 v_demurrage_amt:= v_demurrage_amt + func_get_demurrage_rate(p_cargo_cd,
 p_application_type,
 p_location_code,
 p_foreign_coastal_flag,
 p_uom_cd,
 p_zone_id,
 p_trans_date,
 v_temp_day);
 v_temp_day:=v_temp_day+1;
 end loop;

 return v_demurrage_amt;
 exception when others then
 return 0;
 end;


function func_get_rent_rate (p_location_code varchar2,
 p_qty_uom_cd varchar2,
 p_time_uom_cd varchar2,
 p_zone_id varchar2,
 p_days number,
 p_trans_date date
 )
return number is

v_conv_factor_qty number(14,5):=1;
v_conv_factor_time number(14,5):=1;
v_sor_qty_uom_cd varchar2(10);
v_sor_time_uom_cd varchar2(10);
v_rent_rate number(15,2);

begin

 begin
 select RATE,UNIT_QTY_UOM_CD,UNIT_TIME_UOM_CD
 into v_rent_rate,v_sor_qty_uom_cd,v_sor_time_uom_cd
 from PO_M_RENT_LICENSE_SOR
 where NVL(ACTIVE_DEACTIVE_FLAG,'Y')='Y'
 and NVL(ZONE_ID,NVL(p_zone_id,'1'))=NVL(p_zone_id,'1')
 and NVL(LOCATION_CODE,NVL(p_location_code,'1'))=NVL(p_location_code,'1')
 and p_trans_date between effective_from and nvl (effective_to,p_trans_date)
 and p_days between LOW_LIMIT and HIGH_LIMIT;

 v_conv_factor_qty:=func_get_unit_conv_factor(p_qty_uom_cd,v_sor_qty_uom_cd);
 v_conv_factor_time:=func_get_unit_conv_factor(p_time_uom_cd,v_sor_time_uom_cd);
 v_rent_rate :=v_rent_rate * v_conv_factor_qty * v_sor_time_uom_cd;

 exception
 when others then
 v_rent_rate :=0;
 end;
end;

procedure create_rent_schedule (f_from_date date,
 f_to_date date,
 --f_interval_days number,
 f_allotment_no varchar2,
 f_plot_type varchar2,
 f_plot_area number,
 f_area_uom varchar,
 f_zone varchar2,
 f_assess_date date,
 f_party_code varchar2
 )
is

l_interval_days number(3);
l_temp_date date;
l_interval_start date;
l_interval_end date;
l_schedule_id number:=0;
l_total_date_diff number(10,2);
l_schedule_end_date date;
l_unit_qty number(14,5);
l_unit_qty_uom_cd varchar(10);
l_rate number(14,5);
l_rent_amount number(14,5):=0;
l_plot_area number(14,5):=0;
l_Ground_type varchar(30);
l_rent_basis varchar(30);
l_time_uom varchar(30); 
l_occupancy_cnt number:=0;
ex_occupancy_not_found EXCEPTION ;
begin

 begin
 select RENT_BASIS,(select remarks from po_m_tabdet_pcs where TABTYPE = 'CDU' and SHORT_NAME =h.RENT_BASIS)
 into l_rent_basis,l_time_uom
 from po_t_rent_req_tr h
 where trim(status_flag)='A' and ALLOTMENT_ORDER_NO=f_allotment_no;
 exception when others then
 l_rent_basis:='W';
 end;
 
 /* if l_rent_basis = 'W' then
 l_time_uom :='U/16';
 elsif l_rent_basis = 'M' then
 l_time_uom :='U/5';
 else
 l_time_uom :='U/4'; 
 end if;*/

 begin
 select FUNC_GET_UNIT_CONV_FACTOR(UNIT_TIME_UOM_CD,'U/4')
 into l_interval_days
 from po_m_rent_license_sor
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and UNIT_TIME_UOM_CD=l_time_uom
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date)
 and rownum = 1;
 exception when others then
 l_interval_days :=0;
 end;



if l_interval_days > 0 then
 l_total_date_diff:=ceil((f_to_date-(f_from_date-1))/l_interval_days);

 l_schedule_end_date:=f_from_date+(l_total_date_diff*l_interval_days);
 --l_temp_date:=f_from_date+1;
 l_temp_date:=f_from_date;
 l_interval_start:=l_temp_date;

 delete from PO_RENT_SCHEDULE_PROCESS;


--dbms_output.put_line(l_total_date_diff);

 if l_RENT_BASIS='M' then
 l_temp_date:= last_day(add_months(l_temp_date,-1))+1; 
 l_interval_start:= last_day(add_months(l_temp_date,-1))+1;
 
 end if;
 
 while l_temp_date <=l_schedule_end_date
 loop
 if l_RENT_BASIS='M' then
 l_interval_days:=to_number(to_char(last_day(l_temp_date),'dd'));
 end if;
 
 
 if l_temp_date-l_interval_start = l_interval_days-1 then
 l_SCHEDULE_ID := l_SCHEDULE_ID+1;
 l_interval_end:=l_temp_date;
 
 
 select UNIT_QTY,UNIT_QTY_UOM_CD
 into l_unit_qty,l_unit_qty_uom_cd
 from po_m_rent_license_sor
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and UNIT_TIME_UOM_CD=l_time_uom
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date)
 and rownum = 1;

 select RATE
 into l_rate
 from po_m_rent_license_sor
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and UNIT_TIME_UOM_CD=l_time_uom
 and l_SCHEDULE_ID between LOW_LIMIT and HIGH_LIMIT
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date);

 begin
 po_error_trap(l_Ground_type);
 select REMARKS into l_Ground_type
 from po_m_tabdet_pcs
 where tabtype='GT' and SHORT_NAME=f_plot_type;
 exception
 when others then
 l_Ground_type:='COVERED';
 po_error_trap(l_Ground_type||SQLERRM);
 end;

 if l_Ground_type in ('OPEN','ROOM') then
 po_error_trap(l_Ground_type||'IF');
 /* begin
 
 select max(TOTAL_AREA) into l_plot_area
 from po_td_rent_req_tr where RENT_REQ_DOCUMENT_NO=
 (select h.RENT_REQ_DOCUMENT_NO from po_t_rent_req_tr h
 where trim(status_flag)='A' and ALLOTMENT_ORDER_NO=f_allotment_no)
 and (start_date between l_interval_start and l_interval_end or end_date between l_interval_start and l_interval_end);

 exception when others then
 l_plot_area:=f_plot_area;
 end;*/
 l_plot_area:=f_plot_area;

 else 
 
 select count(*) 
 into l_occupancy_cnt
 from PO_TD_RENTAL_OCCUPANCY
 where ALLOTMENT_NO=f_allotment_no 
 and to_date(OCCUPANCY_DATE,'dd/mm/rrrr')=to_date(l_temp_date,'dd/mm/rrrr');
 
 /*--by suman 
 select
(select count(*) from PO_TD_RENTAL_OCCUPANCY
where ALLOTMENT_NO=:param and OCCUPANCY_DATE>(
select max(INTERVAL_END_DATE) from PO_RENT_SCHEDULE_DATA
where PROCESS_ID in (select PROCESS_ID from PO_DEMAND_NOTE_DATA
where allotment_order_no=:param) and OCCUPANCY_DATE<=:rundate))-
(select to_date(:rundate,'dd-mm-rrrr')-max(INTERVAL_END_DATE) from PO_RENT_SCHEDULE_DATA
where PROCESS_ID in (select PROCESS_ID from PO_DEMAND_NOTE_DATA
where allotment_order_no=:param)) count_day from dual;

 */ 
 
-- if l_occupancy_cnt = 0 then
-- raise ex_occupancy_not_found;
-- end if;
 
 begin
 select RENT_BASIS
 into l_rent_basis
 from po_t_rent_req_tr h
 where trim(status_flag)='A' and ALLOTMENT_ORDER_NO=f_allotment_no;
 exception when others then
 l_rent_basis:='W';
 end; 
 
 if l_RENT_BASIS='W' then
 
 select max(AREA)
 into l_plot_area
 from PO_TD_RENTAL_OCCUPANCY
 where ALLOTMENT_NO=f_allotment_no 
 and OCCUPANCY_DATE between l_interval_start and l_interval_start+6 ;
 
 elsif l_RENT_BASIS='M' then
 
 select max(AREA)
 into l_plot_area
 from PO_TD_RENTAL_OCCUPANCY
 where ALLOTMENT_NO=f_allotment_no 
 and OCCUPANCY_DATE between l_interval_start and add_months(l_interval_start,1) ; 
 
 else
 select max(AREA)
 into l_plot_area
 from PO_TD_RENTAL_OCCUPANCY
 where ALLOTMENT_NO= f_allotment_no
 and OCCUPANCY_DATE between l_interval_start and l_interval_end ;
 end if; 
 

 end if;
 --l_rent_amount:=l_rate * ceil(f_plot_area/l_unit_qty);

 l_rent_amount:=l_rate * ceil(l_plot_area/l_unit_qty);


 insert into PO_RENT_SCHEDULE_PROCESS
 values(f_allotment_no,f_party_code,l_schedule_id,l_interval_start,l_interval_end,l_interval_days,
 l_rate,l_unit_qty,nvl(l_plot_area,f_plot_area),ceil(l_rent_amount));
 l_interval_start:=l_temp_date+1;
 end if;

 l_temp_date:=l_temp_date+1;


 end loop;
 end if;
exception 
when ex_occupancy_not_found then
po_error_trap(l_temp_date||'--'||SQLERRM);
--raise_application_error('-20001','Rental Occupancy Not found for some days'||l_temp_date);
WHEN OTHERS THEN
NULL;
end;
procedure create_demurrage_schedule (f_from_date date,
 f_to_date date,
 --f_interval_days number,
 f_allotment_no varchar2,
 f_plot_type varchar2,
 f_plot_area number,
 f_area_uom varchar,
 f_zone varchar2,
 f_assess_date date,
 f_party_code varchar2,
 f_free_period number
 )
is

l_interval_days number(3);
l_temp_date date;
l_interval_start date;
l_interval_end date;
l_schedule_id number:=0;
l_total_date_diff number(10,2);
l_schedule_end_date date;
l_unit_qty number(14,5);
l_unit_qty_uom_cd varchar(10);
l_rate number(14,5);
l_rent_amount number(14,5):=0;
p_cargo_cd varchar2(10);
p_application_type varchar2(10);
p_location_code varchar2(10);
p_uom_cd varchar2(10);
p_zone_id varchar2(10);
p_trans_date date;
p_days number;
p_foreign_coastal_flag varchar2(10);
p_qty number(10,2);
l_occupancy_qty number(10,2);
l_upto_release_qty number(10,2);
l_sum_rent_amount number(14,5):=0;
v_free_period_days number:=0;
l_free_period_counter number:=0;
begin

 /*select FUNC_GET_UNIT_CONV_FACTOR(UOM_CD,'U/4')
 into l_interval_days
 from PO_M_DEMURRAGE_SOR
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date)
 and rownum = 1;*/
 if f_to_date-f_from_date >= 5 then
 l_interval_days:=6;
 else
 l_interval_days:=1;
 end if;

l_total_date_diff:=ceil((f_to_date-(f_from_date))/l_interval_days);

--l_schedule_end_date:=f_from_date+(l_total_date_diff*l_interval_days);
l_schedule_end_date:=f_to_date;
l_temp_date:=f_from_date;

--l_interval_start:=l_temp_date+1;--jan 15
l_interval_start:=l_temp_date;
delete from PO_RENT_SCHEDULE_PROCESS;
delete from PO_RENT_SCHEDULE_DAILY_PROCESS;
--dbms_output.put_line(l_total_date_diff);

 l_SCHEDULE_ID:=1;
 l_free_period_counter :=0;
 while l_temp_date <=l_schedule_end_date
 loop

 select CARGO_CD,UOM,WAREHOUSE_TYPE,I_E_T_FLAG,QUANTITY,UOM,
 (select TRADE_TYPE from PO_TD_IA_EA_CONV_CARGO
 where IA_EA_NO=a.IA_EA_NO and ITEM_NO=a.ITEM_NO) FC_flag
 into p_cargo_cd,p_uom_cd,p_location_code,p_application_type,p_qty,p_uom_cd,p_foreign_coastal_flag
 from PO_T_STORE_ORDER a
 where STORE_ORDER_ID= f_allotment_no;

 select nvl(sum(QUANTITY),0) into l_occupancy_qty
 from PO_TH_STORE_MOVE_OCCU
 where STORE_ORDER_ID=f_allotment_no
 -- and to_date(l_temp_date,'dd/mm/rrrr')
 --between to_date(OCCU_FROM_DATE,'dd/mm/rrrr') and to_date(OCCU_TO_DATE,'dd/mm/rrrr')
 and to_date(OCCUPANCY_DATE,'dd/mm/rrrr') <=to_date(l_temp_date,'dd/mm/rrrr')
 and OPERATION_TYPE='CO';

 select nvl(sum(QUANTITY),0) into l_upto_release_qty
 from PO_TH_STORE_MOVE_OCCU
 where STORE_ORDER_ID=f_allotment_no
 and to_date(OCCUPANCY_DATE,'dd/mm/rrrr') <=to_date(l_temp_date,'dd/mm/rrrr')
 and OPERATION_TYPE='CR';

 p_qty:=l_occupancy_qty-l_upto_release_qty;
 p_zone_id:=f_zone;
 p_trans_date:=f_assess_date;
 p_days:=l_SCHEDULE_ID*l_interval_days;
 -- if l_free_period_counter <= f_free_period
 -- then
 -- l_rent_amount:=0;
 --l_free_period_counter:=l_free_period_counter+1;
 --else
 l_rent_amount:=func_get_demurrage_rate (p_cargo_cd ,
 p_application_type ,
 p_location_code ,
 p_foreign_coastal_flag ,
 p_uom_cd ,
 p_zone_id ,
 p_trans_date ,
 p_days
 );
 -- end if;

 if nvl(p_qty,0) > 0 then
 l_sum_rent_amount:=l_sum_rent_amount+
 nvl(p_qty,0)*l_rent_amount;

 insert into PO_RENT_SCHEDULE_DAILY_PROCESS
 values
 ( f_allotment_no,
 l_schedule_id,
 l_temp_date,
 p_qty,
 l_upto_release_qty,
 l_rent_amount,
 nvl(p_qty,0)*l_rent_amount,
 0
 );
 end if;

 --po_error_trap('l_temp_date'||' '||l_temp_date||' '||'p_days '||p_days||' '||'l_rent_amount'||' '||l_rent_amount||'l_sum_rent_amount'||' '||l_sum_rent_amount||' '||'l_upto_release_qty'||' '||l_upto_release_qty||'p_qty'||' '||p_qty);


 if l_temp_date-l_interval_start = l_interval_days-1 or l_temp_date =l_schedule_end_date then


 l_interval_end:=l_temp_date;

 insert into PO_RENT_SCHEDULE_PROCESS
 values(f_allotment_no,f_party_code,l_schedule_id,l_interval_start,l_interval_end,l_interval_days,l_rent_amount,0,0,l_sum_rent_amount);
 l_interval_start:=l_temp_date+1;
 l_rent_amount:=0;
 l_sum_rent_amount:=0;

 l_SCHEDULE_ID := l_SCHEDULE_ID+1;
 end if;

 l_temp_date:=l_temp_date+1;


 end loop;

end;
procedure po_demand_note_generation
(
 f_assess_date VARCHAR2,
 f_created_by varchar2,
 f_party_cd varchar2 default null,
 f_zone_id varchar2,
 f_status_flag varchar2,
 f_add_edit_flag varchar2,
 f_process_id varchar2 default null,
 f_demand_note_type varchar2
)
is
 l_process_id varchar2(20);
 l_cnt number;
 ex_already_run EXCEPTION;
 ex_occupancy_not_found EXCEPTION;
 l_vacation_date date;
 l_last_assess_date date;
 l_from_date date;
 l_to_date date;
 l_assess_date date;
 v_free_period_days number:=0;
 l_rent_start_date date;
 l_port_free_days number:=0;
 l_holidays number:= 0;
 l_process_data_cnt number:=0;
 l_demand_note_id varchar2(20);

/*cursor c1 is
select allotment_order_no,allotment_order_date,rent_start_date,rent_end_date,party_code,LOCATION_CODE,
(select sum(TOTAL_AREA) from po_td_rent_req_tr where RENT_REQ_DOCUMENT_NO=h.RENT_REQ_DOCUMENT_NO) quantity,uom,ZONE_ID
from po_t_rent_req_tr h
where trim(status_flag)='A' ---Jan 18 --S to A
and PARTY_CODE = nvl(f_party_cd,PARTY_CODE);*/

cursor c1 is
select allotment_order_no,allotment_order_date,allotment_order_date rent_start_date,rent_end_date,party_code,LOCATION_CODE,
QUANTITY quantity,uom,ZONE_ID
from po_t_rent_req_tr h
where trim(status_flag)='A' ---Jan 18 --S to A
and PARTY_CODE = nvl(f_party_cd,PARTY_CODE);


cursor c2 is
select STORE_ORDER_ID allotment_order_no,STORE_ORDER_DATE allotment_order_date,ALLOC_FROM_DATE rent_start_date,
ALLOC_TO_DATE rent_end_date,PARTY_CD party_code,WAREHOUSE_TYPE LOCATION_CODE,QUANTITY,UOM,ZONE_ID,CARGO_CD,I_E_T_FLAG
from PO_T_STORE_ORDER
where trim(nvl(STORE_ORDER_CLOSER,'N'))='N'
and PARTY_CD = nvl(f_party_cd,PARTY_CD)
--and STORE_ORDER_ID='SO/0000019'
order by RENT_START_DATE;

begin

po_error_trap('f_assess_date '||f_assess_date||' f_created_by'||
 f_created_by||' f_party_cd '||
 f_party_cd ||' f_zone_id'||
 f_zone_id ||' f_status_flag'||
 f_status_flag||' f_add_edit_flag'||
 f_add_edit_flag||' f_process_id'||
 f_process_id||' f_demand_note_type'||
 f_demand_note_type);
 --added by suman
--l_assess_date := TO_DATE(f_assess_date,'DD/MM/RRRR');
l_assess_date := TO_DATE(f_assess_date+1,'DD/MM/RRRR');
--raise ex_already_run;
 if trim(f_demand_note_type)='R' Then
 if trim(f_add_edit_flag) = 'A' then
 l_process_id:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_DEMAND_NOTE_DATA','DNG');
 --l_process_id:=f_process_id;
 for i in c1
 loop

 select count(*)
 into l_cnt
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 Begin

 select VACATION_ON
 into l_vacation_date
 from PO_T_RENT_VAC_TR
 where ALLOTMENT_ORDER_NO = i.allotment_order_no;

 Exception
 when others then
 l_vacation_date := l_assess_date;
 End;

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date;
 end if;

 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date);
 po_error_trap(l_from_date||' '||l_to_date);
 create_rent_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code
 );

 select count(*)
 into l_process_data_cnt
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code;

 if l_process_data_cnt > 0 then

 select GN_TRAN_PRIMARY_KEY_GEN_FN('RDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 INSERT INTO PO_DEMAND_NOTE_DATA
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,sum(a.RENT_AMOUNT),sysdate,f_created_by,f_zone_id,f_status_flag,f_demand_note_type,'R332',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCHEDULE_DATA
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);
 end if;

 else
 raise ex_already_run;
 end if;

 end loop;

 elsif f_add_edit_flag = 'E' then

 update PO_DEMAND_NOTE_DATA
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;
 else --demurrage
 if trim(f_add_edit_flag) = 'A' then
 l_process_id:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_DEMAND_NOTE_DATA','DNG');
 --l_process_id:=f_process_id;
 for i in c2
 loop
 l_rent_start_date:=i.rent_start_date;
 select count(*)
 into l_cnt
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 /* Begin

 select VACATION_ON
 into l_vacation_date
 from PO_T_RENT_VAC_TR
 where ALLOTMENT_ORDER_NO = i.allotment_order_no;

 Exception
 when others then
 l_vacation_date := l_assess_date;
 End;*/

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date; --jan 15
 end if;

 --l_from_date:= greatest(i.rent_start_date,nvl(l_last_assess_date,i.rent_start_date));
 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date);

 v_free_period_days:=func_get_free_period(i.cargo_cd,i.I_E_T_FLAG,NULL,i.zone_id);
 begin
 select count(*) into l_port_free_days from
 PO_T_FREE_DAYS_TR
 where FREE_FRM_DT between l_from_date and l_from_date+v_free_period_days;
 exception when others then
 l_port_free_days :=0;
 end;

 begin
 select count(*) into l_holidays from
 CHLP_M_YEARLY_HOLIDAY_LIST
 where HOLIDAY_DATE between l_from_date and l_from_date+v_free_period_days;
 exception when others then
 l_holidays := 0;
 end;
 v_free_period_days:=v_free_period_days+l_port_free_days+l_holidays;
 l_from_date:= l_from_date+v_free_period_days;
 v_free_period_days:=0;
 create_demurrage_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code,
 v_free_period_days
 );
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 INSERT INTO PO_DEMAND_NOTE_DATA
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,sum(a.RENT_AMOUNT),sysdate,f_created_by,f_zone_id,f_status_flag,f_demand_note_type,'R361',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 /*and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)*/
 and INTERVAL_END_DATE > nvl ((select MAX(NVL(INTERVAL_END_DATE,i.rent_start_date))
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),i.rent_start_date)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCHEDULE_DATA
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 --greatest(INTERVAL_START_DATE,l_last_assess_date+1),
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 /*(select sum(RENT_AMOUNT) from PO_RENT_SCHEDULE_DAILY_PROCESS
 where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
 and SCHEDULE_ID=a.SCHEDULE_ID
 and party_code=a.party_code
 and TRANS_DATE between greatest(INTERVAL_START_DATE,l_last_assess_date+1) and INTERVAL_END_DATE) RENT_AMOUNT,*/
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > NVL((select MAX(NVL(INTERVAL_END_DATE,i.rent_start_date))
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),i.rent_start_date);
 /*SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);*/


 insert into PO_RENT_SCHEDULE_DAILY_DATA
 select l_process_id,
 l_assess_date,a.* from PO_RENT_SCHEDULE_DAILY_PROCESS a;

 else
 raise ex_already_run;
 end if;

 end loop;

 elsif f_add_edit_flag = 'E' then

 update PO_DEMAND_NOTE_DATA
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;
 end if;


commit;

raise_application_error(-20001,'Demand note generation Process Successful ');
exception 
when ex_already_run then
 rollback;
 raise_application_error(-20001,'Demand note generation Process already done for this date and party');
end;

procedure po_endorse_demand_note_gen
(
 f_assess_date VARCHAR2,
 f_created_by varchar2,
 f_party_cd varchar2 default null,
 f_zone_id varchar2,
 f_status_flag varchar2,
 f_add_edit_flag varchar2,
 f_process_id varchar2 default null,
 f_demand_note_type varchar2,
 f_iaea_no varchar2 default null
)
is
 l_process_id varchar2(20);
 l_cnt number;
 ex_already_run EXCEPTION;
-- ex_no_data_gen EXCEPTION;
 l_vacation_date date;
 l_last_assess_date date;
 l_from_date date;
 l_to_date date;
 l_assess_date date;
 v_free_period_days number:=0;
 l_rent_start_date date;
 l_port_free_days number:=0;
 l_holidays number:= 0;
 l_process_data_cnt number:=0;
 l_demand_note_id varchar2(20);
 l_flag varchar2(1);
 l_data_found number:=0;
 l_status_flag varchar2(1):='D';
cursor c1 is --EXPORT 
select distinct ALLOTMENT_ORDER_NO, 
(select min(RENT_START_DATE) from po_transit_export_qty 
where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO) RENT_START_DATE, RENT_END_DATE, PARTY_CODE, LOCATION_CODE, 
 0 QUANTITY, 0 QTY_TONS, CARGO_CD, UOM, ZONE_ID, 
 I_E_T_FLAG
from 
po_transit_export_qty a where ALLOTMENT_ORDER_NO=nvl(f_iaea_no,ALLOTMENT_ORDER_NO);

cursor c2 is --IMPORT
select b.ia_ea_no allotment_order_no,
APPLICATION_DATE allotment_order_date,
 IMP_COMP_DATE+1 +nvl(po_process_pkg.transit_free_period (IMP_COMP_DATE+1,CARGO_CD,PURPOSE,b.ZONE_ID),0) rent_start_date,
add_months(IMP_COMP_DATE,150) rent_end_date,
PARTY_CD party_code,
case when (select MAX(TO_LOCATION)
from PO_T_TRANSIT_MOVEMENT_CR a
where IA_EA_NO=b.IA_EA_NO) in ('LOC/21','LOC/22','LOC/23') then 'OW' else 'TW' end LOCATION_CODE,
(select sum(QTY)
from PO_T_TRANSIT_MOVEMENT_CR a
where IA_EA_NO=b.IA_EA_NO) QUANTITY,
QTY_TONS,CARGO_CD,QUANTITY_UOM uom,
b.ZONE_ID,PURPOSE I_E_T_FLAG
from
PO_TH_IA_EA b,
PO_TD_IA_EA_CONV_CARGO d,
PO_T_VESSEL_COMPLITION_CR_VW c
where B.VESSEL_NO=C.VESSEL_NO
and B.IA_EA_NO=D.IA_EA_NO
and PURPOSE='I' and b.IA_EA_NO=nvl(f_iaea_no,b.IA_EA_NO);


begin



--po_error_trap('f_assess_date:= '||f_assess_date||
-- 'f_created_by:= '||f_created_by||
-- 'f_party_cd:= '||f_party_cd||
-- 'f_zone_id:= '||f_zone_id||
-- 'f_status_flag:= '||f_status_flag||
-- 'f_add_edit_flag:= '||f_add_edit_flag||
-- 'f_process_id:= '||f_process_id||
-- 'f_demand_note_type:= '||f_demand_note_type||
-- 'f_iaea_no := '||f_iaea_no);

l_assess_date := TO_DATE(f_assess_date,'DD/MM/RRRR');

 if trim(f_add_edit_flag) = 'A' then

 l_process_id:=f_process_id;

 if f_iaea_no is null then 
 l_flag:='B'; --both 
 l_status_flag:='S';
 else
 l_status_flag:=f_status_flag; 
 l_flag:=substr(f_iaea_no,12,1);
 end if;
------------------------
--IMPORT 
------------------------- 
 if l_flag in ('I','B') then

 for i in c2
 loop

 l_rent_start_date:=i.rent_start_date;

 select count(*)
 into l_cnt
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date; --jan 15
 end if;


 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date);

 create_transit_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code,
 v_free_period_days,
 'I');
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','po_demand_note_endorse','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 INSERT INTO po_demand_note_endorse
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,case when i.LOCATION_CODE='OW' then ceil(sum(a.RENT_AMOUNT)*.75) else ceil(sum(a.RENT_AMOUNT)) end,sysdate,f_created_by,f_zone_id,l_status_flag,f_demand_note_type,'R361',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > nvl ((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCH_ENDORSE
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > NVL((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);


 insert into po_rent_sch_daily_endorse
 select l_process_id,
 l_assess_date,a.* from PO_RENT_SCHEDULE_DAILY_PROCESS a;

 else
 raise ex_already_run;
 end if;

 end loop;
 end if;
-------------------------
--EXPORT 
-------------------------
 if l_flag in ('E','B') then 
 for i in c1
 loop

 l_rent_start_date:=i.rent_start_date;

 select count(*)
 into l_cnt
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 Begin
 select max(ASSESS_DATE+1)
 into l_last_assess_date
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date; --jan 15
 end if;

 --l_from_date:= greatest(i.rent_start_date,nvl(l_last_assess_date,i.rent_start_date));
 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date,(i.RENT_END_DATE));

 create_transit_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code,
 v_free_period_days,
 'E'
 );
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','po_demand_note_endorse','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 

 INSERT INTO po_demand_note_endorse
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,
 case when i.LOCATION_CODE='OW' then ceil(sum(a.RENT_AMOUNT)*.75) else ceil(sum(a.RENT_AMOUNT)) end,sysdate,f_created_by,f_zone_id,l_status_flag,f_demand_note_type,
 'R362',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > nvl ((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCH_ENDORSE
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 --greatest(INTERVAL_START_DATE,l_last_assess_date+1),
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 /*(select sum(RENT_AMOUNT) from PO_RENT_SCHEDULE_DAILY_PROCESS
 where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
 and SCHEDULE_ID=a.SCHEDULE_ID
 and party_code=a.party_code
 and TRANS_DATE between greatest(INTERVAL_START_DATE,l_last_assess_date+1) and INTERVAL_END_DATE) RENT_AMOUNT,*/
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > NVL((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);


 insert into po_rent_sch_daily_endorse
 select l_process_id,
 l_assess_date,a.* from PO_RENT_SCHEDULE_DAILY_PROCESS a;

 else
 raise ex_already_run;
 end if;

 end loop;
 end if;
 elsif f_add_edit_flag = 'E' then

 update po_demand_note_endorse
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;

commit;

exception when ex_already_run then
dbms_output.put_line(SQLERRM);
rollback;
 raise_application_error(-20001,'Demand note generation Process already done for this date and party');
null;

end;

/*
procedure po_endorse_demand_note_gen
(
 f_assess_date VARCHAR2,
 f_created_by varchar2,
 f_party_cd varchar2 default null,
 f_zone_id varchar2,
 f_status_flag varchar2,
 f_add_edit_flag varchar2,
 f_process_id varchar2 default null,
 f_demand_note_type varchar2,
 f_iaea_no varchar2 default null
)
is
 l_process_id varchar2(20);
 l_cnt number;
 ex_already_run EXCEPTION;
 l_vacation_date date;
 l_last_assess_date date;
 l_from_date date;
 l_to_date date;
 l_assess_date date;
 v_free_period_days number:=0;
 l_rent_start_date date;
 l_port_free_days number:=0;
 l_holidays number:= 0;
 l_process_data_cnt number:=0;
 l_demand_note_id varchar2(20);
 l_flag varchar2(1);


cursor c1 is --EXPORT 
select distinct ALLOTMENT_ORDER_NO, 
(select min(RENT_START_DATE) from po_transit_export_qty 
where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO) RENT_START_DATE, RENT_END_DATE, PARTY_CODE, LOCATION_CODE, 
 0 QUANTITY, 0 QTY_TONS, CARGO_CD, UOM, ZONE_ID, 
 I_E_T_FLAG
from 
po_transit_export_qty a where ALLOTMENT_ORDER_NO=nvl(f_iaea_no,ALLOTMENT_ORDER_NO);

cursor c2 is --IMPORT
select b.ia_ea_no allotment_order_no,
APPLICATION_DATE allotment_order_date,
IMP_COMP_DATE+1+po_process_pkg.transit_free_period (IMP_COMP_DATE+1,CARGO_CD,PURPOSE,b.ZONE_ID)+1 rent_start_date,-----free period will start from next day of import completion date
add_months(IMP_COMP_DATE,150) rent_end_date,
PARTY_CD party_code,
case when (select MAX(TO_LOCATION)
from PO_T_TRANSIT_MOVEMENT_CR a
where IA_EA_NO=b.IA_EA_NO) in ('LOC/21','LOC/22','LOC/23') then 'OW' else 'TW' end LOCATION_CODE,
(select sum(QTY)
from PO_T_TRANSIT_MOVEMENT_CR a
where IA_EA_NO=b.IA_EA_NO) QUANTITY,
QTY_TONS,CARGO_CD,QUANTITY_UOM uom,
b.ZONE_ID,PURPOSE I_E_T_FLAG
from
PO_TH_IA_EA b,
PO_TD_IA_EA_CONV_CARGO d,
PO_T_VESSEL_COMPLITION_CR_VW c
where B.VESSEL_NO=C.VESSEL_NO
and B.IA_EA_NO=D.IA_EA_NO
and PURPOSE='I' and b.IA_EA_NO=nvl(f_iaea_no,b.IA_EA_NO);



begin



po_error_trap('f_assess_date:= '||f_assess_date||
 'f_created_by:= '||f_created_by||
 'f_party_cd:= '||f_party_cd||
 'f_zone_id:= '||f_zone_id||
 'f_status_flag:= '||f_status_flag||
 'f_add_edit_flag:= '||f_add_edit_flag||
 'f_process_id:= '||f_process_id||
 'f_demand_note_type:= '||f_demand_note_type||
 'f_iaea_no := '||f_iaea_no);

l_assess_date := TO_DATE(f_assess_date,'DD/MM/RRRR');
--raise ex_already_run;
 if trim(f_add_edit_flag) = 'A' then
 --l_process_id:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_DEMAND_NOTE_ENDORSE','DNG');
 l_process_id:=f_process_id;
 
 l_flag:=substr(f_iaea_no,12,1);
-------------------------
--IMPORT 
------------------------- 
 if l_flag= 'I' then

 for i in c2
 loop

 l_rent_start_date:=i.rent_start_date;

 select count(*)
 into l_cnt
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date; --jan 15
 end if;

 --l_from_date:= greatest(i.rent_start_date,nvl(l_last_assess_date,i.rent_start_date));
 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date);

 create_transit_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code,
 v_free_period_days,
 'I');
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','PO_DEMAND_NOTE_ENDORSE','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 INSERT INTO PO_DEMAND_NOTE_ENDORSE
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,sum(a.RENT_AMOUNT),sysdate,f_created_by,f_zone_id,f_status_flag,f_demand_note_type,'R361',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > nvl ((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCH_ENDORSE
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 --greatest(INTERVAL_START_DATE,l_last_assess_date+1),
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > NVL((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);


 insert into PO_RENT_SCH_DAILY_ENDORSE
 select l_process_id,
 l_assess_date,a.* from PO_RENT_SCHEDULE_DAILY_PROCESS a;

 else
 raise ex_already_run;
 end if;

 end loop;

-------------------------
--EXPORT 
-------------------------
 else 
 for i in c1
 loop

 l_rent_start_date:=i.rent_start_date;

 select count(*)
 into l_cnt
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 Begin
 select max(ASSESS_DATE+1)
 into l_last_assess_date
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date; --jan 15
 end if;

 --l_from_date:= greatest(i.rent_start_date,nvl(l_last_assess_date,i.rent_start_date));
 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date,(i.RENT_END_DATE));

 create_transit_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code,
 v_free_period_days,
 'E'
 );
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','PO_DEMAND_NOTE_ENDORSE','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 INSERT INTO PO_DEMAND_NOTE_ENDORSE
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,sum(a.RENT_AMOUNT),sysdate,f_created_by,f_zone_id,f_status_flag,f_demand_note_type,'R361',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > nvl ((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCH_ENDORSE
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > NVL((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);


 insert into PO_RENT_SCH_DAILY_ENDORSE
 select l_process_id,
 l_assess_date,a.* from PO_RENT_SCHEDULE_DAILY_PROCESS a;

 else
 raise ex_already_run;
 end if;

 end loop;
 end if;
 elsif f_add_edit_flag = 'E' then

 update PO_DEMAND_NOTE_ENDORSE
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;

commit;
raise_application_error(-20001,'Endorsement Process Successful ');

exception when ex_already_run then
dbms_output.put_line(SQLERRM);
rollback;
 raise_application_error(-20001,'Demand note generation Process already done for this date and party');
null;
end;
*/
/*function po_validate_cont_no(f_cont_number varchar2) return number is

v_letter number;
l_valid number:=0;

begin

v_letter := length(f_cont_number);

If v_letter in (10,11) then

 select case when length(f_cont_number)-length(replace(translate(f_cont_number,'abcdefghijklmnopqrstuvwxyz~!#$%^&*()<>,./\|+_-.:";','~'),'')) > 0 then 0 else 1 end
 into l_valid
 from dual;

 return l_valid;
Else
 return l_valid;
End If;

end; */
function Check_HLCUContainer_no(container_no in varchar) return boolean is
c varchar(15);
p number:=1;
q number:=0;
i number;
d char(1);
ds number:=0;
cq number;
begin
c:=rpad(container_no,11,'0');

for i in 1..10
loop
d:=substr(c,i,1);
if i<5 then
if d='H' then
q:=4;
elsif d='L' then
q:=0;
elsif d='C' then
q:=2;
elsif d='U' then
q:=9;
end if;
begin
 select weight into q from check_digit_table where check_char=upper(d);
exception
when no_data_found then
 return false;
 end;
else
q:=to_number(d);
end if;
ds:=ds+q*p;
p:=p*2;
end loop;
cq:=mod(ds,11);
if cq=10 then
cq:=0;
end if;
if cq<>to_number(substr(c,11)) then
return false;
else
return true;
end if;

end;

FUNCTION Check_Frlucontainer_No(container_no IN VARCHAR) RETURN BOOLEAN IS
c VARCHAR(15);
p NUMBER:=1;
q NUMBER:=0;
i NUMBER;
d CHAR(1);
ds NUMBER:=0;
cq NUMBER;
BEGIN
c:=RPAD(container_no,11,'0');
BEGIN
 SELECT COUNT(*) INTO q FROM TRF_T_FRLU_CONTAINERS WHERE container_no=c;
EXCEPTION
WHEN NO_DATA_FOUND THEN
 RETURN FALSE;
 END;
IF Q=0 THEN
 RETURN FALSE;
ELSE
 RETURN TRUE;
END IF;
END;



--FUNCTION Check_Container_No(container_no IN VARCHAR) RETURN BOOLEAN IS
FUNCTION PO_VALIDATE_CONT_NO(F_CONT_NUMBER VARCHAR2) RETURN NUMBER IS
c VARCHAR(15);
p NUMBER:=1;
q NUMBER:=0;
i NUMBER;
d CHAR(1);
ds NUMBER:=0;
cq NUMBER;
container_no varchar(15);
BEGIN
container_no:=F_CONT_NUMBER;
c:=UPPER(RPAD(container_no,11,'0'));
IF SUBSTR(c,1,4)='HLCU' THEN
if Check_Hlcucontainer_No( c ) then
RETURN 1;
else
RETURN 0;
end if;
END IF;
IF SUBSTR(c,1,4) IN ('FRLU','SJDU') THEN
if Check_FRLucontainer_No( c ) then
RETURN 1;
else
RETURN 0;
end if;
END IF;

FOR i IN 1..10
LOOP
d:=SUBSTR(c,i,1);
IF i<5 THEN
BEGIN
 SELECT weight INTO q FROM check_digit_table WHERE check_char=UPPER(d);
EXCEPTION
WHEN NO_DATA_FOUND THEN
 RETURN 0;
 END;
ELSE
q:=TO_NUMBER(d);
END IF;
ds:=ds+q*p;
p:=p*2;
END LOOP;
cq:=MOD(ds,11);
IF cq=10 THEN
cq:=0;
END IF;
IF cq<>TO_NUMBER(SUBSTR(c,11)) THEN
RETURN 0;
ELSE
RETURN 1;
END IF;

END;

function po_get_assessment_value(f_ia_doc_no varchar2) return varchar2 is

 v_wrate number(14,2):=0;
 v_service_tax_amt number(14,2):=0;
 v_tds_amount number(14,2):=0;
 v_service_tax_pct number(14,2):=0;
 v_tds_pct number(14,2):=0;
 v_tot_amt number(14,2):=0;
 l_tds_pct number(14,2):=0;
 l_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_only_service_tax TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_higher_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_ship_store_flag varchar2(1):='N';
begin

begin
select nvl(sum(po_process_pkg.po_wharfage_rate (d.cargo_cd, d.quantity_uom, d.trade_type, h.zone_id,
ROUNDPOINT5((case when nvl(d.QTY_TONS,0) = 0 then d.QUANTITY_WEIGHT else d.QTY_TONS end)), d.fob_cif, h.application_date)),0) rate_w
into v_wrate
from po_th_ia_ea h, po_td_ia_ea_conv_cargo d
where h.ia_ea_no = d.ia_ea_no
and h.ia_ea_amend_srl_no = d.ia_ea_amend_srl_no
and h.ia_ea_no = f_ia_doc_no;

begin
select NVL(SHIP_STORE_FLAG,'N') into l_SHIP_STORE_FLAG
from po_th_ia_ea h
where h.ia_ea_no = f_ia_doc_no;
exception when others then
 l_SHIP_STORE_FLAG := 'N';
end;

if l_SHIP_STORE_FLAG = 'Y' then
 v_wrate:=0;
end if;
/*select CHRGE_PERCENT
into v_service_tax_pct
from PO_M_PAYMENT_HEAD
where upper(trim(SERVICE_DESC)) like '%WHARFAGE%'
and upper(trim(CHRGE_DESC)) like '%SERVICE TAX%';

select CHRGE_PERCENT
into v_tds_pct
from PO_M_PAYMENT_HEAD
where upper(trim(SERVICE_DESC)) like '%WHARFAGE%'
and upper(trim(CHRGE_DESC)) like '%TDS%';*/

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;
 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;
 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 /*l_only_service_tax_amt := (v_wrate * (l_only_service_tax/100));
 l_ref_assess_edu_cess := ((v_wrate * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_h_edu_cess := ((v_wrate * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;*/



 v_wrate:=CEIL(v_wrate);
 l_only_service_tax_amt := (v_wrate * (l_only_service_tax/100));
 l_only_service_tax_amt:=round(l_only_service_tax_amt);
 l_ref_assess_edu_cess := ((v_wrate * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=round(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((v_wrate * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess);

--added by suman
if v_wrate>0 then
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if; 
end if;
v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)));
v_tds_amount :=round((((v_wrate+v_service_tax_amt) * l_tds_pct)/100));

exception when others then
 v_wrate:=0;
end;


--v_tot_amt:=(v_wrate+v_service_tax_amt)-v_tds_amount;
v_tot_amt:=(v_wrate+v_service_tax_amt);
 return '<P>Wharfage Amount(Rs.)= '||to_char(v_wrate,'999999999.90') ||' <P>Service TAX ='||to_char(v_service_tax_amt,'999999999.90')||' <P>Less TDS ='||to_char(v_tds_amount,'999999999.90')||' <P>Total Amount ='||to_char(v_tot_amt,'999999999.90')
 ||'<P>'||to_char(v_wrate,'999999999.90') ||'<P>'||to_char(v_service_tax_amt,'999999999.90')||'<P>'||to_char(v_tds_amount,'999999999.90')||'<P>'||to_char(v_tot_amt,'999999999.90');
 exception
 when others then return 0;
end;

procedure po_endorsement_gen(f_endorse_date varchar2,f_service_cd varchar2,f_ia_ea_no varchar2,f_created_by varchar2,f_status_flag varchar2,f_add_edit_flag varchar2,f_endorsement_no varchar2 default null)
IS
l_REF_ENDORSE_NO varchar2(20);
l_vcn varchar2(20);
l_endorse_date date;
begin
l_endorse_date:=sysdate;
-- po_error_trap('f_endorse_date:-'||f_endorse_date||' f_service_cd:-'||f_service_cd ||' f_ia_ea_no:-'||f_ia_ea_no||' f_created_by:-'||f_created_by||' f_status_flag:-'||f_status_flag||' f_add_edit_flag:-'||f_add_edit_flag||' f_endorsement_no:-'||f_endorsement_no);
 if trim(f_add_edit_flag)='A' then

 --DELETE FROM po_td_endorsement;
 --DELETE FROM po_tH_endorsement;
 select GN_ENDORSE_NO_GEN_FUNC() into l_REF_ENDORSE_NO from dual;



 delete from po_td_endorsement_bkp;

 Insert into PO_TD_ENDORSEMENT_BKP
 (ENDORSEMENT_NO,
 ENDORSEMENT_DTL_SERIAL,
 ENDORSEMENT_DATE,
 PARTY_CODE,
 IA_EA_NO,
 ITEM_NO,
 CARGO_CD,
 TRADE_TYPE,
 QUANTITY_WEIGHT,
 QUANTITY_UOM,
 ENDORSE_AMOUNT,
 SERVICE_TAX_EN,
 TDS_AMT_EN,
 NET_ENDORSE_AMOUNT,
 ASSESSMENT_AMOUNT,
 SERVICE_TAX_ASS,
 TDS_AMT_EN_ASS,
 REFUND_AMT,
 CREATED_ON,
 CREATED_BY)
 select l_REF_ENDORSE_NO ,
 d.ITEM_NO,
 l_endorse_date, h.PARTY_CD,h.IA_EA_NO,d.ITEM_NO,d.CARGO_CD,d.TRADE_TYPE,d.QUANTITY_WEIGHT,
 d.QUANTITY_UOM,
 PO_WHARFAGE_RATE (d.CARGO_CD,
 d.QUANTITY_UOM,
 d.TRADE_TYPE,
 h.ZONE_ID,
 nvl(d.QTY_TONS,d.QUANTITY_WEIGHT),
 d.FOB_CIF,
 l_endorse_date),
 0 SERVICE_TAX_EN,
 0 TDS_AMT_EN,
 0 NET_ENDORSE_AMOUNT,
 PO_WHARFAGE_RATE (d.CARGO_CD,
 d.QUANTITY_UOM,
 d.TRADE_TYPE,
 h.ZONE_ID,
 nvl(d.QTY_TONS,d.QUANTITY_WEIGHT),
 d.FOB_CIF,
 l_endorse_date) ASSESSMENT_AMOUNT,
 0 SERVICE_TAX_ASS,
 0 TDS_AMT_EN_ASS,
 0 REFUND_AMT,
 sysdate,
 h.CREATED_BY
 from PO_TH_IA_EA h,
 PO_TD_IA_EA_CONV_CARGO d
 where h.IA_EA_NO=d.IA_EA_NO
 and h.IA_EA_AMEND_SRL_NO=h.IA_EA_AMEND_SRL_NO
 and trim(h.STATUS_FLAG)='A'
 and h.IA_EA_NO= trim(f_ia_ea_no);

 update PO_TD_ENDORSEMENT_BKP
 set SERVICE_TAX_EN = round((ENDORSE_AMOUNT * .1236),2) ,
 TDS_AMT_EN = round((round((ENDORSE_AMOUNT * .1236),2) + ENDORSE_AMOUNT)* .0225,2) ,
 NET_ENDORSE_AMOUNT = (ENDORSE_AMOUNT+round((ENDORSE_AMOUNT * .1236),2)) - round((round((ENDORSE_AMOUNT * .1236),2) + ENDORSE_AMOUNT)* .0225,2) ,
 SERVICE_TAX_ASS =round((ASSESSMENT_AMOUNT * .1236),2) ,
 TDS_AMT_EN_ASS =round((round((ASSESSMENT_AMOUNT * .1236),2) + ASSESSMENT_AMOUNT)* .0225,2) ,
 REFUND_AMT =((ENDORSE_AMOUNT+round((ENDORSE_AMOUNT * .1236),2)) - round((round((ENDORSE_AMOUNT * .1236),2) + ENDORSE_AMOUNT)* .0225,2)-(ENDORSE_AMOUNT+round((ENDORSE_AMOUNT * .1236),2)))
 - ((ASSESSMENT_AMOUNT+round((ASSESSMENT_AMOUNT * .1236),2)) - round((round((ASSESSMENT_AMOUNT * .1236),2) + ASSESSMENT_AMOUNT)* .0225,2)-(ASSESSMENT_AMOUNT+round((ASSESSMENT_AMOUNT * .1236),2))) ;

 select VCN into l_vcn
 from PO_TH_IA_EA h
 where trim(h.STATUS_FLAG)='A'
 and trim(h.IA_EA_NO)= trim(f_ia_ea_no);

 insert into po_th_endorsement
 select endorsement_no ,
 endorsement_date ,
 l_vcn,
 ia_ea_no ,
 party_code ,
 'S/26',
 sum(endorse_amount) ,
 sum(service_tax_en) ,
 sum(tds_amt_en) ,
 sum(net_endorse_amount) ,
 sum(assessment_amount) ,
 sum(service_tax_ass) ,
 sum(tds_amt_en_ass) ,
 sum(refund_amt) ,
 'S',
 sysdate,
 'ADMIN',
 sysdate,
 'ADMIN'
 from po_td_endorsement_bkp
 group by endorsement_no, endorsement_date, party_code, ia_ea_no;

 insert into po_td_endorsement
 select * from po_td_endorsement_bkp ;

 END IF;
 commit;
 exception when others then
 rollback;
end;

procedure po_error_trap(f_msg varchar2)
is
pragma AUTONOMOUS_TRANSACTION;
begin
 insert into PO_ERROR_LOG values(f_msg);
commit;
exception when others then
rollback;
end;

FUNCTION GN_ENDORSE_NO_GEN_FUNC
RETURN varchar2 IS
l_invoice_no po_th_endorsement.ENDORSEMENT_NO%type;
l_month varchar2 (2);
l_year varchar2 (2);
l_ret_year varchar2 (5);
l_srl_no varchar2 (6);
p_gen_date date;
p_prefix varchar2(5);
BEGIN

p_gen_date :=sysdate;
p_prefix :='WRS';
 /* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(ENDORSEMENT_NO, 11))),0) + 1),6,0)
 INTO l_srl_no
 FROM po_th_endorsement
 where SUBSTR(ENDORSEMENT_NO,1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '000001';
 end;

 l_invoice_no := l_ret_year||'/'||p_prefix||'/'||l_srl_no;

 RETURN (l_invoice_no);
END ;

function PO_GET_WHARFAGE_ASSES_VALUE (f_ia_doc_no varchar2) return NUMBER is

 v_wrate number(14,2):=0;
 v_service_tax_amt number(14,2):=0;
 v_tds_amount number(14,2):=0;
 v_service_tax_pct number(14,2):=0;
 v_tds_pct number(14,2):=0;
 v_tot_amt number(14,2):=0;
 l_tds_pct number(14,2):=0;
 l_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_only_service_tax TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_higher_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%type;

 PRAGMA AUTONOMOUS_TRANSACTION;

begin

begin
select nvl(sum(po_process_pkg.po_wharfage_rate (d.cargo_cd, d.quantity_uom, d.trade_type, h.zone_id, d.quantity_weight, d.fob_cif, h.application_date)),0) rate_w
into v_wrate
from po_th_ia_ea h, po_td_ia_ea_conv_cargo d
where h.ia_ea_no = d.ia_ea_no
and h.ia_ea_amend_srl_no = d.ia_ea_amend_srl_no
and h.ia_ea_no = f_ia_doc_no;

/*select CHRGE_PERCENT
into v_service_tax_pct
from PO_M_PAYMENT_HEAD
where upper(trim(SERVICE_DESC)) like '%WHARFAGE%'
and upper(trim(CHRGE_DESC)) like '%SERVICE TAX%';

select CHRGE_PERCENT
into v_tds_pct
from PO_M_PAYMENT_HEAD
where upper(trim(SERVICE_DESC)) like '%WHARFAGE%'
and upper(trim(CHRGE_DESC)) like '%TDS%';

v_service_tax_amt :=round(((v_wrate * v_service_tax_pct)/100),2);
--v_tds_amount :=round(((v_wrate * v_tds_pct)/100),2);
v_tds_amount :=round((((v_wrate+v_service_tax_amt) * v_tds_pct)/100),2);*/
 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;
 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;
 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 v_wrate:=CEIL(v_wrate);
 l_only_service_tax_amt := (v_wrate * (l_only_service_tax/100));
 l_only_service_tax_amt:=round(l_only_service_tax_amt);
 l_ref_assess_edu_cess := ((v_wrate * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=round(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((v_wrate * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess);
--added by suman
if v_wrate>0 then
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)/100),2);
v_tds_amount :=round((((v_wrate+v_service_tax_amt) * l_tds_pct)/100),2);


exception when others then
 v_wrate:=0;
end;

v_tot_amt:=(v_wrate+v_service_tax_amt)-v_tds_amount;

 return v_tot_amt;
 exception
 when others then return 0;
end;


procedure po_cargo_charge_assessment(p_assess_document_number varchar2) is
v_cargo_code varchar2(10);
v_assessed_zone varchar2(10);
v_party_code varchar2(10);
v_cargo_trade varchar2(10);
v_assess_date date ;
v_assess_dtl_serial number;
v_quantity_weight1 number(14,2);
v_uom1 varchar2(10);
v_cargo_value_cif number(14,2);
v_cargo_value_fob number(14,2);
v_sub_service_type varchar2(10);
v_wharfage_rate number(14,2):=0;
v_service_tax_pct number(14,2):=0;
v_tds_pct number(14,2):=0;
v_service_tax_amt number(14,2):=0;
v_tds_amount number(14,2):=0;
v_tot_amt number(14,2):=0;

begin

select cargo_code, assessed_zone, party_code,cargo_trade, assess_date
into v_cargo_code, v_assessed_zone, v_party_code, v_cargo_trade, v_assess_date
from po_th_charge_assess_tr
where assess_document_number = p_assess_document_number;

select assess_dtl_serial, quantity_weight1, uom1, cargo_value_cif, cargo_value_fob, sub_service_type
into v_assess_dtl_serial, v_quantity_weight1, v_uom1, v_cargo_value_cif, v_cargo_value_fob, v_sub_service_type
from po_td_charge_assess_tr
where assess_document_number = p_assess_document_number
and sub_service_type = 'S/26';

v_wharfage_rate := po_process_pkg.po_wharfage_rate (v_cargo_code, v_uom1 , v_cargo_trade, v_assessed_zone , v_quantity_weight1, greatest(v_cargo_value_cif, v_cargo_value_fob),v_assess_date );

update po_tdofd_assess_pay_tr
set bill_amount = v_wharfage_rate,CHRGE_AMOUNT=v_wharfage_rate
where assess_document_number = p_assess_document_number
and assess_dtl_serial = v_assess_dtl_serial
and upper(chrge_desc) like '%WHARFAGE%';


select CHRGE_PERCENT
into v_service_tax_pct
from PO_M_PAYMENT_HEAD
where upper(trim(SERVICE_DESC)) like '%WHARFAGE%'
and upper(trim(CHRGE_DESC)) like '%SERVICE TAX%';

select CHRGE_PERCENT
into v_tds_pct
from PO_M_PAYMENT_HEAD
where upper(trim(SERVICE_DESC)) like '%WHARFAGE%'
and upper(trim(CHRGE_DESC)) like '%TDS%';


v_service_tax_amt :=round(((v_wharfage_rate * v_service_tax_pct)/100),2);
v_tds_amount :=round(((v_wharfage_rate * v_tds_pct)/100),2);

update po_tdofd_assess_pay_tr
set bill_amount = v_service_tax_amt,CHRGE_AMOUNT=v_service_tax_amt
where assess_document_number = p_assess_document_number
and assess_dtl_serial = v_assess_dtl_serial
and upper(chrge_desc) like '%SERVICE TAX%';

update po_tdofd_assess_pay_tr
set bill_amount = v_tds_amount,CHRGE_AMOUNT=v_tds_amount
where assess_document_number = p_assess_document_number
and assess_dtl_serial = v_assess_dtl_serial
and upper(chrge_desc) like '%TDS%';

update po_td_charge_assess_tr
set ASSESS_SERVICE_AMOUNT=v_wharfage_rate,SERVICE_CHARGE_AMT=v_wharfage_rate
where assess_document_number = p_assess_document_number
and sub_service_type = 'S/26';

v_tot_amt:=(v_wharfage_rate+v_service_tax_amt)-v_tds_amount;

update po_td_charge_assess_tr
set BILL_AMOUNT=v_tot_amt
where assess_document_number = p_assess_document_number
and sub_service_type = 'S/26';

update PO_TH_CHARGE_ASSESS_TR
set ASSESSED_AMOUNT=(select sum(ASSESS_SERVICE_AMOUNT)
from po_td_charge_assess_tr where ASSESS_DOCUMENT_NUMBER=P_ASSESS_DOCUMENT_NUMBER)
where ASSESS_DOCUMENT_NUMBER=P_ASSESS_DOCUMENT_NUMBER;

update PO_TH_CHARGE_ASSESS_TR
set BILL_AMOUNT=(select sum(BILL_AMOUNT)
from po_td_charge_assess_tr where ASSESS_DOCUMENT_NUMBER=P_ASSESS_DOCUMENT_NUMBER)
where ASSESS_DOCUMENT_NUMBER=P_ASSESS_DOCUMENT_NUMBER;

commit;

END;


FUNCTION GEN_PO_ASSESSMENT_NO_FN
 RETURN VARCHAR2 IS
 l_Assessment_No PO_TH_ASSESSMENT.REF_ASSESSMENT_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN
 l_Assessment_No := 'XXX';
 p_gen_date :=sysdate;
 p_prefix :='WRS';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_ASSESSMENT_NO, 7,5))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_ASSESSMENT
 where SUBSTR(REF_ASSESSMENT_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Assessment_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Assessment_No);


 END GEN_PO_ASSESSMENT_NO_FN;
FUNCTION GEN_PO_ASSESS_NO_FN_WHARFAGE (f_appl_no varchar2)
RETURN VARCHAR2
IS
l_ass_no VARCHAR2(25);
BEGIN
 -- select substr(f_appl_no,1,13)||substr(f_appl_no,18,20)||'/WRS' INTO l_ass_no from dual;\
 --select REPLACE(GEN_PO_CFS_NO_FN(),'WRF','WRS') INTO l_ass_no
 --from dual;
 
 l_ass_no:=REPLACE(f_appl_no,'WRF','WRS') ;
RETURN l_ass_no;
END GEN_PO_ASSESS_NO_FN_WHARFAGE;
 FUNCTION GEN_PO_CFS_NO_FN
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_ASSESSMENT.REF_CFS_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='WRF';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_CFS_NO , 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM PO_TH_ASSESSMENT
 where SUBSTR(REF_CFS_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_PO_CFS_NO_FN;
FUNCTION GEN_PO_WHARFAGE_CFS_NO_FN(f_zone_id varchar2 default null)
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_ASSESSMENT.REF_CFS_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 l_zone_id varchar2(6):='ZONE/1';
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='WRF';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;

 begin
 
-- select zone_id
-- into l_zone_id 
-- from gn_active_session;
 l_zone_id:=f_zone_id;
 exception when others then
 l_zone_id:='ZONE/1'; 
 end;
 
 if l_zone_id <> 'ZONE/2' then 
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 else
 if l_month in ('01','02','03') then
 l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
 else
 l_ret_year := 'ZB-'||l_year;
 end if;
 end if;

 begin
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_CFS_NO , 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM PO_TH_ASSESSMENT
 where SUBSTR(REF_CFS_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;


 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_PO_WHARFAGE_CFS_NO_FN;
FUNCTION GEN_PO_ENDORSE_NO_FN(f_zone_id varchar2 default null)
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_ASSESSMENT.REF_CFS_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 l_zone_id varchar2(6):='ZONE/1'; 
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='WRE';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;

 
-- begin

-- select zone_id
-- into l_zone_id 
-- from gn_active_session;
-- 
-- exception when others then
-- l_zone_id:='ZONE/1'; 
-- end;
 
 l_zone_id:=f_zone_id;
 
 if l_zone_id <> 'ZONE/2' then 
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 else
 if l_month in ('01','02','03') then
 l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
 else
 l_ret_year := 'ZB-'||l_year;
 end if;
 end if;

 begin
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_ENDORSEMENT_NO , 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM PO_TH_WHARF_ENDORSEMENT
 where SUBSTR(REF_ENDORSEMENT_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_PO_ENDORSE_NO_FN;
procedure call_proc_wharfage_assessment(f_appl_no varchar2)
is
l_appl_no varchar2(20);
l_appl_name varchar2(20);
l_ref_assessment_no varchar2(20);
l_REF_CFS_NO varchar2(20);
l_assess_date date;
l_userid varchar2(20);

begin

select APPL_NAME,REF_ASSESSMENT_NO,REF_CFS_NO,REF_ASSESSMENT_DATE,CREATED_BY
into l_appl_name,l_ref_assessment_no,l_REF_CFS_NO,l_assess_date,l_userid
from po_th_assessment
where APPL_NO=f_appl_no
and rownum=1;

proc_wharfage_assessment(f_appl_no,l_appl_name,l_ref_assessment_no,l_REF_CFS_NO,l_assess_date,l_userid);

end;
function ROUNDPOINT5(F_NUMBER NUMBER)
RETURN NUMBER
IS
l_fraction number;
l_return number;
BEGIN

 select F_NUMBER-floor(F_NUMBER) into l_fraction from dual;

 if l_fraction <= .4999 and l_fraction >0 then
 l_return := floor(F_NUMBER) + 0.5;
 elsif l_fraction > .4999 then
 l_return := floor(F_NUMBER) + 1;
 else
 l_return := floor(F_NUMBER);
 end if;

 return l_return;
exception when others then
 return F_NUMBER;
END;
procedure proc_wharfage_assessment(f_appl_no varchar2,f_appl_name varchar2,f_ref_assessment_no varchar2,f_REF_CFS_NO varchar2,f_assess_date varchar2,f_userid varchar2)
is
l_tot_assess_amt number(14,5):=0;
l_only_service_tax number(14,5):=0;
l_edu_cess_st number(14,5):=0;
l_higher_edu_cess_st number(14,5):=0;
l_only_service_tax_amt number(14,5):=0;
l_ref_assess_edu_cess number(14,5):=0;
l_ref_assess_h_edu_cess number(14,5):=0;
l_tds_pct number(14,2):=0;
v_service_tax_amt number(14,2):=0;
v_tds_amount number(14,2):=0;
v_total_assess_amount number(14,2):=0;
l_gl_code varchar2(5);
l_draft_cnt number:=0;
l_SHIP_STORE_FLAG varchar2(5):='N';
l_assess_cfs_no varchar2(20);
l_MANIFEST_CARGO_TYPE varchar2(3);
EX_ERROR_1 EXCEPTION;
l_line number:=0;
begin
po_error_trap('f_appl_no '||f_appl_no||' f_appl_name '||f_appl_name||' f_REF_ASSESSMENT_NO '||f_REF_ASSESSMENT_NO||' f_assess_date '||f_assess_date||' '||f_userid);
 select count(1) into l_draft_cnt
 from po_th_assessment
 where APPL_NO=f_appl_no
 and status_flag='D'
 and REF_ASSESSMENT_NO<>f_ref_assessment_no;
l_line:=0;
 begin
 select NVL(SHIP_STORE_FLAG,'N') into l_SHIP_STORE_FLAG
 from po_th_ia_ea h
 where h.ia_ea_no = f_appl_no;
 exception when others then
 l_SHIP_STORE_FLAG := 'N';
 end;

 begin
 select NVL(MANIFEST_CARGO_TYPE,'CON') into l_MANIFEST_CARGO_TYPE
 from po_th_ia_ea h
 where h.ia_ea_no = f_appl_no;
 exception when others then
 l_MANIFEST_CARGO_TYPE := 'CON';
 end;


 if l_draft_cnt > 0 then
 l_line:=1;
 raise EX_ERROR_1;

 end if;

 if f_appl_name = 'IA_EA' then
 l_line:=2;
 --po_error_trap('f_appl_no '||f_appl_no||' f_appl_name '||f_appl_name||' f_REF_ASSESSMENT_NO '||f_REF_ASSESSMENT_NO||' f_assess_date '||f_assess_date||' '||f_userid);
 if l_MANIFEST_CARGO_TYPE = 'CNT' then --container wharfage
 l_line:=3;
 ---assessment details
 insert into po_td_assessment
 select f_ref_assessment_no,f_REF_CFS_NO,
 d.CONTAINER_SRL_NO,'CNT',d.IA_EA_NO,d.CNT_LEN,d.HAZARDIOUS_CARGO,null,d.TRADE_TYPE,
 'C',d.CNT_LEN,'U/8',d.QTY_TONS,
 CT_WHARFAGE_RATE(CNT_LEN,TRADE_TYPE,(select trim(replace(ZONE,'ZONE')) from TC_SA_M_ZONE where ZONE_ID=h.ZONE_ID),CTR_LOAD_CD)* QTY_TONS,
 f_userid,sysdate,null,null,
 CT_WHARFAGE_RATE(CNT_LEN,TRADE_TYPE,(select trim(replace(ZONE,'ZONE')) from TC_SA_M_ZONE where ZONE_ID=h.ZONE_ID),CTR_LOAD_CD)
 from PO_TH_IA_EA h,
 PO_TD_IA_EA_CONT d
 where h.IA_EA_NO=d.IA_EA_NO
 and h.IA_EA_AMEND_SRL_NO=h.IA_EA_AMEND_SRL_NO
 --and h.STATUS_FLAG='A'
 and h.IA_EA_NO=f_appl_no;

 begin ---assessment header

 select
 SUM(CT_WHARFAGE_RATE(CNT_LEN,TRADE_TYPE,(select trim(replace(ZONE,'ZONE')) from TC_SA_M_ZONE where ZONE_ID=h.ZONE_ID),CTR_LOAD_CD)* QTY_TONS)
 into l_tot_assess_amt
 from PO_TH_IA_EA h,
 PO_TD_IA_EA_CONT d
 where h.IA_EA_NO=d.IA_EA_NO
 and h.IA_EA_AMEND_SRL_NO=h.IA_EA_AMEND_SRL_NO
 --and h.STATUS_FLAG='A'
 and h.IA_EA_NO=f_appl_no;
 exception when no_data_found then
 l_tot_assess_amt :=0;
 end;

 else --cargo wharfage
 ---assessment details
 l_line:=4;
 insert into po_td_assessment
 select f_ref_assessment_no,f_REF_CFS_NO,
 d.ITEM_NO,d.CARGO_CD,d.IA_EA_NO,d.ITEM_NO,d.HAZARDIOUS_CARGO,d.FOB_CIF,d.TRADE_TYPE,
 d.CARGO_CATEGORY,d.QUANTITY_WEIGHT,d.QUANTITY_UOM,QTY_TONS,
 decode(l_SHIP_STORE_FLAG,'N',PO_WHARFAGE_RATE (d.CARGO_CD,
 d.QUANTITY_UOM,
 d.TRADE_TYPE,
 h.ZONE_ID,
 d.QUANTITY_WEIGHT,
 d.FOB_CIF,
 to_date(f_assess_date,'dd/mm/rrrr')),0),
 f_userid,sysdate,null,null,
 decode(l_SHIP_STORE_FLAG,'N',
 po_get_wharfage_rate 
 (d.CARGO_CD,
 d.TRADE_TYPE,
 h.ZONE_ID,
 to_date(f_assess_date,'dd/mm/rrrr'))
 ,0)
 from PO_TH_IA_EA h,
 PO_TD_IA_EA_CONV_CARGO d
 where h.IA_EA_NO=d.IA_EA_NO
 and h.IA_EA_AMEND_SRL_NO=h.IA_EA_AMEND_SRL_NO
 --and h.STATUS_FLAG='A'
 and h.IA_EA_NO=f_appl_no;

 begin ---assessment header

 select
 SUM(decode(l_SHIP_STORE_FLAG,'N',PO_WHARFAGE_RATE (d.CARGO_CD,
 d.QUANTITY_UOM,
 d.TRADE_TYPE,
 h.ZONE_ID,
 d.QUANTITY_WEIGHT,
 d.FOB_CIF,
 to_date(f_assess_date,'dd/mm/rrrr')),0))
 into l_tot_assess_amt
 from PO_TH_IA_EA h,
 PO_TD_IA_EA_CONV_CARGO d
 where h.IA_EA_NO=d.IA_EA_NO
 and h.IA_EA_AMEND_SRL_NO=h.IA_EA_AMEND_SRL_NO
 --and h.STATUS_FLAG='A'
 and h.IA_EA_NO=f_appl_no;
 exception when no_data_found then
 l_tot_assess_amt :=0;
 end;

 end if;
 end if;



 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 l_tot_assess_amt:=ceil(l_tot_assess_amt);
 l_only_service_tax_amt := (l_tot_assess_amt * (l_only_service_tax/100));
 l_only_service_tax_amt :=round(l_only_service_tax_amt);
 l_ref_assess_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=round(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess);

--added by suman
if l_tot_assess_amt>0 then
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;

 v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)),2);
 v_tds_amount :=round((((l_tot_assess_amt+v_service_tax_amt) * l_tds_pct)/100),2);
 v_tds_amount:=round(v_tds_amount);
 --v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt)-(v_tds_amount);
 v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt);
 begin

 if l_MANIFEST_CARGO_TYPE='CNT' then

 select FUNC_GET_GL_CODE('CONTAINER'||','||decode(APPL_TYPE,'I','IMPORT','EXPORT')||','||'WHARFAGE')
 into l_gl_code
 from po_th_assessment
 where REF_ASSESSMENT_NO=f_REF_ASSESSMENT_NO and REF_CFS_NO=f_REF_CFS_NO;

 else
 l_line:=5;
 select FUNC_GET_GL_CODE(decode(APPL_TYPE,'I','IMPORT','EXPORT')||','||LOCATION_TYPE||','||CARGO_CONT_TYPE)
 into l_gl_code
 from po_th_assessment
 where REF_ASSESSMENT_NO=f_REF_ASSESSMENT_NO and REF_CFS_NO=f_REF_CFS_NO;

 end if;

 exception when others then
 null;
 l_line:=6;
 end;
 update po_th_assessment
 set REF_ASSESS_AMT=l_tot_assess_amt,
 REF_ASSESS_ST=l_only_service_tax_amt,
 REF_ASSESS_EDU_CESS=l_ref_assess_edu_cess,
 REF_ASSESS_H_EDU_CESS= l_ref_assess_h_edu_cess,
 REF_ASSESS_TDS=v_tds_amount,
 REF_ASSESS_TOT_AMT=v_total_assess_amount,
 GL_CODE=l_gl_code
 where REF_ASSESSMENT_NO=f_REF_ASSESSMENT_NO and REF_CFS_NO=f_REF_CFS_NO;

exception when EX_ERROR_1 then
raise_application_error(-20000,'Pending payment found against previous assessment for the same application');
when others then
 l_line:=7;
 po_error_trap('line no:-'||l_line);
end;

procedure proc_wharfage_endorse_batch(f_vessel_no varchar2,f_endorse_date varchar2,f_userid varchar2,f_zone_id varchar2)
is
cursor c1 is
select IA_EA_NO,IA_EA_FLAG
from PO_T_IA_EA_CLOSURE_CR
where VESSEL_NO =f_vessel_no
and IA_EA_NO not in (select APPL_NO from PO_TH_WHARF_ENDORSEMENT);

f_ref_endorsement_no VARCHAR2(50);
begin

 for i in c1
 loop
 f_ref_endorsement_no:=GEN_PO_ENDORSE_NO_FN(f_zone_id);
 insert into PO_TH_WHARF_ENDORSEMENT
 values
 (
 f_ref_endorsement_no, 
 to_date(f_endorse_date,'dd/mm/rrrr'), 
 null, 
 null, 
 null, 
 (select CALINV_VCN from vs_vsinfo_vw where vessel_no=f_vessel_no), 
 F_VESSEL_NO, 
 null, 
 null, 
 i.IA_EA_NO, 
 i.IA_EA_FLAG, 
 null , 
 null , 
 null , 
 0 , 
 0 , 
 0 , 
 0 , 
 0 , 
 0 , 
 null , 
 null , 
 null , 
 0 , 
 0 , 
 0 , 
 0 , 
 0 , 
 0 , 
 null, 
 null, 
 null, 
 0, 
 0, 
 0, 
 0, 
 0, 
 0, 
 null, 
 null, 
 null, 
 'P', 
 null, 
 null, 
 null, 
 null, 
 null, 
 null, 
 f_zone_id, 
 f_userid, 
 sysdate, 
 null, 
 null, 
 'D', 
 null 
 );
 
 proc_wharfage_endorsement(f_ref_endorsement_no,f_endorse_date,i.IA_EA_NO,f_userid);
 end loop;
commit;
end;

procedure proc_wharfage_endorsement(f_ref_endorsement_no varchar2,f_endorse_date varchar2,f_appl_no varchar2,f_userid varchar2)
is
l_ref_assess_rate NUMBER(12,2):=0;
l_ref_assess_amt NUMBER(12,2):=0;
l_ref_assess_st NUMBER(12,2):=0;
l_ref_assess_edu_cess NUMBER(12,2):=0;
l_ref_assess_h_edu_cess NUMBER(12,2):=0;
l_ref_assess_tds NUMBER(12,2):=0;
l_ref_assess_tot_amt NUMBER(12,2):=0;
l_ref_assessment_no VARCHAR2(20);
l_ref_assessment_date DATE;
l_actual_amt NUMBER(12,2):=0;
l_refund_amt NUMBER(12,2):=0;
l_only_service_tax_amt_actual NUMBER(12,2):=0;
l_ref_actual_edu_cess NUMBER(12,2):=0;
l_ref_actual_h_edu_cess NUMBER(12,2):=0;
l_ref_actual_tds NUMBER(12,2):=0;
l_ref_actual_tot_amt NUMBER(12,2):=0;
l_only_service_tax_amt_refund NUMBER(12,2):=0;
l_ref_refund_edu_cess NUMBER(12,2):=0;
l_ref_refund_h_edu_cess NUMBER(12,2):=0;
l_ref_refund_tds NUMBER(12,2):=0;
l_ref_refund_tot_amt NUMBER(12,2):=0;
l_only_service_tax NUMBER(12,2):=0;
l_edu_cess_st NUMBER(12,2):=0;
l_higher_edu_cess_st NUMBER(12,2):=0;
l_asses_record_cnt NUMBER(12,2):=0;
EX_ENDORSE_DONE EXCEPTION;
l_TR_LIVE_RECORD_SURVEY NUMBER(3):=0;
l_TR_LIVE_RECORD_DO NUMBER(3):=0;
l_TR_LIVE_RECORD_DC NUMBER(3):=0;
l_ASSESS_LIVE_RECORD NUMBER(3):=0;
l_TR_LIVE_RECORD_LS NUMBER(3):=0;
l_tds_pct NUMBER(14,2):=0;
l_gl_code VARCHAR2(5);
l_draft_cnt number:=0;
l_ass_cnt number:=0;
EX_ERROR_1 EXCEPTION;
l_SHIP_STORE_FLAG VARCHAR2(5):='N';
l_assess_cfs_no VARCHAR2(20);
l_MANIFEST_CARGO_TYPE varchar2(3);
l_TRANSSHIP_FLAG varchar2(3);
l_appl_type VARCHAR2(20);
l_location_type VARCHAR2(20);
l_cargo_cont_type VARCHAR2(20);
l_ZONE_ID VARCHAR2(20);
begin
---Actual Amount calculation---start
--po_error_trap(' f_ref_endorsement_no '||f_ref_endorsement_no||' f_endorse_date '||f_endorse_date||' f_appl_no '||f_appl_no);
 select count(1) into l_draft_cnt
 from PO_TH_WHARF_ENDORSEMENT
 where APPL_NO=f_appl_no
 and status_flag='D'
 and ref_endorsement_no <> f_ref_endorsement_no;

 begin
 select NVL(SHIP_STORE_FLAG,'N') into l_SHIP_STORE_FLAG
 from po_th_ia_ea h
 where h.ia_ea_no = f_appl_no;
 exception when others then
 l_SHIP_STORE_FLAG := 'N';
 end;

 begin
 select ZONE_ID into l_ZONE_ID
 from po_th_ia_ea h
 where h.ia_ea_no = f_appl_no;
 exception when others then
 l_ZONE_ID := 'ZONE/1';
 end;

 begin
 select PURPOSE into l_TRANSSHIP_FLAG
 from po_th_ia_ea h
 where h.ia_ea_no = f_appl_no;
 exception when others then
 l_TRANSSHIP_FLAG := 'N';
 l_SHIP_STORE_FLAG := 'N';
 end;
 if l_SHIP_STORE_FLAG = 'Y' then
 l_SHIP_STORE_FLAG := 'Y';
 end if;

 insert into PO_TD_WHARF_ENDORSEMENT_ACTUAL
 select f_ref_endorsement_no,
 d.ITEM_NO,d.CARGO_CD,d.IA_EA_NO,d.ITEM_NO,d.HAZARDIOUS_CARGO,c.ACTUAL_FOB_CIF,d.TRADE_TYPE,
 d.CARGO_CATEGORY,ACTUAL_QUANTITY,
 d.QUANTITY_UOM,
 ACTUAL_QTY_MT,
 decode(l_SHIP_STORE_FLAG,'Y',0,PO_WHARFAGE_RATE (d.CARGO_CD,
 d.QUANTITY_UOM,
 d.TRADE_TYPE,
 h.ZONE_ID,
 ACTUAL_QUANTITY,
 ACTUAL_FOB_CIF,
 to_date(f_endorse_date,'dd/mm/rrrr'))),
 f_userid,sysdate,null,null,
 PO_GET_WHARFAGE_RATE (d.CARGO_CD,
 d.TRADE_TYPE,
 h.ZONE_ID,
 to_date(f_endorse_date,'dd/mm/rrrr'))
 from PO_TH_IA_EA h,
 PO_TD_IA_EA_CONV_CARGO d,
 PO_T_IA_EA_CLOSURE_CR c
 where c.IA_EA_NO=h.IA_EA_NO
 and h.IA_EA_NO=d.IA_EA_NO
 and h.IA_EA_AMEND_SRL_NO=h.IA_EA_AMEND_SRL_NO
 and h.STATUS_FLAG in ('S','A')
 and h.IA_EA_NO=f_appl_no;

 begin

 select
 SUM(decode(l_SHIP_STORE_FLAG,'Y',0,PO_WHARFAGE_RATE (d.CARGO_CD,
 d.QUANTITY_UOM,
 d.TRADE_TYPE,
 h.ZONE_ID,
 ACTUAL_QUANTITY,
 ACTUAL_FOB_CIF,
 to_date(f_endorse_date,'dd/mm/rrrr'))))
 into l_actual_amt
 from PO_TH_IA_EA h,
 PO_TD_IA_EA_CONV_CARGO d,
 PO_T_IA_EA_CLOSURE_CR c
 where c.IA_EA_NO=h.IA_EA_NO
 and h.IA_EA_NO=d.IA_EA_NO
 and h.IA_EA_AMEND_SRL_NO=h.IA_EA_AMEND_SRL_NO
 and h.STATUS_FLAG in ('S','A')
 and h.IA_EA_NO=f_appl_no;
 exception when no_data_found then
 l_actual_amt :=0;
 end;

 l_actual_amt:=ceil(l_actual_amt);
---Assess Amount calculation---start
 begin
 insert into PO_TD_WHARF_ENDORSEMENT_ASSESS
 select
 f_ref_endorsement_no,
 ref_assessment_no,
 ref_assessment_dtl_no,
 ref_cfs_no,
 0,
 cargo_cd,
 appl_no,
 item_no,
 hazardious_cargo,
 fob_cif,
 trade_type,
 cargo_category,
 quantity_weight,
 quantity_uom,
 qty_tons,
 assess_amt,
 created_by,
 created_on,
 modified_by,
 modified_on,
 assess_rate
 from PO_TD_ASSESSMENT
 where APPL_NO=f_appl_no
 and APPL_NO in (select APPL_NO from PO_TH_ASSESSMENT
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y');

 exception when others then
 null;
 end;

 begin
 select count(*)
 into l_ass_cnt
 from PO_TH_ASSESSMENT
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';

 if l_ass_cnt > 0 then
 select min(REF_ASSESSMENT_NO),min(REF_ASSESSMENT_DATE)
 into l_ref_assessment_no,l_ref_assessment_date
 from PO_TH_ASSESSMENT
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';
 else
 l_ref_assessment_no:=GEN_PO_ASSESS_NO_FN_WHARFAGE(f_appl_no);
 end if;

 exception when others then
 l_REF_ASSESS_RATE:=0;
 end;
 begin
 select sum(nvl(REF_ASSESS_AMT,0)),sum(nvl(REF_ASSESS_ST,0)),sum(nvl(REF_ASSESS_EDU_CESS,0)),sum(nvl(REF_ASSESS_H_EDU_CESS,0)),sum(nvl(REF_ASSESS_TDS,0)),sum(nvl(REF_ASSESS_TOT_AMT,0))
 into l_ref_assess_amt,l_ref_assess_st,l_ref_assess_edu_cess,l_ref_assess_h_edu_cess,l_ref_assess_tds,l_ref_assess_tot_amt
 from PO_TH_ASSESSMENT
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';
 exception when others then
 l_ref_assess_amt:=0;
 l_ref_assess_amt:=0;
 l_ref_assess_st:=0;
 l_ref_assess_edu_cess:=0;
 l_ref_assess_h_edu_cess:=0;
 l_ref_assess_tds:=0;
 l_ref_assess_tot_amt:=0;
 end;

 select count(*)
 into l_asses_record_cnt
 from PO_TH_ASSESSMENT
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';

 if l_asses_record_cnt =0 then
 l_ref_assess_amt:=0;
 l_ref_assess_amt:=0;
 l_ref_assess_st:=0;
 l_ref_assess_edu_cess:=0;
 l_ref_assess_h_edu_cess:=0;
 l_ref_assess_tds:=0;
 l_ref_assess_tot_amt:=0;
 end if;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin

 select APPL_TYPE,LOCATION_TYPE,CARGO_CONT_TYPE,GL_CODE
 into l_appl_type,l_location_type,l_cargo_cont_type,l_gl_code
 from PO_TH_ASSESSMENT
 where APPL_NO=f_appl_no;

/* select FUNC_GET_GL_CODE(decode(APPL_TYPE,'I','IMPORT','EXPORT')||','||LOCATION_TYPE||','||CARGO_CONT_TYPE)
 into l_gl_code
 from PO_TH_WHARF_ENDORSEMENT
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;*/
 exception when others then
 null;
 end;

 l_refund_amt:=nvl(l_ref_assess_amt,0)-NVL(l_actual_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_actual_amt:=NVL(l_actual_amt,0);
 l_actual_amt:=CEIL(l_actual_amt);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
 --added by suman
 if l_actual_amt>0 then
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_actual_edu_cess < 1 then
l_ref_actual_edu_cess:=1;
end if;
if l_ref_actual_h_edu_cess < 1 then
l_ref_actual_h_edu_cess:=1;
end if;
end if; 
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);

 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;
--added by suman
if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_refund_edu_cess < 1 then
l_ref_refund_edu_cess:=1;
end if;
if l_ref_refund_h_edu_cess < 1 then
l_ref_refund_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);

--Re assessment record creation in case of Additional Payment
 if l_refund_amt < 0 then

 l_assess_cfs_no:=GEN_PO_WHARFAGE_CFS_NO_FN(l_ZONE_ID);
 begin
 select max(SRL_NO) into l_max_addi_srl_no
 from GN_END_ADDITIONAL_CFS_HIST;

 insert into GN_END_ADDITIONAL_CFS_HIST
 values (l_max_addi_srl_no,f_ref_endorsement_no,l_assess_cfs_no,f_userid,sysdate);
 exception when others then
 null;
 end;
 l_actual_amt:=CEIL(l_actual_amt);
 l_refund_amt:=NVL(l_actual_amt,0)-nvl(l_ref_assess_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;
--added by suman
if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_refund_edu_cess:=1;
end if;
if l_ref_refund_h_edu_cess < 1 then
l_ref_refund_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 insert into PO_TH_ASSESSMENT
 select
 l_ref_assessment_no ,
 to_date(f_endorse_date,'dd/mm/rrrr') ,
 l_assess_cfs_no,
 0,
 VCN,
 VESSEL_NO,
 VESSEL_NAME,
 APPL_NAME,
 APPL_NO ,
 APPL_TYPE,
 LOCATION_TYPE ,
 CARGO_CONT_TYPE ,
 BILL_NO ,
 l_refund_amt,
 l_only_service_tax_amt_refund,
 l_ref_refund_edu_cess ,
 l_ref_refund_h_edu_cess ,
 l_ref_refund_tds ,
 l_ref_refund_tot_amt ,
 null ,
 null,
 null,
 'P' ,
 AGENT_CUSTOMER_ID ,
 BILL_TO_PARTY_ID ,
 SERVICE_CODE ,
 SUB_SERVICE_CODE ,
 GL_CODE ,
 TYPE_OF_TRANSACTION ,
 ZONE_ID ,
 CREATED_BY ,
 CREATED_ON ,
 MODIFIED_BY ,
 MODIFIED_ON ,
 STATUS_FLAG ,
 'A',
 0
 from PO_TH_WHARF_ENDORSEMENT
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;

 insert into PO_TD_ASSESSMENT
 select
 l_ref_assessment_no ,
 l_assess_cfs_no,
 1,
 null,
 APPL_NO,
 null,
 null,
 null,
 null,
 null,
 null,
 null,
 null,
 l_refund_amt,
 CREATED_BY,
 CREATED_ON,
 MODIFIED_BY,
 MODIFIED_ON,
 l_refund_amt
 from PO_TH_WHARF_ENDORSEMENT
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;

 begin
 insert into PO_TD_WHARF_ENDORSEMENT_ASSESS
 select
 f_ref_endorsement_no,
 l_ref_assessment_no ,
 ref_assessment_dtl_no,
 l_assess_cfs_no,
 0,
 cargo_cd,
 appl_no,
 item_no,
 hazardious_cargo,
 fob_cif,
 trade_type,
 cargo_category,
 quantity_weight,
 quantity_uom,
 qty_tons,
 assess_amt,
 created_by,
 created_on,
 modified_by,
 modified_on,
 assess_rate
 from PO_TD_ASSESSMENT
 where APPL_NO=f_appl_no
 and REF_CFS_NO=l_assess_cfs_no
 and APPL_NO in (select APPL_NO from PO_TH_ASSESSMENT
 where APPL_NO=f_appl_no and REF_CFS_NO=l_assess_cfs_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y');

 exception when others then
 null;
 end;

 begin
 select sum(nvl(REF_ASSESS_AMT,0)),sum(nvl(REF_ASSESS_ST,0)),sum(nvl(REF_ASSESS_EDU_CESS,0)),sum(nvl(REF_ASSESS_H_EDU_CESS,0)),sum(nvl(REF_ASSESS_TDS,0)),sum(nvl(REF_ASSESS_TOT_AMT,0))
 into l_ref_assess_amt,l_ref_assess_st,l_ref_assess_edu_cess,l_ref_assess_h_edu_cess,l_ref_assess_tds,l_ref_assess_tot_amt
 from PO_TH_ASSESSMENT
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';
 exception when others then
 l_ref_assess_amt:=0;
 l_ref_assess_amt:=0;
 l_ref_assess_st:=0;
 l_ref_assess_edu_cess:=0;
 l_ref_assess_h_edu_cess:=0;
 l_ref_assess_tds:=0;
 l_ref_assess_tot_amt:=0;
 end;
 l_actual_amt:=CEIL(l_actual_amt);
 l_refund_amt:=nvl(l_ref_assess_amt,0)-NVL(l_actual_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_actual_amt:=NVL(l_actual_amt,0);

 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual := ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess := ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess := ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds := ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
 --added by suman
 if l_actual_amt>0 then 
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_actual_edu_cess < 1 then
l_ref_actual_edu_cess:=1;
end if;
if l_ref_actual_h_edu_cess < 1 then
l_ref_actual_h_edu_cess:=1;
end if;
 end if; 
 
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund := ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess := ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess := ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds := ROUND(l_ref_refund_tds);
--added by suman
 if l_refund_amt>0 then
 if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_refund_edu_cess < 1 then
l_ref_refund_edu_cess:=1;
end if;
if l_ref_refund_h_edu_cess < 1 then
l_ref_refund_h_edu_cess:=1;
end if;
end if;
 
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 end if;

 update PO_TH_WHARF_ENDORSEMENT
 set
 REF_ASSESSMENT_NO =l_ref_assessment_no,
 REF_ASSESS_AMT =nvl(l_ref_assess_amt,0),
 REF_ASSESS_ST =nvl(l_ref_assess_st,0),
 REF_ASSESS_EDU_CESS =nvl(l_ref_assess_edu_cess,0) ,
 REF_ASSESS_H_EDU_CESS =nvl(l_ref_assess_h_edu_cess,0),
 REF_ASSESS_TDS =nvl(l_ref_assess_tds,0),
 REF_ASSESS_TOT_AMT =nvl(l_ref_assess_tot_amt,0),
 REF_ACTUAL_AMT =nvl(l_actual_amt,0),
 REF_ACTUAL_ST =nvl(l_only_service_tax_amt_actual,0),
 REF_ACTUAL_EDU_CESS =nvl(l_ref_actual_edu_cess,0),
 REF_ACTUAL_H_EDU_CESS =nvl(l_ref_actual_h_edu_cess,0),
 REF_ACTUAL_TDS =nvl(l_ref_actual_tds,0),
 REF_ACTUAL_TOT_AMT =nvl(l_ref_actual_tot_amt,0),
 REF_REFUND_AMT =nvl(l_refund_amt,0),
 REF_REFUND_ST =nvl(l_only_service_tax_amt_refund,0),
 REF_REFUND_EDU_CESS =nvl(l_ref_refund_edu_cess,0),
 REF_REFUND_H_EDU_CESS =nvl(l_ref_refund_h_edu_cess,0),
 REF_REFUND_TDS =nvl(l_ref_refund_tds,0),
 REF_REFUND_TOT_AMT =nvl(l_ref_refund_tot_amt,0),
 GL_CODE =l_gl_code
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;

commit;
exception
when EX_ERROR_1 then
raise_application_error(-20000,'Pending payment found against previous endorsement for the same application');
when EX_ENDORSE_DONE then
raise_application_error(-20000,'Endorsement already done..no more transaction found for endorsement');
when others then
raise_application_error(-20000,SQLERRM);
rollback;
end;

FUNCTION GEN_PO_ASSESS_NO_FN_WEIGHMENT (f_appl_no varchar2)
RETURN VARCHAR2
IS
l_ass_no VARCHAR2(20);
BEGIN
 select substr(f_appl_no,1,13)||substr(f_appl_no,18,20)||'/WES' INTO l_ass_no from dual;
RETURN l_ass_no;
END GEN_PO_ASSESS_NO_FN_WEIGHMENT;
 FUNCTION GEN_PO_CFS_NO_FN_WEIGHMENT(f_zone_id varchar2 default null)
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_WEIGHMENT_ASSESS.REF_CFS_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 l_zone_id varchar2(6):='ZONE/1';
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='WMT';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;

 
-- begin
-- 
-- select zone_id
-- into l_zone_id 
-- from gn_active_session;
-- 
-- exception when others then
-- l_zone_id:='ZONE/1'; 
-- end;
-- 
 l_zone_id:=f_zone_id;
 
 if l_zone_id <> 'ZONE/2' then 
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 else
 if l_month in ('01','02','03') then
 l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
 else
 l_ret_year := 'ZB-'||l_year;
 end if;
 end if;

 begin
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_CFS_NO , 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM PO_TH_WEIGHMENT_ASSESS
 where SUBSTR(REF_CFS_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_PO_CFS_NO_FN_WEIGHMENT;
 FUNCTION GEN_PO_ENDORSE_NO_FN_WEIGHMENT(f_zone_id varchar2 default null)
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_WEIGHMENT_ENDORSE.REF_CFS_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 l_zone_id varchar2(6):='ZONE/1';
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='WME';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;

 begin
 
 select zone_id
 into l_zone_id 
 from gn_active_session;
 
 exception when others then
 l_zone_id:='ZONE/1'; 
 end;

 l_zone_id:=f_zone_id; 
 if l_zone_id <> 'ZONE/2' then 
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 else
 if l_month in ('01','02','03') then
 l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
 else
 l_ret_year := 'ZB-'||l_year;
 end if;
 end if;

 begin
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_ENDORSEMENT_NO , 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM PO_TH_WEIGHMENT_ENDORSE
 where SUBSTR(REF_ENDORSEMENT_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_PO_ENDORSE_NO_FN_WEIGHMENT;
procedure proc_weighment_assessment(f_qty number,f_ref_assessment_no varchar2,f_ref_cfs_no varchar2,f_assess_date varchar2,f_userid varchar2)
is
l_tot_assess_amt number(14,5):=0;
l_assess_rate number(12,2);
l_only_service_tax number(14,5):=0;
l_edu_cess_st number(14,5):=0;
l_higher_edu_cess_st number(14,5):=0;
l_only_service_tax_amt number(14,5):=0;
l_ref_assess_edu_cess number(14,5):=0;
l_ref_assess_h_edu_cess number(14,5):=0;
l_tds_pct number(14,2):=0;
v_service_tax_amt number(14,2):=0;
v_tds_amount number(14,2):=0;
v_total_assess_amount number(14,2):=0;
l_gl_code varchar2(5);
l_draft_cnt number:=0;
EX_ERROR_1 EXCEPTION;
BEGIN
 select count(1) into l_draft_cnt
 from PO_TH_WEIGHMENT_ASSESS
 where APPL_NO=(select appl_no from PO_TH_WEIGHMENT_ASSESS where REF_ASSESSMENT_NO=f_ref_assessment_no)
 and status_flag='D'
 and ref_cfs_no<>f_ref_cfs_no;

 if l_draft_cnt > 0 then

 delete from PO_TH_WEIGHMENT_ASSESS
 where APPL_NO=(select appl_no from PO_TH_WEIGHMENT_ASSESS where REF_ASSESSMENT_NO=f_ref_assessment_no)
 and status_flag='D'
 and ref_cfs_no=f_ref_cfs_no
 and ref_assessment_no=f_ref_assessment_no;

 raise EX_ERROR_1;
 end if;

 begin
 /*select CHRGE_BASE into l_assess_rate
 from PO_M_PAYMENT_HEAD
 where UPPER(CHRGE_DESC) like 'WEIGHMENT%'
 and to_date(f_assess_date,'dd/mm/rrrr') between EFFECT_FROM_DT and nvl(EFFECT_TO_DT,to_date(f_assess_date,'dd/mm/rrrr'));*/
 select SHORT_NAME into l_assess_rate
 from PO_M_TABDET_PCS
 where tabtype='WG'
 and FIELD_CODE=(select max(FIELD_CODE) from PO_M_TABDET_PCS
 where tabtype='WG');

 exception when others then
 l_assess_rate:=0;
 end;

 l_tot_assess_amt:=l_assess_rate*f_qty;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select FUNC_GET_GL_CODE(SERVICE_CODE)
 into l_gl_code
 from PO_TH_WEIGHMENT_ASSESS
 where REF_ASSESSMENT_NO=f_REF_ASSESSMENT_NO and REF_CFS_NO=f_ref_cfs_no;
 exception when others then
 null;
 end;
 l_tot_assess_amt:=CEIL(l_tot_assess_amt);
 l_only_service_tax_amt := (l_tot_assess_amt * (l_only_service_tax/100));
 l_only_service_tax_amt :=round(l_only_service_tax_amt);
 l_ref_assess_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=round(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess);

--added by suamn
if l_tot_assess_amt>0 then
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)),2);
 v_tds_amount :=round((((l_tot_assess_amt+v_service_tax_amt) * l_tds_pct)/100),2);
 v_tds_amount:=round(v_tds_amount);
 --v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt)-(v_tds_amount);
 v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt);

 update PO_TH_WEIGHMENT_ASSESS
 set
 RATE_OF_WEIGHMENT= l_assess_rate,
 REF_ASSESS_AMT=l_tot_assess_amt,
 REF_ASSESS_ST=l_only_service_tax_amt,
 REF_ASSESS_EDU_CESS=l_ref_assess_edu_cess,
 REF_ASSESS_H_EDU_CESS= l_ref_assess_h_edu_cess,
 REF_ASSESS_TDS=v_tds_amount,
 REF_ASSESS_TOT_AMT=v_total_assess_amount,
 GL_CODE=l_gl_code
 where REF_ASSESSMENT_NO=f_REF_ASSESSMENT_NO and REF_CFS_NO=f_ref_cfs_no;
exception
when EX_ERROR_1 then
raise_application_error(-20000,'Pending payment found against previous assessment for the same application');
when others then
 raise_application_error(-20000,SQLERRM);
END;
procedure proc_weighment_endorsement(f_ref_endorsement_no varchar2,f_endorse_date varchar2,f_appl_no varchar2,f_userid varchar2)
is
l_weighment_rate NUMBER(12,2):=0;
l_weighment_qty NUMBER(12,3):=0;
l_assess_qty_in_ton NUMBER(12,3):=0;
l_ref_assess_rate NUMBER(12,2):=0;
l_ref_assess_amt NUMBER(12,2):=0;
l_ref_assess_st NUMBER(12,2):=0;
l_ref_assess_edu_cess NUMBER(12,2):=0;
l_ref_assess_h_edu_cess NUMBER(12,2):=0;
l_ref_assess_tds NUMBER(12,2):=0;
l_ref_assess_tot_amt NUMBER(12,2):=0;
l_ref_assessment_no VARCHAR2(20);
l_ref_assessment_date DATE;
l_actual_amt NUMBER(12,2):=0;
l_refund_amt NUMBER(12,2):=0;
l_only_service_tax_amt_actual NUMBER(12,2):=0;
l_ref_actual_edu_cess NUMBER(12,2):=0;
l_ref_actual_h_edu_cess NUMBER(12,2):=0;
l_ref_actual_tds NUMBER(12,2):=0;
l_ref_actual_tot_amt NUMBER(12,2):=0;
l_only_service_tax_amt_refund NUMBER(12,2):=0;
l_ref_refund_edu_cess NUMBER(12,2):=0;
l_ref_refund_h_edu_cess NUMBER(12,2):=0;
l_ref_refund_tds NUMBER(12,2):=0;
l_ref_refund_tot_amt NUMBER(12,2):=0;
l_only_service_tax NUMBER(12,2):=0;
l_edu_cess_st NUMBER(12,2):=0;
l_higher_edu_cess_st NUMBER(12,2):=0;
l_cntt NUMBER(12,2):=0;
l_asses_record_cnt NUMBER(12,2):=0;
EX_ENDORSE_DONE EXCEPTION;
l_TR_LIVE_RECORD NUMBER(3):=0;
l_ASSESS_LIVE_RECORD NUMBER(3):=0;
l_tds_pct number(14,2):=0;
l_gl_code varchar2(5);
l_draft_cnt number:=0;
l_ass_cnt number:=0;
l_assess_cfs_no varchar2(20);
EX_ERROR_1 EXCEPTION;
begin
--po_error_trap('f_appl_no '||f_appl_no||' f_REF_endorse_NO '||f_ref_endorsement_no||' f_endorse_date'||f_endorse_date||' '||f_userid);
 select count(1) into l_draft_cnt
 from PO_TH_WEIGHMENT_ENDORSE
 where APPL_NO=(select appl_no from PO_TH_WEIGHMENT_ENDORSE where REF_ENDORSEMENT_NO=f_ref_endorsement_no)
 and status_flag='D'
 and REF_ENDORSEMENT_NO<>f_ref_endorsement_no;



 if l_draft_cnt > 0 then

 /* delete from PO_TH_WEIGHMENT_ENDORSE
 where APPL_NO=(select appl_no from PO_TH_WEIGHMENT_ENDORSE where REF_ENDORSEMENT_NO=f_ref_endorsement_no)
 and status_flag='D'
 and REF_ENDORSEMENT_NO=f_ref_endorsement_no;*/

 --raise EX_ERROR_1;
 NULL;
 end if;
 select count(*) into l_cntt
 from PO_TH_WEIGHMENT_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no;

 select count(*) into l_TR_LIVE_RECORD
 from PO_T_WEIGHMENT_TR
 where IA_EA_NO=f_appl_no
 and NVL(WEIGHMENT_CLOUSER,'N') <> 'Y';

 select count(*) into l_ASSESS_LIVE_RECORD
 from PO_TH_WEIGHMENT_ASSESS
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';

 if l_TR_LIVE_RECORD = 0 and l_ASSESS_LIVE_RECORD = 0 then
 DELETE FROM PO_TH_WEIGHMENT_ENDORSE WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;
 COMMIT;
 raise EX_ENDORSE_DONE;
 end if;


 po_error_trap('l_cntt '||l_cntt);
 begin
 select sum(nvl(QTY_TONNAGE,0))
 into l_weighment_qty
 from PO_T_WEIGHMENT_TR
 where IA_EA_NO=f_appl_no
 and NVL(WEIGHMENT_CLOUSER,'N') <> 'Y';
 exception when others then
 l_weighment_qty:=0;
 end;

 begin
 /*select CHRGE_BASE into l_weighment_rate
 from PO_M_PAYMENT_HEAD
 where UPPER(CHRGE_DESC) like 'WEIGHMENT%'
 and to_date(f_endorse_date,'dd/mm/rrrr') between EFFECT_FROM_DT and nvl(EFFECT_TO_DT,to_date(f_endorse_date,'dd/mm/rrrr'));*/
 select SHORT_NAME into l_weighment_rate
 from PO_M_TABDET_PCS
 where tabtype='WG'
 and FIELD_CODE=(select max(FIELD_CODE) from PO_M_TABDET_PCS
 where tabtype='WG');
 exception when others then
 l_weighment_rate:=0;
 end;

 begin
 select sum(nvl(ASSESS_QTY_IN_TON,0)),sum(nvl(REF_ASSESS_AMT,0)),sum(nvl(REF_ASSESS_ST,0)),sum(nvl(REF_ASSESS_EDU_CESS,0)),sum(nvl(REF_ASSESS_H_EDU_CESS,0)),sum(nvl(REF_ASSESS_TDS,0)),sum(nvl(REF_ASSESS_TOT_AMT,0))
 into l_assess_qty_in_ton,l_ref_assess_amt,l_ref_assess_st,l_ref_assess_edu_cess,l_ref_assess_h_edu_cess,l_ref_assess_tds,l_ref_assess_tot_amt
 from PO_TH_WEIGHMENT_ASSESS
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';

 exception when others then
 l_REF_ASSESS_AMT:=0;
 end;

 begin

 select count(*)
 into l_ass_cnt
 from PO_TH_WEIGHMENT_ASSESS
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';

 if l_ass_cnt > 0 then
 select min(RATE_OF_WEIGHMENT),min(REF_ASSESSMENT_NO),min(REF_ASSESSMENT_DATE)
 into l_ref_assess_rate,l_ref_assessment_no,l_ref_assessment_date
 from PO_TH_WEIGHMENT_ASSESS
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';
 else
 l_ref_assessment_no:=GEN_PO_ASSESS_NO_FN_WEIGHMENT(f_appl_no);
 end if;

 exception when others then
 l_ref_assessment_no:=f_ref_endorsement_no;
 end;

 select count(*)
 into l_asses_record_cnt
 from PO_TH_WEIGHMENT_ASSESS
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';

 if l_asses_record_cnt =0 then
 l_ref_assess_amt:=0;
 l_ref_assess_amt:=0;
 l_ref_assess_st:=0;
 l_ref_assess_edu_cess:=0;
 l_ref_assess_h_edu_cess:=0;
 l_ref_assess_tds:=0;
 l_ref_assess_tot_amt:=0;
 end if;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin
 select FUNC_GET_GL_CODE(SERVICE_CODE)
 into l_gl_code
 from PO_TH_WEIGHMENT_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no;
 exception when others then
 null;
 end;

 l_actual_amt:=l_weighment_rate*l_weighment_qty;
 l_actual_amt:= NVL(l_actual_amt,0);
 l_actual_amt:=CEIL(l_actual_amt);
 l_refund_amt:=nvl(l_ref_assess_amt,0)-nvl(l_actual_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 -- l_refund_amt:=nvl(l_actual_amt,0)-nvl(l_ref_assess_amt,0);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
--added by suman
if l_actual_amt>0 then
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);

 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 
--added by suman 
 if l_refund_amt>0 then 
 if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 --Re assessment record creation in case of Additional Payment
 if l_refund_amt < 0 then
 l_assess_cfs_no:=GEN_PO_CFS_NO_FN_WEIGHMENT('ZONE/1');

 begin
 select max(SRL_NO) into l_max_addi_srl_no
 from GN_END_ADDITIONAL_CFS_HIST;

 insert into GN_END_ADDITIONAL_CFS_HIST
 values (l_max_addi_srl_no,f_ref_endorsement_no,l_assess_cfs_no,f_userid,sysdate);
 exception when others then
 null;
 end;

 l_refund_amt:=NVL(l_actual_amt,0)-nvl(l_ref_assess_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;

--added by suamn

if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if; 
end if;

 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 insert into PO_TH_WEIGHMENT_ASSESS
 select
 l_ref_assessment_no ,
 to_date(f_endorse_date,'dd/mm/rrrr') ,
 l_assess_cfs_no,
 0,
 VCN,
 VESSEL_NO,
 VESSEL_NAME,
 APPL_NAME,
 APPL_NO,
 APPL_TYPE,
 BILL_NO,
 nvl(ACTUAL_QTY_IN_TON,0)-nvl(ASSESS_QTY_IN_TON,0),
 l_weighment_rate,
 l_refund_amt,
 l_only_service_tax_amt_refund,
 l_ref_refund_edu_cess ,
 l_ref_refund_h_edu_cess ,
 l_ref_refund_tds ,
 l_ref_refund_tot_amt ,
 null,
 null,
 null,
 'P',
 AGENT_CUSTOMER_ID,
 BILL_TO_PARTY_ID,
 SERVICE_CODE,
 SUB_SERVICE_CODE,
 GL_CODE,
 TYPE_OF_TRANSACTION,
 ZONE_ID,
 CREATED_BY,
 CREATED_ON,
 MODIFIED_BY,
 MODIFIED_ON,
 STATUS_FLAG,
 'N'
 from PO_TH_WEIGHMENT_ENDORSE
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;


 begin
 select sum(nvl(REF_ASSESS_AMT,0)),sum(nvl(REF_ASSESS_ST,0)),sum(nvl(REF_ASSESS_EDU_CESS,0)),sum(nvl(REF_ASSESS_H_EDU_CESS,0)),sum(nvl(REF_ASSESS_TDS,0)),sum(nvl(REF_ASSESS_TOT_AMT,0))
 into l_ref_assess_amt,l_ref_assess_st,l_ref_assess_edu_cess,l_ref_assess_h_edu_cess,l_ref_assess_tds,l_ref_assess_tot_amt
 from PO_TH_WEIGHMENT_ASSESS
 where APPL_NO=f_appl_no
 and NVL(ENDORSED_FLAG,'N') <> 'Y';
 exception when others then
 l_ref_assess_amt:=0;
 l_ref_assess_amt:=0;
 l_ref_assess_st:=0;
 l_ref_assess_edu_cess:=0;
 l_ref_assess_h_edu_cess:=0;
 l_ref_assess_tds:=0;
 l_ref_assess_tot_amt:=0;
 end;

 l_refund_amt:=nvl(l_ref_assess_amt,0)-NVL(l_actual_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_actual_amt:=NVL(l_actual_amt,0);
 l_actual_amt:=CEIL(l_actual_amt);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
 --added by suman
 if l_actual_amt>0 then
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;

--added by suman
if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 end if;

 update PO_TH_WEIGHMENT_ENDORSE
 set
 REF_ASSESSMENT_NO =l_ref_assessment_no,
 REF_ASSESSMENT_DATE =l_ref_assessment_date,
 ASSESS_QTY_IN_TON =l_assess_qty_in_ton,
 RATE_ASSESS =l_ref_assess_rate,
 REF_ASSESS_AMT =l_ref_assess_amt,
 REF_ASSESS_ST =l_ref_assess_st,
 REF_ASSESS_EDU_CESS =l_ref_assess_edu_cess ,
 REF_ASSESS_H_EDU_CESS =l_ref_assess_h_edu_cess,
 REF_ASSESS_TDS =l_ref_assess_tds,
 REF_ASSESS_TOT_AMT =l_ref_assess_tot_amt,
 ACTUAL_QTY_IN_TON =l_weighment_qty,
 RATE_ACTUAL =l_weighment_rate,
 REF_ACTUAL_AMT =l_actual_amt,
 REF_ACTUAL_ST =l_only_service_tax_amt_actual,
 REF_ACTUAL_EDU_CESS =l_ref_actual_edu_cess,
 REF_ACTUAL_H_EDU_CESS =l_ref_actual_h_edu_cess,
 REF_ACTUAL_TDS =l_ref_actual_tds,
 REF_ACTUAL_TOT_AMT =l_ref_actual_tot_amt,
 REF_REFUND_AMT =l_refund_amt,
 REF_REFUND_ST =l_only_service_tax_amt_refund,
 REF_REFUND_EDU_CESS =l_ref_refund_edu_cess,
 REF_REFUND_H_EDU_CESS =l_ref_refund_h_edu_cess,
 REF_REFUND_TDS =l_ref_refund_tds,
 REF_REFUND_TOT_AMT =l_ref_refund_tot_amt,
 GL_CODE=l_gl_code
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;

 /* UPDATE PO_T_WEIGHMENT_TR
 set WEIGHMENT_CLOUSER='Y'
 where IA_EA_NO=f_appl_no;

 update PO_TH_WEIGHMENT_ASSESS
 set ENDORSED_FLAG='Y'
 where APPL_NO=f_appl_no;*/

commit;
exception
when EX_ERROR_1 then
raise_application_error(-20000,'Pending payment found against previous endorsement for the same application');
when EX_ENDORSE_DONE then
raise_application_error(-20000,'Endorsement already done..no more transaction found for endorsement');
when others then
dbms_output.put_line(SQLERRM);
rollback;
end;
 FUNCTION GEN_PO_ENDORSE_NO_FN_DEMURRAGE(f_zone_id varchar2)
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_DEMU_ENDORSEMENT.REF_ENDORSEMENT_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 l_zone_id varchar2(6):='ZONE/1';
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='TDE';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;

-- begin
-- 
-- select zone_id
-- into l_zone_id 
-- from gn_active_session;
-- 
-- exception when others then
-- l_zone_id:='ZONE/1'; 
-- end;
-- 
 l_zone_id:=f_zone_id;
 if l_zone_id <> 'ZONE/2' then 
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 else
 if l_month in ('01','02','03') then
 l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
 else
 l_ret_year := 'ZB-'||l_year;
 end if;
 end if;
 begin
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_ENDORSEMENT_NO , 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM PO_TH_DEMU_ENDORSEMENT
 where SUBSTR(REF_ENDORSEMENT_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_PO_ENDORSE_NO_FN_DEMURRAGE;
 FUNCTION GEN_PO_ENDORSE_NO_FN_FIN_POST
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_FINANCE_POST.REFERENCE_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='CFP';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REFERENCE_NO , 7,5))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_FINANCE_POST
 where SUBSTR(REFERENCE_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_PO_ENDORSE_NO_FN_FIN_POST;
procedure proc_demurrage_endorsement
(f_ref_endorsement_no varchar2,
f_endorse_date varchar2,
f_party_cd varchar2,
f_zone_id varchar2,
f_demand_note_type varchar2,
f_appl_no varchar2,
f_appl_type varchar2,
f_userid varchar2
)
is
l_ref_assess_rate NUMBER(12,2) :=0;
l_ref_assess_amt NUMBER(12,2) :=0;
l_only_service_tax_amt_assess NUMBER(12,2) :=0;
l_ref_assess_edu_cess NUMBER(12,2) :=0;
l_ref_assess_h_edu_cess NUMBER(12,2) :=0;
l_ref_assess_tds NUMBER(12,2) :=0;
l_ref_assess_tot_amt NUMBER(12,2) :=0;
l_ref_assessment_no VARCHAR2(20) :=0;
l_ref_assessment_date DATE;
l_actual_amt NUMBER(12,2) :=0;
l_refund_amt NUMBER(12,2) :=0;
l_only_service_tax_amt_actual NUMBER(12,2) :=0;
l_ref_actual_edu_cess NUMBER(12,2) :=0;
l_ref_actual_h_edu_cess NUMBER(12,2) :=0;
l_ref_actual_tds NUMBER(12,2) :=0;
l_ref_actual_tot_amt NUMBER(12,2) :=0;
l_only_service_tax_amt_refund NUMBER(12,2) :=0;
l_ref_refund_edu_cess NUMBER(12,2) :=0;
l_ref_refund_h_edu_cess NUMBER(12,2) :=0;
l_ref_refund_tds NUMBER(12,2) :=0;
l_ref_refund_tot_amt NUMBER(12,2) :=0;
l_only_service_tax NUMBER(12,2) :=0;
l_edu_cess_st NUMBER(12,2) :=0;
l_higher_edu_cess_st NUMBER(12,2) :=0;
l_tds_pct NUMBER(14,2) :=0;
l_gl_code varchar2(5);
l_asses_record_cnt NUMBER(5) :=0;
l_assess_cfs_no varchar2(20);
l_demand_note_id varchar2(20);
l_cfs_not_gen number:=0;
ex_cfs_not_gen EXCEPTION;
begin
--po_error_trap(f_ref_endorsement_no||'--'||
--f_endorse_date||'--'||
--f_party_cd||'--'||
--f_zone_id||'--'||
--f_demand_note_type||'--'||
--f_appl_no||'--'||
--f_appl_type||'--'||
--f_userid);
 
 select count(*)
 into l_cfs_not_gen
 from 
 PO_DEMAND_NOTE_DATA
 where
 ALLOTMENT_ORDER_NO=f_appl_no
 and STATUS_FLAG='S'
 and DEMAND_NOTE_ID not in (select DEMAND_NOTE_ID from CT_T_ASSESS_DEMAND_NOTE);
 
 if l_cfs_not_gen > 0 then
 raise ex_cfs_not_gen;
 end if;
 
 begin
 PO_ENDORSE_DEMAND_NOTE_GEN(f_endorse_date,
 f_userid,
 f_party_cd,
 f_zone_id,
 'S',
 'A',
 f_ref_endorsement_no,
 f_demand_note_type,
 f_appl_no);
 commit;
 exception when others then
 po_error_trap(' ERROR--'||SQLERRM);
 rollback;
 end;

 begin
 if f_demand_note_type = 'D' then
 insert into PO_TD_DEMU_ENDORSEMENT_ASSESS
 select
 f_ref_endorsement_no,
 a.PROCESS_ID,
 SCHEDULE_ID,
 a.PROCESS_ID,
 0,
 a.PROCESS_ID,
 a.ASSESS_DATE,
 a.ALLOTMENT_ORDER_NO,
 a.PARTY_CODE,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 a.RENT_AMOUNT,
 a.RENT_AMOUNT,
 a.CREATED_BY,
 a.CREATED_ON,
 a.CREATED_BY,
 a.CREATED_ON,
 b.DEMAND_NOTE_ID
 from PO_RENT_SCHEDULE_DATA a,PO_DEMAND_NOTE_DATA b
 where a.PROCESS_ID=b.PROCESS_ID
 and a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_TYPE=f_demand_note_type
 and a.PARTY_CODE=b.PARTY_CODE
 --and a.PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and b.ALLOTMENT_ORDER_NO =f_appl_no;--in (select STORE_ORDER_ID from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 else
 insert into PO_TD_DEMU_ENDORSEMENT_ASSESS
 select
 f_ref_endorsement_no,
 a.PROCESS_ID,
 SCHEDULE_ID,
 a.PROCESS_ID,
 0,
 a.PROCESS_ID,
 a.ASSESS_DATE,
 a.ALLOTMENT_ORDER_NO,
 a.PARTY_CODE,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 a.RENT_AMOUNT,
 a.RENT_AMOUNT,
 a.CREATED_BY,
 a.CREATED_ON,
 a.CREATED_BY,
 a.CREATED_ON,
 b.DEMAND_NOTE_ID
 from PO_RENT_SCHEDULE_DATA a,PO_DEMAND_NOTE_DATA b
 where a.PROCESS_ID=b.PROCESS_ID
 and a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_TYPE=f_demand_note_type
 and a.PARTY_CODE=b.PARTY_CODE
 --and a.PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and b.ALLOTMENT_ORDER_NO =f_appl_no;
 --and b.ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 null;
 end;

 select count(*)
 into l_asses_record_cnt
 from PO_TD_DEMU_ENDORSEMENT_ASSESS
 where ref_endorsement_no=f_ref_endorsement_no;

 if l_asses_record_cnt =0 then
 l_ref_assess_amt:=0;
 l_ref_assess_amt:=0;
 --l_ref_assess_st:=0;
 l_ref_assess_edu_cess:=0;
 l_ref_assess_h_edu_cess:=0;
 l_ref_assess_tds:=0;
 l_ref_assess_tot_amt:=0;
 end if;

 begin
 if f_demand_note_type = 'D' then
 insert into
 PO_TD_DEMU_ENDORSEMENT_ACTUAL
 select
 f_ref_endorsement_no,
 SCHEDULE_ID,
 a.PROCESS_ID,
 a.ASSESS_DATE,
 a.ALLOTMENT_ORDER_NO,
 a.PARTY_CODE,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 a.RENT_AMOUNT,
 a.RENT_AMOUNT,
 a.CREATED_BY,
 a.CREATED_ON,
 a.CREATED_BY,
 a.CREATED_ON
 from PO_RENT_SCH_ENDORSE a,PO_DEMAND_NOTE_ENDORSE b
 where a.PROCESS_ID=b.PROCESS_ID
 and a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_TYPE=f_demand_note_type
 and a.PARTY_CODE=b.PARTY_CODE
 --and a.PARTY_CODE= f_party_cd
 and b.ALLOTMENT_ORDER_NO =f_appl_no;
 --and b.ALLOTMENT_ORDER_NO in (select STORE_ORDER_ID from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 else
 insert into
 PO_TD_DEMU_ENDORSEMENT_ACTUAL
 select
 f_ref_endorsement_no,
 SCHEDULE_ID,
 a.PROCESS_ID,
 a.ASSESS_DATE,
 a.ALLOTMENT_ORDER_NO,
 a.PARTY_CODE,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 a.RENT_AMOUNT,
 a.RENT_AMOUNT,
 a.CREATED_BY,
 a.CREATED_ON,
 a.CREATED_BY,
 a.CREATED_ON
 from PO_RENT_SCH_ENDORSE a,PO_DEMAND_NOTE_ENDORSE b
 where a.PROCESS_ID=b.PROCESS_ID
 and a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_TYPE=f_demand_note_type
 and a.PARTY_CODE=b.PARTY_CODE
 --and a.PARTY_CODE= f_party_cd
 and b.ALLOTMENT_ORDER_NO =f_appl_no;
 --and b.ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 null;
 end;

 begin
 if f_demand_note_type = 'D' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 --and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO =f_appl_no;
 --and ALLOTMENT_ORDER_NO in (select STORE_ORDER_ID from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 else
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 --and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO =f_appl_no;
 --and ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 l_ref_assess_amt:=0;
 end;

 begin
 if f_demand_note_type = 'D' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_actual_amt
 from PO_DEMAND_NOTE_ENDORSE
 where DEMAND_NOTE_TYPE=f_demand_note_type
 --and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO =f_appl_no;
 --and ALLOTMENT_ORDER_NO in (select STORE_ORDER_ID from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 else
 select sum(nvl(RENT_AMOUNT,0))
 into l_actual_amt
 from PO_DEMAND_NOTE_ENDORSE
 where DEMAND_NOTE_TYPE=f_demand_note_type
 --and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO =f_appl_no;
 --and ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 l_actual_amt:=0;
 end;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin
 select FUNC_GET_GL_CODE(decode(APPL_TYPE,'I','IMPORT','EXPORT')||','||CARGO_CONT_TYPE)
 into l_gl_code
 from PO_TH_DEMU_ENDORSEMENT
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no;
 exception when others then
 null;
 end;
 l_ref_assess_amt:=CEIL(l_ref_assess_amt);
 l_actual_amt:=CEIL(l_actual_amt);
 l_refund_amt:=nvl(l_ref_assess_amt,0)-nvl(l_actual_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_only_service_tax_amt_assess := (l_ref_assess_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_assess :=ROUND(l_only_service_tax_amt_assess);
 l_ref_assess_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=ROUND(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=ROUND(l_ref_assess_h_edu_cess);
 l_ref_assess_tds := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)*(l_tds_pct/100);
 l_ref_assess_tds :=ROUND(l_ref_assess_tds);
 --l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)-l_ref_assess_tds;
 
 --added by suamn
 if l_ref_assess_amt>0 then
 if l_only_service_tax_amt_assess < 1 then
 l_only_service_tax_amt_assess:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
 --added by suman
 if l_actual_amt>0 then 
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if; 
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund := ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*l_ref_refund_tds;
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 
--added by suman
if l_refund_amt>0 then 
 if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-(l_refund_amt*(l_tds_pct/100));
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 if l_refund_amt < 0 then
 --bhole
 l_assess_cfs_no:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_RENT_SCHEDULE_DATA','DNG');
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 begin
 select max(SRL_NO) into l_max_addi_srl_no
 from GN_END_ADDITIONAL_CFS_HIST;

 insert into GN_END_ADDITIONAL_CFS_HIST
 values (l_max_addi_srl_no,f_ref_endorsement_no,l_assess_cfs_no,f_userid,sysdate);
 exception when others then
 null;
 end;

 l_refund_amt:=NVL(l_actual_amt,0)-nvl(l_ref_assess_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;
--added by suman
if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 insert into PO_TD_DEMU_ENDORSEMENT_ASSESS
 select
 MAX(REF_ENDORSEMENT_NO),
 l_assess_cfs_no,
 1,
 l_assess_cfs_no,
 0,
 l_assess_cfs_no,
 sysdate,
 MAX(ALLOTMENT_ORDER_NO),
 MAX(PARTY_CODE),
 1,
 MIN(INTERVAL_START_DATE),
 MAX(INTERVAL_END_DATE),
 round(MAX(INTERVAL_END_DATE)-MIN(INTERVAL_START_DATE)),
 null,
 null UNIT_AREA,
 null RENTED_AREA,
 l_refund_amt,
 l_refund_amt,
 MAX(CREATED_BY),
 MAX(CREATED_ON),
 MAX(MODIFIED_BY),
 MAX(MODIFIED_ON),
 l_demand_note_id
 from PO_TD_DEMU_ENDORSEMENT_ACTUAL
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no;

 INSERT INTO PO_DEMAND_NOTE_DATA
 select
 l_assess_cfs_no,
 max(ASSESS_DATE),
 ALLOTMENT_ORDER_NO,
 PARTY_CODE,
 l_refund_amt RENT_AMOUNT,
 min(CREATED_ON),
 CREATED_BY,
 'ZONE/1',
 'S',
 'D',
 decode((select PURPOSE from po_th_ia_ea where IA_EA_NO=ALLOTMENT_ORDER_NO),'I','R361','R362'),
 0,
 l_demand_note_id,0,0,0,0,0
 from PO_TD_DEMU_ENDORSEMENT_ASSESS
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no
 group by ALLOTMENT_ORDER_NO,PARTY_CODE,CREATED_BY ;

 insert into PO_RENT_SCHEDULE_DATA
 select
 l_assess_cfs_no,
 MAX(ASSESS_DATE),
 ALLOTMENT_ORDER_NO,
 PARTY_CODE,
 min(SCHEDULE_ID),
 min(INTERVAL_START_DATE),
 max(INTERVAL_END_DATE),
 sum(INTERVAL_DAYS),
 0 RENT_RATE,
 0 UNIT_AREA,
 0 RENTED_AREA,
 l_refund_amt,
 min(CREATED_ON),
 CREATED_BY
 from PO_TD_DEMU_ENDORSEMENT_ASSESS
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no
 group by ALLOTMENT_ORDER_NO,PARTY_CODE,CREATED_BY ;
 --and rownum=1;


 begin
 if f_demand_note_type = 'D' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 --and PARTY_CODE= f_party_cd
 and ALLOTMENT_ORDER_NO =f_appl_no;
 --and STATUS_FLAG='S'
 --and ALLOTMENT_ORDER_NO in (select STORE_ORDER_ID from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 else
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 --and PARTY_CODE= f_party_cd
 and ALLOTMENT_ORDER_NO =f_appl_no;
 --and STATUS_FLAG='S'
 --and ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 l_ref_assess_amt:=0;
 end;
 l_ref_assess_amt:=CEIL(l_ref_assess_amt);
 l_only_service_tax_amt_assess := (l_ref_assess_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_assess :=ROUND(l_only_service_tax_amt_assess);
 l_ref_assess_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=ROUND(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=ROUND(l_ref_assess_h_edu_cess);
 l_ref_assess_tds := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)*(l_tds_pct/100);
 l_ref_assess_tds :=ROUND(l_ref_assess_tds);
 --l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)-l_ref_assess_tds;
-- added by suamn
if l_ref_assess_amt>0 then
if l_only_service_tax_amt_assess < 1 then
 l_only_service_tax_amt_assess:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess);

 l_refund_amt:=NVL(l_actual_amt,0)-nvl(l_ref_assess_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_actual_amt:=NVL(l_actual_amt,0);
 l_actual_amt:=CEIL(l_actual_amt);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
--added by suamn
if l_actual_amt>0 then
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*l_ref_refund_tds;
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-(l_refund_amt*(l_tds_pct/100));
--added by suman
if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 end if;

 update PO_TH_DEMU_ENDORSEMENT
 set
 REF_ASSESS_AMT =l_ref_assess_amt,
 REF_ASSESS_ST =l_only_service_tax_amt_assess,
 REF_ASSESS_EDU_CESS =l_ref_assess_edu_cess ,
 REF_ASSESS_H_EDU_CESS =l_ref_assess_h_edu_cess,
 REF_ASSESS_TDS =l_ref_assess_tds,
 REF_ASSESS_TOT_AMT =l_ref_assess_tot_amt,
 REF_ACTUAL_AMT =l_actual_amt,
 REF_ACTUAL_ST =l_only_service_tax_amt_actual,
 REF_ACTUAL_EDU_CESS =l_ref_actual_edu_cess,
 REF_ACTUAL_H_EDU_CESS =l_ref_actual_h_edu_cess,
 REF_ACTUAL_TDS =l_ref_actual_tds,
 REF_ACTUAL_TOT_AMT =l_ref_actual_tot_amt,
 REF_REFUND_AMT =l_refund_amt,
 REF_REFUND_ST =l_only_service_tax_amt_refund,
 REF_REFUND_EDU_CESS =l_ref_refund_edu_cess,
 REF_REFUND_H_EDU_CESS =l_ref_refund_h_edu_cess,
 REF_REFUND_TDS =l_ref_refund_tds,
 REF_REFUND_TOT_AMT =l_ref_refund_tot_amt,
 GL_CODE =decode(APPL_TYPE,'I','R361','E','R362') 
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;

commit;
exception 
when ex_cfs_not_gen then
 raise_application_error('-20001','CFS generation pending against some demand note for this application');
when others then
po_error_trap(SQLERRM);
--raise_application_error('-20001',SQLERRM);
--dbms_output.put_line(SQLERRM);
rollback;
end;
 FUNCTION GEN_PO_BILL_NO_FN_WHARF_ASS
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_ASSESSMENT.BILL_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='WA';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(BILL_NO , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_ASSESSMENT
 where SUBSTR(BILL_NO, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);


 END ;
 FUNCTION GEN_PO_BILL_NO_FN_WHARF_END
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_WHARF_ENDORSEMENT.BILL_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='WE';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(BILL_NO , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_WHARF_ENDORSEMENT
 where SUBSTR(BILL_NO, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);

 END ;
FUNCTION GEN_PO_BILL_NO_FN_WEIGH_ASS
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_WEIGHMENT_ASSESS.BILL_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='GA';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(BILL_NO , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_WEIGHMENT_ASSESS
 where SUBSTR(BILL_NO, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);


 END ;
 FUNCTION GEN_PO_BILL_NO_FN_WEIGH_END
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_WEIGHMENT_ENDORSE.BILL_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='GE';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(BILL_NO , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_WEIGHMENT_ENDORSE
 where SUBSTR(BILL_NO, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);


 END ;
 FUNCTION GEN_PO_BILL_NO_FN_DEMU_END
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_DEMU_ENDORSEMENT.BILL_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='DE';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(BILL_NO , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_DEMU_ENDORSEMENT
 where SUBSTR(BILL_NO, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);


 END ;
 FUNCTION GEN_PO_BILL_NO_FIN_POST_END
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_FINANCE_POST.BILL_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='FP';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(BILL_NO , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_FINANCE_POST
 where SUBSTR(BILL_NO, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);


 END ;
 FUNCTION GEN_PO_BILL_NO_MISC
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_MISC_ASSESSMENT.BILL_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='MS';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(BILL_NO , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_MISC_ASSESSMENT
 where SUBSTR(BILL_NO, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);


 END ;

FUNCTION GEN_PO_MISC_NO_FN
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_MISC_ASSESSMENT.MISC_ASSESSMENT_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='MSC';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(MISC_ASSESSMENT_NO, 7,5))),0) + 1),4,0)
 INTO l_srl_no
 FROM PO_TH_MISC_ASSESSMENT
 where SUBSTR(MISC_ASSESSMENT_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_PO_MISC_NO_FN;

procedure proc_misc_assessment(f_assess_amt number,f_misc_assessment_no varchar2,f_assess_date varchar2,f_userid varchar2)
is
l_tot_assess_amt number(14,5):=0;
l_assess_rate number(12,2);
l_only_service_tax number(14,5):=0;
l_edu_cess_st number(14,5):=0;
l_higher_edu_cess_st number(14,5):=0;
l_only_service_tax_amt number(14,5):=0;
l_ref_assess_edu_cess number(14,5):=0;
l_ref_assess_h_edu_cess number(14,5):=0;
BEGIN

 l_tot_assess_amt:=f_assess_amt;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 l_only_service_tax_amt := (l_tot_assess_amt * (l_only_service_tax/100));
 l_ref_assess_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_h_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;

--added by suamn
if l_tot_assess_amt>0 then
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;

 update PO_TH_MISC_ASSESSMENT
 set
 REF_ASSESS_AMT=l_tot_assess_amt,
 REF_ASSESS_ST=l_only_service_tax_amt,
 REF_ASSESS_EDU_CESS=l_ref_assess_edu_cess,
 REF_ASSESS_H_EDU_CESS= l_ref_assess_h_edu_cess,
 REF_ASSESS_TDS=l_tot_assess_amt*.0225,
 REF_ASSESS_TOT_AMT=(l_tot_assess_amt+l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)-(l_tot_assess_amt*.0225)
 where MISC_ASSESSMENT_NO=f_MISC_ASSESSMENT_NO ;
exception when others then
 raise_application_error(20000,SQLERRM);
END;
 FUNCTION GEN_PO_CNFASC_NO
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_CNFASC_PCS.CNFASC_DOCUMENT_NUMBER%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='CN';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(CNFASC_DOCUMENT_NUMBER , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_CNFASC_PCS
 where SUBSTR(CNFASC_DOCUMENT_NUMBER, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);


 END ;
PROCEDURE GEN_PAY_REALISED_UPDATE_PCS(f_bill_no varchar2)
is
l_count_cnfasc number:=0;
l_net_amt number(12,3):=0;
l_bank_transaction_date date;
begin
 begin
 select NET_AMOUNT,BANK_TRANSACTION_DATE into l_net_amt,l_bank_transaction_date
 from PO_TH_PAYSTS_PCS
 where BILL_NUMBER=f_bill_no;
 exception when others then
 l_net_amt:=0;
 end;

 begin
 select count(*) into l_count_cnfasc
 from PO_TH_CNFASC_PCS
 where PORT_ASSESSMENT_NO=f_bill_no
 and NET_PAYABLE=l_net_amt;
 exception when others then
 l_count_cnfasc:=0;
 end;

 if l_count_cnfasc = 1 then
 begin
 update GN_TH_INVOICE
 set PAYMENT_REALISED_FLAG='Y',
 PAYMENT_REALISED_ON=l_bank_transaction_date
 where BILL_NO=f_bill_no and PAYMENT_MODE='P';
 commit;
 exception when others then
 rollback;
 end;
 end if ;

end;

procedure po_endorse_rental_gen
(
 f_assess_date VARCHAR2,
 f_created_by varchar2,
 f_party_cd varchar2 default null,
 f_zone_id varchar2,
 f_status_flag varchar2,
 f_add_edit_flag varchar2,
 f_process_id varchar2 default null,
 f_demand_note_type varchar2,
 f_appl_no varchar2
)
is
 l_process_id varchar2(20);
 l_cnt number;
 ex_already_run EXCEPTION;
 l_vacation_date date;
 l_last_assess_date date;
 l_from_date date;
 l_to_date date;
 l_assess_date date;
v_free_period_days number:=0;
l_process_data_cnt number:=0;

/*cursor c1 is
select allotment_order_no,allotment_order_date,rent_start_date,rent_end_date,party_code,LOCATION_CODE,quantity,uom,ZONE_ID
from po_t_rent_req_tr
where trim(status_flag)='A'
and PARTY_CODE = nvl(f_party_cd,PARTY_CODE)
and ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where IA_EA_NO=f_appl_no);*/

cursor c1 is
select allotment_order_no,allotment_order_date,allotment_order_date rent_start_date,rent_end_date,party_code,LOCATION_CODE,
(select sum(TOTAL_AREA) from po_td_rent_req_tr where RENT_REQ_DOCUMENT_NO=h.RENT_REQ_DOCUMENT_NO) quantity,uom,ZONE_ID
from po_t_rent_req_tr h
where trim(status_flag)='A' ---Jan 18 --S to A
and PARTY_CODE = nvl(f_party_cd,PARTY_CODE);

cursor c2 is
select STORE_ORDER_ID allotment_order_no,STORE_ORDER_DATE allotment_order_date,ALLOC_FROM_DATE rent_start_date,
ALLOC_TO_DATE rent_end_date,PARTY_CD party_code,WAREHOUSE_TYPE LOCATION_CODE,QUANTITY,UOM,ZONE_ID,CARGO_CD,I_E_T_FLAG
from PO_T_STORE_ORDER
where trim(nvl(STORE_ORDER_CLOSER,'N'))='N'
and PARTY_CD = nvl(f_party_cd,PARTY_CD);

begin
--po_error_trap('f_assess_date '||f_assess_date||' f_created_by'||
-- f_created_by||' f_party_cd '||
-- f_party_cd ||' f_zone_id'||
-- f_zone_id ||' f_status_flag'||
-- f_status_flag||' f_add_edit_flag'||
-- f_add_edit_flag||' f_process_id'||
-- f_process_id||' f_demand_note_type'||
-- f_demand_note_type);
l_assess_date := TO_DATE(f_assess_date,'DD/MM/RRRR');
--raise ex_already_run;
 if trim(f_demand_note_type)='R' Then
 if trim(f_add_edit_flag) = 'A' then
 l_process_id:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_RENTAL_SCH_ENDORSE','RNT');

 for i in c1
 loop

 select count(*)
 into l_cnt
 from PO_RENTAL_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 if l_cnt = 0 then

 Begin

 select VACATION_ON
 into l_vacation_date
 from PO_T_RENT_VAC_TR
 where ALLOTMENT_ORDER_NO = i.allotment_order_no;

 Exception
 when others then
 l_vacation_date := l_assess_date;
 End;

 if l_vacation_date is null then
 l_vacation_date := l_assess_date;
 end if;

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENTAL_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date <=l_assess_date
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date,l_vacation_date);

 create_rent_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code
 );
 select count(*)
 into l_process_data_cnt
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code;

 if l_process_data_cnt > 0 then
 INSERT INTO PO_RENTAL_ENDORSE
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,sum(a.RENT_AMOUNT),sysdate,f_created_by,f_zone_id,f_status_flag,f_demand_note_type
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENTAL_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO
 and PARTY_CODE=i.party_code)
 /*and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)*/
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENTAL_SCH_ENDORSE
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENTAL_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO
 and PARTY_CODE=i.party_code)
 and a.PARTY_CODE=i.party_code;

 end if;
 else
 raise ex_already_run;
 end if;

 end loop;

 elsif f_add_edit_flag = 'E' then

 update PO_RENTAL_ENDORSE
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;

 end if;
commit;
raise_application_error(-20001,'Endorsement Process Successful ');
exception when ex_already_run then
dbms_output.put_line(SQLERRM);
rollback;
 raise_application_error(-20001,'Rental Process already done for this date and party');
end;

procedure proc_rental_endorsement
(f_ref_endorsement_no varchar2,
f_endorse_date varchar2,
f_party_cd varchar2,
f_zone_id varchar2,
f_demand_note_type varchar2,
f_appl_no varchar2,
f_appl_type varchar2,
f_userid varchar2,
f_adj_flag varchar2
)
is
l_ref_assess_rate NUMBER(12,2):=0;
l_ref_assess_amt NUMBER(12,2):=0;
l_only_service_tax_amt_assess NUMBER(12,2):=0;
l_ref_assess_edu_cess NUMBER(12,2):=0;
l_ref_assess_h_edu_cess NUMBER(12,2):=0;
l_ref_assess_tds NUMBER(12,2):=0;
l_ref_assess_tot_amt NUMBER(12,2):=0;
l_ref_assessment_no VARCHAR2(20):=0;
l_ref_assessment_date DATE;
l_actual_amt NUMBER(12,2):=0;
l_refund_amt NUMBER(12,2):=0;
l_only_service_tax_amt_actual NUMBER(12,2):=0;
l_ref_actual_edu_cess NUMBER(12,2):=0;
l_ref_actual_h_edu_cess NUMBER(12,2):=0;
l_ref_actual_tds NUMBER(12,2):=0;
l_ref_actual_tot_amt NUMBER(12,2):=0;
l_only_service_tax_amt_refund NUMBER(12,2):=0;
l_ref_refund_edu_cess NUMBER(12,2):=0;
l_ref_refund_h_edu_cess NUMBER(12,2):=0;
l_ref_refund_tds NUMBER(12,2):=0;
l_ref_refund_tot_amt NUMBER(12,2):=0;
l_only_service_tax NUMBER(12,2):=0;
l_edu_cess_st NUMBER(12,2):=0;
l_higher_edu_cess_st NUMBER(12,2):=0;
l_tds_pct NUMBER(14,2):=0;
l_gl_code varchar2(5);
l_asses_record_cnt NUMBER(5) :=0;
l_assess_cfs_no varchar2(20);
l_demand_note_id varchar2(20);
begin
po_error_trap(' f_ref_endorsement_no '
||f_ref_endorsement_no||' f_endorse_date '||f_endorse_date||' f_party_cd'||f_party_cd
||' sp '||f_zone_id||' sp '||f_demand_note_type||' sp '||f_appl_type||' sp '||f_userid);
 begin
 po_endorse_rental_gen(f_endorse_date,
 f_userid,
 f_party_cd,
 f_zone_id,
 'S',
 'A',
 f_ref_endorsement_no,
 f_demand_note_type,
 f_appl_no);
 commit;
 exception when others then
 rollback;
 end;

 begin
 if f_demand_note_type = 'R' then
 insert into PO_TD_RENTAL_ASSESS_ENDORSE
 select
 f_ref_endorsement_no,
 a.PROCESS_ID,
 SCHEDULE_ID,
 a.PROCESS_ID,
 0,
 a.PROCESS_ID,
 a.ASSESS_DATE,
 a.ALLOTMENT_ORDER_NO,
 a.PARTY_CODE,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 a.RENT_AMOUNT,
 a.RENT_AMOUNT,
 a.CREATED_BY,
 a.CREATED_ON,
 a.CREATED_BY,
 a.CREATED_ON,
 b.DEMAND_NOTE_ID
 from PO_RENT_SCHEDULE_DATA a,PO_DEMAND_NOTE_DATA b
 where a.PROCESS_ID=b.PROCESS_ID
 and a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_TYPE=f_demand_note_type
 and a.PARTY_CODE=b.PARTY_CODE
 and a.PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 --and b.ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 and b.ALLOTMENT_ORDER_NO=f_appl_no;
 end if;
 exception when others then
 null;
 end;

 select count(*)
 into l_asses_record_cnt
 from PO_TD_RENTAL_ASSESS_ENDORSE
 where ref_endorsement_no=f_ref_endorsement_no;

 if l_asses_record_cnt =0 then
 l_ref_assess_amt:=0;
 l_ref_assess_amt:=0;
 l_only_service_tax_amt_assess:=0;
 l_ref_assess_edu_cess:=0;
 l_ref_assess_h_edu_cess:=0;
 l_ref_assess_tds:=0;
 l_ref_assess_tot_amt:=0;
 end if;

 begin
 if f_demand_note_type = 'R' then
 insert into
 PO_TD_RENTAL_ACTUAL_ENDORSE
 select
 f_ref_endorsement_no,
 SCHEDULE_ID,
 a.PROCESS_ID,
 a.ASSESS_DATE,
 a.ALLOTMENT_ORDER_NO,
 a.PARTY_CODE,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 a.RENT_AMOUNT,
 a.RENT_AMOUNT,
 a.CREATED_BY,
 a.CREATED_ON,
 a.CREATED_BY,
 a.CREATED_ON
 from PO_RENTAL_SCH_ENDORSE a,PO_RENTAL_ENDORSE b
 where a.PROCESS_ID=b.PROCESS_ID
 and a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_TYPE=f_demand_note_type
 and a.PARTY_CODE=b.PARTY_CODE
 and a.PARTY_CODE= f_party_cd
 and b.ALLOTMENT_ORDER_NO=f_appl_no; 
 -- and b.ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 null;
 end;

 begin
 if f_demand_note_type = 'R' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO=f_appl_no;
 --and ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 l_ref_assess_amt:=0;
 end;

 begin
 if f_demand_note_type = 'R' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_actual_amt
 from PO_RENTAL_ENDORSE
 where DEMAND_NOTE_TYPE=f_demand_note_type
 and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO=f_appl_no;
 --and ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 l_actual_amt:=0;
 end;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'po.tdsVal.rental';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin
 /*select FUNC_GET_GL_CODE('CONTAINER,INSIDE,RENTAL')
 into l_gl_code
 from PO_TH_RENTAL_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no;*/
 l_gl_code:='R231';
 exception when others then
 null;
 end;
 l_refund_amt:=NVL(l_ref_assess_amt,0)-nvl(l_actual_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_only_service_tax_amt_assess := (l_ref_assess_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_assess :=ROUND(l_only_service_tax_amt_assess);
 l_ref_assess_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=ROUND(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=ROUND(l_ref_assess_h_edu_cess);
 l_ref_assess_tds := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)*(l_tds_pct/100);
 l_ref_assess_tds :=ROUND(l_ref_assess_tds);
 --l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)-l_ref_assess_tds ;
 
 --added by suman
 if l_ref_assess_amt>0 then
 if l_only_service_tax_amt_assess < 1 then
 l_only_service_tax_amt_assess:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 
 l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;

--added by suman
if l_actual_amt>0 then
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if; 
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;

--added by suamn
if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 if l_refund_amt < 0 then
 --bhole
 l_assess_cfs_no:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_RENT_SCHEDULE_DATA','DNG');
 select GN_TRAN_PRIMARY_KEY_GEN_FN('RDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 begin
 select max(SRL_NO) into l_max_addi_srl_no
 from GN_END_ADDITIONAL_CFS_HIST;

 insert into GN_END_ADDITIONAL_CFS_HIST
 values (l_max_addi_srl_no,f_ref_endorsement_no,l_assess_cfs_no,f_userid,sysdate);
 exception when others then
 null;
 end;

 l_refund_amt:=NVL(l_actual_amt,0)-nvl(l_ref_assess_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;

--added by suman
if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 insert into PO_TD_RENTAL_ASSESS_ENDORSE
 select
 MAX(REF_ENDORSEMENT_NO),
 l_assess_cfs_no,
 1,
 l_assess_cfs_no,
 0,
 l_assess_cfs_no,
 sysdate,
 MAX(ALLOTMENT_ORDER_NO),
 MAX(PARTY_CODE),
 1,
 MIN(INTERVAL_START_DATE),
 MAX(INTERVAL_END_DATE),
 round(MAX(INTERVAL_END_DATE)-MIN(INTERVAL_START_DATE)),
 null,
 null UNIT_AREA,
 null RENTED_AREA,
 l_refund_amt,
 l_refund_amt,
 MAX(CREATED_BY),
 MAX(CREATED_ON),
 MAX(MODIFIED_BY),
 MAX(MODIFIED_ON),
 l_demand_note_id
 from PO_TD_RENTAL_ACTUAL_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no;

 INSERT INTO PO_DEMAND_NOTE_DATA
 select
 l_assess_cfs_no,
 max(ASSESS_DATE),
 ALLOTMENT_ORDER_NO,
 PARTY_CODE,
 l_refund_amt RENT_AMOUNT,
 min(CREATED_ON),
 CREATED_BY,
 'ZONE/1',
 'S',
 'D',
 'R332',
 0,
 l_demand_note_id,0,0,0,0,0
 from PO_TD_RENTAL_ASSESS_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no
 group by ALLOTMENT_ORDER_NO,PARTY_CODE,CREATED_BY ;

 insert into PO_RENT_SCHEDULE_DATA
 select
 l_assess_cfs_no,
 MAX(ASSESS_DATE),
 ALLOTMENT_ORDER_NO,
 PARTY_CODE,
 min(SCHEDULE_ID),
 min(INTERVAL_START_DATE),
 max(INTERVAL_END_DATE),
 sum(INTERVAL_DAYS),
 0 RENT_RATE,
 0 UNIT_AREA,
 0 RENTED_AREA,
 l_refund_amt,
 min(CREATED_ON),
 CREATED_BY
 from PO_TD_RENTAL_ASSESS_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no
 group by ALLOTMENT_ORDER_NO,PARTY_CODE,CREATED_BY ;
 --and rownum=1;


 begin
 if f_demand_note_type = 'D' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 and PARTY_CODE= f_party_cd
 and ALLOTMENT_ORDER_NO=f_appl_no;
 --and STATUS_FLAG='S'
 --and ALLOTMENT_ORDER_NO in (select STORE_ORDER_ID from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 else
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 and PARTY_CODE= f_party_cd
 and ALLOTMENT_ORDER_NO=f_appl_no;
 --and STATUS_FLAG='S'
 --and ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where I_E_T_FLAG=f_appl_type and IA_EA_NO=f_appl_no);
 end if;
 exception when others then
 l_ref_assess_amt:=0;
 end;
 l_ref_assess_amt:=CEIL(l_ref_assess_amt);
 l_only_service_tax_amt_assess := (l_ref_assess_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_assess :=ROUND(l_only_service_tax_amt_assess);
 l_ref_assess_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=ROUND(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=ROUND(l_ref_assess_h_edu_cess);
 l_ref_assess_tds := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)*(l_tds_pct/100);
 l_ref_assess_tds :=ROUND(l_ref_assess_tds);
 --l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)-l_ref_assess_tds;
 
 --added by suman
 if l_ref_assess_amt>0 then
if l_only_service_tax_amt_assess < 1 then
 l_only_service_tax_amt_assess:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess);

 l_refund_amt:=NVL(l_actual_amt,0)-nvl(l_ref_assess_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_actual_amt:=NVL(l_actual_amt,0);
 l_actual_amt:=CEIL(l_actual_amt);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
--added by suamn
if l_actual_amt>0 then
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*l_ref_refund_tds;
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-(l_refund_amt*(l_tds_pct/100));

--added by suamn
if l_refund_amt>0 then 
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 end if;

 update PO_TH_RENTAL_ENDORSE
 set
 REF_ASSESS_AMT =l_ref_assess_amt,
 REF_ASSESS_ST =l_only_service_tax_amt_assess,
 REF_ASSESS_EDU_CESS =l_ref_assess_edu_cess ,
 REF_ASSESS_H_EDU_CESS =l_ref_assess_h_edu_cess,
 REF_ASSESS_TDS =l_ref_assess_tds,
 REF_ASSESS_TOT_AMT =l_ref_assess_tot_amt,
 REF_ACTUAL_AMT =l_actual_amt,
 REF_ACTUAL_ST =l_only_service_tax_amt_actual,
 REF_ACTUAL_EDU_CESS =l_ref_actual_edu_cess,
 REF_ACTUAL_H_EDU_CESS =l_ref_actual_h_edu_cess,
 REF_ACTUAL_TDS =l_ref_actual_tds,
 REF_ACTUAL_TOT_AMT =l_ref_actual_tot_amt,
 REF_REFUND_AMT =l_refund_amt,
 REF_REFUND_ST =l_only_service_tax_amt_refund,
 REF_REFUND_EDU_CESS =l_ref_refund_edu_cess,
 REF_REFUND_H_EDU_CESS =l_ref_refund_h_edu_cess,
 REF_REFUND_TDS =l_ref_refund_tds,
 REF_REFUND_TOT_AMT =l_ref_refund_tot_amt,
 GL_CODE =l_gl_code
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;

commit;
exception when others then
dbms_output.put_line(SQLERRM);
rollback;
end;
FUNCTION GEN_PO_ENDORSE_NO_FN_RENTAL(f_zone_id varchar2 default null)
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_RENTAL_ENDORSE.REF_ENDORSEMENT_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 l_zone_id varchar2(6):='ZONE/1';
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='ADE';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;

-- begin
-- 
-- select zone_id
-- into l_zone_id 
-- from gn_active_session;
-- 
-- exception when others then
-- l_zone_id:='ZONE/1'; 
-- end;

 l_zone_id:=f_zone_id;
 
 if l_zone_id <> 'ZONE/2' then 
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 else
 if l_month in ('01','02','03') then
 l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
 else
 l_ret_year := 'ZB-'||l_year;
 end if;
 end if;

 begin
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_ENDORSEMENT_NO,7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM PO_TH_RENTAL_ENDORSE
 where SUBSTR(REF_ENDORSEMENT_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END ;
 FUNCTION GEN_PO_BILLNO_FN_RENTAL_END
 RETURN VARCHAR2 IS
 l_Cfs_No PO_TH_RENTAL_ENDORSE.BILL_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (6);
 p_gen_date date ;
 p_prefix varchar2(6);
 BEGIN

 p_gen_date :=sysdate;
 p_prefix :='RE';
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(BILL_NO , 8,6))),0) + 1),5,0)
 INTO l_srl_no
 FROM PO_TH_RENTAL_ENDORSE
 where SUBSTR(BILL_NO, 3,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '00001';
 end;

 l_Cfs_No := p_prefix||l_ret_year||l_srl_no;

 return (l_Cfs_No);


 END ;

/*procedure proc_permit_fee_calc (
begin
l_tot_assess_amt := func_get_permit_rate(:new.permit_type_id,:new.operation_code,:new.permit_category,:new.permit_area_id,sysdate);
 exception
 when others then v_tot_amt := 0;
 end;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;


 l_only_service_tax_amt := (l_tot_assess_amt * (v_service_tax_pct/100));
 l_ref_assess_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_h_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 --l_tds:=((l_tot_assess_amt+l_only_service_tax_amt) * l_tds_pct)/100;
 l_tds:=0;
:new.permit_fees:=(l_tot_assess_amt+ l_only_service_tax_amt)-l_tds;
:new.permit_assess_amt:=l_tot_assess_amt;
:new.status_flag:='a';
 */
/*procedure po_populate_reqcac (f_doc_no varchar2)
is
l_VCN varchar2(20);
l_VESSEL_NO varchar2(20);
l_APPL_TYPE_FLAG varchar2(20);
l_max_IA_EA_NO varchar2(20);
l_ia_ea_no varchar2(20);
l_VESSEL_NAME varchar2(100);
l_REF_ASSESSMENT_NO varchar2(20);
l_REF_CFS_NO varchar2(20);

ex_err1 exception;
begin

 begin

 select VCN,VESSEL_NO,VESSEL_NAME,APPL_TYPE_FLAG--decode(APPL_TYPE_FLAG,1,'I',2,'E','I')
 into l_VCN,l_VESSEL_NO,l_VESSEL_NAME,l_APPL_TYPE_FLAG
 from PO_TH_REQCOC_PCS a,PO_VESSEL_INFO_VW b
 where a.VCN=b.CALINV_VCN
 and trim(REQCOC_DOCUMENT_NUMBER)=f_doc_no;

 exception when others then
 raise ex_err1;
 end;


 begin
 select max(to_number(substr(IA_EA_NO,14,7))+1)
 into l_max_IA_EA_NO
 from PO_TH_IA_EA
 where substr(IA_EA_NO,1,10)=l_VESSEL_NO
 and substr(IA_EA_NO,12,1)=l_APPL_TYPE_FLAG;
 exception
 when others then
 l_max_IA_EA_NO:='1';
 end;

 if l_max_IA_EA_NO is null
 then
 l_max_IA_EA_NO:='1';
 end if;

 l_ia_ea_no:=l_VESSEL_NO||'/'||l_APPL_TYPE_FLAG||'/'||lpad(l_max_IA_EA_NO,7,'0');

 insert into PO_TH_IA_EA
 select
 l_ia_ea_no,
 0,
 l_APPL_TYPE_FLAG,
 CREATED_ON,
 VCN,
 'N',
 'CON',
 AGENCY_CODE,
 ZONE_ID,
 'N',
 null,
 l_VESSEL_NO,
 nvl(IGM_NO,SB_NUMBER),
 nvl(IGM_DATE,SB_DATE),
 null,
 null,
 REQCOC_DOCUMENT_NUMBER,
 'D',
 'N',
 'N',
 CREATED_BY,
 CREATED_ON,
 null,
 null,
 null,
 null,
 null,
 AGENCY_CODE,
 'N'
 from PO_TH_REQCOC_PCS
 where REQCOC_DOCUMENT_NUMBER=f_doc_no;

 commit;

 l_REF_ASSESSMENT_NO:=GEN_PO_ASSESS_NO_FN_WHARFAGE (l_ia_ea_no);
 l_REF_CFS_NO:=GEN_PO_CFS_NO_FN();

 insert into po_th_assessment(
 REF_ASSESSMENT_NO,
 REF_ASSESSMENT_DATE ,
 REF_CFS_NO ,
 REF_CFS_AMEND_NO ,
 VCN ,
 VESSEL_NO ,
 VESSEL_NAME ,
 APPL_NAME ,
 APPL_NO ,
 APPL_TYPE ,
 CARGO_CONT_TYPE ,
 PAYMENT_MODE ,
 AGENT_CUSTOMER_ID ,
 BILL_TO_PARTY_ID ,
 SERVICE_CODE ,
 TYPE_OF_TRANSACTION ,
 ZONE_ID ,
 CREATED_BY ,
 CREATED_ON ,
 STATUS_FLAG )
 select
 l_REF_ASSESSMENT_NO,
 sysdate,
 l_REF_CFS_NO,
 1,
 l_VCN,
 l_VESSEL_NO,
 l_VESSEL_NAME,
 'IA_EA',
 l_ia_ea_no,
 l_APPL_TYPE_FLAG,
 'CARGO',
 'P',
 AGENCY_CODE,
 AGENCY_CODE,
 'S/26',
 'A',
 ZONE_ID,
 CREATED_BY,
 CREATED_ON,
 'D'
 from PO_TH_REQCOC_PCS
 where REQCOC_DOCUMENT_NUMBER=f_doc_no;

end; */

function func_demand_penality(f_demand_id varchar2,f_demand_gen_date varchar2,f_payment_date varchar2)
return number
is
l_rent_amt number(12,2);
l_penalty_amt number(12,2);
begin

select RENT_AMOUNT
into l_rent_amt
from PO_DEMAND_NOTE_DATA
where PROCESS_ID=f_demand_id;

if to_char(f_payment_date)-to_char(f_demand_gen_date,'dd/mm/rrrr') > 24 then
 l_penalty_amt:=l_rent_amt*0.16;
end if;


 return l_penalty_amt;
exception when others then
 return 0;
end;
function get_rent_amount (m_from_date varchar2,
 m_to_date varchar2,
 f_plot_type varchar2,
 f_plot_area number,
 f_area_uom varchar,
 f_zone varchar2,
 m_assess_date varchar2,
 m_rent_basis varchar2 default null
 )
RETURN NUMBER
is

l_RENT_BASIS VARCHAR2(10);
l_temp_date date;
l_interval_start date;
l_interval_end date;
l_schedule_id number:=0;
l_total_date_diff number(10,2);
l_schedule_end_date date;
l_unit_qty number(14,5);
l_unit_qty_uom_cd varchar(10);
l_rate number(14,5);
l_rent_amount number(14,5):=0;
l_plot_area number(14,5):=0;
l_RETURN_AMOUNT number(14,5):=0;
f_from_date date;
f_to_date date;
f_assess_date date;
l_days number;
begin
f_from_date :=to_date(m_from_date,'dd/mm/rrrr');
f_to_date :=to_date(m_from_date,'dd/mm/rrrr');
f_assess_date :=to_date(m_assess_date,'dd/mm/rrrr');
 begin
 select UNIT_TIME_UOM_CD
 into l_RENT_BASIS
 from po_m_rent_license_sor
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date)
 and rownum = 1;
 exception when others then
 l_RENT_BASIS:='W';
 end;


 begin
 select REMARKS into l_days
 from po_m_tabdet_pcs
 where TABTYPE='CDT'
 and short_name=m_rent_basis;
 end;

 select UNIT_QTY,UNIT_QTY_UOM_CD
 into l_unit_qty,l_unit_qty_uom_cd
 from po_m_rent_license_sor
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date)
 and rownum = 1;

 select RATE
 into l_rate
 from po_m_rent_license_sor
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and l_SCHEDULE_ID between LOW_LIMIT and HIGH_LIMIT
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date);

 l_rent_amount:=l_rate * ceil(f_plot_area/l_unit_qty);


 /* f_to_date:=f_from_date+l_days;

if l_interval_days > 0 then
 l_total_date_diff:=ceil((f_to_date-(f_from_date-1))/l_interval_days);

 l_schedule_end_date:=f_from_date+(l_total_date_diff*l_interval_days);
 l_temp_date:=f_from_date;
 l_interval_start:=l_temp_date;

 while l_temp_date <=l_schedule_end_date
 loop

 if l_temp_date-l_interval_start = l_interval_days-1 then
 l_SCHEDULE_ID := l_SCHEDULE_ID+1;
 l_interval_end:=l_temp_date;

 select UNIT_QTY,UNIT_QTY_UOM_CD
 into l_unit_qty,l_unit_qty_uom_cd
 from po_m_rent_license_sor
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date)
 and rownum = 1;

 select RATE
 into l_rate
 from po_m_rent_license_sor
 where location_code=f_plot_type
 and ZONE_ID=f_zone
 and l_SCHEDULE_ID between LOW_LIMIT and HIGH_LIMIT
 and f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date);
 l_rent_amount:=l_rate * ceil(f_plot_area/l_unit_qty);
 l_return_amount:=l_return_amount+nvl(l_rent_amount,0);
 l_interval_start:=l_temp_date+1;
 end if;
 l_temp_date:=l_temp_date+1;
 end loop;
 end if;*/
return l_RETURN_AMOUNT;

exception when others then
--raise_application_error(-20000,SQLERRM);
return 0;
end;

function PO_GET_ST_VALUE (f_base_amount number)
return NUMBER is
 v_service_tax_amt number(14,2):=0;
 v_tds_amount number(14,2):=0;
 v_service_tax_pct number(14,2):=0;
 v_tds_pct number(14,2):=0;
 v_tot_amt number(14,2):=0;
 l_tds_pct number(14,2):=0;
 l_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_only_service_tax TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_higher_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%type;
 v_wrate number(14,2):=0;


begin

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;
 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;
 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 v_wrate:=CEIL(f_base_amount);
 l_only_service_tax_amt := (v_wrate * (l_only_service_tax/100));
-- if l_only_service_tax_amt < 1 then
-- l_only_service_tax_amt:=1;
-- else
 l_only_service_tax_amt:=round(l_only_service_tax_amt);
-- end if;
 l_ref_assess_edu_cess := (l_only_service_tax_amt * l_edu_cess_st)/100;
-- if l_ref_assess_edu_cess < 1 then
-- l_ref_assess_edu_cess :=1;
-- else
 l_ref_assess_edu_cess :=round(l_ref_assess_edu_cess);
-- end if;
 l_ref_assess_h_edu_cess := (l_only_service_tax_amt * l_higher_edu_cess_st)/100;

-- if l_ref_assess_h_edu_cess < 1 then
-- l_ref_assess_h_edu_cess :=1;
-- else
 l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess);
-- end if;
 


 --added by suamn
if v_wrate > 0 then 
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;

 
v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)));
v_tds_amount :=round((((v_wrate+v_service_tax_amt) * l_tds_pct)/100));


--v_tot_amt:=(v_wrate+v_service_tax_amt)-v_tds_amount;
v_tot_amt:=(v_wrate+v_service_tax_amt);

 --return v_tot_amt;
/* if v_service_tax_amt > 3 then
 return v_service_tax_amt;
 else
 return 0;
 end if;
 */ 
 return v_service_tax_amt;
 exception
 when others then return 0;
end;

function transit_free_period (F_TRANDATE VARCHAR2,f_cargo_cd VARCHAR2,f_I_E_T_FLAG VARCHAR2,F_ZONE_ID VARCHAR2)
return number
is
v_free_period_days number;
l_port_free_days number;
l_holidays NUMBER; 
l_sunday_cnt NUMBER:=0;
l_temp_dt date;
cnt_free_day number:=0;
free_day number:=0;
begin

 v_free_period_days:=func_get_free_period(f_cargo_cd,f_I_E_T_FLAG,NULL,f_zone_id);

 cnt_free_day:=0;
 l_temp_dt:=TO_DATE(F_TRANDATE,'DD/MM/RRRR'); 
 while cnt_free_day < v_free_period_days 
 loop
 
 begin
 select count(*) into l_port_free_days from
 PO_T_FREE_DAYS_TR
 where to_date(FREE_FRM_DT,'dd/mm/rrrr') = to_date(l_temp_dt,'dd/mm/rrrr');
 exception when others then
 l_port_free_days :=0;
 end;

 begin
 select count(*) into l_holidays from
 CHLP_M_YEARLY_HOLIDAY_LIST
 where to_date(HOLIDAY_DATE,'dd/mm/rrrr') = to_date(l_temp_dt,'dd/mm/rrrr');

 exception when others then
 l_holidays := 0;
 end;
 
 if trim(to_char(l_temp_dt,'DAY')) = 'SUNDAY' then 
 free_day:=free_day+1; 
 else 
 if l_port_free_days > 0 then
 free_day:=free_day+1;
 else
 if l_holidays > 0 then
 free_day:=free_day+1;
 else
 cnt_free_day:=cnt_free_day+1;
 end if; 
 end if; 
 end if;
 
 l_temp_dt:= l_temp_dt+1; 
 end loop;
 
if TRIM(UPPER(to_char(l_temp_dt-1,'day'))) = 'SUNDAY' then
 free_day:=free_day-1;
 end if;
 
 v_free_period_days:=v_free_period_days+free_day;
 
RETURN v_free_period_days;
end;

procedure po_transit_demand_note_gen
(
 f_assess_date VARCHAR2,
 f_created_by varchar2,
 f_party_cd varchar2 default null,
 f_zone_id varchar2,
 f_status_flag varchar2,
 f_add_edit_flag varchar2,
 f_process_id varchar2 default null,
 f_demand_note_type varchar2,
 f_iaea_no varchar2 default null
)
is
 l_process_id varchar2(20);
 l_cnt number;
 ex_already_run EXCEPTION;
 ex_no_data_gen EXCEPTION;
 l_vacation_date date;
 l_last_assess_date date;
 l_from_date date;
 l_to_date date;
 l_assess_date date;
 v_free_period_days number:=0;
 l_rent_start_date date;
 l_port_free_days number:=0;
 l_holidays number:= 0;
 l_process_data_cnt number:=0;
 l_demand_note_id varchar2(20);
 l_flag varchar2(1);
 l_data_found number:=0;
 l_status_flag varchar2(1):='D';
cursor c1 is --EXPORT 
select distinct ALLOTMENT_ORDER_NO, 
(select min(RENT_START_DATE) from po_transit_export_qty 
where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO) RENT_START_DATE, RENT_END_DATE, PARTY_CODE, LOCATION_CODE, 
 0 QUANTITY, 0 QTY_TONS, CARGO_CD, UOM, ZONE_ID, 
 I_E_T_FLAG
from 
po_transit_export_qty a where ALLOTMENT_ORDER_NO=nvl(f_iaea_no,ALLOTMENT_ORDER_NO);

cursor c2 is --IMPORT
select b.ia_ea_no allotment_order_no,
APPLICATION_DATE allotment_order_date,
/*CASE
 WHEN TO_DATE (TO_CHAR (IMP_COMP_DATE, 'hh24:mi'), 'hh24:mi') BETWEEN TO_DATE (
 '06:00',
 'hh24:mi'
 )
 AND TO_DATE (
 '23:59',
 'hh24:mi'
 )
 THEN
 TRUNC (IMP_COMP_DATE)
 ELSE
 TRUNC (IMP_COMP_DATE - 1)
 END;*/ ---free period will start from next day of import completion date 
 IMP_COMP_DATE+1 +nvl(po_process_pkg.transit_free_period (IMP_COMP_DATE+1,CARGO_CD,PURPOSE,b.ZONE_ID),0) rent_start_date,
add_months(IMP_COMP_DATE,150) rent_end_date,
PARTY_CD party_code,
case when (select MAX(TO_LOCATION)
from PO_T_TRANSIT_MOVEMENT_CR a
where IA_EA_NO=b.IA_EA_NO) in ('LOC/21','LOC/22','LOC/23') then 'OW' else 'TW' end LOCATION_CODE,
(select sum(QTY)
from PO_T_TRANSIT_MOVEMENT_CR a
where IA_EA_NO=b.IA_EA_NO) QUANTITY,
QTY_TONS,CARGO_CD,QUANTITY_UOM uom,
b.ZONE_ID,PURPOSE I_E_T_FLAG
from
PO_TH_IA_EA b,
PO_TD_IA_EA_CONV_CARGO d,
PO_T_VESSEL_COMPLITION_CR_VW c
where B.VESSEL_NO=C.VESSEL_NO
and B.IA_EA_NO=D.IA_EA_NO
and PURPOSE='I' and b.IA_EA_NO=nvl(f_iaea_no,b.IA_EA_NO);

--cursor c2 is --IMPORT 
--select b.ia_ea_no allotment_order_no,
--APPLICATION_DATE allotment_order_date,
--IMP_COMP_DATE+po_process_pkg.transit_free_period (IMP_COMP_DATE,CARGO_CD,PURPOSE,b.ZONE_ID)+1 rent_start_date,
--add_months(IMP_COMP_DATE,150) rent_end_date,
--PARTY_CD party_code,
--'TW' LOCATION_CODE,
--(select sum(QTY)
--from PO_T_TRANSIT_MOVEMENT_CR a
--where IA_EA_NO=b.IA_EA_NO) QUANTITY,
--QTY_TONS,CARGO_CD,QUANTITY_UOM uom,
--b.ZONE_ID,PURPOSE I_E_T_FLAG
--from
--PO_TH_IA_EA b,
--PO_TD_IA_EA_CONV_CARGO d,
--PO_T_VESSEL_COMPLITION_CR c
--where B.VESSEL_NO=C.VESSEL_NO
--and B.IA_EA_NO=D.IA_EA_NO
--and PURPOSE='I' and b.IA_EA_NO=nvl(f_iaea_no,b.IA_EA_NO);

begin

--delete from PO_DEMAND_NOTE_DATA where status_flag='D' and PROCESS_ID<>f_process_id;
--commit;

po_error_trap('f_assess_date:= '||f_assess_date||
 'f_created_by:= '||f_created_by||
 'f_party_cd:= '||f_party_cd||
 'f_zone_id:= '||f_zone_id||
 'f_status_flag:= '||f_status_flag||
 'f_add_edit_flag:= '||f_add_edit_flag||
 'f_process_id:= '||f_process_id||
 'f_demand_note_type:= '||f_demand_note_type||
 'f_iaea_no := '||f_iaea_no);

l_assess_date := TO_DATE(f_assess_date,'DD/MM/RRRR');
--raise ex_already_run;
 if trim(f_add_edit_flag) = 'A' then
 --l_process_id:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_DEMAND_NOTE_DATA','DNG');
 l_process_id:=f_process_id;

 if f_iaea_no is null then 
 l_flag:='B'; --both 
 l_status_flag:='S';
 else
 l_status_flag:=f_status_flag; 
 l_flag:=substr(f_iaea_no,12,1);
 end if;
------------------------
--IMPORT 
------------------------- 
 if l_flag in ('I','B') then

 for i in c2
 loop

 l_rent_start_date:=i.rent_start_date;

 select count(*)
 into l_cnt
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date; --jan 15
 end if;

 --l_from_date:= greatest(i.rent_start_date,nvl(l_last_assess_date,i.rent_start_date));
 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date);

/* v_free_period_days:=func_get_free_period(i.cargo_cd,i.I_E_T_FLAG,NULL,i.zone_id);
 begin
 select count(*) into l_port_free_days from
 PO_T_FREE_DAYS_TR
 where FREE_FRM_DT between l_from_date and l_from_date+v_free_period_days;
 exception when others then
 l_port_free_days :=0;
 end;

 begin
 select count(*) into l_holidays from
 CHLP_M_YEARLY_HOLIDAY_LIST
 where HOLIDAY_DATE between l_from_date and l_from_date+v_free_period_days;
 exception when others then
 l_holidays := 0;
 end;
 v_free_period_days:=v_free_period_days+l_port_free_days+l_holidays;
 l_from_date:= l_from_date+v_free_period_days;
 v_free_period_days:=0;

*/
 create_transit_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code,
 v_free_period_days,
 'I');
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 INSERT INTO PO_DEMAND_NOTE_DATA
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,case when i.LOCATION_CODE='OW' then ceil(sum(a.RENT_AMOUNT)*.75) else ceil(sum(a.RENT_AMOUNT)) end,sysdate,f_created_by,f_zone_id,l_status_flag,f_demand_note_type,'R361',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > nvl ((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCHEDULE_DATA
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 --greatest(INTERVAL_START_DATE,l_last_assess_date+1),
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 /*(select sum(RENT_AMOUNT) from PO_RENT_SCHEDULE_DAILY_PROCESS
 where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
 and SCHEDULE_ID=a.SCHEDULE_ID
 and party_code=a.party_code
 and TRANS_DATE between greatest(INTERVAL_START_DATE,l_last_assess_date+1) and INTERVAL_END_DATE) RENT_AMOUNT,*/
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > NVL((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);


 insert into PO_RENT_SCHEDULE_DAILY_DATA
 select l_process_id,
 l_assess_date,a.* from PO_RENT_SCHEDULE_DAILY_PROCESS a;

 else
 raise ex_already_run;
 end if;

 end loop;
 end if;
-------------------------
--EXPORT 
-------------------------
 if l_flag in ('E','B') then 
 for i in c1
 loop

 l_rent_start_date:=i.rent_start_date;

 select count(*)
 into l_cnt
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 Begin
 select max(ASSESS_DATE+1)
 into l_last_assess_date
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date; --jan 15
 end if;

 --l_from_date:= greatest(i.rent_start_date,nvl(l_last_assess_date,i.rent_start_date));
 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date,(i.RENT_END_DATE));

 create_transit_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code,
 v_free_period_days,
 'E'
 );
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 

 INSERT INTO PO_DEMAND_NOTE_DATA
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,
 case when i.LOCATION_CODE='OW' then ceil(sum(a.RENT_AMOUNT)*.75) else ceil(sum(a.RENT_AMOUNT)) end,sysdate,f_created_by,f_zone_id,l_status_flag,f_demand_note_type,
 'R362',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > nvl ((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCHEDULE_DATA
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 --greatest(INTERVAL_START_DATE,l_last_assess_date+1),
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 /*(select sum(RENT_AMOUNT) from PO_RENT_SCHEDULE_DAILY_PROCESS
 where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
 and SCHEDULE_ID=a.SCHEDULE_ID
 and party_code=a.party_code
 and TRANS_DATE between greatest(INTERVAL_START_DATE,l_last_assess_date+1) and INTERVAL_END_DATE) RENT_AMOUNT,*/
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > NVL((select MAX(NVL(INTERVAL_END_DATE,(i.rent_start_date-1)))
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),(i.rent_start_date-1))
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);


 insert into PO_RENT_SCHEDULE_DAILY_DATA
 select l_process_id,
 l_assess_date,a.* from PO_RENT_SCHEDULE_DAILY_PROCESS a;

 else
 raise ex_already_run;
 end if;

 end loop;
 end if;
 elsif f_add_edit_flag = 'E' then

 update PO_DEMAND_NOTE_DATA
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;

commit;


select count(*) 
into l_data_found
from PO_DEMAND_NOTE_DATA
where PROCESS_ID=f_process_id;


if l_data_found = 0 then
raise ex_no_data_gen;
else
raise_application_error(-20001,'Demand note generation Process Successful ');
end if;


exception when ex_already_run then
dbms_output.put_line(SQLERRM);
rollback;
 raise_application_error(-20001,'Demand note generation Process already done for this date and party');
null;
when ex_no_data_gen then
 raise_application_error(-20001,'No Data found for this date');
end;



procedure po_rental_demand_note_gen
(
 f_assess_date VARCHAR2,
 f_created_by varchar2,
 f_party_cd varchar2 default null,
 f_zone_id varchar2,
 f_status_flag varchar2,
 f_add_edit_flag varchar2,
 f_process_id varchar2 default null,
 f_demand_note_type varchar2,
 f_allotment_order varchar2 default null
)
is
 l_process_id varchar2(20);
 l_cnt number;
 ex_already_run EXCEPTION;
 ex_no_data_gen EXCEPTION;
 l_vacation_date date;
 l_last_assess_date date;
 l_from_date date;
 l_to_date date;
 l_assess_date date;
 v_free_period_days number:=0;
 l_rent_start_date date;
 l_port_free_days number:=0;
 l_holidays number:= 0;
 l_process_data_cnt number:=0;
 l_demand_note_id varchar2(20);
 l_data_found number:=0;
 l_status_flag varchar2(1):='D';
 ex_occupancy_not_found EXCEPTION;
/*cursor c1 is
select allotment_order_no,allotment_order_date,rent_start_date,rent_end_date,party_code,LOCATION_CODE,
(select sum(TOTAL_AREA) from po_td_rent_req_tr where RENT_REQ_DOCUMENT_NO=h.RENT_REQ_DOCUMENT_NO) quantity,uom,ZONE_ID
from po_t_rent_req_tr h
where trim(status_flag)='A' ---Jan 18 --S to A
and PARTY_CODE = nvl(f_party_cd,PARTY_CODE);*/

cursor c1 is
select allotment_order_no,allotment_order_date,allotment_order_date rent_start_date,rent_end_date,party_code,LOCATION_CODE,
QUANTITY quantity,uom,ZONE_ID
from po_t_rent_req_tr h
where trim(status_flag)='A' ---Jan 18 --S to A
and h.allotment_order_no not in (select APPL_NO from PO_TH_RENTAL_ENDORSE where nvl(VACATION_STATUS,'N') ='Y')
and PARTY_CODE = nvl(f_party_cd,PARTY_CODE)
and case when LOCATION_CODE like 'MY%' then 'M' else 'R' end = f_demand_note_type
--and allotment_order_no not in (select Allotment_order_no from PO_T_RENT_REQ_TR19_oct)
--and allotment_order_no in ('13-14/0118/GR/IC','13-14/0127/GR/IC')
and ALLOTMENT_ORDER_NO=nvl(f_allotment_order,ALLOTMENT_ORDER_NO)
and ALLOTMENT_ORDER_NO not in (select ALLOTMENT_ORDER_NO from PO_DEMAND_NOTE_DATA where to_date(ASSESS_DATE,'dd/mm/rrrr') >=to_date(f_assess_date,'dd/mm/rrrr'));


cursor c2 is
select STORE_ORDER_ID allotment_order_no,STORE_ORDER_DATE allotment_order_date,ALLOC_FROM_DATE rent_start_date,
ALLOC_TO_DATE rent_end_date,PARTY_CD party_code,WAREHOUSE_TYPE LOCATION_CODE,QUANTITY,UOM,ZONE_ID,CARGO_CD,I_E_T_FLAG
from PO_T_STORE_ORDER
where trim(nvl(STORE_ORDER_CLOSER,'N'))='N'
and PARTY_CD = nvl(f_party_cd,PARTY_CD)
--and STORE_ORDER_ID='SO/0000019'
order by RENT_START_DATE;

begin

--delete from PO_DEMAND_NOTE_DATA where status_flag='D';
--commit;

if f_allotment_order is null then
--l_status_flag:='S'; 
l_status_flag:='D'; /* During the implementation of Save/Cancel provision*/
else
l_status_flag:=f_status_flag;
end if;

po_error_trap('f_assess_date '||f_assess_date||' f_created_by'||
 f_created_by||' f_party_cd '||
 f_party_cd ||' f_zone_id'||
 f_zone_id ||' f_status_flag'||
 f_status_flag||' f_add_edit_flag'||
 f_add_edit_flag||' f_process_id'||
 f_process_id||' f_demand_note_type'||
 f_demand_note_type);
l_assess_date := TO_DATE(f_assess_date,'DD/MM/RRRR');
--raise ex_already_run;
 --if trim(f_demand_note_type)='R' Then 
 if trim(f_demand_note_type) in ('R','M') Then
 if trim(f_add_edit_flag) = 'A' then
 l_process_id:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_DEMAND_NOTE_DATA','DNG');

 for i in c1
 loop

 begin
 select count(*)
 into l_cnt
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);
 exception when no_data_found then
 l_cnt:=0;
 end;
 

 if l_cnt = 0 then

 Begin

 select VACATION_ON
 into l_vacation_date
 from PO_T_RENT_VAC_TR
 where ALLOTMENT_ORDER_NO = i.allotment_order_no;

 Exception
 when others then
 l_vacation_date := l_assess_date;
 End;

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date;
 end if;
 --l_from_date:= greatest(i.rent_start_date);
 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date);

 po_error_trap('l_from_date --' || l_from_date||'allotment_order_no--'||i.allotment_order_no||'LOCATION_CODE--'||i.LOCATION_CODE||
 'quantity--'||i.quantity||'uom--'||i.uom||'f_zone_id--'||f_zone_id||'l_assess_date--'||l_assess_date||'i.party_code--'||i.party_code);

 begin
 create_rent_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code
 );
 exception when ex_occupancy_not_found then
 po_error_trap(SQLERRM);
 raise ex_occupancy_not_found;
 
 end;
 
 
 select count(*)
 into l_process_data_cnt
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code;

 if l_process_data_cnt > 0 then

 select GN_TRAN_PRIMARY_KEY_GEN_FN('RDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 INSERT INTO PO_DEMAND_NOTE_DATA
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,sum(a.RENT_AMOUNT),sysdate,f_created_by,f_zone_id,l_status_flag,f_demand_note_type,'R332',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCHEDULE_DATA
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);
 end if;

 else
 raise ex_already_run;
 end if;

 end loop;

 elsif f_add_edit_flag = 'E' then

 update PO_DEMAND_NOTE_DATA
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;
 else --demurrage
 if trim(f_add_edit_flag) = 'A' then
 l_process_id:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_DEMAND_NOTE_DATA','DNG');

 for i in c2
 loop
 l_rent_start_date:=i.rent_start_date;
 select count(*)
 into l_cnt
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(PARTY_CODE,f_party_cd);

 if l_cnt = 0 then

 /* Begin

 select VACATION_ON
 into l_vacation_date
 from PO_T_RENT_VAC_TR
 where ALLOTMENT_ORDER_NO = i.allotment_order_no;

 Exception
 when others then
 l_vacation_date := l_assess_date;
 End;*/

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and to_date(assess_date,'dd/mm/rrrr') <=to_date(l_assess_date,'dd/mm/rrrr')
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 if l_last_assess_date is null then
 l_last_assess_date:= i.rent_start_date; --jan 15
 end if;

 --l_from_date:= greatest(i.rent_start_date,nvl(l_last_assess_date,i.rent_start_date));
 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date);

 v_free_period_days:=func_get_free_period(i.cargo_cd,i.I_E_T_FLAG,NULL,i.zone_id);
 begin
 select count(*) into l_port_free_days from
 PO_T_FREE_DAYS_TR
 where FREE_FRM_DT between l_from_date and l_from_date+v_free_period_days;
 exception when others then
 l_port_free_days :=0;
 end;

 begin
 select count(*) into l_holidays from
 CHLP_M_YEARLY_HOLIDAY_LIST
 where HOLIDAY_DATE between l_from_date and l_from_date+v_free_period_days;
 exception when others then
 l_holidays := 0;
 end;
 v_free_period_days:=v_free_period_days+l_port_free_days+l_holidays;
 l_from_date:= l_from_date+v_free_period_days;
 v_free_period_days:=0;
 create_demurrage_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code,
 v_free_period_days
 );
 select GN_TRAN_PRIMARY_KEY_GEN_FN('TDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 INSERT INTO PO_DEMAND_NOTE_DATA
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,sum(a.RENT_AMOUNT),sysdate,f_created_by,f_zone_id,l_status_flag,f_demand_note_type,'R361',0,l_demand_note_id,0,0,0,0,0
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 /*and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)*/
 and INTERVAL_END_DATE > nvl ((select MAX(NVL(INTERVAL_END_DATE,i.rent_start_date))
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),i.rent_start_date)
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENT_SCHEDULE_DATA
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 --greatest(INTERVAL_START_DATE,l_last_assess_date+1),
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 /*(select sum(RENT_AMOUNT) from PO_RENT_SCHEDULE_DAILY_PROCESS
 where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
 and SCHEDULE_ID=a.SCHEDULE_ID
 and party_code=a.party_code
 and TRANS_DATE between greatest(INTERVAL_START_DATE,l_last_assess_date+1) and INTERVAL_END_DATE) RENT_AMOUNT,*/
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and INTERVAL_END_DATE > NVL((select MAX(NVL(INTERVAL_END_DATE,i.rent_start_date))
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO),i.rent_start_date);
 /*SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO);*/


 insert into PO_RENT_SCHEDULE_DAILY_DATA
 select l_process_id,
 l_assess_date,a.* from PO_RENT_SCHEDULE_DAILY_PROCESS a;

 else
 raise ex_already_run;
 end if;

 end loop;

 elsif f_add_edit_flag = 'E' then

 update PO_DEMAND_NOTE_DATA
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;
 end if;


commit;

select count(*) 
into l_data_found
from PO_DEMAND_NOTE_DATA
where PROCESS_ID=l_process_id;

--l_data_found:=1;
if l_data_found = 0 then
raise ex_no_data_gen;
else
raise_application_error(-20001,'Demand note generation Process Successful ');
end if;


exception when ex_already_run then
dbms_output.put_line(SQLERRM);
rollback;
 raise_application_error(-20001,'Demand note generation Process already done for this date and party');
when ex_no_data_gen then
 raise_application_error(-20001,'No Data found for this date');
when ex_occupancy_not_found then
 raise_application_error(-20001,'Rental Occupancy Not found for some days'||SQLERRM); 
end;


function PO_GET_ALLOTMENT_NO(f_WTYPE varchar2,f_zone_id varchar2 default null)
RETURN VARCHAR2
IS
l_allotment_no VARCHAR2(20);
p_postfix VARCHAR2(20);
begin

select MAX(DESCRIPT)
into p_postfix
from po_m_tabdet_pcs
where TABTYPE='AOP'
and SHORT_NAME=f_WTYPE;

if p_postfix is null then
 p_postfix:='AO';
end if;

l_allotment_no:=
GN_PO_PRIMARY_KEY_GEN_FN
 (p_postfix,
 'PO_T_RENT_REQ_TR',
 'ALLOTMENT_ORDER_NO',
 4,
 sysdate,f_zone_id);

RETURN l_allotment_no;
EXCEPTION
WHEN OTHERS THEN
 RETURN GN_PO_PRIMARY_KEY_GEN_FN
 ('AO',
 'PO_T_RENT_REQ_TR',
 'ALLOTMENT_ORDER_NO',
 4,
 sysdate,f_zone_id);
end;

function PO_GET_WHARFAGE_CHARGE (
d_cargo_cd varchar2,
d_quantity_uom varchar2,
d_trade_type varchar2,
d_zone_id varchar2,
d_quantity_weight number,
d_fob_cif number,
d_application_date varchar2,
d_crg_cnt_flag varchar2,
l_20E number default 0,
l_20L number default 0,
l_40E number default 0,
l_40L number default 0,
l_ship_store varchar2 default 'N'
 ) return VARCHAR2 is

 v_wrate number(14,2):=0;
 v_service_tax_amt number(14,2):=0;
 v_tds_amount number(14,2):=0;
 v_service_tax_pct number(14,2):=0;
 v_tds_pct number(14,2):=0;
 v_tot_amt number(14,2):=0;
 l_tds_pct number(14,2):=0;
 l_only_service_tax_amt EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_h_edu_cess EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_only_service_tax TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_higher_edu_cess_st TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_zone varchar2(1);
 PRAGMA AUTONOMOUS_TRANSACTION;

begin

begin
if d_crg_cnt_flag='CON' then
select nvl(sum(po_process_pkg.po_wharfage_rate (d_cargo_cd, d_quantity_uom, d_trade_type, d_zone_id, d_quantity_weight, d_fob_cif, to_date(d_application_date,'dd/mm/rrrr'))),0) rate_w
into v_wrate
from dual;
else

select trim(replace(ZONE,'ZONE'))
into l_zone
from TC_SA_M_ZONE where ZONE_ID=d_zone_id;

v_wrate:=CT_WHARFAGE_RATE(20,d_trade_type,l_zone,'E') * l_20E
+CT_WHARFAGE_RATE(20,d_trade_type,l_zone,'F') * l_20L
+CT_WHARFAGE_RATE(40,d_trade_type,l_zone,'E') * l_40E
+CT_WHARFAGE_RATE(40,d_trade_type,l_zone,'F') * l_40L;

end if;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;
 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;
 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.tdsVal';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 v_wrate:=CEIL(v_wrate);
 l_only_service_tax_amt := (v_wrate * (l_only_service_tax/100));
 l_only_service_tax_amt:=round(l_only_service_tax_amt);
 l_ref_assess_edu_cess := ((v_wrate * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=round(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((v_wrate * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess);
 
 --added by suamn
 if v_wrate>0 then
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)));
v_tds_amount :=round((((v_wrate+v_service_tax_amt) * l_tds_pct)/100),2);


exception when others then
 v_wrate:=0;
end;

v_tot_amt:=(v_wrate+v_service_tax_amt);
if l_ship_store='Y' then
v_wrate:=0;
v_service_tax_amt:=0;
v_tds_amount:=0;
v_tot_amt:=0;
 return '<P>Wharfage Amount(Rs.)= '||to_char(v_wrate,'999999999.90') ||' <P>Service TAX ='||to_char(v_service_tax_amt,'999999999.90')||' <P>Less TDS ='||to_char(v_tds_amount,'999999999.90')||' <P>Total Amount ='||to_char(v_tot_amt,'999999999.90')
 ||'<P>'||to_char(v_wrate,'999999999.90') ||'<P>'||to_char(v_service_tax_amt,'999999999.90')||'<P>'||to_char(v_tds_amount,'999999999.90')||'<P>'||to_char(v_tot_amt,'999999999.90');
else
 return '<P>Wharfage Amount(Rs.)= '||to_char(v_wrate,'999999999.90') ||' <P>Service TAX ='||to_char(v_service_tax_amt,'999999999.90')||' <P>Less TDS ='||to_char(v_tds_amount,'999999999.90')||' <P>Total Amount ='||to_char(v_tot_amt,'999999999.90')
 ||'<P>'||to_char(v_wrate,'999999999.90') ||'<P>'||to_char(v_service_tax_amt,'999999999.90')||'<P>'||to_char(v_tds_amount,'999999999.90')||'<P>'||to_char(v_tot_amt,'999999999.90');
end if;
 exception
 when others then return 0;
end;



procedure po_endorse_rental_vacation
(
 f_assess_date VARCHAR2,
 f_created_by varchar2,
 f_party_cd varchar2 default null,
 f_zone_id varchar2,
 f_status_flag varchar2,
 f_add_edit_flag varchar2,
 f_process_id varchar2 default null,
 f_demand_note_type varchar2,
 f_ALLOTMENT_ORDER_NO varchar2
)
is
 l_process_id varchar2(20);
 l_cnt number;
 ex_already_run EXCEPTION;
 l_vacation_date date;
 l_last_assess_date date;
 l_from_date date;
 l_to_date date;
 l_assess_date date;
v_free_period_days number:=0;
l_process_data_cnt number:=0;

/*cursor c1 is
select allotment_order_no,allotment_order_date,rent_start_date,rent_end_date,party_code,LOCATION_CODE,quantity,uom,ZONE_ID
from po_t_rent_req_tr
where trim(status_flag)='A'
and PARTY_CODE = nvl(f_party_cd,PARTY_CODE)
and ALLOTMENT_ORDER_NO in (select ALLOTMENT_ORDER from PO_T_STORE_ORDER where IA_EA_NO=f_appl_no);*/

/*cursor c1 is
select allotment_order_no,allotment_order_date,allotment_order_date rent_start_date,rent_end_date,party_code,LOCATION_CODE,
(select sum(TOTAL_AREA) from po_td_rent_req_tr where RENT_REQ_DOCUMENT_NO=h.RENT_REQ_DOCUMENT_NO) quantity,uom,ZONE_ID
from po_t_rent_req_tr h
where trim(status_flag)='A' ---Jan 18 --S to A
and ALLOTMENT_ORDER_NO = F_ALLOTMENT_ORDER_NO;
*/
cursor c1 is
select allotment_order_no,allotment_order_date,allotment_order_date rent_start_date,rent_end_date,party_code,LOCATION_CODE,
QUANTITY quantity,uom,ZONE_ID
from po_t_rent_req_tr h
where trim(status_flag)='A' ---Jan 18 --S to A
and PARTY_CODE = nvl(f_party_cd,PARTY_CODE)
and ALLOTMENT_ORDER_NO=nvl(f_ALLOTMENT_ORDER_NO,ALLOTMENT_ORDER_NO);

cursor c2 is
select STORE_ORDER_ID allotment_order_no,STORE_ORDER_DATE allotment_order_date,ALLOC_FROM_DATE rent_start_date,
ALLOC_TO_DATE rent_end_date,PARTY_CD party_code,WAREHOUSE_TYPE LOCATION_CODE,QUANTITY,UOM,ZONE_ID,CARGO_CD,I_E_T_FLAG
from PO_T_STORE_ORDER
where trim(nvl(STORE_ORDER_CLOSER,'N'))='N'
and PARTY_CD = nvl(f_party_cd,PARTY_CD);

begin
--po_error_trap('f_assess_date '||f_assess_date||' f_created_by'||
-- f_created_by||' f_party_cd '||
-- f_party_cd ||' f_zone_id'||
-- f_zone_id ||' f_status_flag'||
-- f_status_flag||' f_add_edit_flag'||
-- f_add_edit_flag||' f_process_id'||
-- f_process_id||' f_demand_note_type'||
-- f_demand_note_type);
l_assess_date := TO_DATE(f_assess_date,'DD/MM/RRRR');
--raise ex_already_run;
 if trim(f_demand_note_type)='R' Then
 if trim(f_add_edit_flag) = 'A' then
 l_process_id:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_RENTAL_SCH_ENDORSE','RNT');

 for i in c1
 loop

 select count(*)
 into l_cnt
 from PO_RENTAL_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date >=l_assess_date
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 if l_cnt = 0 then

 Begin

 select VACATION_ON
 into l_vacation_date
 from PO_T_RENT_VAC_TR
 where ALLOTMENT_ORDER_NO = i.allotment_order_no;

 Exception
 when others then
 l_vacation_date := l_assess_date;
 End;

 if l_vacation_date is null then
 l_vacation_date := l_assess_date;
 end if;

 Begin
 select max(ASSESS_DATE)
 into l_last_assess_date
 from PO_RENTAL_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO=i.allotment_order_no
 and assess_date <=l_assess_date
 and PARTY_CODE=nvl(f_party_cd,PARTY_CODE);

 Exception
 when others then
 l_last_assess_date:= i.rent_start_date;
 End;

 l_from_date:= greatest(i.rent_start_date);
 l_to_date:= least(l_assess_date,l_vacation_date);

 create_rent_schedule (l_from_date,
 l_to_date ,
 i.allotment_order_no ,
 i.LOCATION_CODE,
 i.quantity ,
 i.uom ,
 f_zone_id ,
 l_assess_date,
 i.party_code
 );
 select count(*)
 into l_process_data_cnt
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code;

 if l_process_data_cnt > 0 then
 INSERT INTO PO_RENTAL_ENDORSE
 select l_process_id,TO_DATE(f_assess_date,'DD/MM/RRRR'),a.ALLOTMENT_ORDER_NO,a.PARTY_CODE,sum(a.RENT_AMOUNT),
 sysdate,f_created_by,f_zone_id,f_status_flag,f_demand_note_type
 from PO_RENT_SCHEDULE_PROCESS a
 where a.PARTY_CODE=i.party_code
 and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENTAL_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO
 and PARTY_CODE=i.party_code)
 /*and SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENT_SCHEDULE_DATA
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO)*/
 group by a.PARTY_CODE,a.ALLOTMENT_ORDER_NO;

 insert into PO_RENTAL_SCH_ENDORSE
 select l_process_id,
 l_assess_date,
 ALLOTMENT_ORDER_NO,
 i.party_code,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 RENT_AMOUNT,
 SYSDATE,
 f_created_by
 from PO_RENT_SCHEDULE_PROCESS a
 where SCHEDULE_ID not in (select SCHEDULE_ID
 from PO_RENTAL_SCH_ENDORSE
 where ALLOTMENT_ORDER_NO = a.ALLOTMENT_ORDER_NO
 and PARTY_CODE=i.party_code)
 and a.PARTY_CODE=i.party_code;

 end if;
 else
 raise ex_already_run;
 end if;

 end loop;

 elsif f_add_edit_flag = 'E' then

 update PO_RENTAL_ENDORSE
 set STATUS_FLAG=f_status_flag
 where PROCESS_ID=f_process_id and PARTY_CODE=f_party_cd ;
 end if;

 end if;
commit;
raise_application_error(-20001,'Endorsement Process Successful ');
exception when ex_already_run then
dbms_output.put_line(SQLERRM);
rollback;
 raise_application_error(-20001,'Rental Process already done for this date and party');
end;

procedure proc_rental_vacation
(f_ref_endorsement_no varchar2,
f_endorse_date varchar2,
f_zone_id varchar2,
f_demand_note_type varchar2,
f_allotment_order_no varchar2,
f_userid varchar2
)
is
l_ref_assess_rate NUMBER(12,2):=0;
l_ref_assess_amt NUMBER(12,2):=0;
l_only_service_tax_amt_assess NUMBER(12,2):=0;
l_ref_assess_edu_cess NUMBER(12,2):=0;
l_ref_assess_h_edu_cess NUMBER(12,2):=0;
l_ref_assess_tds NUMBER(12,2):=0;
l_ref_assess_tot_amt NUMBER(12,2):=0;
l_ref_assessment_no VARCHAR2(20):=0;
l_ref_assessment_date DATE;
l_actual_amt NUMBER(12,2):=0;
l_refund_amt NUMBER(12,2):=0;
l_only_service_tax_amt_actual NUMBER(12,2):=0;
l_ref_actual_edu_cess NUMBER(12,2):=0;
l_ref_actual_h_edu_cess NUMBER(12,2):=0;
l_ref_actual_tds NUMBER(12,2):=0;
l_ref_actual_tot_amt NUMBER(12,2):=0;
l_only_service_tax_amt_refund NUMBER(12,2):=0;
l_ref_refund_edu_cess NUMBER(12,2):=0;
l_ref_refund_h_edu_cess NUMBER(12,2):=0;
l_ref_refund_tds NUMBER(12,2):=0;
l_ref_refund_tot_amt NUMBER(12,2):=0;
l_only_service_tax NUMBER(12,2):=0;
l_edu_cess_st NUMBER(12,2):=0;
l_higher_edu_cess_st NUMBER(12,2):=0;
l_tds_pct NUMBER(14,2):=0;
l_gl_code varchar2(5);
l_asses_record_cnt NUMBER(5) :=0;
l_assess_cfs_no varchar2(20);
l_demand_note_id varchar2(20);
begin
--po_error_trap(' f_ref_endorsement_no '
--||f_ref_endorsement_no||' f_endorse_date '||f_endorse_date||' f_party_cd'||f_party_cd
--||' sp '||f_zone_id||' sp '||f_demand_note_type||' sp '||f_appl_type||' sp '||f_userid);
 begin
 po_endorse_rental_vacation(f_endorse_date,
 f_userid,
 null,
 f_zone_id,
 'S',
 'A',
 f_ref_endorsement_no,
 f_demand_note_type,
 f_ALLOTMENT_ORDER_NO);
 commit;
 exception when others then
 rollback;
 end;

 begin
 if f_demand_note_type = 'R' then
 insert into PO_TD_RENTAL_ASSESS_ENDORSE
 select
 f_ref_endorsement_no,
 a.PROCESS_ID,
 SCHEDULE_ID,
 a.PROCESS_ID,
 0,
 a.PROCESS_ID,
 a.ASSESS_DATE,
 a.ALLOTMENT_ORDER_NO,
 a.PARTY_CODE,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 a.RENT_AMOUNT,
 a.RENT_AMOUNT,
 a.CREATED_BY,
 a.CREATED_ON,
 a.CREATED_BY,
 a.CREATED_ON,
 b.DEMAND_NOTE_ID
 from PO_RENT_SCHEDULE_DATA a,PO_DEMAND_NOTE_DATA b
 where a.PROCESS_ID=b.PROCESS_ID
 and a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_TYPE=f_demand_note_type
 and a.PARTY_CODE=b.PARTY_CODE
 -- and a.PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and b.ALLOTMENT_ORDER_NO =f_ALLOTMENT_ORDER_NO;
 end if;
 exception when others then
 null;
 end;

 select count(*)
 into l_asses_record_cnt
 from PO_TD_RENTAL_ASSESS_ENDORSE
 where ref_endorsement_no=f_ref_endorsement_no;

 if l_asses_record_cnt =0 then
 l_ref_assess_amt:=0;
 l_ref_assess_amt:=0;
 l_only_service_tax_amt_assess:=0;
 l_ref_assess_edu_cess:=0;
 l_ref_assess_h_edu_cess:=0;
 l_ref_assess_tds:=0;
 l_ref_assess_tot_amt:=0;
 end if;

 begin
 if f_demand_note_type = 'R' then
 insert into
 PO_TD_RENTAL_ACTUAL_ENDORSE
 select
 f_ref_endorsement_no,
 SCHEDULE_ID,
 a.PROCESS_ID,
 a.ASSESS_DATE,
 a.ALLOTMENT_ORDER_NO,
 a.PARTY_CODE,
 SCHEDULE_ID,
 INTERVAL_START_DATE,
 INTERVAL_END_DATE,
 INTERVAL_DAYS,
 RENT_RATE,
 UNIT_AREA,
 RENTED_AREA,
 a.RENT_AMOUNT,
 a.RENT_AMOUNT,
 a.CREATED_BY,
 a.CREATED_ON,
 a.CREATED_BY,
 a.CREATED_ON
 from PO_RENTAL_SCH_ENDORSE a,PO_RENTAL_ENDORSE b
 where a.PROCESS_ID=b.PROCESS_ID
 and a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_TYPE=f_demand_note_type
 and a.PARTY_CODE=b.PARTY_CODE
 -- and a.PARTY_CODE= f_party_cd
 and b.ALLOTMENT_ORDER_NO =f_ALLOTMENT_ORDER_NO;
 end if;
 exception when others then
 null;
 end;

 begin
 if f_demand_note_type = 'R' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 -- and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO =f_ALLOTMENT_ORDER_NO;
 end if;
 exception when others then
 l_ref_assess_amt:=0;
 end;

 begin
 if f_demand_note_type = 'R' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_actual_amt
 from PO_RENTAL_ENDORSE
 where DEMAND_NOTE_TYPE=f_demand_note_type
 -- and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO =f_ALLOTMENT_ORDER_NO;
 end if;
 exception when others then
 l_actual_amt:=0;
 end;

 begin
 select pval into l_only_service_tax
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.onlyservicetax';
 exception
 when no_data_found then
 l_only_service_tax := 0;
 end;

 begin
 select pval into l_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.edu_cess_on_st';
 exception
 when no_data_found then
 l_edu_cess_st := 0;
 end;

 begin
 select pval into l_higher_edu_cess_st
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'eq.ass.higher_edu_cess_on_st';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;
 begin
 select pval into l_tds_pct
 from TC_GN_M_SYSTEMPARAMS
 where pkey = 'po.tdsVal.rental';
 exception
 when no_data_found then
 l_higher_edu_cess_st := 0;
 end;

 begin
 /*select FUNC_GET_GL_CODE('CONTAINER,INSIDE,RENTAL')
 into l_gl_code
 from PO_TH_RENTAL_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no;*/
 l_gl_code:='R231';
 exception when others then
 null;
 end;
 l_refund_amt:=NVL(l_ref_assess_amt,0)-nvl(l_actual_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_only_service_tax_amt_assess := (l_ref_assess_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_assess :=ROUND(l_only_service_tax_amt_assess);
 l_ref_assess_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=ROUND(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=ROUND(l_ref_assess_h_edu_cess);
 
 
 l_ref_assess_tds := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)*(l_tds_pct/100);
 l_ref_assess_tds :=ROUND(l_ref_assess_tds);
 --l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)-l_ref_assess_tds ;
 --added by suamn
 if l_ref_assess_amt>0 then 
 if l_only_service_tax_amt_assess < 1 then
 l_only_service_tax_amt_assess:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if; 
 l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
 --added by suman
 if l_actual_amt>0 then
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if; 
end if;
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 
 --added by suman
 if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_refund_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if; 
end if;
 
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 if l_refund_amt < 0 then
 --bhole
 l_assess_cfs_no:=PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_RENT_SCHEDULE_DATA','DNG');
 select GN_TRAN_PRIMARY_KEY_GEN_FN('RDN','PO_DEMAND_NOTE_DATA','DEMAND_NOTE_ID',4,sysdate,f_zone_id)
 into l_demand_note_id
 from dual;

 begin
 select max(SRL_NO) into l_max_addi_srl_no
 from GN_END_ADDITIONAL_CFS_HIST;

 insert into GN_END_ADDITIONAL_CFS_HIST
 values (l_max_addi_srl_no,f_ref_endorsement_no,l_assess_cfs_no,f_userid,sysdate);
 exception when others then
 null;
 end;

 l_refund_amt:=NVL(l_actual_amt,0)-nvl(l_ref_assess_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-l_ref_refund_tds;
 --added by suamn
 if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 insert into PO_TD_RENTAL_ASSESS_ENDORSE
 select
 MAX(REF_ENDORSEMENT_NO),
 l_assess_cfs_no,
 1,
 l_assess_cfs_no,
 0,
 l_assess_cfs_no,
 sysdate,
 MAX(ALLOTMENT_ORDER_NO),
 MAX(PARTY_CODE),
 1,
 MIN(INTERVAL_START_DATE),
 MAX(INTERVAL_END_DATE),
 round(MAX(INTERVAL_END_DATE)-MIN(INTERVAL_START_DATE)),
 null,
 null UNIT_AREA,
 null RENTED_AREA,
 l_refund_amt,
 l_refund_amt,
 MAX(CREATED_BY),
 MAX(CREATED_ON),
 MAX(MODIFIED_BY),
 MAX(MODIFIED_ON),
 l_demand_note_id
 from PO_TD_RENTAL_ACTUAL_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no;

 INSERT INTO PO_DEMAND_NOTE_DATA
 select
 l_assess_cfs_no,
 max(ASSESS_DATE),
 ALLOTMENT_ORDER_NO,
 PARTY_CODE,
 l_refund_amt RENT_AMOUNT,
 min(CREATED_ON),
 CREATED_BY,
 'ZONE/1',
 'S',
 'R',
 'R332',
 0,
 l_demand_note_id,0,0,0,0,0
 from PO_TD_RENTAL_ASSESS_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no
 group by ALLOTMENT_ORDER_NO,PARTY_CODE,CREATED_BY ;

 insert into PO_RENT_SCHEDULE_DATA
 select
 l_assess_cfs_no,
 MAX(ASSESS_DATE),
 ALLOTMENT_ORDER_NO,
 PARTY_CODE,
 min(SCHEDULE_ID),
 min(INTERVAL_START_DATE),
 max(INTERVAL_END_DATE),
 sum(INTERVAL_DAYS),
 0 RENT_RATE,
 0 UNIT_AREA,
 0 RENTED_AREA,
 l_refund_amt,
 min(CREATED_ON),
 CREATED_BY
 from PO_TD_RENTAL_ASSESS_ENDORSE
 where REF_ENDORSEMENT_NO=f_ref_endorsement_no
 group by ALLOTMENT_ORDER_NO,PARTY_CODE,CREATED_BY ;
 --and rownum=1;


 begin
 if f_demand_note_type = 'D' then
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 --and PARTY_CODE= f_party_cd
 --and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO =f_ALLOTMENT_ORDER_NO;
 else
 select sum(nvl(RENT_AMOUNT,0))
 into l_ref_assess_amt
 from PO_DEMAND_NOTE_DATA
 where DEMAND_NOTE_TYPE=f_demand_note_type
 -- and PARTY_CODE= f_party_cd
 and STATUS_FLAG='S'
 and ALLOTMENT_ORDER_NO=f_ALLOTMENT_ORDER_NO;
 end if;
 exception when others then
 l_ref_assess_amt:=0;
 end;
 l_ref_assess_amt:=CEIL(l_ref_assess_amt);
 l_only_service_tax_amt_assess := (l_ref_assess_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_assess :=ROUND(l_only_service_tax_amt_assess);
 l_ref_assess_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_assess_edu_cess :=ROUND(l_ref_assess_edu_cess);
 l_ref_assess_h_edu_cess := ((l_ref_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_assess_h_edu_cess :=ROUND(l_ref_assess_h_edu_cess);
 l_ref_assess_tds := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)*(l_tds_pct/100);
 l_ref_assess_tds :=ROUND(l_ref_assess_tds);
 --l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)-l_ref_assess_tds;
--added by suman
if l_ref_assess_amt>0 then
if l_only_service_tax_amt_assess < 1 then
 l_only_service_tax_amt_assess:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_assess_tot_amt := (l_ref_assess_amt+l_only_service_tax_amt_assess+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess);

 l_refund_amt:=nvl(l_ref_assess_amt,0)-NVL(l_actual_amt,0);
 l_refund_amt:=CEIL(l_refund_amt);
 l_actual_amt:=NVL(l_actual_amt,0);
 l_actual_amt:=CEIL(l_actual_amt);
 l_only_service_tax_amt_actual := (l_actual_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_actual :=ROUND(l_only_service_tax_amt_actual);
 l_ref_actual_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_actual_edu_cess :=ROUND(l_ref_actual_edu_cess);
 l_ref_actual_h_edu_cess := ((l_actual_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_actual_h_edu_cess :=ROUND(l_ref_actual_h_edu_cess);
 l_ref_actual_tds := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)*(l_tds_pct/100);
 l_ref_actual_tds :=ROUND(l_ref_actual_tds);
 --l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess)-l_ref_actual_tds;
 --added by suman
 if l_actual_amt>0 then
if l_only_service_tax_amt_actual < 1 then
 l_only_service_tax_amt_actual:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_actual_tot_amt := (l_actual_amt+l_only_service_tax_amt_actual+l_ref_actual_edu_cess+l_ref_actual_h_edu_cess);
 l_only_service_tax_amt_refund := (l_refund_amt * (l_only_service_tax/100));
 l_only_service_tax_amt_refund :=ROUND(l_only_service_tax_amt_refund);
 l_ref_refund_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
 l_ref_refund_edu_cess :=ROUND(l_ref_refund_edu_cess);
 l_ref_refund_h_edu_cess := ((l_refund_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
 l_ref_refund_h_edu_cess :=ROUND(l_ref_refund_h_edu_cess);
 l_ref_refund_tds := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)*(l_tds_pct/100);
 l_ref_refund_tds :=ROUND(l_ref_refund_tds);
 --l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess)-(l_refund_amt*(l_tds_pct/100));
 
 --added by suman
 if l_refund_amt>0 then
if l_only_service_tax_amt_refund < 1 then
 l_only_service_tax_amt_refund:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;
 l_ref_refund_tot_amt := (l_refund_amt+l_only_service_tax_amt_refund+l_ref_refund_edu_cess+l_ref_refund_h_edu_cess);
 end if;

 update PO_TH_RENTAL_ENDORSE
 set
 REF_ASSESS_AMT =l_ref_assess_amt,
 REF_ASSESS_ST =l_only_service_tax_amt_assess,
 REF_ASSESS_EDU_CESS =l_ref_assess_edu_cess ,
 REF_ASSESS_H_EDU_CESS =l_ref_assess_h_edu_cess,
 REF_ASSESS_TDS =l_ref_assess_tds,
 REF_ASSESS_TOT_AMT =l_ref_assess_tot_amt,
 REF_ACTUAL_AMT =l_actual_amt,
 REF_ACTUAL_ST =l_only_service_tax_amt_actual,
 REF_ACTUAL_EDU_CESS =l_ref_actual_edu_cess,
 REF_ACTUAL_H_EDU_CESS =l_ref_actual_h_edu_cess,
 REF_ACTUAL_TDS =l_ref_actual_tds,
 REF_ACTUAL_TOT_AMT =l_ref_actual_tot_amt,
 REF_REFUND_AMT =l_refund_amt,
 REF_REFUND_ST =l_only_service_tax_amt_refund,
 REF_REFUND_EDU_CESS =l_ref_refund_edu_cess,
 REF_REFUND_H_EDU_CESS =l_ref_refund_h_edu_cess,
 REF_REFUND_TDS =l_ref_refund_tds,
 REF_REFUND_TOT_AMT =l_ref_refund_tot_amt,
 GL_CODE =l_gl_code
 WHERE REF_ENDORSEMENT_NO=f_ref_endorsement_no;

commit;
exception when others then
dbms_output.put_line(SQLERRM);
rollback;
end;

function po_validate_vehicle_no(f_cont_number varchar2) return number is

v_letter number;
l_valid number:=0;

begin
 select nvl(LENGTH(TRIM(replace(f_cont_number, ' '))),0) - nvl(LENGTH(TRIM(f_cont_number)),0) into l_valid from dual;

 if l_valid < 0 then
 l_valid :=0;
 return l_valid;
 end if;

v_letter := length(f_cont_number);


If v_letter <= 12 then

 /* select case when length(f_cont_number)-length(replace(translate(f_cont_number,'abcdefghijklmnopqrstuvwxyz~!#$%^&*()<>,./\|+_-.:";','~'),'')) > 0 then 0 else 1 end
 into l_valid
 from dual;*/

 select nvl(LENGTH(TRIM(TRANSLATE(f_cont_number, 'abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789', ' '))),0) into l_valid from dual;

 if l_valid =0 then
 select nvl(LENGTH(TRIM(TRANSLATE(f_cont_number, 'abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ', ' '))),0) into l_valid from dual;
 if l_valid > 0 then
 select nvl(LENGTH(TRIM(TRANSLATE(f_cont_number, '0123456789', ' '))),0) into l_valid from dual;
 if l_valid > 0 then
 l_valid:=1;
 else
 l_valid:=0;
 end if;
 else
 l_valid:=0;
 end if;
 else
 l_valid:=0;
 end if;

 return l_valid;
Else
 return l_valid;
End If;

end;

FUNCTION GN_PO_PRIMARY_KEY_GEN_FN
 (p_postfix in varchar2,
 p_tab_name in varchar2,
 p_col_name in varchar2,
 p_srl_no_length in number,
 p_gen_date in date default sysdate,
 f_zone_id varchar2 default null
 )
 RETURN VARCHAR2 IS
 l_val varchar2 (20);
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (5);
 str varchar2 (1000);
 l_zone_id varchar2 (10);
 BEGIN
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;
 begin
 
-- select zone_id
-- into l_zone_id 
-- from gn_active_session;
 l_zone_id:=f_zone_id;
 exception when others then
 l_zone_id:='ZONE/1'; 
 end;
 
 if l_zone_id <> 'ZONE/2' then 
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 else
 if l_month in ('01','02','03') then
 l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
 else
 l_ret_year := 'ZB-'||l_year;
 end if;
 end if;


 str:='SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('||p_col_name||', 7,'||p_srl_no_length||'))),0) + 1),'||p_srl_no_length||',0)'
 ||' FROM '|| p_tab_name
 ||' where SUBSTR('||p_col_name||', 1,5) = '||''''||l_ret_year||''''
 ||' and SUBSTR('||p_col_name||', -1*length('''||p_postfix||''')) = '||''''||p_postfix||'''' ;


 begin
 EXECUTE IMMEDIATE 'SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('||p_col_name||', 7,'||p_srl_no_length||'))),0) + 1),'||p_srl_no_length||',0)'
 ||' FROM '|| p_tab_name
 ||' where SUBSTR('||p_col_name||', 1,5) = '||''''||l_ret_year||''''
 ||' and SUBSTR('||p_col_name||', -1*length('''||p_postfix||''')) = '||''''||p_postfix||''''
 INTO l_srl_no;
 exception
 when no_data_found then
 if p_srl_no_length = 5 then
 l_srl_no := '00001';
 elsif p_srl_no_length = 4 then
 l_srl_no := '0001';
 else
 RAISE_APPLICATION_ERROR(-20001,'Wrong last Parameters....');
 end if;
 end;
 

 l_val := l_ret_year||'/'||l_srl_no||'/'||p_postfix;

 return (l_val);
 -- return str;
END GN_PO_PRIMARY_KEY_GEN_FN;

procedure proc_populate_rental_occupancy(f_occupancy_id varchar2)
is
l_BAY_FROM varchar2(10);
l_BAY_TO varchar2(10);
l_AREA number(12,2);
l_CREATED_BY varchar2(10);
l_temp_bay varchar2(10);
l_cnt number:=0;
l_OCCUPANCY_DATE date;
l_position_id varchar2(20);
l_prev_day_occu_found number:= 0;
--l_OCCUPANCY_DATE date;
cursor c1 is
select BAY_FROM,BAY_TO,AREA,CREATED_BY,OCCUPANCY_DATE,WAREHOUSE_LOCATION
from PO_TD_RENTAL_OCCUPANCY
where OCCUPANCY_ID=f_occupancy_id;

begin



Insert into PO_TH_STORE_MOVE_OCCU
 (OCCUPANCY_ID,
 OCCUPANCY_DATE,
 STORE_ORDER_ID,
 WAREHOUSE_TYPE,
 TOT_AREA,
 OCCU_FROM_DATE,
 OCCU_TO_DATE,
 OCCUPANCY_CLOSER,
 OCCUPANCY_ACTIVITY,
 ZONE_ID,
 CREATED_ON,
 CREATED_BY,
 OPERATION_TYPE,
 AREA_UOM)
select
 OCCUPANCY_ID,
 OCCUPANCY_DATE,
 ALLOTMENT_NO,
 (select LOCATION_CODE from PO_T_RENT_REQ_TR
 where ALLOTMENT_ORDER_NO=x.ALLOTMENT_NO),
 TOTAL_AREA,
 OCCUPANCY_DATE,
 OCCUPANCY_DATE,
 'N',
 'N',
 'ZONE/1',
 OCCUPANCY_DATE,
 CREATED_BY,
 'CO',
 'U/1'
 from PO_TH_RENTAL_OCCUPANCY x
 where occupancy_id=f_occupancy_id;

/*select BAY_FROM,BAY_TO,AREA,CREATED_BY,OCCUPANCY_DATE
into l_BAY_FROM,l_BAY_TO,l_AREA,l_CREATED_BY,l_OCCUPANCY_DATE
from PO_TD_RENTAL_OCCUPANCY
where OCCUPANCY_ID=f_occupancy_id;*/
l_cnt:=0;
for i in c1
loop
l_OCCUPANCY_DATE:=i.OCCUPANCY_DATE;
l_temp_bay := i.BAY_FROM;
while l_temp_bay <= i.BAY_TO
loop

begin
select min(POSITION_ID)
into l_position_id
from PO_MD_STORE_POSITION_TR
where WAREHOUSE_ID=i.WAREHOUSE_LOCATION
and BAY_ID=l_temp_bay;
exception when others then
l_position_id :=null;
end;

if l_position_id is not null then

select count(*) into l_prev_day_occu_found
from PO_TD_STORE_MOVE_OCCU
where START_DATE<=i.OCCUPANCY_DATE-1
and OPERATION_TYPE='CO'
and CURR_POS_ID not in (select CURR_POS_ID from PO_TD_STORE_MOVE_OCCU where OPERATION_TYPE='CR'
and OCCUPANCY_ID in (select OCCUPANCY_ID from PO_TH_STORE_MOVE_OCCU
where STORE_ORDER_ID=(select ALLOTMENT_NO from PO_TH_RENTAL_OCCUPANCY x
where occupancy_id=f_occupancy_id)))
and CURR_POS_ID=l_position_id
and OCCUPANCY_ID in (select OCCUPANCY_ID from PO_TH_STORE_MOVE_OCCU
where STORE_ORDER_ID=(select ALLOTMENT_NO from PO_TH_RENTAL_OCCUPANCY x
where occupancy_id=f_occupancy_id));

if l_prev_day_occu_found = 0 then
insert into
PO_TD_STORE_MOVE_OCCU
values
( f_occupancy_id,
 l_cnt,
 l_position_id,
 null,
 i.AREA,
 'U/1',
 'CO',
 i.OCCUPANCY_DATE,
 i.CREATED_BY,
 null,
 null,
 'N',
 i.OCCUPANCY_DATE,
 i.OCCUPANCY_DATE
 );
else
 update PO_TD_STORE_MOVE_OCCU
 set OCCU_CLOSE_FLAG='Y'
 where CURR_POS_ID=l_position_id
 and OCCUPANCY_ID in (select OCCUPANCY_ID from PO_TH_STORE_MOVE_OCCU
where STORE_ORDER_ID=(select ALLOTMENT_NO from PO_TH_RENTAL_OCCUPANCY x
where occupancy_id=f_occupancy_id));

end if;

end if;


 l_temp_bay := l_temp_bay+1;
 l_cnt:=l_cnt+1;


end loop;
end loop;

begin

insert into PO_TD_STORE_MOVE_OCCU
select
 f_occupancy_id,
 OCCUPANCY_ALLOC_ID+100,
 null,
 CURR_POS_ID,
 ALLOC_QUANTITY,
 'U/1',
 'CR',
 l_OCCUPANCY_DATE,
 CREATED_BY,
 null,
 null,
 'N',
 l_OCCUPANCY_DATE,
 l_OCCUPANCY_DATE
 from PO_TD_STORE_MOVE_OCCU
where START_DATE<=l_OCCUPANCY_DATE-1
and OPERATION_TYPE='CO'
and OCCU_CLOSE_FLAG='N'
and OCCUPANCY_ID in (select OCCUPANCY_ID from PO_TH_STORE_MOVE_OCCU
where STORE_ORDER_ID=(select ALLOTMENT_NO from PO_TH_RENTAL_OCCUPANCY x
where occupancy_id=f_occupancy_id));

 update PO_TD_STORE_MOVE_OCCU
 set OCCU_CLOSE_FLAG='N'
 where OCCU_CLOSE_FLAG='Y';


exception when others then
 raise_application_error(-20000,sqlerrm);
end;

commit;
exception when others then
raise_application_error(-20000,sqlerrm);
rollback;
end;

procedure proc_populate_rental_allotment(f_allotment_no varchar2)
is
l_BAY_FROM varchar2(10);
l_BAY_TO varchar2(10);
l_AREA number(12,2);
l_CREATED_BY varchar2(10);
l_temp_bay varchar2(10);
l_cnt number:=0;
l_OCCUPANCY_DATE date;
l_position_id varchar2(20);
l_prev_day_occu_found number:= 0;
--l_OCCUPANCY_DATE date;
cursor c1 is
select RENT_REQ_DOCUMENT_NO,BAY_FROM,BAY_TO,QUANTITY AREA,CREATED_BY,ALLOTMENT_ORDER_DATE OCCUPANCY_DATE,GROUND_LOCATION_CODE WAREHOUSE_LOCATION
from PO_T_RENT_REQ_TR
where ALLOTMENT_ORDER_NO=f_allotment_no;

begin

Insert into PO_TH_STORE_MOVE_OCCU
 (OCCUPANCY_ID,
 OCCUPANCY_DATE,
 STORE_ORDER_ID,
 WAREHOUSE_TYPE,
 TOT_AREA,
 OCCU_FROM_DATE,
 OCCU_TO_DATE,
 OCCUPANCY_CLOSER,
 OCCUPANCY_ACTIVITY,
 ZONE_ID,
 CREATED_ON,
 CREATED_BY,
 OPERATION_TYPE,
 AREA_UOM)
select
 RENT_REQ_DOCUMENT_NO,
 ALLOTMENT_ORDER_DATE OCCUPANCY_DATE,
 ALLOTMENT_ORDER_NO ALLOTMENT_NO,
 LOCATION_CODE ,
 QUANTITY,
 ALLOTMENT_ORDER_DATE,
 ALLOTMENT_ORDER_DATE,
 'N',
 'N',
 ZONE_ID,
 ALLOTMENT_ORDER_DATE,
 CREATED_BY,
 'CO',
 'U/1'
 from PO_T_RENT_REQ_TR x
 where ALLOTMENT_ORDER_NO=f_allotment_no;

l_cnt:=0;
for i in c1
loop
l_OCCUPANCY_DATE:=i.OCCUPANCY_DATE;
l_temp_bay := i.BAY_FROM;
while l_temp_bay <= i.BAY_TO
loop

begin
select min(POSITION_ID)
into l_position_id
from PO_MD_STORE_POSITION_TR
where WAREHOUSE_ID=i.WAREHOUSE_LOCATION
and BAY_ID=l_temp_bay;
exception when others then
l_position_id :=null;
end;

if l_position_id is not null then


 insert into
 PO_TD_STORE_MOVE_OCCU
 values
 ( i.RENT_REQ_DOCUMENT_NO,
 l_cnt,
 l_position_id,
 null,
 i.AREA,
 'U/1',
 'CO',
 i.OCCUPANCY_DATE,
 i.CREATED_BY,
 null,
 null,
 'N',
 i.OCCUPANCY_DATE,
 i.OCCUPANCY_DATE
 );

end if;
 l_temp_bay := l_temp_bay+1;
 l_cnt:=l_cnt+1;

end loop;
end loop;


commit;
exception when others then
raise_application_error(-20000,sqlerrm);
rollback;
end;



function po_get_wharfage_rate (p_cargo_cd varchar2,
 p_foreign_coastal_flag varchar2,
 p_zone_id varchar2,
 p_trans_date date)
return number
is

 v_wharfage_rate number(12,2):=0;
 v_wharfage_amt number(12,2):=0;
 v_uom_desc varchar2(10);
 v_sor_uom_desc varchar2(10);
 v_sor_uom_cd varchar2(10);
 v_conv_factor number(14,5):=1;
 v_wharfage_qty number(15,2):=0;
 v_advelorum_flag varchar2(1);
begin

 begin
 select rate, uom_cd,advelorum_flag
 into v_wharfage_rate, v_sor_uom_cd,v_advelorum_flag
 from po_m_wharfage_sor
 where cargo_cd = p_cargo_cd
 and foreign_coastal_flag = p_foreign_coastal_flag
 and zone_id = p_zone_id
 and NVL(ACTIVE_DEACTIVE_FLAG,'Y')='Y'
 and p_trans_date between effective_from and nvl (effective_to,p_trans_date);


 exception
 when no_data_found then
 v_wharfage_rate:=0;
 when others then
 --pt_trap_exception(8,sysdate, ' from_date',sqlerrm);
 v_wharfage_rate:=0;
 v_sor_uom_cd :=null;
 end;

return v_wharfage_rate;
exception when others then
--pt_trap_exception(8,sysdate, ' excp',sqlerrm);
 return 0;
end po_get_wharfage_rate;
 FUNCTION gate_chit_gen_fn (
 p_postfix IN VARCHAR2,
 p_tab_name IN VARCHAR2,
 p_col_name IN VARCHAR2,
 p_srl_no_length IN NUMBER,
 p_gen_date IN DATE DEFAULT SYSDATE
)
 RETURN VARCHAR2
 IS
 l_val VARCHAR2 (20);
 l_month VARCHAR2 (2);
 l_year VARCHAR2 (2);
 l_ret_year VARCHAR2 (2);
 l_srl_no VARCHAR2 (6);

 BEGIN

 po_process_pkg.po_error_trap(p_gen_date );


 BEGIN
 /*SELECT TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'MM'),
 TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'RR')
 INTO l_month,
 l_year
 FROM DUAL;*/
 SELECT TO_CHAR (TO_DATE (sysdate, 'DD/MM/RRRR'), 'MM'),
 TO_CHAR (TO_DATE (sysdate, 'DD/MM/RRRR'), 'RR')
 INTO l_month,
 l_year
 FROM DUAL;
 EXCEPTION
 WHEN others
 THEN
 raise_application_error (-20001, 'Wrong Date Parameters....'||SQLERRM);
 --raise_application_error (-20001, 'Wrong Date Parameters....');
 END;

 l_ret_year := l_year;

 BEGIN

 SELECT LPAD ((NVL (MAX (TO_NUMBER (SUBSTR (chit_no, 4, 6))), 0) + 1),
 6,
 0
 )
 INTO l_srl_no
 FROM PO_T_GATE_MOVEMENT_CR
 WHERE SUBSTR (chit_no, 1, 2) = l_ret_year
 and CHIT_NO like '%'||p_postfix;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 IF p_srl_no_length = 6
 THEN
 l_srl_no := '000001';
 ELSIF p_srl_no_length = 5
 THEN
 l_srl_no := '00001'
 ;
 ELSIF p_srl_no_length = 4
 THEN
 l_srl_no := '0001';
 ELSE
 raise_application_error (-20001, 'Wrong last Parameters....');
 END IF;
 END;

 l_val := l_ret_year || '/' || l_srl_no || '/' || p_postfix;
 RETURN (l_val);
 END gate_chit_gen_fn;


procedure create_transit_schedule (f_from_date date,
 f_to_date date,
 --f_interval_days number,
 f_allotment_no varchar2,
 f_plot_type varchar2,
 f_plot_area number,
 f_area_uom varchar,
 f_zone varchar2,
 f_assess_date date,
 f_party_code varchar2,
 f_free_period number,
 f_IA_EA varchar2
 )
is
l_interval_days number(3);
l_temp_date date;
l_interval_start date;
l_interval_end date;
l_schedule_id number:=0;
l_total_date_diff number(10,2);
l_schedule_end_date date;
l_unit_qty number(14,5);
l_unit_qty_uom_cd varchar(10);
l_rate number(14,5);
l_rent_amount number(14,5):=0;
p_cargo_cd varchar2(10);
p_application_type varchar2(10);
p_location_code varchar2(10);
p_uom_cd varchar2(10);
p_zone_id varchar2(10);
--added by suman
l_from_loc varchar2(10);
l_to_loc varchar2(10);

p_trans_date date;
p_days number;
p_foreign_coastal_flag varchar2(10);
p_qty number(10,2);
l_occupancy_qty number(10,2);
l_upto_release_qty number(10,2);
l_sum_rent_amount number(14,5):=0;
v_free_period_days number:=0;
l_free_period_counter number:=0;
prev_p_qty number:=0; 
begin

po_error_trap('subha--'||f_from_date||f_to_date
 ||f_allotment_no
 ||f_plot_type
 ||f_plot_area
 ||f_area_uom 
 ||f_zone 
 ||f_assess_date
 ||f_party_code 
 ||f_free_period);


 /*if f_to_date-f_from_date >= 5 then
 l_interval_days:=6;
 else
 l_interval_days:=1;
 end if;*/
 l_interval_days:=1;

l_total_date_diff:=ceil((f_to_date-(f_from_date))/l_interval_days);

--l_schedule_end_date:=f_to_date+1;
l_schedule_end_date:=f_to_date;
l_temp_date:=f_from_date;
l_interval_start:=l_temp_date;
delete from PO_RENT_SCHEDULE_PROCESS;
delete from PO_RENT_SCHEDULE_DAILY_PROCESS;
 l_SCHEDULE_ID:=1;
 l_free_period_counter :=0;
 while l_temp_date <=l_schedule_end_date
 loop
 
 if f_IA_EA='E' then 
 
 prev_p_qty:=p_qty;
 
 begin
 select (select sum(QUANTITY) from po_transit_export_qty 
 where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
 and RENT_START_DATE between (select min(RENT_START_DATE) from po_transit_export_qty 
 where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO) 
 and a.RENT_START_DATE) Effective_QTY
 into p_qty
 from 
 po_transit_export_qty a
 where ALLOTMENT_ORDER_NO=f_allotment_no
 and to_date(RENT_START_DATE,'dd/mm/rrrr')=to_date(l_temp_date,'dd/mm/rrrr');
 
 
 exception when others then
 p_qty:=prev_p_qty; 
 end;
 
 begin
 select TRADE_TYPE,CARGO_CD,QUANTITY_UOM
 into p_foreign_coastal_flag,p_cargo_cd,p_uom_cd
 from PO_TH_IA_EA a,PO_TD_IA_EA_CONV_CARGO b
 where a.IA_EA_NO=b.IA_EA_NO 
 and a.IA_EA_NO=f_allotment_no and rownum=1;
 
 exception when others then
 null; 
 end;
 
 else
 begin
 select TRADE_TYPE,CARGO_CD,QUANTITY_UOM
 into p_foreign_coastal_flag,p_cargo_cd,p_uom_cd
 from PO_TH_IA_EA a,PO_TD_IA_EA_CONV_CARGO b
 where a.IA_EA_NO=b.IA_EA_NO 
 and a.IA_EA_NO=f_allotment_no and rownum=1;
 
 exception when others then
 null; 
 end;

 begin
 select nvl(sum(QTY),0) into l_occupancy_qty
 from PO_T_TRANSIT_MOVEMENT_CR
 where IA_EA_NO=f_allotment_no
 and to_date(MOVEMENT_DATE,'dd/mm/rrrr') <=to_date(l_temp_date,'dd/mm/rrrr')
 and IN_OUT_FLAG='I';
 exception when others then
 l_occupancy_qty:=0;
 end;
-- added by suman

 begin 
 select distinct TO_LOCATION into l_to_loc
 from PO_T_TRANSIT_MOVEMENT_CR
 where IA_EA_NO=f_allotment_no
 and IN_OUT_FLAG='I' and rownum=1;
 exception when others then
 l_to_loc:=0;
 end; 
 
 begin
 select distinct FROM_LOCATION into l_from_loc
 from PO_T_TRANSIT_MOVEMENT_CR
 where IA_EA_NO=f_allotment_no
 and IN_OUT_FLAG='O' and rownum=1;
 exception when others then
 l_to_loc:=0;
 end;
 
 begin
 select nvl(sum(QTY),0) into l_upto_release_qty
 from PO_T_TRANSIT_MOVEMENT_CR
 where IA_EA_NO=f_allotment_no
 and to_date(MOVEMENT_DATE,'dd/mm/rrrr') <=to_date(l_temp_date,'dd/mm/rrrr')
 and IN_OUT_FLAG='O';
 exception when others then
 l_to_loc:=0;
 end;
 p_qty:=l_occupancy_qty-l_upto_release_qty;

 po_error_trap(l_temp_date||' p_qty--'||p_qty);
 end if;
 
 --p_qty:=l_occupancy_qty-l_upto_release_qty;
 --added by suman
 if l_to_loc=l_from_loc AND (l_to_loc='LOC/22' OR l_to_loc='LOC/8' OR l_to_loc='LOC/23' OR l_to_loc='LOC/21') then
 p_location_code:='OW';
 else
 p_location_code:='TW';
 end if;
 p_zone_id:=f_zone;
 p_trans_date:=f_assess_date;
 p_days:=l_SCHEDULE_ID*l_interval_days;
 p_application_type:=f_IA_EA;
 l_rent_amount:=func_get_demurrage_rate 
 (p_cargo_cd ,
 p_application_type ,
 p_location_code ,
 p_foreign_coastal_flag ,
 p_uom_cd ,
 p_zone_id ,
 p_trans_date ,
 p_days
 );
 -- end if;

 if nvl(p_qty,0) > 0 then
 l_sum_rent_amount:=l_sum_rent_amount+
 ROUNDPOINT5(nvl(p_qty,0))*l_rent_amount;

 insert into PO_RENT_SCHEDULE_DAILY_PROCESS
 values
 ( f_allotment_no,
 l_schedule_id,
 l_temp_date,
 p_qty,
 l_upto_release_qty,
 l_rent_amount,
 ROUNDPOINT5(nvl(p_qty,0))*l_rent_amount,
 0
 );
 po_error_trap(l_temp_date||' l_rent_amount--'||l_rent_amount);
 
 end if;

 --po_error_trap('l_temp_date'||' '||l_temp_date||' '||'p_days '||p_days||' '||'l_rent_amount'||' '||l_rent_amount||'l_sum_rent_amount'||' '||l_sum_rent_amount||' '||'l_upto_release_qty'||' '||l_upto_release_qty||'p_qty'||' '||p_qty);


 if l_temp_date-l_interval_start = l_interval_days-1 or l_temp_date =l_schedule_end_date then


 l_interval_end:=l_temp_date;

 insert into PO_RENT_SCHEDULE_PROCESS
 values(f_allotment_no,f_party_code,l_schedule_id,l_interval_start,l_interval_end,l_interval_days,l_rent_amount,0,0,l_sum_rent_amount);
 l_interval_start:=l_temp_date+1;
 l_rent_amount:=0;
 l_sum_rent_amount:=0;

 l_SCHEDULE_ID := l_SCHEDULE_ID+1;
 end if;

 l_temp_date:=l_temp_date+1;


 end loop;
exception when others then
 null;
end;

FUNCTION GN_TRAN_PRIMARY_KEY_GEN_FN 
 (p_postfix in varchar2,
 p_tab_name in varchar2,
 p_col_name in varchar2,
 p_srl_no_length in number,
 p_gen_date in date default sysdate,
 f_zone_id varchar2 default null
 )
 RETURN VARCHAR2 IS
 l_val varchar2 (200);
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (20);
 l_zone_id varchar2(6):='ZONE/1';
 BEGIN
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;

-- begin
-- 
-- select zone_id
-- into l_zone_id 
-- from gn_active_session;
-- 
-- exception when others then
-- l_zone_id:='ZONE/1'; 
-- end;

 l_zone_id:=f_zone_id; 
 
 if l_zone_id <> 'ZONE/2' then 
 if l_month in ('01','02','03') then
 l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
 else
 l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
 end if;
 else
 if l_month in ('01','02','03') then
 l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
 else
 l_ret_year := 'ZB-'||l_year;
 end if;
 end if;

 begin
 EXECUTE IMMEDIATE 'SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('||p_col_name||', 7,'||p_srl_no_length||'))),0) + 1),'||p_srl_no_length||',0)'
 ||' FROM '|| p_tab_name
 ||' where SUBSTR('||p_col_name||', 1,5) = '||''''||l_ret_year||''''
 ||' and SUBSTR('||p_col_name||', -3) = '||''''||p_postfix||''''
 INTO l_srl_no;
 exception
 when no_data_found then
 if p_srl_no_length = 5 then
 l_srl_no := '00001';
 elsif p_srl_no_length = 4 then
 l_srl_no := '0001';
 elsif p_srl_no_length = 6 then
 l_srl_no := '000001';
 else
 RAISE_APPLICATION_ERROR(-20001,'Wrong last Parameters....');
 end if;
 end;

 l_val := l_ret_year||'/'||l_srl_no||'/'||p_postfix;
 
 return (l_val);
END ;

end EPISVOC.po_process_pkg; 
/

