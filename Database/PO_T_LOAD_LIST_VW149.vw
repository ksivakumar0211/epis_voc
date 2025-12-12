CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_LOAD_LIST_VW149
(LOAD_LIST_ID, VCN, CARGO_SOURCE, IA_EA_NO, ITEM_NO, 
 STORE_ORDER_ID, LOC_NAME, SB_NO, SB_DT, CARGO_DESC, 
 QTY, UOM, STATUS)
AS 
(SELECT   LOAD_LIST_ID,
             VCN,
             DECODE (CARGO_SOURCE_FLAG,
                     'L',
                     ' load from ship',
                     'D',
                     'Direct Load',
                     'I',
                     'Import Store',
                     'E',
                     'Export Store')
                cargo_source,
             IA_EA_NO,
             ITEM_NO,
             STORE_ORDER_ID,
             (SELECT   LOCATION_NAME
                FROM   VS_MH_LOCMASTER A
               WHERE   A.LOCATION_CD = LOC_ID)
                LOC_NAME,
             SB_NO,
             SB_DT,
             (SELECT   B.CARGO_CD_DESC
                FROM   vs_m_cargomst B
               WHERE   B.CARGO_CD = X.CARGO_CD)
                CARGO_DESC,
             QTY,
             (SELECT   UOM_DESC
                FROM   VS_M_UOM
               WHERE   UOM_CD = UOM)
                UOM,
             DECODE (STATUS_FLAG,
                     'S',
                     'Submit',
                     'D',
                     'Draft')
                STATUS
      FROM   PO_T_LOAD_LIST X) order by LOAD_LIST_ID desc
/



