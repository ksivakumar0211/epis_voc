CREATE OR REPLACE PROCEDURE "RPT_VS055_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
/*  Achintya Start - 12082013 
    Type of Change: Add Follwing input parameters required for new query
 */
p_zone_id               IN          VARCHAR2,
p_agent                 IN          VARCHAR2
/*  Achintya End - 12082013 */
)
is
begin

 OPEN P_RECORDSET FOR
 /*  Achintya Start - 12082013
    Type of Change: Block the following query and re-write it with new one; which is given by Suvasis Da  
 */
/*  SELECT (select AG.AGENT_NM from PO_MH_AGENT AG where AG.PARTY_CD = A.PARTY_CD)AS AGENT_NM,A.BILL_ENDR_DT COL_DATE, A.VESSEL_NO, C.VESSEL_NAME VESSEL_NM, C.GRT_MT GRT,
(SELECT SUM(B1.BILL_AMT)- SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO AND A1.VESSEL_NO = A.VESSEL_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%PDE') as PORT_DUES,
(SELECT SUM(B1.BILL_AMT)- SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO AND A1.VESSEL_NO = A.VESSEL_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%PLE') as PILOTAGE,
(SELECT SUM(B1.BILL_AMT)- SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO AND A1.VESSEL_NO = A.VESSEL_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%BHE') as BERTH_HIRE,
(SELECT SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO AND A1.VESSEL_NO = A.VESSEL_NO and A1.PARTY_CD = A.PARTY_CD) as TOT_DL,
(SELECT SUM(B1.BILL_AMT)- SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO AND A1.VESSEL_NO = A.VESSEL_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%POE') as PILO_MISC,
(SELECT SUM(B1.AMT) from VS_Th_BILL_MISC_END A1, VS_TD_BILL_MISC_END B1 where A1.ENDR_NO = B1.ENDR_NO AND A1.VESSEL_NO = A.VESSEL_NO and A1.AGENT_CD = A.PARTY_CD) as MISC,
(SELECT SUM(B1.BILL_AMT) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO AND A1.VESSEL_NO = A.VESSEL_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%TGE') as TUG_HIRE,
0 as VS_REL_CHRGS
FROM VS_TH_BILL_ENDR A,
VS_VSINFO_ENDR_VW C
WHERE A.VESSEL_NO = C.VESSEL_NO
AND A.BILL_ENDR_DT BETWEEN to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
ORDER BY AGENT_NM, A.VESSEL_NO; */
select agent_nm, vessel_no, vessel_nm, grt, 
sum(port_dues) as port_dues, sum(pilotage) pilotage, sum(berth_hire) berth_hire, 
sum(tot_dl) tot_dl, 
sum(pilotage_other) pilotage_other_tot,
sum(tot_amt) misc_tot, 
sum(tug_hire) tug_hire_tot,
sum(port_dues+pilotage+berth_hire+tot_dl+pilotage_other+tot_amt+tug_hire) gross_tot
from 
(
select x.agent_nm, x.vessel_no, x.vessel_nm, x.grt,
case when gl_code in ('R481','R482','R485')
then tot_amt
else 0
end port_dues,
case when service = 'PLT' and gl_code in ('R421','R422','R425','R426')
then tot_amt
else 0
end pilotage,
case when gl_code in ('R441','R442','R445','R446','R252','R253')
then tot_amt
else 0
end berth_hire,
case when gl_code in ('R483','R484','R423','R424','R443','R444','R447','R448')
then tot_amt
else 0
end tot_dl,
case when  service = 'PLO' and gl_code in ('R421','R422','R425','R426')
then tot_amt
else 0
end pilotage_other,
case when gl_code in ('R401','R402','R403','R501')
then tot_amt
else 0
end tug_hire,
tot_amt
from
(
select inv.AGENT_CUSTOMER_NAME agent_nm, inv.VESSEL_NO vessel_no, vw.VESSEL_NAME vessel_nm, vw.GRT_MT grt, substr(inv.REF_CFS_NO ,-3) service, inv.GL_CODE gl_code, sum(nvl(inv.REF_ASSESS_TOT_AMT,0) - nvl(inv.REF_REFUND_TOT_AMT,0)) tot_amt
from GN_TH_INVOICE inv, vs_vsinfo_vw vw
where inv.VESSEL_NO = vw.VESSEL_NO
and inv.TRANSACTION_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
and inv.AGENT_CUSTOMER_ID = decode(p_agent,'All',inv.AGENT_CUSTOMER_ID,p_agent)  -- Agent Code
and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id  -- Zone Id
and inv.AGENT_CATEGORY = 'ST'
and substr(inv.REF_CFS_NO,-3) != 'MSC'
and inv.TYPE_OF_TRANSACTION = 'A'
and nvl(inv.PAYMENT_REALISED_FLAG,'N') = 'Y'
group by inv.AGENT_CUSTOMER_NAME, inv.VESSEL_NO, vw.VESSEL_NAME, vw.GRT_MT, substr(inv.REF_CFS_NO,-3), inv.GL_CODE
union 
select inv.AGENT_CUSTOMER_NAME agent_nm, inv.VESSEL_NO vessel_no, vw.VESSEL_NAME vessel_nm, vw.GRT_MT grt, substr(inv.REF_CFS_NO ,-3) service, inv.GL_CODE gl_code, sum(nvl(inv.REF_ASSESS_TOT_AMT,0) - nvl(inv.REF_REFUND_TOT_AMT,0)) tot_amt
from GN_TH_INVOICE inv, VS_T_MISC_ASS mis, vs_vsinfo_vw vw
where inv.VESSEL_NO = vw.VESSEL_NO
and vw.VESSEL_NO = mis.VESSEL_NO
and inv.REF_CFS_NO = mis.MISC_CFS_NO
and mis.MARINE_TRAFIC_FLAG = 'M'
and inv.TRANSACTION_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
and inv.AGENT_CUSTOMER_ID = decode(p_agent,'All',inv.AGENT_CUSTOMER_ID,p_agent)  -- Agent Code
and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id -- Zone Id
and nvl(inv.PAYMENT_REALISED_FLAG,'N') = 'Y'
group by inv.AGENT_CUSTOMER_NAME, inv.VESSEL_NO, vw.VESSEL_NAME, vw.GRT_MT, substr(inv.REF_CFS_NO ,-3), inv.GL_CODE
order by agent_nm, vessel_no, vessel_nm, grt, service, gl_code
)x 
) y
group by agent_nm, vessel_no, vessel_nm, grt
order by agent_nm, vessel_no, vessel_nm, grt;
/*  Achintya End - 12082013 */
end; 
/

