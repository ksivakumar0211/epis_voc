CREATE OR REPLACE PROCEDURE "RPT_IPA001_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

-- OPEN P_RECORDSET FOR
--  select * from IPA_BASIC_C_TEMP
--  where TODATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

 OPEN P_RECORDSET FOR
  select to_char(trunc(a.SAILED_DT),'dd/mm/yyyy') TODATE, 6 port_code,substr(a.vessel_no,2,1)||substr(a.vessel_no,-4) SHIP_NO,'L' L_C_T,
  PO_GET_IPA_INFO_FN('VS_M_COUNTRY','COUNTRY_CD','IPA_COUNTRY_CD',a.COUNTRY_CODE) NATION,
''ind_for,a.AGENT_NAME CHARTERER,a.STATUS_FOREIGN_COASTAL VOYAGE,1 PURP_CODE,
PO_GET_IPA_INFO_FN('VS_M_VESSELTYPE','VSL_TYPE_CD','IPA_VS_TYPE_CD',a.VESSEL_TYPE)  SHIP_TYPE,
'M' SHIP_NATUR,a.LOA_METER LOA,a.BEAM_METER Beam,a.NRT_MT nrt,a.GRT_MT grt,a.DWT_MT DWT,PO_GET_IPA_INFO_FN('VS_M_PORT','PORT_CD','IPA_PORT_CD', b.DEPARTURE_PORT)
 ORIG_PORT,PO_GET_IPA_INFO_FN('VS_M_PORT','PORT_CD','IPA_PORT_CD', b.LAST_PORT) PREV_PORT, PO_GET_IPA_INFO_FN('VS_M_PORT','PORT_CD','IPA_PORT_CD', a.NEXT_PORT_CALL)  NEXT_PORT,
PO_GET_IPA_INFO_FN('VS_M_PORT','PORT_CD','IPA_PORT_CD', c.DESTINATION_PORT)  DEST_PORT,
PO_GET_IPA_INFO_FN('VS_M_CARGOMST','CARGO_CD_DESC','IPA_CARGO_CD', a.CARGO_DESC) STOCK_STAK, a.CARGO_TONNAGE QUANTITY, a.VESSEL_NAME NAME_SHIP, 'N' DELETEDD
from VS_VSINFO_VW a, PO_T_CALINV_PCS b,VS_TH_BERMAN_VOYAGE_PCS c, VS_T_VESSEL_NUMBER d
where a.calinv_vcn = b.calinv_vcn
and a.calinv_vcn = c.berman_vcn
and a.calinv_vcn = d.calinv_vcn
and b.STATUS_FLAG='S'
  and a.SAILED_DT between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

end ; 
/

