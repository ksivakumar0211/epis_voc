CREATE OR REPLACE PROCEDURE           "RPT_VS248_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_zone_id                IN          varchar2    default  null
)
is
begin

OPEN P_RECORDSET FOR
select rec_type,STATUS, CARGO_CATEGORY,
GRT_GROUP,vessel_no,vessel_nm,
grt,qty, cargo,port_dues,pilotage,berth_hire
from
(
Select 'GRT' rec_type,decode(vw.STATUS,'F','Foreign','C','Coastal') as STATUS, vw.CARGO_CATEGORY,
vw.GRT_GROUP,vw. vessel_no, initcap(vessel_name) vessel_nm,
vw.GRT_MT grt,
vw.qty_mt qty, initcap(vw.cargo_desc) cargo,
nvl(vw.PDE_AMT,0) port_dues,
nvl(vw.PLE_AMT,0) pilotage,
nvl(vw.BHE_AMT,0) berth_hire
from VS_GRT_DWT_WISE_TRFC_HNDL_VW vw
where vw.sailed_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
AND TO_DATE (p_to_date, 'dd-mm-rrrr')
and NVL(vw.ZONE_ID,'ZONE/1') = p_zone_id
union
Select 'NRT' rec_type,decode(vw.STATUS,'F','Foreign','C','Coastal') as STATUS, vw.CARGO_CATEGORY,
vw.NRT_GROUP,vw. vessel_no, initcap(vessel_name) vessel_nm,
vw.NRT_MT nrt,
vw.qty_mt qty, initcap(vw.cargo_desc) cargo,
nvl(vw.PDE_AMT,0) port_dues,
nvl(vw.PLE_AMT,0) pilotage,
nvl(vw.BHE_AMT,0) berth_hire
from VS_GRT_DWT_WISE_TRFC_HNDL_VW vw
where vw.sailed_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
AND TO_DATE (p_to_date, 'dd-mm-rrrr')
and NVL(vw.ZONE_ID,'ZONE/1') = p_zone_id
union
Select 'DWT' rec_type,decode(vw.STATUS,'F','Foreign','C','Coastal') as STATUS, vw.CARGO_CATEGORY,
vw.DWT_GROUP,vw. vessel_no, initcap(vessel_name) vessel_nm,
vw.DWT_MT dwt,
vw.qty_mt qty, initcap(vw.cargo_desc) cargo,
nvl(vw.PDE_AMT,0) port_dues,
nvl(vw.PLE_AMT,0) pilotage,
nvl(vw.BHE_AMT,0) berth_hire
from VS_GRT_DWT_WISE_TRFC_HNDL_VW vw
where vw.sailed_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
AND TO_DATE (p_to_date, 'dd-mm-rrrr')
and NVL(vw.ZONE_ID,'ZONE/1') = p_zone_id
)
order by status, cargo_category,grt_group, vessel_no;
end; 
/

