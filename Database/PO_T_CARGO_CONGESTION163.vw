CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_CARGO_CONGESTION163
(CONGESTION_ID, IA_EA_NO, ITEM_NO, STORE_ORDER_ID, OCCUPENCY_ID, 
 CONGESTION_DATE, PORT_EQUIP_USED_FLG, STATUS)
AS 
SELECT   CONGESTION_ID,
            IA_EA_NO,
            ITEM_NO,
            STORE_ORDER_ID,
            OCCUPENCY_ID,
            CONGESTION_DATE,
            PORT_EQUIP_USED_FLG,
            DECODE (CONGESTION_ACTIVITY,
                    'Y',
                    'Used',
                    'N',
                    'Not Used')
               STATUS
     FROM   PO_T_CARGO_CONGESTION
    WHERE   CONGESTION_CLOSURE = 'N' order by CONGESTION_ID desc
/



