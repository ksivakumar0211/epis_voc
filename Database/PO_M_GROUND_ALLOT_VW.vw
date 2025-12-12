CREATE OR REPLACE FORCE VIEW EPISVOC.PO_M_GROUND_ALLOT_VW
(POSITION_ID, WAREHOUSE_ID, WAREHOUSE_DESC, GROUND_CATEGORY, WAREHOUSE_TYPE, 
 WAREHOUSE_TYPE_DESC, TOTAL_AREA, RATE, ADVANCE_AMT_RATE, W_VAL, 
 M_VAL, RATE_UOM, UNIT_LENGTH, UNIT_WIDTH, MAX_BAY)
AS 
select POSITION_ID, WAREHOUSE_ID, WAREHOUSE_DESC, GROUND_CATEGORY, WAREHOUSE_TYPE, 
 WAREHOUSE_TYPE_DESC, TOTAL_AREA, RATE, ADVANCE_AMT_RATE, W_VAL, 
 M_VAL, RATE_UOM, (select UNIT_LENGTH from PO_M_GROUND_MAST_VW where WAREHOUSE_ID=x.WAREHOUSE_ID) UNIT_LENGTH,
 (select UNIT_WIDTH from PO_M_GROUND_MAST_VW where WAREHOUSE_ID=x.WAREHOUSE_ID) UNIT_WIDTH,
 (select count(POSITION_ID) from po_md_store_position_tr where WAREHOUSE_ID=x.WAREHOUSE_ID) MAX_BAY
from
(
SELECT b.position_id, a.warehouse_id,
          trim(warehouse_no || ' ' || a.warehouse_desc
          || b.bay_desc) warehouse_desc,
          ground_category, warehouse_type,
          (SELECT descript
             FROM po_m_tabdet_pcs
            WHERE tabtype = 'WT'
              AND short_name = warehouse_type) warehouse_type_desc,
          SQUARE_AREA total_area,
          (SELECT rate
             FROM po_m_rent_license_sor
            WHERE sor_slab_id =
                               (SELECT MIN (sor_slab_id)
                                  FROM po_m_rent_license_sor
                                 WHERE location_code = a.warehouse_type)
              AND location_code = a.warehouse_type) rate,
            ROUND
                 ((  --total_area
                     SQUARE_AREA
                   / (SELECT unit_qty
                        FROM po_m_rent_license_sor
                       WHERE sor_slab_id =
                                     (SELECT MIN (sor_slab_id)
                                        FROM po_m_rent_license_sor
                                       WHERE location_code = a.warehouse_type)
                         AND location_code = a.warehouse_type)
                  ),
                  2
                 )
          * (SELECT rate
               FROM po_m_rent_license_sor
              WHERE sor_slab_id = (SELECT MIN (sor_slab_id)
                                     FROM po_m_rent_license_sor
                                    WHERE location_code = a.warehouse_type)
                AND location_code = a.warehouse_type) advance_amt_rate,
                (select REMARKS
    from po_m_tabdet_pcs
    where TABTYPE='CDT'
    and short_name='W') W_val,
    (select REMARKS
    from po_m_tabdet_pcs
    where TABTYPE='CDT'
    and short_name='M') M_val,
        trim((SELECT 'Per '||UNIT_QTY||' '||(select initcap(UOM_DESC) from vs_m_uom where UOM_CD=UNIT_QTY_UOM_CD )
             FROM po_m_rent_license_sor
            WHERE sor_slab_id =
                               (SELECT MIN (sor_slab_id)
                                  FROM po_m_rent_license_sor
                                 WHERE location_code = a.warehouse_type)
              AND location_code = a.warehouse_type)) rate_uom
     FROM po_mh_store_position_tr a, po_md_store_position_tr b
    WHERE a.warehouse_id = b.warehouse_id
    and case when WAREHOUSE_TYPE in ('SW','SWT','WTV','WHV','TV','TW') then '0' else BAY_ID end =BAY_ID
    order by WAREHOUSE_ID,WAREHOUSE_DESC
) x
/



