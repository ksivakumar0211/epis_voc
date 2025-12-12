CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_CARGO_RELEASE_VW157
(RELEASE_ID, STORE_ORDER_ID, I_E_T_FLAG, IA_EA_NO, IA_EA_DATE, 
 ITEM_NO, IGM_NO, IGM_DATE, LINE_NO, SUB_LINE_NO, 
 SB_NO, SB_DATE, CARGO_CD, UOM, RELEASE_DATE, 
 CARGO_CD_DESC, UOM_DESC, RELEASE_ORDER_QTY, DELIVERED_QTY, PENDING_QTY)
AS 
SELECT   release_id, store_order_id,
         DECODE (i_e_t_flag,
                 'I', 'Import',
                 'E', 'Export',
                 'T', 'Transshipment'
                ) i_e_t_flag,
         ia_ea_no, ia_ea_date, item_no, igm_no, igm_date, line_no,
         sub_line_no, sb_no, sb_date, cargo_cd, uom, release_date,
         (SELECT cargo_cd_desc
            FROM vs_m_cargomst
           WHERE cargo_cd = a.cargo_cd) cargo_cd_desc,
         (SELECT uom_desc
            FROM vs_m_uom
           WHERE uom_cd = a.uom) uom_desc,
         round(nvl((SELECT NVL (quantity, 0)
            FROM po_t_cargo_release_tr x
           WHERE x.RELEASE_ID = a.RELEASE_ID),0),2) release_order_qty,
         round(nvl((SELECT SUM (NVL (do_qty, 0))
            FROM po_t_delivery_order_tr y
           WHERE y.cargo_release_id = a.RELEASE_ID),0),2) delivered_qty,
           round(nvl((SELECT NVL (quantity, 0)
              FROM po_t_cargo_release_tr x
             WHERE x.RELEASE_ID = a.RELEASE_ID),0),2)
         - round(nvl((SELECT SUM (NVL (do_qty, 0))
              FROM po_t_delivery_order_tr y
             WHERE y.cargo_release_id = a.RELEASE_ID),0),2) pending_qty
    FROM po_t_cargo_release_tr a
   WHERE release_closer = 'N'
ORDER BY store_order_id DESC, release_id
/



