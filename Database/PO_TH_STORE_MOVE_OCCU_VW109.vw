CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_STORE_MOVE_OCCU_VW109
(OPERATION_TYPE, OCCUPANCY_DATE, OCCU_FROM_DATE, OCCU_TO_DATE, STORE_ORDER_ID, 
 QUANTITY, UOM, OCCUPANCY_ACTIVITY, OCCUPANCY_ID, AREA, 
 AREA_UOM)
AS 
SELECT   DECODE (a.OPERATION_TYPE,
                    'CO',
                    'Cargo Occupancy',
                    'CM',
                    'Cargo Movement',
                    'CR',
                    'Cargo Release')
               OPERATION_TYPE,
            TO_CHAR (a.OCCUPANCY_DATE, 'DD-MM-RRRR') OCCUPANCY_DATE,
            TO_CHAR (a.OCCU_FROM_DATE, 'DD-MM-RRRR HH24:MI') OCCU_FROM_DATE,
            TO_CHAR (a.OCCU_TO_DATE, 'DD-MM-RRRR HH24:MI') OCCU_TO_DATE,
            a.STORE_ORDER_ID,
            a.QUANTITY,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   uom_cd = a.UOM)
               UOM,
            DECODE (OCCUPANCY_ACTIVITY,
                    'Y',
                    'Yes',
                    'N',
                    'No') OCCUPANCY_ACTIVITY,
            OCCUPANCY_ID,
            TOT_AREA AREA,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   uom_cd = a.AREA_UOM) AREA_UOM
     FROM   PO_TH_STORE_MOVE_OCCU a
    WHERE   OCCUPANCY_CLOSER = 'N' 
  --  and a.zone_id =nvl((select ZONE_ID from GN_ACTIVE_SESSION),a.zone_id)
    order by CREATED_ON desc ,STORE_ORDER_ID desc,OCCUPANCY_ID
/



