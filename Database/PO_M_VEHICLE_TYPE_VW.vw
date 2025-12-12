CREATE OR REPLACE FORCE VIEW EPISVOC.PO_M_VEHICLE_TYPE_VW
(VEH_TYPE_ID, VEH_TYPE, CARRYING_CAPACITY, UOM_CD, TOLL_AMT, 
 CURRENCY_CD, ACTIVE_FLAG, MONTHLY_TOLL_AMT)
AS 
SELECT   a.VEH_TYPE_ID,
            a.VEH_TYPE, a.CARRYING_CAPACITY,  a.UOM_CD,            a.TOLL_AMT,
            A.CURRENCY_CD,
            DECODE (a.ACTIVE_FLAG,
                    'Y',
                    'Yes',
                    'N',
                    'No')
               ACTIVE_FLAG,
            A.MONTHLY_TOLL_AMT
     FROM   PO_M_VEHICLE_TYPE a order by VEH_TYPE
/



