CREATE OR REPLACE FORCE VIEW EPISVOC.STORE_POSITION_VW114
(POSITION_ID, WAREHOUSE_TYPE, WAREHOUSE_TYPE_DESC, WAREHOUSE_ID, WAREHOUSE_DESC, 
 BAY_ID, BAY_DESC, ROW_ID, ROW_DESC, POSITION_LENGTH, 
 POSITION_WIDTH, STORE_ORDER_ID, OPERATION_TYPE, QUANTITY, UOM, 
 OCCU_FROM_DATE, OCCU_TO_DATE, CURR_POS_ID, PREV_POS_ID)
AS 
SELECT   "POSITION_ID", "WAREHOUSE_TYPE", "WAREHOUSE_TYPE_DESC",
            "WAREHOUSE_ID", "WAREHOUSE_DESC", "BAY_ID", "BAY_DESC", "ROW_ID",
            "ROW_DESC", "POSITION_LENGTH", "POSITION_WIDTH", "STORE_ORDER_ID",
            "OPERATION_TYPE", "QUANTITY", "UOM", "OCCU_FROM_DATE",
            "OCCU_TO_DATE", "CURR_POS_ID", "PREV_POS_ID"
       FROM (SELECT d.position_id, h.warehouse_type,
                    (SELECT descript
                       FROM po_m_tabdet_pcs
                      WHERE short_name = h.warehouse_type
                        AND tabtype = 'WT') warehouse_type_desc,
                    d.warehouse_id, d.warehouse_desc, d.bay_id, d.bay_desc,
                    d.row_id, d.row_desc, d.position_length, d.position_width,
                    x.store_order_id, x.operation_type, x.quantity, x.uom,
                    x.occu_from_date, x.occu_to_date, x.curr_pos_id,
                    x.prev_pos_id
               FROM (SELECT a.occupancy_id, store_order_id, a.operation_type,
                            a.quantity, a.uom, occu_from_date, occu_to_date,
                            curr_pos_id, b.prev_pos_id
                       FROM po_th_store_move_occu a, po_td_store_move_occu b
                      WHERE a.occupancy_id = b.occupancy_id) x,
                    po_mh_store_position_tr h,
                    po_md_store_position_tr d
              WHERE h.warehouse_id = d.warehouse_id
                AND x.curr_pos_id = d.position_id
                AND x.curr_pos_id IN (
                       SELECT NVL (prev_pos_id, 'X')
                         FROM po_th_store_move_occu m,
                              po_td_store_move_occu n
                        WHERE m.occupancy_id = n.occupancy_id
                          AND m.store_order_id = x.store_order_id)
             UNION
             SELECT d.position_id, h.warehouse_type,
                    (SELECT descript
                       FROM po_m_tabdet_pcs
                      WHERE short_name = h.warehouse_type
                        AND tabtype = 'WT') warehouse_type_desc,
                    d.warehouse_id, d.warehouse_desc, d.bay_id, d.bay_desc,
                    d.row_id, d.row_desc, d.position_length, d.position_width,
                    NULL store_order_id, NULL operation_type, NULL quantity,
                    NULL uom, NULL occu_from_date, NULL occu_to_date,
                    NULL curr_pos_id, NULL prev_pos_id
               FROM po_mh_store_position_tr h, po_md_store_position_tr d
              WHERE h.warehouse_id = d.warehouse_id
                AND d.position_id NOT IN (
                       SELECT d.position_id
                         FROM (SELECT a.occupancy_id, store_order_id,
                                      a.operation_type, a.quantity, a.uom,
                                      occu_from_date, occu_to_date,
                                      curr_pos_id, b.prev_pos_id
                                 FROM po_th_store_move_occu a,
                                      po_td_store_move_occu b
                                WHERE a.occupancy_id = b.occupancy_id) x,
                              po_mh_store_position_tr h,
                              po_md_store_position_tr d
                        WHERE h.warehouse_id = d.warehouse_id
                          AND x.curr_pos_id = d.position_id
                          AND x.curr_pos_id NOT IN (
                                 SELECT NVL (prev_pos_id, 'X')
                                   FROM po_th_store_move_occu m,
                                        po_td_store_move_occu n
                                  WHERE m.occupancy_id = n.occupancy_id
                                    AND m.store_order_id = x.store_order_id))) x
  -- where (select ZONE_ID from po_t_store_order where store_order_id=x.store_order_id)
   -- =nvl((select ZONE_ID from GN_ACTIVE_SESSION),(select ZONE_ID from po_t_store_order where store_order_id=x.store_order_id))                                  
   ORDER BY TO_NUMBER (SUBSTR (warehouse_id, 3)),
            TO_NUMBER (SUBSTR (bay_id, 2)),
            TO_NUMBER (SUBSTR (row_id, 2))
/



