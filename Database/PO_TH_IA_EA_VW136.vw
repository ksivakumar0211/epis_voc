CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_IA_EA_VW136
(IA_EA_NO, IA_EA_DATE, ITEM_NO, APPLICATION_TYPE, AGENT_NAME, 
 PARTY_CD, CARGO_CD, DESCRIPTION_OF_GOODS, CARGO_TYPE_DESC, CARGO_TYPE_CD)
AS 
SELECT   a.IA_EA_NO,
            TO_CHAR (a.APPLICATION_DATE, 'DD-MM-RRRR') IA_EA_DATE,
            i.ITEM_NO,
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
            (SELECT   a.CARGO_CD_DESC
               FROM   VS_M_CARGOMST a
              WHERE   a.CARGO_CD = i.CARGO_CD)
               DESCRIPTION_OF_GOODS,
            (SELECT   CARGO_TYPE_DESC
               FROM   VS_M_CARGOMST a, VS_M_CARGOTYPE b
              WHERE   a.CARGO_TYPE_CD = b.CARGO_TYPE_CD
                      AND i.CARGO_CD = a.CARGO_CD)
               CARGO_TYPE_DESC,
            (SELECT   a.CARGO_TYPE_CD
               FROM   VS_M_CARGOMST a, VS_M_CARGOTYPE b
              WHERE   a.CARGO_TYPE_CD = b.CARGO_TYPE_CD
                      AND i.CARGO_CD = a.CARGO_CD)
               CARGO_TYPE_CD
     FROM   PO_TH_IA_EA A, PO_TD_IA_EA_CONV_CARGO i
    WHERE   a.IA_EA_NO = i.IA_EA_NO order by IA_EA_NO desc,
   ITEM_NO
/



