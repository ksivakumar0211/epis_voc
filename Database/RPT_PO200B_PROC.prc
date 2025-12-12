CREATE OR REPLACE PROCEDURE EPISVOC.RPT_PO200B_PROC (
   p_recordset            OUT   sys_refcursor,
   p_allotment_order_no         VARCHAR2
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT to_char(APPLICATION_DATE,'dd/mm/rrrr') requisition_date,allotment_order_no, allotment_order_date, party_code,
             b.agent_nm, b.city, b.district,
             (SELECT country_name
                FROM vs_m_country
               WHERE country_cd = b.country_cd) country, cargo_code,
             (SELECT cargo_cd_desc
                FROM vs_m_cargomst
               WHERE cargo_cd = a.cargo_code) cargo_cd_desc, quantity area,
             NVL ((SELECT uom_desc
                     FROM vs_m_uom
                    WHERE uom_cd = a.uom), 'Sq.m.') uom, 
                    trim((SELECT 'Per '||UNIT_QTY||' '||(select initcap(UOM_DESC) from vs_m_uom where UOM_CD=l.UNIT_QTY_UOM_CD )
             FROM po_m_rent_license_sor l
            WHERE sor_slab_id =
                               (SELECT MIN (sor_slab_id)
                                  FROM po_m_rent_license_sor
                                 WHERE location_code = a.LOCATION_CODE)
              AND location_code = a.LOCATION_CODE)) RATE_UOM,  
             TO_CHAR (allotment_order_date + rent_start_date,
                      'dd/mm/rrrr'
                     ) valid_upto,
             DECODE (rent_basis, 'W', 'Weekly', 'M', 'Monthly') rent_basis,
             caution_deposit_opbal advance_amt, rate,
             (SELECT MAX (reference_no)
                FROM gn_th_invoice
               WHERE ref_cfs_no = allotment_order_no) reference_no,
             (SELECT TO_CHAR (MAX (reference_dt),
                              'DD/MM/RRRR')
                FROM gn_th_invoice
               WHERE ref_cfs_no = allotment_order_no) reference_date,
             (SELECT MAX (bank_name)
                FROM gn_th_invoice
               WHERE ref_cfs_no = allotment_order_no) bank_name,
             (SELECT vessel_name || '  (' || vessel_no || ')'
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = a.vcn) vessel_name,
             (SELECT imp_exp
                FROM vs_calinv_car_rptvw
               WHERE vcn = a.vcn) imp_exp, CARGO_QTY_MT qty_mt,
             (SELECT descript
                FROM po_m_tabdet_pcs
               WHERE tabtype = 'WT' AND short_name = location_code)
                                                                  store_type,
--                (SELECT warehouse_desc
--                   FROM po_mh_store_position_tr
--                  WHERE warehouse_id = ground_location_code)
--             || ' - '
--             || 
             (SELECT warehouse_desc
                   FROM po_md_store_position_tr
                  WHERE position_id = a.position_id) plot_no,
             (select MSG_FILE_NAME from gn_th_invoice where REF_ASSESSMENT_NO=ALLOTMENT_ORDER_NO and rownum=1) instrument_no, 
             (select PAYMENT_REALISED_ON from gn_th_invoice where REF_ASSESSMENT_NO=ALLOTMENT_ORDER_NO and rownum=1)  instrument_date,
             (select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY='ro.penalty.percentage') penalty_pct,
             '' container_no,
             REMARKS,
             (SELECT vessel_no
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = a.vcn) vessel_no,
(SELECT vessel_name 
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = a.vcn) vessel_name
        FROM po_t_rent_req_tr a, po_mh_agent b
       WHERE allotment_order_no IS NOT NULL
         AND allotment_order_no = p_allotment_order_no
         AND a.party_code = b.party_cd;
END; 
/

