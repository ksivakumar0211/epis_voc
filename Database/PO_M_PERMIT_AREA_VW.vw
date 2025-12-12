CREATE OR REPLACE FORCE VIEW EPISVOC.PO_M_PERMIT_AREA_VW
(PERMIT_AREA_ID, PERMIT_AREA, ZONE, LOCATION, ACTIVE_FLAG)
AS 
SELECT   A.PERMIT_AREA_ID,
            A.PERMIT_AREA,
            (SELECT   zone
               FROM   TC_SA_M_ZONE
              WHERE   ZONE_ID = A.ZONE_ID)
               ZONE,
            (SELECT   LOCATION_NAME
               FROM   VS_MH_LOCMASTER
              WHERE   LOCATION_CD = A.LOCATION_ID)
               LOCATION,
            DECODE (A.ACTIVE_FLAG,
                    'Y',
                    'Yes',
                    'N',
                    'No')
               ACTIVE_FLAG
     FROM   PO_M_PERMIT_AREA A order by PERMIT_AREA
/



