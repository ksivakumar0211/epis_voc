CREATE OR REPLACE PROCEDURE "RPT_GN060A_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_AGENT_CUSTOMER_ID                 IN          varchar2    ,
p_ZONE_ID                 IN          varchar2    ,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_MRN_TRF_TYPE  IN          varchar2    default  null
)
is
begin
OPEN P_RECORDSET FOR
select a.agent_nm,a.AGENT_CODE, a.vessel_no, a.vessel_nm, a.service, a.tran_dt,
a.tot_amt, a.tds, a.tot_refund
from GN_ASSESS_ENDR_BILL_ALL_VW a
where a.ZONE_ID=NVL(p_ZONE_ID,a.ZONE_ID)
and a.AGENT_CODE = decode(p_AGENT_CUSTOMER_ID,'All',a.AGENT_CODE,p_AGENT_CUSTOMER_ID)
and TO_DATE(a.TRAN_DT, 'DD-MM-RRRR') between TO_DATE(p_from_date,'DD-MM-RRRR') and TO_DATE(p_to_date, 'DD-MM-RRRR')
and MRN_TRF_TYPE=p_MRN_TRF_TYPE;
end; 
/

