CREATE OR REPLACE PROCEDURE "RPT_CARGO_COMPLETION_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_Vessel_No               varchar2 default null,
p_subreport_id  number)
is

begin

if p_subreport_id=1 then
OPEN P_RECORDSET FOR 
  select a.LOCATION,a.VESSEL_NO,b.VESSEL_NAME,b.LOA_METER,c.AGENT_NM,
b.SV_AGENT,b.IW_PLT_BERTH_DT,a.WORK_COMMENCE_TIME,
a.WORK_FINISH_TIME,d.PORT_NM,e.COUNTRY_NAME
from po_logsheet_hd_vw a,vs_vsinfo_vw b,po_mh_agent c,VS_M_PORT d,VS_M_COUNTRY e
where c.PARTY_CD=b.PARTY_CD
and a.VESSEL_NO=b.VESSEL_NO
and b.LAST_PORT=d.PORT_CD
and a.VESSEL_NO=p_Vessel_No
and d.COUNTRY_CD=e.COUNTRY_CD
group by a.LOCATION,a.VESSEL_NO,b.VESSEL_NAME,b.LOA_METER,c.AGENT_NM,
b.SV_AGENT,b.IW_PLT_BERTH_DT,a.WORK_COMMENCE_TIME,
a.WORK_FINISH_TIME,d.PORT_NM,e.COUNTRY_NAME;

elsif p_subreport_id=2 then
OPEN P_RECORDSET FOR 
  select a.VESSEL_NO,c.AGENT_NM,c.MAN_AGENT_CODE,a.IA_EA_NO,d.REF_CFS_NO,a.IGM_SB_NO,e.CARGO_CD_DESC,
b.CARGO_CD,b.QUANTITY_WEIGHT Filed_Qty,b.QUANTITY_WEIGHT Delivery_Adjustment
from po_th_ia_ea a,po_td_ia_ea_conv_cargo b,po_mh_agent c,PO_TH_ASSESSMENT d,
VS_M_CARGOMST e
where a.PARTY_CD=c.PARTY_CD
and a.IA_EA_NO=b.IA_EA_NO
and d.APPL_NO=a.IA_EA_NO
and e.CARGO_CD=b.CARGO_CD
and a.VESSEL_NO=p_Vessel_No
group by  a.VESSEL_NO,c.AGENT_NM,c.MAN_AGENT_CODE,a.IA_EA_NO,d.REF_CFS_NO,a.IGM_SB_NO,e.CARGO_CD_DESC,
b.CARGO_CD,b.QUANTITY_WEIGHT;
 
end if;
  end; 
/

