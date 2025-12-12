CREATE OR REPLACE FORCE VIEW EPISVOC.PO_LOGSHEET_TON_HANDLED_YR_VW
(VESSEL_NO, VESSEL_NAME, IMPEXP, IMP_EXP, CARGO, 
 SHIPPER_NAME, PORT, CONT20, CONT40, CONTTOT, 
 TEUS, WEIGHT20, WEIGHT40, WEIGHTTOT, LOGSHEET_DATE, 
 YEAR)
AS 
select v.VESSEL_NO,
  v.VESSEL_NAME,
  decode(SHIP_OPERATION_TYPE,'Import', 1, 2) impexp,
  decode(SHIP_OPERATION_TYPE,'Import','Import','Export') imp_exp,
  'Container' CARGO,
  AGENT_NAME SHIPPER_NAME,
  (select PORT_NM from vs_m_port where PORT_CD = LAST_PORT) PORT,
  nvl(IA_20E,0)+nvl(IA_20L,0)+nvl(EA_20E,0)+nvl(EA_20L,0)+nvl(RA_20E,0)+nvl(RA_20L,0) CONT20,
  nvl(IA_40E,0)+nvl(IA_40L,0)+nvl(EA_40E,0)+nvl(EA_40L,0)+nvl(RA_40E,0)+nvl(RA_40L,0) CONT40,
  nvl(IA_20E,0)+nvl(IA_20L,0)+nvl(EA_20E,0)+nvl(EA_20L,0)+nvl(RA_20E,0)+nvl(RA_20L,0)+nvl(IA_40E,0)+nvl(IA_40L,0)+nvl(EA_40E,0)+nvl(EA_40L,0)+nvl(RA_40E,0)+nvl(RA_40L,0) CONTTOT,
  (nvl(IA_20E,0)+nvl(IA_20L,0)+nvl(EA_20E,0)+nvl(EA_20L,0)+nvl(RA_20E,0)+nvl(RA_20L,0))+
  2*((nvl(IA_40E,0)+nvl(IA_40L,0)+nvl(EA_40E,0)+nvl(EA_40L,0)+nvl(RA_40E,0)+nvl(RA_40L,0))) TEUS,
  (nvl(IA_20E,0)+nvl(IA_20L,0)+nvl(EA_20E,0)+nvl(EA_20L,0)+nvl(RA_20E,0)+nvl(RA_20L,0))*15 WEIGHT20,
  (nvl(IA_40E,0)+nvl(IA_40L,0)+nvl(EA_40E,0)+nvl(EA_40L,0)+nvl(RA_40E,0)+nvl(RA_40L,0))*30 WEIGHT40,
  ((nvl(IA_20E,0)+nvl(IA_20L,0)+nvl(EA_20E,0)+nvl(EA_20L,0)+nvl(RA_20E,0)+nvl(RA_20L,0))*15) + ((nvl(IA_40E,0)+nvl(IA_40L,0)+nvl(EA_40E,0)+nvl(EA_40L,0)+nvl(RA_40E,0)+nvl(RA_40L,0))*30) WEIGHTTOT,
  h.LOGSHEET_DATE,
  GET_FIN_YEAR_yy(h.LOGSHEET_DATE) YEAR
  from
  PO_TH_LOGSHEET_TR h,
  PO_TD_LOGSHEET_CONT_SUMM_TR d,
  vs_vsinfo_vw v
  where h.LOG_SHEET_NO=d.LOG_SHEET_NO
  and h.VCN=v.CALINV_VCN
  union
  select
  v.VESSEL_NO,
  v.VESSEL_NAME,
  decode(SHIP_OPERATION_TYPE,'Import', 1, 2) impexp,
  decode(SHIP_OPERATION_TYPE,'Import','Import','Export') imp_exp,
  (select CARGO_CD_DESC from vs_m_cargomst where cargo_cd=d.CARGO_DESC) CARGO,
  AGENT_NAME SHIPPER_NAME,
  (select PORT_NM from vs_m_port where PORT_CD = LAST_PORT) PORT,
  0 CONT20,
  0 CONT40,
  0 CONTTOT,
  0 TEUS,
  0 WEIGHT20,
  0 WEIGHT40,
  QTY_MT WEIGHTTOT,
  h.LOGSHEET_DATE,
  GET_FIN_YEAR_yy(h.LOGSHEET_DATE) YEAR
  from
  PO_TH_LOGSHEET_TR h,
  PO_TD_LOGSHEET_CAR_TR d,
  vs_vsinfo_vw v
  where h.LOG_SHEET_NO=d.LOG_SHEET_NO
  and h.VCN=v.CALINV_VCN
/



