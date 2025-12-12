CREATE OR REPLACE PROCEDURE "RPT_CARGO_SUMMARY_PROC" (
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
select c.VESSEL_NO,c.IA_EA_NO,' ' CARGO_DESC,d.QUANTITY_WEIGHT filed_qty,d.QUANTITY_WEIGHT Delivery_Adjustment,decode(c.PURPOSE,'I','IMPORT','E','EXPORT') PURPOSE
from po_logsheet_hd_vw a,vs_vsinfo_vw b,po_th_ia_ea c,po_td_ia_ea_conv_cargo d
where a.VESSEL_NO=b.VESSEL_NO
and b.VESSEL_NO=c.VESSEL_NO
and c.IA_EA_NO=d.IA_EA_NO
and c.VESSEL_NO=p_Vessel_No
group by c.VESSEL_NO,c.IA_EA_NO,d.QUANTITY_WEIGHT,c.PURPOSE;


elsif p_subreport_id=3 then
OPEN P_RECORDSET FOR 
select c.VESSEL_NO,d.SB_NO,d.SB_DATE,b.CARGO_DESC,d.QUANTITY_WEIGHT,d.IA_EA_NO
from po_logsheet_hd_vw a,vs_vsinfo_vw b,po_th_ia_ea c,po_td_ia_ea_conv_cargo d
where a.VESSEL_NO=b.VESSEL_NO
and b.VESSEL_NO=c.VESSEL_NO
and c.IA_EA_NO=d.IA_EA_NO
and c.VESSEL_NO=p_Vessel_No
group by c.VESSEL_NO,d.SB_NO,d.SB_DATE,b.CARGO_DESC,d.QUANTITY_WEIGHT,d.IA_EA_NO;


elsif p_subreport_id=4 then
OPEN P_RECORDSET FOR 
select c.VESSEL_NO,C.IA_EA_NO,d.QUANTITY_WEIGHT
from po_logsheet_hd_vw a,vs_vsinfo_vw b,po_th_ia_ea c,po_td_ia_ea_conv_cargo d
where a.VESSEL_NO=b.VESSEL_NO
and b.VESSEL_NO=c.VESSEL_NO
and c.IA_EA_NO=d.IA_EA_NO
and c.VESSEL_NO=p_Vessel_No
group by c.VESSEL_NO,C.IA_EA_NO,d.QUANTITY_WEIGHT;

end if;
  end; 
/

