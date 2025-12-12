CREATE OR REPLACE PROCEDURE "RPT_PO253_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null             
)
is
begin

 --OPEN P_RECORDSET FOR 
  --select * from RPT_PO253_TEMP
   --where to_date(ALLOT_DATE,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
   
   OPEN P_RECORDSET FOR 
select initcap((a.VESSEL_NAME||' - '||a.VESSEL_NO)) vessel,b.ALLOTMENT_ORDER_NO ALLOTMENT_NO,b.ALLOTMENT_ORDER_DATE ALLOT_DATE,c.vacation_date,
initcap(d.WAREHOUSE_DESC) GROUND_TYPE,b.CARGO_QTY_MT QTY,b.QUANTITY AREA_SQM,initcap(e.CARGO_CD_DESC) cargo,initcap(f.AGENT_NM) agent
from VS_VSINFO_VW a ,PO_T_RENT_REQ_TR b, PO_TH_RENTAL_ENDORSE c, PO_MH_STORE_POSITION_TR d,VS_M_CARGOMST e,PO_MH_AGENT f
where a.CALINV_VCN=b.VCN
and d.WAREHOUSE_ID=b.GROUND_LOCATION_CODE
and b.ALLOTMENT_ORDER_NO=c.APPL_NO
and b.CARGO_CODE=e.CARGO_CD
and b.PARTY_CODE=f.PARTY_CD
and LOCATION_CODE not in ('MYO','MYC')
and to_date(b.ALLOTMENT_ORDER_DATE,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

end; 
/

