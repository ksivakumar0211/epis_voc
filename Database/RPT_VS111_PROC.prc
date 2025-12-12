CREATE OR REPLACE PROCEDURE "RPT_VS111_PROC" (
P_RECORDSET   OUT SYS_REFCURSOR,
p_from_date   IN  VARCHAR2,
p_to_date     IN  VARCHAR2,
p_zone_id     IN  VARCHAR2  
)
is
begin

 OPEN P_RECORDSET FOR
select MARINE_TRAFFIC, SERVICE, BILL_NO, BILL_DT, AGENT, AGENT_NM, VESSEL_NO, VESSEL_NAME, BILL_AMT,
(select to_char(sail.SAILED_DATE,'dd-mm-rrrr hh24:mi') from VS_T_SAIL_OUT sail where sail.VESSEL_NO = x.VESSEL_NO) SAIL_DT
from
(
select 
case when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE')
then 'Marine Bills'
else 'Traffic Bills'
end marine_traffic,
decode(substr(END_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT',
'POE','PLO','TGE','TUG','WTE','WTS','RLE','RLY','EQE','EQP','WRE','WRF','WME','WMT','PYE','PYT','NA') service, 
bill.BILL_NO bill_no, to_char(bill.BILL_DT,'dd-mm-rrrr') bill_dt, bill.AGENT_CODE agent, inv.AGENT_CUSTOMER_NAME agent_nm, 
bill.VESSEL_NO vessel_no, inv.VESSEL_NAME, 
sum(bill.TOT_SERVICE_AMT) bill_amt
from GN_TH_BILL bill, GN_TH_INVOICE inv
where bill.BILL_NO = inv.BILL_NO
and decode(substr(END_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT',
'POE','PLO','TGE','TUG','WTE','WTS','RLE','RLY','EQE','EQP','WRE','WRF','WME','WMT','PYE','PYT','NA')!='NA'
and bill.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr') 
and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id
group by substr(END_NO,-3),bill.BILL_NO, bill.BILL_DT, bill.AGENT_CODE, inv.AGENT_CUSTOMER_NAME, bill.VESSEL_NO,
inv.VESSEL_NAME
union
select 'Marine Bills' marine_traffic,
decode(substr(END_NO,-3),'MSE','MSC') service, 
bill.BILL_NO bill_no, to_char(bill.BILL_DT,'dd-mm-rrrr') bill_dt, bill.AGENT_CODE agent, inv.AGENT_CUSTOMER_NAME agent_nm, 
bill.VESSEL_NO vessel_no, inv.VESSEL_NAME,
sum(bill.TOT_SERVICE_AMT) bill_amt
from GN_TH_BILL bill, GN_TH_INVOICE inv, VS_TH_MISC_END misc
where bill.END_NO = misc.ENDR_NO
and misc.ENDR_NO = inv.REF_ENDORSEMENT_NO
and bill.BILL_NO = inv.BILL_NO
and misc.MARINE_TRAFIC_FLAG = 'M'
and bill.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr') 
and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id
group by substr(END_NO,-3),bill.BILL_NO, bill.BILL_DT, bill.AGENT_CODE, inv.AGENT_CUSTOMER_NAME, bill.VESSEL_NO,
inv.VESSEL_NAME
union
select 'Traffic Bills' marine_traffic,
decode(substr(END_NO,-3),'MSE','MSC') service, 
bill.BILL_NO bill_no, to_char(bill.BILL_DT,'dd-mm-rrrr') bill_dt, bill.AGENT_CODE agent, inv.AGENT_CUSTOMER_NAME agent_nm, 
bill.VESSEL_NO vessel_no, 
inv.VESSEL_NAME, 
sum(bill.TOT_SERVICE_AMT) bill_amt
from GN_TH_BILL bill, GN_TH_INVOICE inv, VS_TH_MISC_END misc
where bill.END_NO = misc.ENDR_NO
and misc.ENDR_NO = inv.REF_ENDORSEMENT_NO
and bill.BILL_NO = inv.BILL_NO
and misc.MARINE_TRAFIC_FLAG = 'T'
and bill.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr') 
and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id
group by substr(END_NO,-3),bill.BILL_NO, bill.BILL_DT, bill.AGENT_CODE, inv.AGENT_CUSTOMER_NAME, bill.VESSEL_NO,inv.VESSEL_NAME
)x
order by marine_traffic, service, bill_no, bill_dt, agent, agent_nm, vessel_no, bill_amt;

end ; 
/

