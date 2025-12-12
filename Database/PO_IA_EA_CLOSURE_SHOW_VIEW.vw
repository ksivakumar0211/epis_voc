CREATE OR REPLACE FORCE VIEW EPISVOC.PO_IA_EA_CLOSURE_SHOW_VIEW
(VCN, VESSEL_NO, VESSEL_NAME, ST_AGENT, ARRIVAL_DATE, 
 SAILED_DT, ZONE_ID)
AS 
SELECT   distinct CALINV_VCN VCN,
              a.VESSEL_NO,
              VESSEL_NAME,
              (SELECT   AGENT_NM
                 FROM   po_mh_agent
                WHERE   PARTY_CD = a.PARTY_CD)
                 ST_AGENT,
              ANC_DIRECT_BERTH_DT ARRIVAL_DATE,
               SAILED_DT,
               b.ZONE_ID
       FROM   VS_VSINFO_VW a,po_th_ia_ea b
      WHERE   a.CALINV_VCN=b.vcn
   ORDER BY    SAILED_DT DESC
/



