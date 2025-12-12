CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CASH_POSTING_FINANCE_VW
(APPL_TYPE, DOCUMENT_CATEGORY, APPL_DOCUMENT_NO, APPLICANT_NAME, FEE_AMT, 
 ST_AMT, EDU_CESS, H_EDU_CESS, TDS_AMT, TOTAL_AMOUNT, 
 APPL_CARD_NO)
AS 
SELECT   'P' APPL_TYPE,
            PERMIT_CATEGORY DOCUMENT_CATEGORY,
            PERMIT_DOCUMENT_NUMBER APPL_DOCUMENT_NO,
            APPLICANT_NAME APPLICANT_NAME,
            PERMIT_FEES FEE_AMT,
            PERMIT_FEES
            * ( (SELECT   pval
                   FROM   TC_GN_M_SYSTEMPARAMS
                  WHERE   pkey = 'eq.ass.onlyservicetax')
               / 100)
               ST_AMT,
            PERMIT_FEES
            * ( (SELECT   pval
                   FROM   TC_GN_M_SYSTEMPARAMS
                  WHERE   pkey = 'eq.ass.edu_cess_on_st')
               / 100)
               EDU_CESS,
            PERMIT_FEES
            * ( (SELECT   pval
                   FROM   TC_GN_M_SYSTEMPARAMS
                  WHERE   pkey = 'eq.ass.higher_edu_cess_on_st')
               / 100)
               H_EDU_CESS,
            PERMIT_FEES * .0225 TDS_AMT,
            (  PERMIT_FEES
             + PERMIT_FEES
               * ( (SELECT   pval
                      FROM   TC_GN_M_SYSTEMPARAMS
                     WHERE   pkey = 'eq.ass.onlyservicetax')
                  / 100)
             + PERMIT_FEES
               * ( (SELECT   pval
                      FROM   TC_GN_M_SYSTEMPARAMS
                     WHERE   pkey = 'eq.ass.edu_cess_on_st')
                  / 100)
             + PERMIT_FEES
               * ( (SELECT   pval
                      FROM   TC_GN_M_SYSTEMPARAMS
                     WHERE   pkey = 'eq.ass.higher_edu_cess_on_st')
                  / 100))
            - (PERMIT_FEES * .0225)
               TOTAL_AMOUNT,
            PERMIT_CARD_NUMBER APPL_CARD_NO
     FROM   PO_TH_PERMIT_TR
    WHERE   STATUS_FLAG IN ('S','A')
   UNION
   SELECT   'L' APPL_TYPE,
            LICENSE_CATEGORY DOCUMENT_CATEGORY,
            LICENSE_DOCUMENT_NUMBER APPL_DOCUMENT_NO,
            APPLICANT_NAME APPLICANT_NAME,
            LICENSE_FEES FEE_AMT,
            LICENSE_FEES
            * ( (SELECT   pval
                   FROM   TC_GN_M_SYSTEMPARAMS
                  WHERE   pkey = 'eq.ass.onlyservicetax')
               / 100)
               ST_AMT,
            LICENSE_FEES
            * ( (SELECT   pval
                   FROM   TC_GN_M_SYSTEMPARAMS
                  WHERE   pkey = 'eq.ass.edu_cess_on_st')
               / 100)
               EDU_CESS,
            LICENSE_FEES
            * ( (SELECT   pval
                   FROM   TC_GN_M_SYSTEMPARAMS
                  WHERE   pkey = 'eq.ass.higher_edu_cess_on_st')
               / 100)
               H_EDU_CESS,
            LICENSE_FEES * .0225 TDS_AMT,
            (  LICENSE_FEES
             + LICENSE_FEES
               * ( (SELECT   pval
                      FROM   TC_GN_M_SYSTEMPARAMS
                     WHERE   pkey = 'eq.ass.onlyservicetax')
                  / 100)
             + LICENSE_FEES
               * ( (SELECT   pval
                      FROM   TC_GN_M_SYSTEMPARAMS
                     WHERE   pkey = 'eq.ass.edu_cess_on_st')
                  / 100)
             + LICENSE_FEES
               * ( (SELECT   pval
                      FROM   TC_GN_M_SYSTEMPARAMS
                     WHERE   pkey = 'eq.ass.higher_edu_cess_on_st')
                  / 100))
            - (LICENSE_FEES * .0225)
               TOTAL_AMOUNT,
            LICENSE_CARD_NUMBER APPL_CARD_NO
     FROM   PO_TH_LICENSE_TR
    WHERE   STATUS_FLAG in ('S','A')
/



