CREATE OR REPLACE PROCEDURE "RPT_VS054_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_agent                 IN          varchar2    ,
p_zone_id                 IN          varchar2    ,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null
)
is
begin
OPEN P_RECORDSET FOR
select initcap(agent_nm) agent_nm, anc_dt, sum(port_dues) as port_dues, sum(port_dues_dl) port_dues_dl, sum(port_dues+port_dues_dl) port_dues_tot,
sum(pilotage) pilotage, sum(pilotage_dl) pilotage_dl, sum(pilotage+pilotage_dl) pilotage_tot,
sum(berth_hire) berth_hire, sum(berth_hire_dl) berth_hire_dl, sum(berth_hire+berth_hire_dl) berth_hire_tot,
sum(pilotage_other) pilotage_other_tot,
sum(tot_amt) misc_tot,
sum(tug_hire) tug_hire_tot,
sum(anchorage) anc_tot,
sum(port_dues+port_dues_dl+pilotage+pilotage_dl+berth_hire+berth_hire_dl+pilotage_other+tot_amt+tug_hire+anchorage) gross_tot
from
(
select x.agent_nm,
x.anc_dt,
case when gl_code in ('R481','R482','R485')
then tot_amt
else 0
end port_dues,
case when gl_code in ('R483','R484')
then tot_amt
else 0
end port_dues_dl,
case when service = 'PLT' and gl_code in ('R421','R422','R425','R426')
then tot_amt
else 0
end pilotage,
case when gl_code in ('R423','R424')
then tot_amt
else 0
end pilotage_dl,
case when gl_code in ('R441','R442','R445','R446','R252','R253')
then tot_amt
else 0
end berth_hire,
case when gl_code in ('R443','R444','R447','R448')
then tot_amt
else 0
end berth_hire_dl,
case when  service = 'PLO' and gl_code in ('R421','R422','R425','R426')
then tot_amt
else 0
end pilotage_other,
case when gl_code in ('R401','R402','R403','R501')
then tot_amt
else 0
end tug_hire,
case when gl_code in ('R470','R471')
then tot_amt
else 0
end anchorage,
tot_amt
from
(
select (inv.AGENT_CUSTOMER_ID||' - '||inv.AGENT_CUSTOMER_NAME) agent_nm,  
to_char(vw.ANC_DIRECT_BERTH_DT,'dd-mm-rrrr hh24:mi') anc_dt,
substr(inv.REF_CFS_NO ,-3) service, inv.GL_CODE gl_code, sum(nvl(inv.REF_ASSESS_TOT_AMT,0) - nvl(inv.REF_REFUND_TOT_AMT,0)) tot_amt
from GN_TH_INVOICE inv, vs_vsinfo_vw vw
where inv.VESSEL_NO = vw.VESSEL_NO
and inv.TRANSACTION_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
and inv.AGENT_CUSTOMER_ID = decode(p_agent,'All',inv.AGENT_CUSTOMER_ID,p_agent) -- Agent Code
and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id
and inv.AGENT_CATEGORY = 'ST'
and substr(inv.REF_CFS_NO,-3) != 'MSC'
and inv.TYPE_OF_TRANSACTION = 'A'
and nvl(inv.PAYMENT_REALISED_FLAG,'N') = 'Y'
group by (inv.AGENT_CUSTOMER_ID||' - '||inv.AGENT_CUSTOMER_NAME), substr(inv.REF_CFS_NO,-3), vw.ANC_DIRECT_BERTH_DT, inv.GL_CODE
union
select (inv.AGENT_CUSTOMER_ID||' - '||inv.AGENT_CUSTOMER_NAME) agent_nm,  
to_char(vw.ANC_DIRECT_BERTH_DT,'dd-mm-rrrr hh24:mi') anc_dt,
substr(inv.REF_CFS_NO ,-3) service, inv.GL_CODE gl_code, sum(nvl(inv.REF_ASSESS_TOT_AMT,0) - nvl(inv.REF_REFUND_TOT_AMT,0)) tot_amt
from GN_TH_INVOICE inv, VS_T_MISC_ASS mis, vs_vsinfo_vw vw
where inv.REF_CFS_NO = mis.MISC_CFS_NO
and inv.VESSEL_NO = vw.VESSEL_NO
and mis.VESSEL_NO = vw.VESSEL_NO
and mis.MARINE_TRAFIC_FLAG = 'M'
and inv.TRANSACTION_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
and inv.AGENT_CUSTOMER_ID = decode(p_agent,'All',inv.AGENT_CUSTOMER_ID,p_agent) -- Agent Code
and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id
and nvl(inv.PAYMENT_REALISED_FLAG,'N') = 'Y'
group by (inv.AGENT_CUSTOMER_ID||' - '||inv.AGENT_CUSTOMER_NAME),  substr(inv.REF_CFS_NO ,-3), vw.ANC_DIRECT_BERTH_DT, inv.GL_CODE
order by agent_nm, service, gl_code
)x
) y
group by agent_nm, anc_dt
order by gross_tot desc;

--commented  on 12-August -2013 ----

  /*SELECT (select AG.AGENT_NM from PO_MH_AGENT AG where AG.PARTY_CD = A.PARTY_CD) AS AGENT_NM,
(SELECT SUM(B1.BILL_AMT)- SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%PDE') as PORT_DUES,
(SELECT SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%PDE') as PD_LEVY,
(SELECT SUM(B1.BILL_AMT) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%PDE') as PORT_DUES_TOT,
(SELECT SUM(B1.BILL_AMT)- SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%PLE') as PILOTAGE,
(SELECT SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%PLE') as PID_LEVY,
(SELECT SUM(B1.BILL_AMT) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%PLE') as PILOTAGE_TOT,
(SELECT SUM(B1.BILL_AMT)- SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%BHE') as BERTH_HIRE,
(SELECT SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%BHE') as BHD_LEVY,
(SELECT SUM(B1.BILL_AMT) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%BHE') as BERTH_HIRE_TOT,
(SELECT SUM(B1.BILL_AMT)- SUM(B1.DREDGING_LEVY) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%POE') as PILO_OTHERS,
(SELECT SUM(B1.AMT) from VS_Th_BILL_MISC_END A1, VS_TD_BILL_MISC_END B1 where A1.ENDR_NO = B1.ENDR_NO and A1.AGENT_CD = A.PARTY_CD) as MISC_CRGS,
(SELECT SUM(B1.BILL_AMT) from VS_TH_BILL_ENDR A1, VS_TD_BILL_ENDR B1 where A1.BILL_ENDR_NO = B1.BILL_ENDR_NO and A1.PARTY_CD = A.PARTY_CD and B1.ACTUAL_SERV_ID like '%TGE') as TUG_HIRE,
' ' COL_DATE
FROM VS_TH_BILL_ENDR A,
VS_VSINFO_ENDR_VW C
WHERE A.VESSEL_NO = C.VESSEL_NO
AND A.BILL_ENDR_DT BETWEEN to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
group by A.PARTY_CD
ORDER BY AGENT_NM;*/


end; 
/

