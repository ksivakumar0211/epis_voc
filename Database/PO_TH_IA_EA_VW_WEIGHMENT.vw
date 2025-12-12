CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_IA_EA_VW_WEIGHMENT
(VCN, IA_EA_NO, ITEM_NO, IA_EA_DATE, APPLICATION_TYPE, 
 AGENT_NAME, PARTY_CD, CARGO_CD, CARGO_DESC, CARGO_TYPE_DESC, 
 CARGO_TYPE_CD, QUANTITY_WEIGHT, QUANTITY_UOM, UOM_DESC, REF_CFS_NO, 
 REF_ASSESSMENT_DATE, ASSESSED_WEIGHT, QTY_ALREADY_WEIGHED, BALANCE_QTY)
AS 
SELECT   a.VCN,
            a.IA_EA_NO,
            i.ITEM_NO,
            a.APPLICATION_DATE IA_EA_DATE,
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
               UOM_DESC,
               ts.REF_CFS_NO,ts.REF_ASSESSMENT_DATE,
               ASSESS_QTY_IN_TON assessed_weight,
               nvl((select sum(QTY_TONNAGE) from PO_T_WEIGHMENT_TR
 where IA_EA_NO=a.IA_EA_NO),0) qty_already_weighed,
                QUANTITY_WEIGHT-nvl((select sum(QTY_TONNAGE) from PO_T_WEIGHMENT_TR
 where IA_EA_NO=a.IA_EA_NO),0) balance_qty
     FROM   PO_TH_IA_EA A, PO_TD_IA_EA_CONV_CARGO i,PO_TH_WEIGHMENT_ASSESS ts
    WHERE   a.IA_EA_NO = i.IA_EA_NO
    and ts.APPL_NO=a.IA_EA_NO
    and i.ITEM_NO=1
    and ts.REF_ASSESSMENT_DATE =(select max(REF_ASSESSMENT_DATE) from PO_TH_WEIGHMENT_ASSESS ts1 where ts1.APPL_NO=ts.APPL_NO)
     and QUANTITY_WEIGHT-nvl((select sum(QTY_TONNAGE) from PO_T_WEIGHMENT_TR
 where IA_EA_NO=a.IA_EA_NO),0)>0
     order by IA_EA_NO desc,ITEM_NO
/



