CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_REQCAC_DATA_VW
(REQCOC_DOCUMENT_NUMBER, REQUEST_DATE, REQCOC_CARGO_NUMBER, COMMON_REF_NUMBER, VCN, 
 VESSEL_NO, VESSEL_NAME, ANCHORAGE_DATE, APPL_TYPE_FLAG, CARGO_TYPE, 
 IGM_NO, IGM_DATE, LINE_NO, SUB_LINE_NO, SB_NUMBER, 
 SB_DATE, AGENCY_CODE, AGENT_NM, CARGO_TRADE, COMM_DESC, 
 QUANTITY_WEIGHT2, QUANTITY_WEIGHT1, UOM2, UOM2_DESC, FOB_CIF_VAL, 
 CARGO_CODE, CARGO_DESCRIPTION, NO_OF_PACKAGE, RATE, ORG_DES_PORT, 
 ORG_DES_PORT_DESC, ORG_DES_COUNTRY, ORG_DES_COUNTRY_DESC, CONSIGNEE_EXPORTER_CODE, CONSIGNEE_EXPORTER, 
 SHUT_OUT_FLG, OLD_IA_EA_NO, SHIP_STORE)
AS 
SELECT   a.REQCOC_DOCUMENT_NUMBER,
            a.CREATED_ON REQUEST_DATE,
            b.REQCOC_CARGO_NUMBER,
            COMMON_REF_NUMBER,
            a.VCN,
            (SELECT   VESSEL_NO
               FROM   VS_VSINFO_ENDR_VW
              WHERE   CALINV_VCN = a.VCN)
               VESSEL_NO,
            (SELECT   VESSEL_NAME
               FROM   VS_VSINFO_ENDR_VW
              WHERE   CALINV_VCN = a.VCN)
               VESSEL_NAME,
            (SELECT   ANCHORAGE_DATE
               FROM   VS_VSINFO_ENDR_VW
              WHERE   CALINV_VCN = a.VCN)
               ANCHORAGE_DATE,
            DECODE (a.APPL_TYPE_FLAG, '3', 'T', a.APPL_TYPE_FLAG)
               APPL_TYPE_FLAG,
            b.CARGO_TYPE,
            a.IGM_NO,
            a.IGM_DATE,
            a.LINE_NO,
            a.SUB_LINE_NO,
            a.SB_NUMBER,
            a.SB_DATE,
            a.AGENCY_CODE,
            (SELECT   AGENT_NM
               FROM   po_mh_agent
              WHERE   PARTY_CD = a.AGENCY_CODE)
               AGENT_NM,
            a.CARGO_TRADE,
            c.COMM_DESC,
            NVL (b.QUANTITY_WEIGHT2, b.QUANTITY_WEIGHT1) QUANTITY_WEIGHT2,
            b.QUANTITY_WEIGHT1,
            NVL (b.UOM2, 'U/1') UOM2,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   UOM_CD = NVL (b.UOM2, 'U/1'))
               UOM2_DESC,
            CASE
               WHEN b.CARGO_VALUE_CIF IS NULL THEN b.CARGO_VALUE_FOB
               ELSE b.CARGO_VALUE_CIF
            END
               FOB_CIF_VAL,
            COMM_CODE cargo_code,
            (SELECT   CARGO_CD_DESC
               FROM   vs_m_cargomst
              WHERE   CARGO_CD = COMM_CODE)
               cargo_description,
            B.NO_OF_PACKAGE,
            NVL (
               PO_PROCESS_PKG.PO_GET_WHARFAGE_RATE (
                  COMM_CODE,
                  a.CARGO_TRADE,
                  NVL (ZONE_ID, 'ZONE/1'),
                  TO_DATE (a.CREATED_ON, 'dd/mm/rrrr')
               ),
               0
            )
               RATE,
            (SELECT   ORG_DES_PORT
               FROM   PO_T_REQCOC_CR
              WHERE   REQCOC_DOCUMENT_NUMBER = a.REQCOC_DOCUMENT_NUMBER)
               ORG_DES_PORT,
            (SELECT   PORT_NM
               FROM   vs_m_port
              WHERE   PORT_CD =
                         (SELECT   ORG_DES_PORT
                            FROM   PO_T_REQCOC_CR
                           WHERE   REQCOC_DOCUMENT_NUMBER =
                                      a.REQCOC_DOCUMENT_NUMBER))
               ORG_DES_PORT_desc,
            (SELECT   ORG_DES_COUNTRY
               FROM   PO_T_REQCOC_CR
              WHERE   REQCOC_DOCUMENT_NUMBER = a.REQCOC_DOCUMENT_NUMBER)
               ORG_DES_COUNTRY,
            (SELECT   COUNTRY_NAME
               FROM   vs_m_country
              WHERE   COUNTRY_CD =
                         (SELECT   ORG_DES_COUNTRY
                            FROM   PO_T_REQCOC_CR
                           WHERE   REQCOC_DOCUMENT_NUMBER =
                                      a.REQCOC_DOCUMENT_NUMBER))
               ORG_DES_COUNTRY_desc,
            (SELECT   CONSIGNEE_EXPORTER_CODE
               FROM   PO_T_REQCOC_CR
              WHERE   REQCOC_DOCUMENT_NUMBER = a.REQCOC_DOCUMENT_NUMBER)
               CONSIGNEE_EXPORTER_CODE,
            (SELECT   CONSIGN_NAME
               FROM   PO_M_CONSIGNEE_EXPORT
              WHERE   CONSIGNEE_CODE =
                         (SELECT   CONSIGNEE_EXPORTER_CODE
                            FROM   PO_T_REQCOC_CR
                           WHERE   REQCOC_DOCUMENT_NUMBER =
                                      a.REQCOC_DOCUMENT_NUMBER))
               CONSIGNEE_EXPORTER, decode(A.SHUT_OUT,'Y','Y','N') as shut_out_flg,A.OLD_IA_EA_NO,
               (select decode(w.SHIP_STORE_FLG,'Y','Y','N') from PO_T_REQCOC_CR w 
               where w.REQCOC_DOCUMENT_NUMBER=a.REQCOC_DOCUMENT_NUMBER) SHIP_STORE
     FROM   PO_TH_REQCOC_PCS a,
            PO_TD_REQCOC_CARGO_PCS b,
            PO_TDOFD_REQCOC_COMM_PCS c
    WHERE       a.REQCOC_DOCUMENT_NUMBER = b.REQCOC_DOCUMENT_NUMBER
            AND a.REQCOC_AMENDMENT_NUMBER = b.REQCOC_AMENDMENT_NUMBER
            AND b.REQCOC_DOCUMENT_NUMBER = c.REQCOC_DOCUMENT_NUMBER
            AND b.REQCOC_AMENDMENT_NUMBER = c.REQCOC_AMENDMENT_NUMBER
            AND b.REQCOC_CARGO_NUMBER = c.REQCOC_CARGO_NUMBER
            AND a.REQCOC_DOCUMENT_NUMBER IN
                     (SELECT   REQCOC_DOCUMENT_NUMBER
                        FROM   PO_T_REQCOC_CR
                       WHERE   REQCOC_DOCUMENT_NUMBER IS NOT NULL)
/



