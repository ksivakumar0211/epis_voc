CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_ASSESSMENT_APPL_NO_VW
(APPL_NAME, APPL_NO, APPL_TYPE, VCN, VESSEL_NO, 
 VESSEL_NAME, AGENT_CUSTOMER_ID, PARTY_NAME, ZONE_ID, ZONE_DESC, 
 ASSESS_QTY, ACTUAL_QTY, LOCATION_TYPE, APPLICATION_DATE, CARGO_DESC, 
 FILED_QUANTITY, QUANTITY_UOM, FREE_PERIOD, MESSAGE_FIELD)
AS 
SELECT   distinct 'IA_EA' APPL_NAME,
            h.IA_EA_NO APPL_NO,
            PURPOSE APPL_TYPE,
            h.VCN,
            h.VESSEL_NO,
--            (SELECT   VESSEL_NAME
--               FROM   PO_VESPRO_CALINV_VW
--              WHERE   CALINV_VCN = h.VCN)
--               VESSEL_NAME,
            (select vessel_name from vs_vsinfo_vw where CALINV_VCN=h.VCN) VESSEL_NAME,
            PARTY_CD AGENT_CUSTOMER_ID,
            (SELECT   AGENT_NM
               FROM   po_mh_agent
              WHERE   party_cd = h.party_cd)
               party_name,
            h.ZONE_ID,
            (SELECT   ZONE
               FROM   TC_SA_M_ZONE
              WHERE   ZONE_ID = h.ZONE_ID)
               zone_desc,FILED_QTY_MT assess_qty, ACTUAL_QTY_MT actual_qty,
               was.LOCATION_TYPE,APPLICATION_DATE,
               (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=d.CARGO_cd) CARGO_DESC,
               FILED_QUANTITY,
               (SELECT UOM_DESC FROM VS_M_UOM WHERE UOM_CD=D.QUANTITY_UOM) QUANTITY_UOM,
               PO_PROCESS_PKG.TRANSIT_FREE_PERIOD (H.APPLICATION_DATE ,D.CARGO_CD ,H.PURPOSE,h.ZONE_ID) FREE_PERIOD,
               case when (select count(*) from gn_th_invoice where nvl(PAYMENT_REALISED_FLAG,'Y')='Y' and TYPE_OF_TRANSACTION='A' and ref_cfs_no=(select MAX(REF_CFS_NO) from PO_T_WHARFAGE_CHARGE_CR where APPL_NO=h.IA_EA_NO)) > 0 then null else 'Payment not Realized' end  message_field
     FROM   PO_TH_IA_EA h,PO_TD_IA_EA_CONV_CARGO d,
            PO_TH_ASSESSMENT was,PO_T_IA_EA_CLOSURE_CR ia
    WHERE   h.STATUS_FLAG in ('A','S') 
            and h.IA_EA_NO=d.IA_EA_NO
            and d.ITEM_NO=1
            and h.IA_EA_NO = was.APPL_NO
            and ia.IA_EA_NO=h.IA_EA_NO
            --and h.zone_id in nvl((select zone_id from gn_active_session),h.zone_id)
            AND h.IA_EA_NO NOT IN (SELECT   IA_EA_NO
                                   FROM   PO_T_UNCLAIMED_CARGO
                                  WHERE   IA_EA_NO = h.IA_EA_NO)
ORDER BY h.VESSEL_NO,H.APPLICATION_DATE DESC
/



