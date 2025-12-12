CREATE OR REPLACE FORCE VIEW EPISVOC.DC_VIEW_86
(DC_DOC_NUMBER, CARGO_CODE, DC_QTY, UOM, PARTY)
AS 
SELECT   DC_DOC_NUMBER,
            CARGO_CODE,
            DC_QTY,
            (SELECT   UOM_DESC
               FROM   VS_M_UOM
              WHERE   UOM_CD = a.UOM)
               UOM,
            (SELECT   AGENT_NM
               FROM   PO_MH_AGENT
              WHERE   PARTY_CD = a.PARTY_CODE)
               Party
     FROM   PO_T_DOCK_CHALLAN_TR a
    WHERE   DC_CLOUSER = 'N' order by DC_DOC_NUMBER desc
/



