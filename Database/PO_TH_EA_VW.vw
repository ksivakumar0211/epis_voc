CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_EA_VW
(ZONE_ID, IA_EA_NO, APPLICATION_TYPE, AGENT_NAME, PARTY_CD, 
 VCN, ITEM_NO, CARGO_CD, CARGO_CD_DESC, QUANTITY_UOM, 
 UOM_DESC, QUANTITY_WEIGHT, POL_FLAG, NO_OF_PACKAGES, VESSEL_NO, 
 QTY_TONS, FILED_QUANTITY, BALANCE_QUANTITY, ENTERED_QUANTITY, VESSEL_NAME, 
 HANDLED_QUANTITY, BALANCE_LOG_QUANTITY, MESSAGE_FIELD)
AS 
SELECT   a.zone_id,
              a.IA_EA_NO,
              DECODE (a.PURPOSE,
                      'E',
                      'Export',
                      'T','Transshipment'
                      )
                 Application_type,
              (SELECT   AGENT_NM
                 FROM   PO_MH_AGENT
                WHERE   PARTY_CD = a.PARTY_CD)
                 AGENT_NAME,
              a.PARTY_CD,
              vcn,
              i.ITEM_NO,
              CARGO_CD,
              (SELECT   CARGO_CD_DESC
                 FROM   VS_M_CARGOMST
                WHERE   CARGO_CD = i.CARGO_CD)
                 CARGO_CD_DESC,
              i.QUANTITY_UOM,
              (SELECT   UOM_DESC
                 FROM   vs_m_uom
                WHERE   UOM_CD = i.QUANTITY_UOM)
                 UOM_DESC,
              po_process_pkg.ROUNDPOINT5( (CASE
                                              WHEN NVL (i.QTY_TONS, 0) = 0
                                              THEN
                                                 i.QUANTITY_WEIGHT
                                              ELSE
                                                 i.QTY_TONS
                                           END))
                 QUANTITY_WEIGHT,
              (SELECT   CASE
                           WHEN UPPER (TRIM (CARGO_TYPE_DESC)) LIKE 'POL%'
                           THEN
                              'Y'
                           ELSE
                              'N'
                        END
                 FROM   VS_M_CARGOTYPE
                WHERE   CARGO_TYPE_CD = (SELECT   CARGO_TYPE_CD
                                           FROM   VS_M_CARGOMST
                                          WHERE   CARGO_CD = i.CARGO_CD))
                 POL_FLAG,
              NO_OF_PACKAGES,
              VESSEL_NO,
              QTY_TONS,
              QTY_TONS filed_quantity,
              QTY_TONS
              - NVL ( (SELECT   SUM (QTY)
                         FROM   PO_T_GATE_MOVEMENT_CR b
                        WHERE   b.IA_EA_NO = a.IA_EA_NO), 0)
                 balance_quantity,
              NVL ( (SELECT   SUM (QTY)
                       FROM   PO_T_GATE_MOVEMENT_CR b
                      WHERE   b.IA_EA_NO = a.IA_EA_NO), 0)
                 entered_quantity,
              (SELECT   VESSEL_NAME
                 FROM   VS_VSINFO_ENDR_VW
                WHERE   VESSEL_NO = a.VESSEL_NO)
                 VESSEL_NAME,
--              NVL ( (SELECT   SUM (QTY)
--                       FROM   PO_TD_LOGSHEET_CAR_TR b
--                      WHERE   b.IA_EA_NO = a.IA_EA_NO), 0)
                0 handled_quantity,
--              QTY_TONS
--              - NVL ( (SELECT   SUM (QTY)
--                         FROM   PO_TD_LOGSHEET_CAR_TR b
--                        WHERE   b.IA_EA_NO = a.IA_EA_NO), 0)
                0 balance_log_quantity,
                -- case when (select count(*) from gn_th_invoice where nvl(PAYMENT_REALISED_FLAG,'Y')='Y' and TYPE_OF_TRANSACTION='A' and ref_cfs_no=(select MAX(REF_CFS_NO) from PO_T_WHARFAGE_CHARGE_CR where APPL_NO=a.IA_EA_NO)) > 0 then null else 'Payment not Realized' end  message_field
                 NULL message_field
       FROM   PO_TH_IA_EA A, PO_TD_IA_EA_CONV_CARGO i
      WHERE   a.IA_EA_NO = i.IA_EA_NO AND status_flag IN ('A', 'S')
--              AND a.zone_id =
--                    NVL ( (  SELECT   ZONE_ID FROM GN_ACTIVE_SESSION), a.zone_id)
AND     a.IA_EA_NO NOT IN (SELECT APPL_NO FROM PO_TH_WHARF_ENDORSEMENT)
   ORDER BY   substr(IA_EA_NO,1,12),to_number(substr(IA_EA_NO,14,20)) , ITEM_NO
/



