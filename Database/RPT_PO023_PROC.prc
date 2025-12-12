CREATE OR REPLACE PROCEDURE EPISVOC.RPT_PO023_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin
--Steamer agent 

 /*OPEN P_RECORDSET FOR
  select * from RPT_PO023_TEMP
  where Trans_year between p_from_date and p_to_date
  ORDER BY SL_NO;
  
  OPEN P_RECORDSET FOR
  select rownum sl_no,PARTY NAME_OF_STEAMER_AGENT,VCN NO_OF_VESSEL_HANDLED,FILED_QTY QYTY_HANDLED,TRAN_YEAR TRANS_YEAR
from
(select
to_char(g.SAILED_DT,'RRRR') tran_year,
(select AGENT_NM from po_mh_agent where PARTY_CD=g.SV_AGENT) party,
count(a.vcn) vcn,
sum(QUANTITY_WEIGHT) filed_qty
from
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO b,
vs_vsinfo_vw g
where
a.IA_EA_NO=b.IA_EA_NO
and a.vcn=g.calinv_vcn
and to_date ((select SAILED_DATE from VS_T_SAIL_OUT where CALINV_VCN=VCN),'dd/mm/rrrr')  between
to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
group by 
to_char(g.SAILED_DT,'RRRR'),
g.SV_AGENT)
  ORDER BY SL_NO;
  */
  OPEN P_RECORDSET FOR 
      SELECT DENSE_RANK() OVER(ORDER BY st_agent_nm) sl_no, CH_AGENT_NM,
       st_agent_nm, sailed_date, vessel_no, vessel_name, ia_ea_no,
       cargo_cd, qty_tons
       from
(SELECT * FROM 
(select 
(SELECT AGENT_NM FROM PO_MH_AGENT WHERE PARTY_CD = E.PARTY_CD) CH_AGENT_NM,
 (SELECT AGENT_NM FROM PO_MH_AGENT WHERE PARTY_CD = C.PARTY_CD) ST_AGENT_NM,
 (SELECT SAILED_DATE FROM VS_T_SAIL_OUT WHERE CALINV_VCN=C.CALINV_VCN) SAILED_DATE,
 C.VESSEL_NO,
 C.VESSEL_NAME,
  D.IA_EA_NO,
 (SELECT CARGO_CD_DESC FROM VS_M_CARGOMST WHERE CARGO_CD=D.CARGO_CD) CARGO_CD,
 D.QTY_TONS 
 FROM 
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_CAR_TR b,
VS_VSINFO_ENDR_VW C,
PO_TD_IA_EA_CONV_CARGO D,
po_th_ia_ea E
where A.LOG_SHEET_NO=B.LOG_SHEET_NO
AND C.CALINV_VCN=A.VCN
AND B.IA_EA_NO=D.IA_EA_NO
AND D.IA_EA_NO=E.ia_ea_no
--AND (SELECT SAILED_DATE FROM VS_T_SAIL_OUT WHERE CALINV_VCN=C.CALINV_VCN) IS NOT NULL
--AND TO_DATE((SELECT SAILED_DATE FROM VS_T_SAIL_OUT WHERE CALINV_VCN=C.CALINV_VCN),'dd/mm/rrrr')
--BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
AND TO_DATE(LOGSHEET_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
));

end ; 
/

