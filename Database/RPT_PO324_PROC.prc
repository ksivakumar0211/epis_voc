CREATE OR REPLACE PROCEDURE EPISVOC.RPT_PO324_PROC(
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  
select v.VESSEL_NO,VESSEL_NAME,CARGO_CD_DESC,MACHINE_ID,VEHICLE_NO,
(LOADED_VEHICLE_WT-EMPTY_VEHICLE_WT) Weight_QTY,a.CREATED_ON weighment_on,
(select CONSIGN_NAME from PO_M_CONSIGNEE_EXPORT where CONSIGNEE_CODE=b.CONSIGNEE) CONSIGNEE
from PO_T_WEIGHMENT_TR a,
po_th_ia_ea b,
vs_vsinfo_vw v,
PO_TD_IA_EA_CONV_CARGO c,
vs_m_cargomst g
where b.IA_EA_NO=a.IA_EA_NO
and v.VESSEL_NO=b.VESSEL_NO
and b.IA_EA_NO=c.IA_EA_NO
and c.CARGO_CD=g.CARGO_CD
and to_date(a.CREATED_ON,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr')
and to_date(p_to_date,'dd/mm/rrrr')
order by a.CREATED_ON;
end ; 
/

