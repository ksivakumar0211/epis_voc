CREATE OR REPLACE FORCE VIEW EPISVOC.PO_M_PERMIT_TYPE_CATEGORY_VW
(PERMIT_TYPE_ID, PERMIT_TYPE_DESC, NO_OF_DAYS, PERMIT_AMT, CURRENCY_CD, 
 ACTIVE_FLAG)
AS 
SELECT   a.PERMIT_TYPE_ID,
            a.PERMIT_TYPE_DESC permit_category,
            a.NO_OF_DAYS,
            a.PERMIT_AMT,
            a.CURRENCY_CD,
            DECODE (a.ACTIVE_FLAG,
                    'Y',
                    'Yes',
                    'N',
                    'No')
               ACTIVE_FLAG
     FROM   PO_M_PERMIT_TYPE a order by permit_type_desc
/



