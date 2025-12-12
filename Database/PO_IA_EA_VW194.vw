CREATE OR REPLACE FORCE VIEW EPISVOC.PO_IA_EA_VW194
(IA_EA_NO, VCN, PARTY_CD, PARTY, APPLICATION_DATE)
AS 
SELECT   a.IA_EA_NO,
            a.VCN,
            a.PARTY_CD,
            (SELECT   agent_nm
               FROM   po_mh_agent
              WHERE   party_cd = a.party_cd)
               party,
            a.APPLICATION_DATE
     FROM   PO_TH_IA_EA a
    WHERE   IA_EA_CLOSURE = 'N' ORDER BY IA_EA_NO DESC,VCN
/



