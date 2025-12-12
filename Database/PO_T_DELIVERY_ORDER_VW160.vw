CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_DELIVERY_ORDER_VW160
(DO_DOC_NUMBER, CARGO_RELEASE_ID, RELEASE_DATE, IA_EA_NO, ITEM_NO, 
 IGM_NO, IGM_DATE, LINE_NO, SUB_LINE_NO, SB_NO, 
 SB_DATE, DO_TIME, DO_ISSUED_TO, PARTY, VECHILE_NO, 
 CARGO, DO_QTY, UOM, PACKAGE, STATUS)
AS 
SELECT   DO_DOC_NUMBER,
            CARGO_RELEASE_ID,
            TO_CHAR (RELEASE_DATE, 'DD-MM-RRRR') RELEASE_DATE,
            IA_EA_NO,
            ITEM_NO,
            IGM_NO,
            TO_CHAR (IGM_DATE, 'DD-MM-RRRR') IGM_DATE,
            LINE_NO,
            SUB_LINE_NO,
            SB_NO,
            TO_CHAR (SB_DATE, 'DD-MM-RRRR') SB_DATE,
            TO_CHAR (DO_TIME, 'DD-MM-RRRR HH24:MI') DO_TIME,
            DO_ISSUED_TO,
            (SELECT   AGENT_NM
               FROM   PO_MH_AGENT
              WHERE   PARTY_CD = PARTY_CODE)
               PARTY,
            VECHILE_NO,
            (SELECT   CARGO_CD_DESC
               FROM   VS_M_CARGOMST
              WHERE   CARGO_CD = CARGO_CODE)
               CARGO,
            DO_QTY,
            (SELECT   UOM_DESC
               FROM   VS_M_UOM
              WHERE   UOM_CD = UOM)
               UOM,
            (SELECT   PACKAGE_DESC
               FROM   PO_M_PACKAGE_PCS
              WHERE   PACKAGE_CODE = PACKAGE_CD)
               PACKAGE,
            DECODE (DO_ACTIVITY,
                    'Y',
                    'DELIVERED',
                    'N',
                    'NOT DELIVERED')
               STATUS
     FROM   PO_T_DELIVERY_ORDER_TR
    WHERE   DO_ACTIVITY = 'N' order by DO_DOC_NUMBER desc
/



