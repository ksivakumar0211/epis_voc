CREATE OR REPLACE FORCE VIEW EPISVOC.PO_VSINFO_VW
(VESSEL_NO, CALINV_VCN, VESSEL_NAME, PARTY_CD, IMO_NUMBER, 
 CALL_SIGN, VOYAGE_NUMBER, ACTUAL_TIME_IN, ACTUAL_TIME_OUT)
AS 
SELECT   DISTINCT C.VESSEL_NO,
                     C.CALINV_VCN,
                     A.VESSEL_NAME,
                     C.PARTY_CD,
                     a.IMO_NUMBER,
                     a.CALL_SIGN,
                     c.VOYAGE_NUMBER,
                     (SELECT   MIN (ACTUAL_TIME_IN)
                        FROM   VS_T_VESSEL_NUMBER c, VS_TD_BERTH_ACTUAL d
                       WHERE   d.VESSEL_NO = c.VESSEL_NO)
                        ACTUAL_TIME_IN,
                     (SELECT   MAX (ACTUAL_TIME_OUT)
                        FROM   VS_T_VESSEL_NUMBER c, VS_TD_BERTH_ACTUAL d
                       WHERE   d.VESSEL_NO = c.VESSEL_NO)
                        ACTUAL_TIME_OUT
     FROM   VS_TH_VESPRO_VESSEL_DETAILS A,
            VS_T_VESSEL_NUMBER C,
            PO_T_CALINV_PCS E
    WHERE   C.CALINV_VCN = E.CALINV_VCN 
    --AND decode(substr(c.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')=nvl((select ZONE_ID from GN_ACTIVE_SESSION),decode(substr(c.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1'))
    AND E.IMO_NUMBER = A.IMO_NUMBER order by VESSEL_NO desc
/



