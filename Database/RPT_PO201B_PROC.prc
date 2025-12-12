CREATE OR REPLACE PROCEDURE EPISVOC.RPT_PO201B_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_REFUND_NO     VARCHAR2
)
is
---vacation report 
begin

 OPEN P_RECORDSET FOR
 select a.ALLOTMENT_ORDER_NO,a.ALLOTMENT_ORDER_DATE,VACATION_DATE VACATION_ON,(select vessel_no||' '||vessel_name from vs_vsinfo_vw where CALINV_VCN= a.VCN) vessel_name,
 a.PARTY_CODE,b.AGENT_NM,b.CITY,b.DISTRICT,(select COUNTRY_NAME from vs_m_country where COUNTRY_CD=b.COUNTRY_CD) COUNTRY,
CARGO_CODE,(select CARGO_CD_DESC from vs_m_cargomst where cargo_cd=a.cargo_cODE) CARGO_CD_DESC,a.QUANTITY Area_Alloted,
NVL((select UOM_DESC from  vs_m_uom where UOM_CD=a.UOM),'Sq.m.') UOM,
(select UOM_DESC from  vs_m_uom where UOM_CD=a.UOM) UOM,to_char(a.ALLOTMENT_ORDER_DATE+RENT_START_DATE,'dd/mm/rrrr') valid_upto,
RENT_BASIS,CAUTION_DEPOSIT_OPBAL Advance_Retained,0 Rent_Adjusted,RATE,CAUTION_DEPOSIT_OPBAL Refund_proposed,
(select MAX(REFERENCE_NO) from gn_th_invoice where ref_CFS_no=a.ALLOTMENT_ORDER_NO) REFERENCE_NO,
(select to_chaR(MAX(REFERENCE_Dt),'DD/MM/RRRR') from gn_th_invoice where ref_CFS_no=a.ALLOTMENT_ORDER_NO) REFERENCE_DATE,
(select MAX(BANK_NAME) from gn_th_invoice where ref_CFS_no=a.ALLOTMENT_ORDER_NO) BANK_NAME,
(select IMP_EXP from VS_CALINV_CAR_RPTVW where vcn=a.VCN) IMP_EXP,
 (select TOT_CAR_TONN from VS_CALINV_CAR_RPTVW where vcn=a.VCN) QTY_MT,
 (select DESCRIPT from po_m_tabdet_pcs where tabtype='WT' and short_name=LOCATION_CODE) STORE_TYPE,
 (select WAREHOUSE_DESC from PO_MH_STORE_POSITION_TR where WAREHOUSE_ID= GROUND_LOCATION_CODE) ||' - '|| 
 (select WAREHOUSE_DESC from PO_MD_STORE_POSITION_TR where POSITION_ID= a.POSITION_ID) PLOT_NO
from PO_T_RENT_REQ_TR a,po_mh_agent b,PO_TH_RENTAL_ENDORSE e
where a.ALLOTMENT_ORDER_NO is not null
AND e.REF_ENDORSEMENT_NO=(select REF_ENDORSEMENT_NO from gn_th_invoice where REF_REFUND_NO=P_REFUND_NO and TYPE_OF_TRANSACTION='E')
and a.ALLOTMENT_ORDER_NO=e.APPL_NO
and e.VACATION_date is not null
and a.PARTY_CODE=b.PARTY_CD;

end ; 
/

