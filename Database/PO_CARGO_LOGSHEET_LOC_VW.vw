CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CARGO_LOGSHEET_LOC_VW
(LOC_CD, BERTH, CALINV_VCN)
AS 
SELECT   DISTINCT LOC_CD, BERTH, CALINV_VCN
     FROM   (SELECT   LOC_CD_FROM LOC_CD,
                      (SELECT   LOCATION_NAME
                         FROM   VS_MH_LOCMASTER
                        WHERE   LOCATION_CD = LOC_CD_FROM)
                         BERTH,
                      h.CALINV_VCN
               FROM   VS_TH_BERTH_ACTUAL h, VS_TD_BERTH_ACTUAL d
              WHERE   h.VESSEL_NO = d.VESSEL_NO
             UNION
             SELECT   LOC_CD_TO LOC_CD, (SELECT   LOCATION_NAME
                                           FROM   VS_MH_LOCMASTER
                                          WHERE   LOCATION_CD = LOC_CD_FROM)
                                           BERTH, h.CALINV_VCN
               FROM   VS_TH_BERTH_ACTUAL h, VS_TD_BERTH_ACTUAL d
              WHERE   h.VESSEL_NO = d.VESSEL_NO) order by CALINV_VCN desc,BERTH
/



