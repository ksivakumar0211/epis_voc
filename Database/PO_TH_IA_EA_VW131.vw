CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_IA_EA_VW131
(IA_EA_NO, IA_EA_DATE, ITEM_NO, APPLICATION_TYPE, AGENT_NAME, 
 PARTY_CD, CARGO_CD, CARGO_TYPE_DESC, DESCRIPTION_OF_GOODS, CARGO_TYPE_CD, 
 UOM_CD, UOM_DESC, PACKAGE_CD, PACKAGE_DESC)
AS 
SELECT   a.IA_EA_NO,
            TO_CHAR (a.APPLICATION_DATE, 'DD-MM-RRRR') IA_EA_DATE,
            i.ITEM_NO,
            DECODE (a.PURPOSE,
                    'I',
                    'Import',
                    'E',
                    'Export',
                    'T',
                    'Transhipment')
               Application_type,
            (SELECT   AGENT_NM
               FROM   PO_MH_AGENT
              WHERE   PARTY_CD = a.PARTY_CD)
               AGENT_NAME,
            a.PARTY_CD,
            i.CARGO_CD,
            (SELECT   CARGO_CD_DESC
               FROM   VS_M_CARGOMST
              WHERE   CARGO_CD = i.CARGO_CD)
               description_of_goods,
            (SELECT   CARGO_TYPE_DESC
               FROM   VS_M_CARGOMST a, VS_M_CARGOTYPE b
              WHERE   a.CARGO_TYPE_CD = b.CARGO_TYPE_CD
                      AND i.CARGO_CD = a.CARGO_CD)
               CARGO_TYPE_DESC,
            (SELECT   a.CARGO_TYPE_CD
               FROM   VS_M_CARGOMST a, VS_M_CARGOTYPE b
              WHERE   a.CARGO_TYPE_CD = b.CARGO_TYPE_CD
                      AND i.CARGO_CD = a.CARGO_CD)
               CARGO_TYPE_CD,
            QUANTITY_UOM UOM_CD,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   uom_cd = QUANTITY_UOM)
               UOM_DESC,
            'BG',
            'Bag'                                                --PACKAGE_CD,
                  /*(SELECT   PACKAGE_TYPE_DESC
                     FROM   PO_M_PACKAGE_TYPE_PCS
                    WHERE   PACKAGE_TYPE_CODE = PACKAGE_CD)*/
                  PACKAGE_DESC
     FROM   PO_TH_IA_EA A, PO_TD_IA_EA_CONV_CARGO i
    WHERE   a.IA_EA_NO = i.IA_EA_NO AND PURPOSE = 'E' order by IA_EA_NO desc,
    ITEM_NO
/



