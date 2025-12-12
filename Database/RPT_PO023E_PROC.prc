CREATE OR REPLACE PROCEDURE EPISVOC.RPT_PO023e_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

---Operator wise 

OPEN P_RECORDSET FOR 
SELECT DENSE_RANK() OVER(ORDER BY OP_Desig) sl_no, ch_agent_nm,
       st_agent_nm, sailed_date, vessel_no, vessel_name, ia_ea_no,
       cargo_cd, qty_tons,OP_Desig
       from
(SELECT OP_Desig,ch_agent_nm,
       st_agent_nm, sailed_date, vessel_no, vessel_name, ia_ea_no,
       cargo_cd, sum(qty_tons) qty_tons FROM
   (select  (select EMPLOYEE_NAME from CHLP_M_EMPLOYEE where EMPLOYEE_ROLL=OPERATOR_CODE) OP_Desig,
--(SELECT AGENT_NM FROM PO_MH_AGENT WHERE PARTY_CD = E.PARTY_CD) CH_AGENT_NM,
' ' CH_AGENT_NM,
 (SELECT AGENT_NM FROM PO_MH_AGENT WHERE PARTY_CD = C.PARTY_CD) ST_AGENT_NM,
 (SELECT SAILED_DATE FROM VS_T_SAIL_OUT WHERE CALINV_VCN=C.CALINV_VCN) SAILED_DATE,
 C.VESSEL_NO,
 C.VESSEL_NAME,
  '' IA_EA_NO,
 (SELECT CARGO_CD_DESC FROM VS_M_CARGOMST WHERE CARGO_CD=b.CARGO_DESC) CARGO_CD,
 b.QTY  QTY_TONS
 FROM 
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_CAR_TR b,
VS_VSINFO_ENDR_VW C
--PO_TD_IA_EA_CONV_CARGO D,
--po_th_ia_ea E
where A.LOG_SHEET_NO=B.LOG_SHEET_NO
AND C.CALINV_VCN=A.VCN
--AND B.IA_EA_NO=D.IA_EA_NO
--AND D.IA_EA_NO=E.ia_ea_no
--AND (SELECT SAILED_DATE FROM VS_T_SAIL_OUT WHERE CALINV_VCN=C.CALINV_VCN) IS NOT NULL
--AND TO_DATE((SELECT SAILED_DATE FROM VS_T_SAIL_OUT WHERE CALINV_VCN=C.CALINV_VCN),'dd/mm/rrrr')
--BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
AND TO_DATE(LOGSHEET_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
)
group by OP_Desig,ch_agent_nm,
       st_agent_nm, sailed_date, vessel_no, vessel_name, ia_ea_no,
       cargo_cd 
);


end ; 
/

