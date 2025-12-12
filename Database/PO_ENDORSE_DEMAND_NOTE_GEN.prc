CREATE OR REPLACE procedure EPISVOC.po_endorse_demand_note_gen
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
po_transit_export_qty a where  ALLOTMENT_ORDER_NO=nvl(f_iaea_no,ALLOTMENT_ORDER_NO);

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
when ex_no_data_gen then
  raise_application_error(-20001,'No Data found for this date');
end; 
/

