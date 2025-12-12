CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_RENT_REQ_TR_VW
(REQUESTED_AREA, VCN, RENT_START_DATE, REQUEST_NO, APPLICATION_DATE, 
 PARTY_CODE, PARTY_NAME, AGENT_CATEGORY, VESSEL_NO, VESSEL_NAME, 
 OPEN_COVERED, RENT_BASIS, CARGO_CODE, CARGO_CD_DESC, LAND_TYPE_CODE, 
 LAND_TYPE, RENT_BASIS_DESC, MULTI_FACT, MIN_RATE, RATE_UOM)
AS 
SELECT   requested_area,a.VCN,a.RENT_START_DATE,a.RENT_REQ_DOCUMENT_NO REQUEST_NO,
            a.APPLICATION_DATE,a.PARTY_CODE,
            (SELECT   AGENT_NM
               FROM   PO_MH_AGENT
              WHERE   PARTY_CD = a.PARTY_CODE
              )
               PARTY_NAME,AGENT_CATEGORY,
               (SELECT vessel_No from VS_VSINFO_ENDR_VW WHERE CALINV_VCN=VCN) vessel_No,    
               (SELECT VESSEL_NAME from VS_VSINFO_ENDR_VW WHERE CALINV_VCN=VCN) VESSEL_NAME,
               (select MAX(LANDTYPE) from PO_RENT_REQ_LANDTYPE_VW   WHERE LOCATION_CD= LOCATION_CODE) Open_covered, 
               RENT_BASIS,
               CARGO_CODE,
               (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CARGO_CD_DESC,
               LOCATION_CODE LAND_TYPE_CODE,
               (select descript from po_m_tabdet_pcs where TABTYPE='WT' and SHORT_NAME=LOCATION_CODE) LAND_TYPE,
               rent_basis_desc,round(multi_fact/(select UNIT_QTY from po_m_rent_license_sor where  SOR_SLAB_ID =(select min(SOR_SLAB_ID) from po_m_rent_license_sor where LOCATION_CODE=a.LOCATION_CODE)),2) multi_fact,
               (select RATE from po_m_rent_license_sor where  (select REMARKS from po_m_tabdet_pcs where tabtype='CDU' and SHORT_NAME=RENT_BASIS)=UNIT_TIME_UOM_CD and
               SOR_SLAB_ID =(select min(SOR_SLAB_ID) from po_m_rent_license_sor where LOCATION_CODE=a.LOCATION_CODE  and (select REMARKS from po_m_tabdet_pcs where tabtype='CDU' and SHORT_NAME=RENT_BASIS)=UNIT_TIME_UOM_CD)) min_rate,
               (SELECT 'Per '||UNIT_QTY||' '||(select initcap(UOM_DESC) from vs_m_uom where UOM_CD=UNIT_QTY_UOM_CD ) from po_m_rent_license_sor where  (select REMARKS from po_m_tabdet_pcs where tabtype='CDU' and SHORT_NAME=RENT_BASIS)=UNIT_TIME_UOM_CD and
               SOR_SLAB_ID =(select min(SOR_SLAB_ID) from po_m_rent_license_sor where LOCATION_CODE=a.LOCATION_CODE  and (select REMARKS from po_m_tabdet_pcs where tabtype='CDU' and SHORT_NAME=RENT_BASIS)=UNIT_TIME_UOM_CD)) rate_UOM
     FROM   PO_T_RENT_REQ_TR a,
     (select short_name rb_code, DESCRIPT rent_basis_desc,
     REMARKS multi_fact
    from po_m_tabdet_pcs
    where TABTYPE='CDT') b
    where a.RENT_BASIS=b.rb_code
     order by RENT_REQ_DOCUMENT_NO desc
/



