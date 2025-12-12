CREATE OR REPLACE FORCE VIEW EPISVOC.PO_M_PERMIT_RATE_VW
(RATE_CD, RATE_DESC, SERVICE_CD, PERMIT_CATEGORY, PERMIT_TYPE_ID, 
 RATE_AMT, CURRENCY_CD, ACTIVE_FLAG)
AS 
SELECT   A.RATE_CD,
            A.RATE_DESC,
            A.SERVICE_CD,
            A.PERMIT_CATEGORY,
            A.PERMIT_TYPE_ID,
            A.RATE_AMT,
            A.CURRENCY_CD,
            DECODE (a.ACTIVE_FLAG,
                    'Y',
                    'Yes',
                    'N',
                    'No')
               ACTIVE_FLAG
     FROM   PO_M_PERMIT_RATE A order by a.rate_desc
/



