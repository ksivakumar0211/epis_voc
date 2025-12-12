CREATE OR REPLACE FORCE VIEW EPISVOC.PO_IA_EA_DEMAND_VW
(IA_EA_NO, VESSEL_NO, VESSEL_NAME, PARTY_CD, PARTY, 
 APPLICATION_DATE, ALLOTMENT_ORDER_NO, CARGO_DESC, FILED_QUANTITY, QUANTITY_UOM, 
 FREE_PERIOD)
AS 
SELECT   a.IA_EA_NO,
              (SELECT   VESSEL_NO
                 FROM   VS_VSINFO_ENDR_VW
                WHERE   CALINV_VCN = a.VCN)
                 VESSEL_NO,
              (SELECT   VESSEL_NAME
                 FROM   VS_VSINFO_ENDR_VW
                WHERE   CALINV_VCN = a.VCN)
                 VESSEL_NAME,
              a.PARTY_CD,
              (SELECT   agent_nm
                 FROM   po_mh_agent
                WHERE   party_cd = a.party_cd)
                 party,
              a.APPLICATION_DATE,
              nvl((SELECT   MAX (STORE_ORDER_ID)
                 FROM   po_t_store_order
                WHERE   IA_EA_NO = a.IA_EA_NO),A.IA_EA_NO)
                 Allotment_order_no,
                 (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=d.CARGO_cd) CARGO_DESC,
               QUANTITY_WEIGHT FILED_QUANTITY,
               (SELECT UOM_DESC FROM VS_M_UOM WHERE UOM_CD=QUANTITY_UOM) QUANTITY_UOM,
               PO_PROCESS_PKG.TRANSIT_FREE_PERIOD (A.APPLICATION_DATE ,D.CARGO_CD ,A.PURPOSE,A.ZONE_ID) FREE_PERIOD
       FROM   PO_TH_IA_EA a,PO_TD_IA_EA_CONV_CARGO d
      WHERE   STATUS_FLAG IN('A','S')
      and A.IA_EA_NO=d.IA_EA_NO
            and d.ITEM_NO=1
             -- AND (SELECT   MAX (STORE_ORDER_ID)
               --      FROM   po_t_store_order
                 --   WHERE   IA_EA_NO = a.IA_EA_NO) IS NOT NULL
              --AND a.zone_id =
              --      NVL ( (  SELECT   ZONE_ID FROM GN_ACTIVE_SESSION), a.zone_id)
   ORDER BY  (SELECT   VESSEL_NO
                 FROM   VS_VSINFO_ENDR_VW
                WHERE   CALINV_VCN = a.VCN), APPLICATION_DATE DESC
/



