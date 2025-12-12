CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_UNCLAIMED_CAR_CHG_TR91
(I_E_T_FLAG, LOGSHEET_ID, LOGSHEET_SRLNO, DOCK_CHALLANNO, STORE_ORDER_ID, 
 CARGO_CODE, FOREIGN_COSTAL, FOB_CIF_VALUE, WEIGHT_QTY, UOM, 
 WHARFAGE_DEMURRAGE_CHARGE, FROM_DATE, TO_DATE, ASSESS_DOC_NO)
AS 
SELECT   DECODE (a.I_E_T_FLAG,
                    'I',
                    'Import',
                    'E',
                    'Export',
                    'T',
                    'Transhipment')
               I_E_T_FLAG,
            a.LOGSHEET_ID,
            a.LOGSHEET_SRLNO,
            a.DOCK_CHALLANNO,
            a.STORE_ORDER_ID,
            (SELECT   CARGO_CD_DESC
               FROM   VS_M_CARGOMST
              WHERE   CARGO_CD = a.CARGO_CODE)
               CARGO_CODE,
            DECODE (a.FOREIGN_COSTAL, 'F', 'Foreign', 'Costal')
               FOREIGN_COSTAL,
            a.FOB_CIF_VALUE,
            a.WEIGHT_QTY,
            (SELECT   UOM_DESC
               FROM   VS_M_UOM
              WHERE   uom_cd = a.UOM)
               UOM,
            DECODE (a.WHARFAGE_DEMURRAGE_CHARGE,
                    'W', 'WHARFAGE',
                    'DEMURRAGE')
               WHARFAGE_DEMURRAGE_CHARGE,
            TO_CHAR (a.FROM_DATE, 'DD-MM-RRRR hh24:mi') FROM_DATE,
            TO_CHAR (a.TO_DATE, 'DD-MM-RRRR  hh24:mi') TO_DATE,
            ASSESS_DOC_NO
     FROM   PO_T_UNCLAIMED_CAR_CHG_TR a
/



