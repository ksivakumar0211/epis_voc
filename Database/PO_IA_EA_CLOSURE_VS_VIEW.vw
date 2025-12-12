CREATE OR REPLACE FORCE VIEW EPISVOC.PO_IA_EA_CLOSURE_VS_VIEW
(VCN, VESSEL_NO, VESSEL_NAME, ST_AGENT, ANCHORAGE_DATE)
AS 
SELECT   distinct CALINV_VCN VCN,
              a.VESSEL_NO,
              VESSEL_NAME,
              (SELECT   AGENT_NM
                 FROM   po_mh_agent
                WHERE   PARTY_CD = a.PARTY_CD)
                 ST_AGENT,
              ANCHORAGE_DATE
       FROM   VS_VSINFO_ENDR_VW a,po_th_ia_ea b
      WHERE   a.CALINV_VCN=b.vcn
              and (a.VESSEL_NO,IA_EA_NO) NOT IN
               (SELECT   VESSEL_NO,IA_EA_NO 
               FROM PO_T_IA_EA_CLOSURE_CR 
               )
  -- and decode(substr(a.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')=nvl((select ZONE_ID from GN_ACTIVE_SESSION),
   --decode(substr(a.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1'))                   
   ORDER BY   ANCHORAGE_DATE DESC
/



