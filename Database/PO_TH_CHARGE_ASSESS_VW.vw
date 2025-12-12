CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_CHARGE_ASSESS_VW
(PARTY_NAME, VCN, IA_EA_NO, IGM_NO, IGM_DATE, 
 LINE_NO, SUB_LINE_NO, SB_NUMBER, SB_DATE, ROTATION_NUMBER, 
 ROTATION_DATE, ASSESSED_AMOUNT)
AS 
SELECT   (SELECT   AGENT_NM
               FROM   po_mh_agent
              WHERE   PARTY_CD = a.PARTY_CODE)
               party_name,
            a.VCN,
            a.IA_EA_NO,
            a.IGM_NO,
            a.IGM_DATE,
            a.LINE_NO,
            a.SUB_LINE_NO,
            a.SB_NUMBER,
            a.SB_DATE,
            a.ROTATION_NUMBER,
            a.ROTATION_DATE,
            a.ASSESSED_AMOUNT
     FROM   PO_TH_CHARGE_ASSESS_TR a
    WHERE   ASSESS_CLOSURE = 'N' order by IA_EA_NO desc
/



