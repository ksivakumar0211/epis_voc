CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_UNCLAIMED_DC_VW166
(CARGO_ADMISION_DOC_NO, ADMISSION_DATE, DC_DOC_NUMBER, DC_TIME, PARTY_NAME, 
 CARGO_NAME, DC_QTY, UOM, PACKAGE_DESC)
AS 
SELECT   a.CARGO_ADMISION_DOC_NO,
            TO_CHAR (a.ADMISSION_DATE, 'dd-mm-rrrr') ADMISSION_DATE,
            b.DC_DOC_NUMBER,
            TO_CHAR (b.DC_TIME, 'dd-mm-rrrr hh24:mi') DC_TIME,
            (SELECT   AGENT_NM
               FROM   po_mh_agent
              WHERE   PARTY_CD = b.PARTY_code)
               party_name,
            (SELECT   cargo_cd_desc
               FROM   vs_m_cargomst
              WHERE   cargo_cd = b.CARGO_code)
               cargo_name,
            b.DC_QTY,
            (SELECT   uom_desc
               FROM   vs_m_uom
              WHERE   uom_cd = b.UOM)
               uom,
            (SELECT   PACKAGE_DESC
               FROM   PO_M_PACKAGE_PCS
              WHERE   PACKAGE_CODE = b.PACKAGE_CD)
               PACKAGE_DESC
     FROM   PO_T_CARGO_ADMISION_TR a, PO_T_DOCK_CHALLAN_TR b
    WHERE       a.CARGO_ADMISION_DOC_NO = b.CARGO_ADMISION_DOC_NO
            AND a.STATUS_FLAG = 'S'
            AND a.CLOSURE_FLAG = 'N' order by DC_DOC_NUMBER desc
/



