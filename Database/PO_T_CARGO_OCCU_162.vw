CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_CARGO_OCCU_162
(IA_EA_NO, ITEM_NO, STORE_ORDER_ID, OCCUPANCY_ID)
AS 
SELECT   a.IA_EA_NO,
              b.ITEM_NO,
              c.STORE_ORDER_ID,
              d.OCCUPANCY_ID
       FROM   PO_TH_IA_EA a,
              PO_TD_IA_EA_CONV_CARGO b,
              PO_T_STORE_ORDER c,
              PO_TH_STORE_MOVE_OCCU d
      WHERE       a.IA_EA_NO = b.IA_EA_NO
              AND a.IA_EA_AMEND_SRL_NO = b.IA_EA_AMEND_SRL_NO
              AND a.IA_EA_CLOSURE = 'N'
              AND a.IA_EA_NO = c.IA_EA_NO
              AND a.STATUS_FLAG = 'S'
              AND c.STORE_ORDER_ID = d.STORE_ORDER_ID
              AND c.STORE_ORDER_CLOSER = 'N'
              AND d.OCCUPANCY_CLOSER = 'N'
   ORDER BY   a.IA_EA_NO,
              b.ITEM_NO,
              c.STORE_ORDER_ID,
              d.OCCUPANCY_ID desc
/



