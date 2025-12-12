CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_LOAD_LIST_VW147
(IA_EA_NO, ITEM_NO, STORE_ORDER_ID, LOC_ID, WAREHOUSE_ID, 
 BAY_ID, ROW_ID, CARGO_CD, CARGO_DESC, LOC_NAME, 
 APPLICATION_TYPE)
AS 
SELECT   b.IA_EA_NO,
            B.ITEM_NO,
            c.STORE_ORDER_ID,
            (SELECT   LOCATION_CD
               FROM   VS_MH_LOCMASTER
              WHERE   LOCATION_NAME = f.WAREHOUSE_DESC)
               loc_id,
            f.WAREHOUSE_ID,
            f.BAY_ID,
            f.ROW_ID,
            b.CARGO_CD,
            (SELECT   CARGO_CD_DESC
               FROM   VS_M_CARGOMST
              WHERE   CARGO_CD = b.CARGO_CD)
               cargo_desc,
            (SELECT   LOCATION_NAME
               FROM   VS_MH_LOCMASTER A
              WHERE   LOCATION_NAME = f.WAREHOUSE_DESC)
               LOC_NAME,
            PURPOSE application_type
     FROM   PO_TH_IA_EA a,
            PO_TD_IA_EA_CONV_CARGO b,
            PO_T_STORE_ORDER c,
            PO_TH_STORE_MOVE_OCCU d,
            PO_TD_STORE_MOVE_OCCU e,
            PO_MD_STORE_POSITION_TR f
    WHERE       a.IA_EA_NO = b.IA_EA_NO
            AND a.IA_EA_AMEND_SRL_NO = b.IA_EA_AMEND_SRL_NO
            AND a.IA_EA_CLOSURE = 'N'
            AND a.IA_EA_NO = c.IA_EA_NO
            AND b.ITEM_NO = c.ITEM_NO
            AND c.STORE_ORDER_ID = d.STORE_ORDER_ID
            AND d.OCCUPANCY_ID = e.OCCUPANCY_ID
            AND e.OPERATION_TYPE = 'CR'
            AND c.STORE_ORDER_CLOSER = 'N'
            AND d.OCCUPANCY_CLOSER = 'N'
            AND e.OCCU_CLOSE_FLAG = 'N'
            AND f.POSITION_ID = e.PREV_POS_ID order by IA_EA_NO desc,
   ITEM_NO
/



