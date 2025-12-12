CREATE OR REPLACE FORCE VIEW EPISVOC.PO_IGM_VCN_VW
(VCN, VESSEL_NO, VOYAGE_NUMBER, IMO_NUMBER, CALL_SIGN, 
 CALINF_DOCUMENT_NUMBER, COUNTRY_CODE, COUNTRY_NAME, AGENT_CODE, AGENT_NAME)
AS 
SELECT   a.CALINV_VCN VCN,
            c.VESSEL_NO,
            a.VOYAGE_NUMBER,
            a.IMO_NUMBER,
            a.CALL_SIGN,
            a.CALINF_DOCUMENT_NUMBER,
            NATIONALITY_OF_THE_VESSEL COUNTRY_CODE,
            (SELECT   COUNTRY_NAME
               FROM   VS_M_COUNTRY
              WHERE   COUNTRY_CD = NATIONALITY_OF_THE_VESSEL)
               COUNTRY_NAME,
            AGENT_CODE,
            (SELECT   agent_nm
               FROM   po_mh_agent
              WHERE   party_cd = AGENT_CODE)
               agent_name
     FROM   PO_T_CALINV_PCS a,
            VS_TH_VESPRO_VESSEL_DETAILS b,
            VS_T_VESSEL_NUMBER c
    WHERE       c.CALINV_VCN = a.CALINV_VCN
            AND a.IMO_NUMBER = b.IMO_NUMBER
            AND a.CALL_SIGN = b.CALL_SIGN
            AND a.status_flag = 'S' order by c.VESSEL_NO desc
/



