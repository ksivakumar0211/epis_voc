CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_STORE_ORDER_VW110
(STORE_ORDER_ID, STORE_ORDER_DATE, CARGO_CD, CARGO_DESC, VCN, 
 IA_EA_NO, ITEM_NO, QUANTITY, UOM, UOM_CD, 
 WAREHOUSE_TYPE, WAREHOUSE_TYPE_DESC)
AS 
SELECT   a.STORE_ORDER_ID,
            TO_CHAR (a.STORE_ORDER_DATE, 'DD-MM-RRRR') STORE_ORDER_DATE,
            a.CARGO_CD,
            a.CARGO_DESC,
            VCN,
            IA_EA_NO,
            ITEM_NO,
            QUANTITY,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   uom_cd = uom)
               UOM,
            uom UOM_CD,
            WAREHOUSE_TYPE,
            (SELECT   descript
               FROM   po_m_tabdet_pcs
              WHERE   SHORT_NAME = a.WAREHOUSE_TYPE AND TABTYPE = 'WT')
               WAREHOUSE_TYPE_DESC
     FROM   PO_T_STORE_ORDER a
    WHERE   STORE_ORDER_CLOSER = 'N' order by STORE_ORDER_ID desc
/



