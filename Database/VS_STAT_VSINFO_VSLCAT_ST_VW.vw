CREATE OR REPLACE FORCE VIEW EPISVOC.VS_STAT_VSINFO_VSLCAT_ST_VW
(CARGO_CATEGORY, CARGO_DESC, VESSEL_NO, NRT_MT, GRT_MT, 
 DWT_MT, SAILED_DT, ANCHORAGE_DT, REG_DT)
AS 
(
SELECT  DECODE (loc.cargo_category,
                 'B', 'Break Bulk',
                 'D', 'Dry Bulk',
                 'C', 'Container',
                 'L', 'Liquid Bulk'
                ) cargo_category,
initcap(
decode((select car.CARGO_CD_DESC from vs_m_cargomst car where car.PCS_CARGO_CD = vw.CARGO_DESC),null,vw.CARGO_DESC,
(select car.CARGO_CD_DESC from vs_m_cargomst car where car.PCS_CARGO_CD = vw.CARGO_DESC))
) as cargo_desc,
vw.VESSEL_NO,
vw.NRT_MT,
vw.GRT_MT,
vw.DWT_MT,
vw.SAILED_DT, vw.ANCHORAGE_DT, vw.REG_DT                
from 
VS_STAT_LOGSHEET_CAR_CAT_VW loc, vs_vsinfo_vw vw
where loc.VESSEL_NO = vw.VESSEL_NO
and nvl(vw.ZONE_ID,'ZONE/1') = 'ZONE/1'
union
select 'Lash','','0',0,0,0, (sysdate-365) as sailed_dt,(sysdate-365) as ANCHORAGE_DT, (sysdate-365) as REG_DT
from dual dl
union
select 'Ro-Ro','','0',0,0,0, (sysdate-365) as sailed_dt,(sysdate-365) as ANCHORAGE_DT, (sysdate-365) as REG_DT
from dual dl
union
select 'Passenger Carrier', 
initcap(
decode((select car.CARGO_CD_DESC from vs_m_cargomst car where car.PCS_CARGO_CD = vw.CARGO_DESC),null,vw.CARGO_DESC,
(select car.CARGO_CD_DESC from vs_m_cargomst car where car.PCS_CARGO_CD = vw.CARGO_DESC))
) as cargo_desc, 
vw.VESSEL_NO, vw.NRT_MT, vw.GRT_MT, vw.DWT_MT,
vw.SAILED_DT, vw.ANCHORAGE_DT, vw.REG_DT    
from vs_vsinfo_vw vw where vw.VESSEL_TYPE in ('VT/23','VT/5', 'VT/27')
and nvl(vw.ZONE_ID,'ZONE/1') = 'ZONE/1'
union
select 'Others(Small vessel at Zone B)', 
initcap(
decode((select car.CARGO_CD_DESC from vs_m_cargomst car where car.PCS_CARGO_CD = vw.CARGO_DESC),null,vw.CARGO_DESC,
(select car.CARGO_CD_DESC from vs_m_cargomst car where car.PCS_CARGO_CD = vw.CARGO_DESC))
) as cargo_desc,
vw.VESSEL_NO, vw.NRT_MT, vw.GRT_MT, vw.DWT_MT,
vw.SAILED_DT,  vw.ANCHORAGE_DT, vw.REG_DT    
from vs_vsinfo_vw vw
where nvl(vw.ZONE_ID,'ZONE/2') = 'ZONE/2'
)
/



