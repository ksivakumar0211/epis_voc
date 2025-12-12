CREATE OR REPLACE PROCEDURE "RPT_PO254_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null             
)
is
begin

 --OPEN P_RECORDSET FOR 
  --select * from RPT_PO254_TEMP
   --where to_date(CFS_DT,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
   
   
   OPEN P_RECORDSET FOR 
  
select  (select vessel_no from vs_vsinfo_vw b where b.calinv_vcn = a.vcn)   VESSEL_NO , 
initcap((select vessel_name from vs_vsinfo_vw b where b.calinv_vcn = a.vcn))  VESSEL_NAME ,
a.allotment_order_no  ALLOTMENT_NO , 
a.allotment_order_date   ALLOT_DATE , 
(select c.vacation_date from PO_TH_RENTAL_ENDORSE c where c.appl_no=a.allotment_order_no)  VACATION_DATE ,
b.demand_note_id  RDN_NO,
b.assess_date   RDN_DT,
(select payable_date from CT_T_ASSESS_DEMAND_NOTE d where d.demand_note_id=b.demand_note_id)   DUE_DT,
(select penalty_days from CT_T_ASSESS_DEMAND_NOTE d where d.demand_note_id=b.demand_note_id)   P_DAYS,
(select min(interval_start_date) from PO_RENT_SCHEDULE_DATA e where e.allotment_order_no=b.allotment_order_no and e.process_id=b.process_id and e.party_code=b.party_code and e.assess_date=b.assess_date)   FROM_DT,
(select max(interval_end_date) from PO_RENT_SCHEDULE_DATA e where e.allotment_order_no=b.allotment_order_no and e.process_id=b.process_id and e.party_code=b.party_code and e.assess_date=b.assess_date)    TO_DATE,
(select min(interval_start_date) from PO_RENT_SCHEDULE_DATA e where e.allotment_order_no=b.allotment_order_no and e.process_id=b.process_id and e.party_code=b.party_code and e.assess_date=b.assess_date)  FROM_DT1,
(select max(interval_end_date) from PO_RENT_SCHEDULE_DATA e where e.allotment_order_no=b.allotment_order_no and e.process_id=b.process_id and e.party_code=b.party_code and e.assess_date=b.assess_date)    TO_DT1,
(select max(rented_area) from PO_RENT_SCHEDULE_DATA e where e.allotment_order_no=b.allotment_order_no and e.process_id=b.process_id and e.party_code=b.party_code and e.assess_date=b.assess_date)  DEMAND_ARR,
(select cfs_no  from CT_T_ASSESS_DEMAND_NOTE d where d.demand_note_id=b.demand_note_id)  CFS_NO ,
(select payment_date  from CT_T_ASSESS_DEMAND_NOTE d where d.demand_note_id=b.demand_note_id)  CFS_DT,
(select grand_total_amt  from CT_T_ASSESS_DEMAND_NOTE d where d.demand_note_id=b.demand_note_id)    PAID_AMT,
(select penalty_amt  from CT_T_ASSESS_DEMAND_NOTE d where d.demand_note_id=b.demand_note_id)    PENALTY,
a.quantity    AREA ,
(select max(rent_rate)   from PO_RENT_SCHEDULE_DATA e where  e.allotment_order_no=b.allotment_order_no and e.process_id=b.process_id and e.party_code=b.party_code and e.assess_date=b.assess_date)   RATE,
--a.rent_basis    WEEKS,
null WEEKS,
b.grand_total_amt    DEMAND_AMT,
b.service_tax    ST,
initcap((select agent_nm from PO_MH_AGENT f where f.party_cd=b.party_code))   AGENT_NM,
b.party_code    AGENT                                                                           
from PO_T_RENT_REQ_TR a, PO_DEMAND_NOTE_DATA b
where a.allotment_order_no=b.allotment_order_no
and a.location_code not in('MYO','MYC')
and to_date(assess_date,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');



end; 
/

