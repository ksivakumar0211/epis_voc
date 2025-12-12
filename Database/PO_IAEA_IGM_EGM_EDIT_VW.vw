CREATE OR REPLACE FORCE VIEW EPISVOC.PO_IAEA_IGM_EGM_EDIT_VW
(CFS_NO, CFS_DATE, CONSIGNEE_EXPORTER_CODE, ORG_DES_PORT, IGM_NO, 
 IGM_DATE, SB_NO, SB_DATE, FOREIGN_COSTAL, SHIP_STORE_FLG, 
 ACTUAL_NO_OF_PACKAGES, IA_EA_NO, APPLICATION_TYPE, AGENT_NAME, PARTY_CD, 
 VCN, ITEM_NO, CARGO_CD, CARGO_CD_DESC, QUANTITY_UOM, 
 UOM_DESC, QUANTITY_WEIGHT, POL_FLAG, NO_OF_PACKAGES, VESSEL_NO, 
 VESSEL_NAME, LINE_NO, SUB_LINE_NO, FILED_QUANTITY, ACTUAL_QUANTITY, 
 FILED_QUANTITY_MT, ACTUAL_QUANTITY_MT, FILED_FOB_CIF, ACTUAL_FOB_CIF, ASSESS_AMT, 
 ASSESS_ST, ASSESS_TOTAL, ACTUAL_AMT, ACTUAL_ST, ACTUAL_TOTAL, 
 REFUND_AMT, REFUND_ST, REFUND_TOTAL, ENDORSEMENT_NO, REMARKS)
