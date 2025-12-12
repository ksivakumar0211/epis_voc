CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_FREE_DAYS_VW156
(FREE_DAY_ID, CATEGORY, FREE_FRM_DT, FREE_TO_DT, REMARKS, 
 STATUS)
AS 
SELECT   FREE_DAY_ID,
            DECODE (FREE_DAY_CAT,
                    'P',
                    'Port Problem',
                    'S',
                    'Special')
               category,
            FREE_FRM_DT,
            FREE_TO_DT,
            remarks,
            DECODE (free_day_closure,
                    'Y',
                    'Enjoyed',
                    'N',
                    'Not Enjoyed')
               status
     FROM   PO_T_FREE_DAYS_TR
    WHERE   free_day_closure = 'N' order by CATEGORY
/



