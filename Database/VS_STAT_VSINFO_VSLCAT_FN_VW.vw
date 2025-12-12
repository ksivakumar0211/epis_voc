CREATE OR REPLACE FORCE VIEW EPISVOC.VS_STAT_VSINFO_VSLCAT_FN_VW
(CARGO_CATEGORY, CARGO_DESC, VESSEL_NO, NRT_MT, GRT_MT, 
 DWT_MT, SAILED_DT, ANCHORAGE_DT, REG_DT)
AS 
Select  st.CARGO_CATEGORY, st.CARGO_DESC,  st.VESSEL_NO,  st.NRT_MT,  st.GRT_MT, st.DWT_MT, st.sailed_dt, st.ANCHORAGE_DT, st.REG_DT
from  VS_STAT_vsinfo_vslcat_st_VW st
union
select 'Others(Small vessel at Zone B)', 
initcap(
decode((select car.CARGO_CD_DESC from vs_m_cargomst car where car.PCS_CARGO_CD = vw.CARGO_DESC),null,vw.CARGO_DESC,
(select car.CARGO_CD_DESC from vs_m_cargomst car where car.PCS_CARGO_CD = vw.CARGO_DESC))
) as cargo_desc,
vw.VESSEL_NO, vw.NRT_MT, vw.GRT_MT, vw.DWT_MT, vw.SAILED_DT, vw.ANCHORAGE_DT, vw.REG_DT     
from vs_vsinfo_vw vw
where vw.VESSEL_NO not in (Select st.VESSEL_NO from VS_STAT_vsinfo_vslcat_st_VW  st)
/



