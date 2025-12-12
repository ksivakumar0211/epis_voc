CREATE OR REPLACE PROCEDURE "RPT_PO088_PROC" 
(
    P_RECORDSET          OUT    SYS_REFCURSOR,
    p_from_date                     VARCHAR2 ,
    p_to_date                      VARCHAR2 
)
IS
BEGIN

OPEN P_RECORDSET FOR

  select
(select PORT_NM from vs_m_port where PORT_CD= ORG_DES_PORT) ORG_DES_PORT,
(select COUNTRY_NAME from vs_m_country where COUNTRY_CD=ORG_DES_COUNTRY) ORG_DES_COUNTRY,
decode(TRADE_TYPE,'F','Foreign','C','Costal') TRADE_TYPE,
(select SAILED_DATE from VS_T_SAIL_OUT where CALINV_VCN=VCN) SAILED_DATE,
v.VESSEL_NO,
v.VESSEL_NAME,
a.IA_EA_NO,
(select PARTY_CD from po_mh_agent where PARTY_CD=a.PARTY_CD) CH_AGENT_CD,
(select AGENT_NM from po_mh_agent where PARTY_CD=a.PARTY_CD) CH_AGENT,
(select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=b.CARGO_CD) CARGO_CD,
FILED_QUANTITY filed_qty,
ACTUAL_QUANTITY handled_qty,
FILED_FOB_CIF filed_FOB,
ACTUAL_FOB_CIF handled_FOB,
(select CONSIGN_NAME from PO_M_CONSIGNEE_EXPORT where CONSIGNEE_CODE=CONSIGNEE) CONSIGNEE
from
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO b,
VS_VSINFO_ENDR_VW v,
PO_T_IA_EA_CLOSURE_CR c
where
a.IA_EA_NO=b.IA_EA_NO
--and a.IA_EA_NO=c.IA_EA_NO
and v.CALINV_VCN=VCN
and to_date ((select SAILED_DATE from VS_T_SAIL_OUT where CALINV_VCN=VCN),'dd/mm/rrrr')  between
to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

END ; 
/

