CREATE OR REPLACE FORCE VIEW EPISVOC.PO_GIS_WAREHOUSE_VW
(WAREHOUSE_PLOT, WAREHOUSEID, OCCUPAIDBAYNO, AREAALLOTED, ALLOTMENTNO, 
 CONTRACTSTARTDATE, CONTRACTENDDATE, CONTRACTRENDATE, LESSEENAME, LESSEEADDRESS, 
 CARGOSTORED, VOLUMEOFCARGO, STATUS)
AS 
SELECT   Warehouse_PLOT,
            WAREHOUSE_DESC WareHouseID,
            BAY_DESC OccupaidBayNo,
            TOT_AREA AreaAlloted,
            STORE_ORDER_ID AllotmentNo,
            OCCU_FROM_DATE ContractStartDate,
            OCCU_TO_DATE ContractEndDate,
            NULL ContractRenDate,
            party_name LesseeName,
            party_add LesseeAddress,
            CARGO_DESC CargoStored,
            NULL VolumeofCargo,
            'Vacant' Status
     FROM   (SELECT   d.POSITION_ID,
                      h.WAREHOUSE_TYPE,
                      (SELECT   DESCRIPT
                         FROM   po_m_tabdet_pcs
                        WHERE   short_name = h.WAREHOUSE_TYPE
                                AND tabtype = 'WT')
                         Warehouse_type_desc,
                      (SELECT   REMARKS
                         FROM   po_m_tabdet_pcs
                        WHERE   short_name = h.WAREHOUSE_TYPE
                                AND tabtype = 'WT')
                         Warehouse_PLOT,
                         d.WAREHOUSE_ID,
                      d.WAREHOUSE_DESC,
                      d.BAY_ID,
                      d.BAY_DESC BAY_DESC,
                      d.ROW_ID,
                      d.ROW_DESC,
                      d.POSITION_LENGTH,
                      d.POSITION_WIDTH,
                      x.STORE_ORDER_ID,
                      x.OPERATION_TYPE,
                      x.QUANTITY,
                      x.UOM,
                      to_date(x.OCCU_FROM_DATE,'dd/mm/rrrr') OCCU_FROM_DATE,
                      to_date(x.OCCU_TO_DATE,'dd/mm/rrrr') OCCU_TO_DATE,
                      x.CURR_POS_ID,
                      x.PREV_POS_ID,
                      x.TOT_AREA,
                      (SELECT   (SELECT   CARGO_CD
                                   FROM   vs_m_cargomst
                                  WHERE   cargo_cd = so.CARGO_CODE)
                         FROM   PO_T_RENT_REQ_TR so
                        WHERE   ALLOTMENT_ORDER_NO = x.STORE_ORDER_ID)
                         CARGO_DESC,
                      (SELECT   PARTY_CODE
                         FROM   PO_T_RENT_REQ_TR
                        WHERE   ALLOTMENT_ORDER_NO = x.STORE_ORDER_ID)
                         PARTY_NAME,
                      (SELECT   (SELECT   AGENT_NM
                                   FROM   po_mh_agent
                                  WHERE   PARTY_CD = so.PARTY_CODE)
                         FROM   PO_T_RENT_REQ_TR so
                        WHERE   ALLOTMENT_ORDER_NO = x.STORE_ORDER_ID)
                         PARTY_ADD
               FROM   (SELECT   a.OCCUPANCY_ID,
                                STORE_ORDER_ID,
                                a.OPERATION_TYPE,
                                a.QUANTITY,
                                a.UOM,
                                OCCU_FROM_DATE,
                                OCCU_TO_DATE,
                                CURR_POS_ID,
                                b.PREV_POS_ID,
                                TOT_AREA
                         FROM   PO_TH_STORE_MOVE_OCCU a,
                                PO_TD_STORE_MOVE_OCCU b
                        WHERE   a.OCCUPANCY_ID = b.OCCUPANCY_ID) X,
                      PO_MH_STORE_POSITION_TR h,
                      PO_MD_STORE_POSITION_TR d
              WHERE   h.WAREHOUSE_ID = d.WAREHOUSE_ID
                      AND x.CURR_POS_ID = d.POSITION_ID
                      AND x.CURR_POS_ID IN
                               (SELECT   NVL (PREV_POS_ID, 'X')
                                  FROM   PO_TH_STORE_MOVE_OCCU m,
                                         PO_TD_STORE_MOVE_OCCU n
                                 WHERE   m.OCCUPANCY_ID = n.OCCUPANCY_ID
                                         AND m.STORE_ORDER_ID =
                                               x.STORE_ORDER_ID)
             UNION
             SELECT   d.POSITION_ID,
                      h.WAREHOUSE_TYPE,
                      (SELECT   DESCRIPT
                         FROM   po_m_tabdet_pcs
                        WHERE   short_name = h.WAREHOUSE_TYPE
                                AND tabtype = 'WT')
                         Warehouse_type_desc,
                      (SELECT   REMARKS
                         FROM   po_m_tabdet_pcs
                        WHERE   short_name = h.WAREHOUSE_TYPE
                                AND tabtype = 'WT')
                         Warehouse_PLOT,
                     d.WAREHOUSE_ID,
                      d.WAREHOUSE_DESC,
                      d.BAY_ID,
                      d.BAY_DESC BAY_DESC,
                      d.ROW_ID,
                      d.ROW_DESC,
                      d.POSITION_LENGTH,
                      d.POSITION_WIDTH,
                      NULL STORE_ORDER_ID,
                      NULL OPERATION_TYPE,
                      NULL QUANTITY,
                      NULL UOM,
                      NULL OCCU_FROM_DATE,
                      NULL OCCU_TO_DATE,
                      NULL CURR_POS_ID,
                      NULL PREV_POS_ID,
                      0 TOT_AREA,
                      NULL CARGO_DESC,
                      NULL PARTY_NAME,
                      NULL PARTY_ADD
               FROM   PO_MH_STORE_POSITION_TR h, PO_MD_STORE_POSITION_TR d
              WHERE   h.WAREHOUSE_ID = d.WAREHOUSE_ID
                      AND d.POSITION_ID NOT IN
                               (SELECT   d.POSITION_ID
                                  FROM   (SELECT   a.OCCUPANCY_ID,
                                                   STORE_ORDER_ID,
                                                   a.OPERATION_TYPE,
                                                   a.QUANTITY,
                                                   a.UOM,
                                                   OCCU_FROM_DATE,
                                                   OCCU_TO_DATE,
                                                   CURR_POS_ID,
                                                   b.PREV_POS_ID,
                                                   TOT_AREA
                                            FROM   PO_TH_STORE_MOVE_OCCU a,
                                                   PO_TD_STORE_MOVE_OCCU b
                                           WHERE   a.OCCUPANCY_ID =
                                                      b.OCCUPANCY_ID) X,
                                         PO_MH_STORE_POSITION_TR h,
                                         PO_MD_STORE_POSITION_TR d
                                 WHERE   h.WAREHOUSE_ID = d.WAREHOUSE_ID
                                         AND x.CURR_POS_ID = d.POSITION_ID
                                         AND x.CURR_POS_ID NOT IN
                                                  (SELECT   NVL (PREV_POS_ID,
                                                                 'X')
                                                     FROM   PO_TH_STORE_MOVE_OCCU m,
                                                            PO_TD_STORE_MOVE_OCCU n
                                                    WHERE   m.OCCUPANCY_ID =
                                                               n.OCCUPANCY_ID
                                                            AND m.STORE_ORDER_ID =
                                                                  x.STORE_ORDER_ID)))
    WHERE   Warehouse_PLOT = 'WAREHOUSE'
   UNION
   SELECT   Warehouse_PLOT,
            WAREHOUSE_DESC WareHouseID,
            BAY_DESC OccupaidBayNo,
            TOT_AREA AreaAlloted,
            STORE_ORDER_ID AllotmentNo,
            OCCU_FROM_DATE ContractStartDate,
            OCCU_TO_DATE ContractEndDate,
            NULL ContractRenDate,
            party_name LesseeName,
            party_add LesseeAddress,
            CARGO_DESC CargoStored,
            NULL VolumeofCargo,
            'Occupied' Status
     FROM   (  SELECT   d.POSITION_ID,
                        h.WAREHOUSE_TYPE,
                        (SELECT   DESCRIPT
                           FROM   po_m_tabdet_pcs
                          WHERE   short_name = h.WAREHOUSE_TYPE
                                  AND tabtype = 'WT')
                           Warehouse_type_desc,
                        (SELECT   REMARKS
                           FROM   po_m_tabdet_pcs
                          WHERE   short_name = h.WAREHOUSE_TYPE
                                  AND tabtype = 'WT')
                           Warehouse_PLOT,
                         d.WAREHOUSE_ID,
                        d.WAREHOUSE_DESC,
                        d.BAY_ID,
                        d.BAY_DESC BAY_DESC,
                        d.ROW_ID,
                        d.ROW_DESC,
                        d.POSITION_LENGTH,
                        d.POSITION_WIDTH,
                        x.STORE_ORDER_ID,
                        x.OPERATION_TYPE,
                        x.QUANTITY,
                        x.UOM,
                        to_date(x.OCCU_FROM_DATE,'dd/mm/rrrr') OCCU_FROM_DATE,
                        to_date(x.OCCU_TO_DATE,'dd/mm/rrrr') OCCU_TO_DATE,
                        x.CURR_POS_ID,
                        x.PREV_POS_ID,
                        x.TOT_AREA,
                        (SELECT   (SELECT   CARGO_CD
                                     FROM   vs_m_cargomst
                                    WHERE   cargo_cd = so.CARGO_CODE)
                           FROM   PO_T_RENT_REQ_TR so 
                          WHERE   ALLOTMENT_ORDER_NO = x.STORE_ORDER_ID)
                           CARGO_DESC,
                        (SELECT   PARTY_CODE
                           FROM   PO_T_RENT_REQ_TR
                          WHERE   ALLOTMENT_ORDER_NO = x.STORE_ORDER_ID)
                           PARTY_NAME,
                        (SELECT   (SELECT   AGENT_NM
                                     FROM   po_mh_agent
                                    WHERE   PARTY_CD = so.PARTY_CODE)
                           FROM   PO_T_RENT_REQ_TR so
                          WHERE   ALLOTMENT_ORDER_NO = x.STORE_ORDER_ID)
                           PARTY_ADD
                 FROM   (SELECT   a.OCCUPANCY_ID,
                                  STORE_ORDER_ID,
                                  a.OPERATION_TYPE,
                                  a.QUANTITY,
                                  a.UOM,
                                  OCCU_FROM_DATE,
                                  OCCU_TO_DATE,
                                  CURR_POS_ID,
                                  b.PREV_POS_ID,
                                  TOT_AREA
                           FROM   PO_TH_STORE_MOVE_OCCU a,
                                  PO_TD_STORE_MOVE_OCCU b
                          WHERE   a.OCCUPANCY_ID = b.OCCUPANCY_ID) X,
                        PO_MH_STORE_POSITION_TR h,
                        PO_MD_STORE_POSITION_TR d
                WHERE   h.WAREHOUSE_ID = d.WAREHOUSE_ID
                        AND x.CURR_POS_ID = d.POSITION_ID
                        AND x.CURR_POS_ID NOT IN
                                 (SELECT   NVL (PREV_POS_ID, 'X')
                                    FROM   PO_TH_STORE_MOVE_OCCU m,
                                           PO_TD_STORE_MOVE_OCCU n
                                   WHERE   m.OCCUPANCY_ID = n.OCCUPANCY_ID
                                           AND m.STORE_ORDER_ID =
                                                 x.STORE_ORDER_ID)
             ORDER BY   TO_NUMBER (SUBSTR (d.WAREHOUSE_ID, 3)),
                        TO_NUMBER (SUBSTR (d.BAY_ID, 2)),
                        TO_NUMBER (SUBSTR (d.ROW_ID, 2)))
    WHERE   Warehouse_PLOT = 'WAREHOUSE'
/



