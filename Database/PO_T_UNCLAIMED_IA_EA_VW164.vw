CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_UNCLAIMED_IA_EA_VW164
(IA_EA_NO, ITEM_NO, VCN, PARTY_NAME, CARGO_NAME, 
 QUANTITY_WEIGHT, UOM)
AS 
SELECT   b.IA_EA_NO,
            b.ITEM_NO,
            a.VCN,
            (SELECT   AGENT_NM
               FROM   po_mh_agent
              WHERE   PARTY_CD = a.PARTY_CD)
               party_name,
            (SELECT   cargo_cd_desc
               FROM   vs_m_cargomst
              WHERE   cargo_cd = b.CARGO_CD)
               cargo_name,
            b.QUANTITY_WEIGHT,
            (SELECT   uom_desc
               FROM   vs_m_uom
              WHERE   uom_cd = b.QUANTITY_UOM)
               uom
     FROM   PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b
    WHERE       a.IA_EA_NO = b.IA_EA_NO
            AND a.STATUS_FLAG = 'A'
            AND a.IA_EA_CLOSURE = 'N' order by IA_EA_NO desc,
   ITEM_NO
/



