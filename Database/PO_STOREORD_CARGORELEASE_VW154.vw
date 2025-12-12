CREATE OR REPLACE FORCE VIEW EPISVOC.PO_STOREORD_CARGORELEASE_VW154
(STORE_ORDER_ID, VCN, PARTY_CD, I_E_T_FLAG, IA_EA_NO, 
 ITEM_NO, CARGO_CD, QUANTITY, UOM, ALLOC_FROM_DATE, 
 ALLOC_TO_DATE, IGM_NO, IGM_DATE, LINE_NO, SUB_LINE_NO, 
 SB_NO, SB_DATE, APPLICATION_DATE, PARTY_NAME, CARGO_CD_DESC, 
 UOM_DESC, BE_NO, BE_QTY)
AS 
SELECT   STORE_ORDER_ID,
            s.VCN,
            s.PARTY_CD,
            DECODE (s.I_E_T_FLAG,
                    'I',
                    'Import',
                    'E',
                    'Export',
                    'T',
                    'Transshipment')
               I_E_T_FLAG,
            s.IA_EA_NO,
            s.ITEM_NO,
            s.CARGO_CD,
            QUANTITY,
            UOM,
            ALLOC_FROM_DATE,
            ALLOC_TO_DATE,
            IGM_NO,
            IGM_DATE,
            LINE_NO,
            SUB_LINE_NO,
            SB_NO,
            SB_DATE,
            APPLICATION_DATE,
            (SELECT   AGENT_NM
               FROM   po_mh_agent
              WHERE   party_cd = a.PARTY_CD)
               party_name,
            (SELECT   CARGO_CD_DESC
               FROM   vs_m_cargomst
              WHERE   cargo_cd = s.cargo_cd)
               CARGO_CD_DESC,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   UOM_CD = i.QUANTITY_UOM)
               UOM_DESC,
               (select a.CHPOI09_DOCUMENT_NUMBER from PO_TH_CHPOI09_BE_SUB_PCS a
where a.IGM_NO=i.IGM_NO
and to_date(a.IGM_DATE,'dd/mm/rrrr')=to_date(i.IGM_DATE,'dd/mm/rrrr')
and a.LINE_NO=i.LINE_NO
and a.SUB_LINE_NO=i.SUB_LINE_NO) BE_NO,
(select GROSS_WEIGHT from PO_TH_CHPOI09_BE_SUB_PCS a
where a.IGM_NO=i.IGM_NO
and to_date(a.IGM_DATE,'dd/mm/rrrr')=to_date(i.IGM_DATE,'dd/mm/rrrr')
and a.LINE_NO=i.LINE_NO
and a.SUB_LINE_NO=i.SUB_LINE_NO) BE_QTY
     FROM   PO_T_STORE_ORDER S, PO_TH_IA_EA A, PO_TD_IA_EA_CONV_CARGO i
    WHERE       a.IA_EA_NO = i.IA_EA_NO
            AND s.IA_EA_NO = a.IA_EA_NO
            AND s.ITEM_NO = i.ITEM_NO
            AND STORE_ORDER_CLOSER = 'N' order by STORE_ORDER_ID desc
/



