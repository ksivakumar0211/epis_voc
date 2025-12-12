CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_IA_EA_VW_DAM
(VCN, IA_EA_NO, ITEM_NO, IA_EA_DATE, IGM_NO, 
 IGM_DATE, LINE_NO, SUB_LINE_NO, SB_NO, SB_DATE, 
 HAZARDIOUS_CARGO, TRADE_TYPE, CARGO_CATEGORY, NO_OF_PACKAGES, PACKAGE_CD, 
 APPLICATION_TYPE, AGENT_NAME, PARTY_CD, CARGO_CD, CARGO_DESC, 
 CARGO_TYPE_DESC, CARGO_TYPE_CD, QUANTITY_WEIGHT, QUANTITY_UOM, UOM_DESC)
AS 
SELECT   a.VCN,
            a.IA_EA_NO,
            i.ITEM_NO,
            a.APPLICATION_DATE IA_EA_DATE,
            IGM_NO,
            IGM_DATE,
            LINE_NO,
            SUB_LINE_NO,
            SB_NO,
            SB_DATE,
            HAZARDIOUS_CARGO,
            TRADE_TYPE,
            CARGO_CATEGORY,
            NO_OF_PACKAGES,
            PACKAGE_CD,
            DECODE (a.PURPOSE,
                    'I',
                    'Import',
                    'E',
                    'Export',
                    'T',
                    'Transhipment')
               Application_type,
            (SELECT   AGENT_NM
               FROM   PO_MH_AGENT
              WHERE   PARTY_CD = a.PARTY_CD)
               AGENT_NAME,
            a.PARTY_CD,
            i.CARGO_CD,
            (SELECT   CARGO_CD_DESC
               FROM   VS_M_CARGOMST
              WHERE   CARGO_CD = i.CARGO_CD)
               CARGO_DESC,
            (SELECT   CARGO_TYPE_DESC
               FROM   VS_M_CARGOMST a, VS_M_CARGOTYPE b
              WHERE   a.CARGO_TYPE_CD = b.CARGO_TYPE_CD
                      AND i.CARGO_CD = a.CARGO_CD)
               CARGO_TYPE_DESC,
            (SELECT   a.CARGO_TYPE_CD
               FROM   VS_M_CARGOMST a, VS_M_CARGOTYPE b
              WHERE   a.CARGO_TYPE_CD = b.CARGO_TYPE_CD
                      AND i.CARGO_CD = a.CARGO_CD)
               CARGO_TYPE_CD,
            QUANTITY_WEIGHT,
            QUANTITY_UOM,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   UOM_CD = QUANTITY_UOM)
               UOM_DESC
     FROM   PO_TH_IA_EA A, PO_TD_IA_EA_CONV_CARGO i
    WHERE   a.IA_EA_NO = i.IA_EA_NO order by IA_EA_NO desc,
   ITEM_NO
/



