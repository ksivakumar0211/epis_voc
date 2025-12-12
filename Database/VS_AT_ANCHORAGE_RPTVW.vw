CREATE OR REPLACE FORCE VIEW EPISVOC.VS_AT_ANCHORAGE_RPTVW
(VESSEL_NO, VESSEL_NM, GRT_MT, LOA_METER, DRAFT_AFT, 
 DRAFT_FWD, CARGO, AGENT_NM, SV_AGENT, ANCHORAGE_DT, 
 REMARKS)
AS 
select VESSEL_NO, to_char(vsi.MT_MV||' '||vsi.VESSEL_NAME) as VESSEL_NM, vsi.GRT_MT, vsi.LOA_METER,
(select ber.DRAFT_AFT_METER from VS_TH_BERMAN_VOYAGE_PCS ber where ber.BERMAN_VCN = vsi.CALINV_VCN) as DRAFT_AFT,
(select ber.DRAFT_FWD_METER from VS_TH_BERMAN_VOYAGE_PCS ber where ber.BERMAN_VCN = vsi.CALINV_VCN) as DRAFT_FWD,
to_char(car.CARGO_DESC||'/'||car.TOT_CAR_TONN) as CARGO,
vsi.AGENT_NM, car.SV_AGENT,
vsi.ANCHORAGE_DT  AS ANC_DT,  
'' as REMARKS
 from VS_BERMAN_CAR_RPTVW car, VS_VSINFO_RPTVW vsi
where vsi.CALINV_VCN = car.VCN
and vsi.ANCHORAGE_DT is not null
and vsi.VESSEL_NO not in (Select ba.VESSEL_NO from VS_T_SAIL_OUT ba)
and vsi.VESSEL_NO not in (Select vn.VESSEL_NO from VS_T_VESSEL_NUMBER vn where nvl(vn.CANCEL_FLAG,'N')='Y' )
union
(
select VESSEL_NO, to_char(vsi.MT_MV||' '||vsi.VESSEL_NAME) as VESSEL_NM, vsi.GRT_MT, vsi.LOA_METER,
(select ber.DRAFT_AFT_METER from VS_TH_BERMAN_VOYAGE_PCS ber where ber.BERMAN_VCN = vsi.CALINV_VCN) as DRAFT_AFT,
(select ber.DRAFT_FWD_METER from VS_TH_BERMAN_VOYAGE_PCS ber where ber.BERMAN_VCN = vsi.CALINV_VCN) as DRAFT_FWD,
to_char(car.CARGO_DESC||'/'||car.TOT_CAR_TONN) as CARGO,
vsi.AGENT_NM, car.SV_AGENT,
vsi.ANCHORAGE_DT  AS ANC_DT,  
'' as REMARKS
 from VS_BERMAN_CAR_RPTVW car, VS_VSINFO_RPTVW vsi
where vsi.CALINV_VCN = car.VCN
and BERTH_DT is not null
and vsi.VESSEL_NO not in (Select ba.VESSEL_NO from VS_T_SAIL_OUT ba)
and vsi.VESSEL_NO not in (Select vn.VESSEL_NO from VS_T_VESSEL_NUMBER vn where nvl(vn.CANCEL_FLAG,'N')='Y' )
and vsi.VESSEL_NO in (select ba.VESSEL_NO from VS_TD_BERTH_ACTUAL ba  where (ba.VESSEL_NO, ba.SHIFTING_SL_NO) in (
select ba2.VESSEL_NO, max(ba2.SHIFTING_SL_NO) from VS_TD_BERTH_ACTUAL ba2 group by ba2.VESSEL_NO) and ba.LOC_CD_TO = 'LOC/65')
)
order by ANC_DT
/



