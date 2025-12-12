CREATE OR REPLACE FORCE VIEW EPISVOC.CFS_NOT_BILLED_FOR_MARINE
(CFS_NO, CFS_DT, VESSEL_NUMBER, SAILING_TIME, AGENT, 
 GROSS_AMT, ZONE_ID, SERVICE)
AS 
select cfs_no, cfs_dt, vessel_number, sailing_time, agent, sum(gross_amt), zone_id, service
from (
SELECT  inv.REF_CFS_NO cfs_no, to_date(th.BILL_ASST_DT,'dd-mm-rrrr') cfs_dt, th.VESSEL_NO||' '|| initcap(inv.VESSEL_NAME) vessel_number,  
(SELECT so.sailed_date FROM vs_t_sail_out so WHERE so.vessel_no = th.vessel_no) sailing_time, 
initcap(inv.AGENT_CUSTOMER_NAME) agent, (nvl(inv.REF_ASSESS_TOT_AMT,0)-nvl(inv.REF_REFUND_TOT_AMT,0)) gross_amt,
 nvl(th.ZONE_ID,'ZONE/1') zone_id, substr(inv.REF_CFS_NO,-3) service
from gn_th_invoice inv, vs_th_bill_asst th
where inv.REF_ASSESSMENT_NO = th.BILL_ASST_NO
and inv.TYPE_OF_TRANSACTION = 'A'
AND inv.REF_CFS_NO NOT IN (SELECT hist.serv_req_id  cfs_no FROM vs_t_bill_endr_asst_hist hist 
union
select addh.CFS_NO cfs_no from GN_END_ADDITIONAL_CFS_HIST addh)
)
group by cfs_no, cfs_dt, vessel_number, sailing_time, agent, zone_id, service
ORDER BY zone_id, service, cfs_dt, cfs_no
/