AS 
SELECT cfs_no, cfs_date, consignee_exporter_code, org_des_port, igm_no,
       igm_date, sb_no, sb_date, foreign_costal, ship_store_flg,
       actual_no_of_packages, ia_ea_no, application_type, agent_name,
       party_cd, vcn, item_no, cargo_cd, cargo_cd_desc, quantity_uom,
       uom_desc, quantity_weight, pol_flag, no_of_packages, vessel_no,
       vessel_name, line_no, sub_line_no, trim(filed_quantity) filed_quantity, trim(actual_quantity) actual_quantity,
       trim(filed_quantity_mt) filed_quantity_mt, trim(actual_quantity_mt) actual_quantity_mt, trim(filed_fob_cif) filed_fob_cif,
       trim(to_char(((actual_quantity_mt * filed_fob_cif) / filed_quantity_mt
       ),'9999999999.99')) actual_fob_cif,100 assess_amt, 13 assess_st, 113 assess_total,
       90 actual_amt, 10 actual_st, 100 actual_total,
       10.00 refund_amt, 3 refund_st, 13 refund_total,Endorsement_no,remarks
  FROM (SELECT   xx.cfs_no, xx.cfs_date, xx.consignee_exporter_code,
                 xx.org_des_port, xx.igm_no, xx.igm_date, xx.sb_no,
                 xx.sb_date, xx.foreign_costal, xx.ship_store_flg,
                 xx.actual_no_of_packages, a.ia_ea_no, xx.uom,
                 DECODE (a.purpose,
                         'I', 'Import',
                         'E', 'Export',
                         'T', 'Transhipment'
                        ) application_type,
                 (SELECT agent_nm
                    FROM po_mh_agent
                   WHERE party_cd = a.party_cd) agent_name, a.party_cd, vcn,
                 i.item_no, cargo_cd,
                 (SELECT cargo_cd_desc
                    FROM vs_m_cargomst
                   WHERE cargo_cd = i.cargo_cd) cargo_cd_desc, i.quantity_uom,
                 (SELECT uom_desc
                    FROM vs_m_uom
                   WHERE uom_cd = i.quantity_uom) uom_desc,
                 (CASE
                     WHEN NVL (i.qty_tons, 0) = 0
                        THEN i.quantity_weight
                     ELSE i.qty_tons
                  END
                 ) quantity_weight,
                 (SELECT CASE
                            WHEN UPPER (TRIM (cargo_type_desc)) LIKE
                                                              'POL%'
                               THEN 'Y'
                            ELSE 'N'
                         END
                    FROM vs_m_cargotype
                   WHERE cargo_type_cd =
                                      (SELECT cargo_type_cd
                                         FROM vs_m_cargomst
                                        WHERE cargo_cd = i.cargo_cd))
                                                                     pol_flag,
                 no_of_packages, vessel_no,
                 (SELECT vessel_name
                    FROM vs_vsinfo_endr_vw
                   WHERE vessel_no = a.vessel_no) vessel_name, line_no,
                 sub_line_no, 
                 to_char(i.quantity_weight,'9999999999.999') filed_quantity,
                to_char( CASE
                    WHEN a.purpose = 'I'
                       THEN NVL
                              ((SELECT SUM (qty)
                                  FROM po_td_logsheet_car_tr ld,
                                       po_th_logsheet_tr lh
                                 WHERE lh.log_sheet_no = ld.log_sheet_no
                                   AND log_sheet_activity = 'Y'
                                   AND ia_ea_no = i.ia_ea_no
                                   AND item_no = i.item_no),
                               i.quantity_weight
                              )
                    ELSE NVL ((SELECT SUM (qty)
                                 FROM po_t_gate_movement_cr b
                                WHERE b.ia_ea_no = a.ia_ea_no),
                              i.quantity_weight
                             )
                 END,'9999999999.999') actual_quantity,
                 to_char(i.qty_tons,'9999999999.999') filed_quantity_mt,
                 to_char(CASE
                    WHEN a.purpose = 'I'
                       THEN NVL
                              ((SELECT SUM (qty_mt)
                                  FROM po_td_logsheet_car_tr ld,
                                       po_th_logsheet_tr lh
                                 WHERE lh.log_sheet_no = ld.log_sheet_no
                                   AND log_sheet_activity = 'Y'
                                   AND ia_ea_no = i.ia_ea_no
                                   AND item_no = i.item_no),
                               i.qty_tons
                              )
                    ELSE NVL ((SELECT SUM (qty)
                                 FROM po_t_gate_movement_cr b
                                WHERE b.ia_ea_no = a.ia_ea_no), i.qty_tons)
                 END,'9999999999.999') actual_quantity_mt,
                 to_char(NVL (fob_cif, 0),'9999999999.99') filed_fob_cif, 0 actual_fob_cif,
                 (select max(REF_ENDORSEMENT_NO) from PO_TH_WHARF_ENDORSEMENT where APPL_NO=a.ia_ea_no) Endorsement_no,
                 (SELECT REMARKS FROM po_t_ia_ea_closure_cr where IA_EA_NO=a.IA_EA_NO) REMARKS
            FROM po_th_ia_ea a,
                 po_td_ia_ea_conv_cargo i,
                 (SELECT appl_no, ref_cfs_no cfs_no,
                         ref_assessment_date cfs_date,
                         (SELECT consign_name
                            FROM po_m_consignee_export
                           WHERE consignee_code = consignee_exporter_code)
                                                      consignee_exporter_code,
                         (SELECT port_nm
                            FROM vs_m_port
                           WHERE port_cd = org_des_port) org_des_port, igm_no,
                         igm_date, sb_no, sb_date,
                         DECODE (trade_type,
                                 'F', 'Foreign',
                                 'C', 'Coastal'
                                ) foreign_costal,
                         (SELECT cargo_cd_desc
                            FROM vs_m_cargomst
                           WHERE cargo_cd = cargo_code) cargo_code,
                         DECODE (ship_store_flg,
                                 'Y', 'Yes',
                                 'N', 'No'
                                ) ship_store_flg,
                         no_of_packages actual_no_of_packages, uom
                    FROM po_t_wharfage_charge_cr a1) xx
           WHERE xx.appl_no = i.ia_ea_no
             AND xx.appl_no IN (SELECT ia_ea_no
                                      FROM po_t_ia_ea_closure_cr)
             AND a.ia_ea_no = i.ia_ea_no
             AND status_flag IN ('S', 'A')
             AND item_no = 1
        ORDER BY ia_ea_no DESC, item_no)
/



