CREATE OR REPLACE PROCEDURE "RPT_VS045_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
p_start_date     varchar2,
p_end_date       varchar2)
is
begin
 OPEN P_RECORDSET FOR 
 select distinct a.VESSEL_NO, a.VESSEL_NAME,initcap(a.AGENT_NAME) AGENT_NAME, 
  a.ASSESSMENT_DT as ASS_DATE, nvl(a.REALISED,'No') as ASSESSMENT
from VS_VSINFO_VW a --, VS_VSEXPECTED_RPTVW exp
--where a.VESSEL_NO = exp.VESSEL_NO
where to_date(a.ASSESSMENT_DT,'dd-mm-rrrr') between to_date(p_start_date,'dd-mm-rrrr') and to_date(p_end_date,'dd-mm-rrrr')
--and (a.VESSEL_NO, BILL_ASST_DT) in (Select d.VESSEL_NO, max(d.BILL_ASST_DT) from  VS_TH_BILL_ASST d group by d.VESSEL_NO)
order by a.VESSEL_NO;
end ; 
/

