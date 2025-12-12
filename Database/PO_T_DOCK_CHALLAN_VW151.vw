CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_DOCK_CHALLAN_VW151
(DC_DOC_NUMBER, CARGO_ADMISION_DOC_NO, DC_TIME, DC_ISSUED_TO, CONTACT_NO, 
 PARTY_NAME, VECHILE_NO, CARGO_DESC, DC_QTY, UOM_DESC, 
 PACKAGE_DESC, STATUS, CREATED_ON)
AS 
SELECT   DC_DOC_NUMBER,
            CARGO_ADMISION_DOC_NO,
            TO_CHAR (DC_TIME, 'dd-mm-rrrr hh24:mi') dc_time,
            DC_ISSUED_TO,
            CONTACT_NO,
            (SELECT   AGENT_NM
               FROM   po_mh_agent
              WHERE   PARTY_CD = PARTY_CODE)
               PARTY_NAME,
            VECHILE_NO,
            (SELECT   CARGO_CD_DESC
               FROM   vs_m_cargomst
              WHERE   CARGO_CD = CARGO_CODE)
               cargo_desc,
            DC_QTY,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   UOM_CD = UOM)
               UOM_DESC,
            (SELECT   PACKAGE_DESC
               FROM   PO_M_PACKAGE_PCS
              WHERE   PACKAGE_CODE = PACKAGE_CD)
               PACKAGE_DESC,
            DECODE (DC_ACTIVITY,
                    'Y',
                    'Gate in',
                    'N',
                    'Not Gate in')
               STATUS,
            CREATED_ON
     FROM   PO_T_DOCK_CHALLAN_TR
    WHERE   DC_CLOUSER = 'N' AND DC_ACTIVITY = 'N' order by DC_DOC_NUMBER desc
/



