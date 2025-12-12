CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_RENT_VAC_TR_VW94
(RENT_VAC_DOCUMENT_NO, RENT_VAC_AMEND_NO, APPLICATION_NO, APPLICATION_DATE, APPLICANT_NAME, 
 PARTY_NAME, ALLOTMENT_ORDER_DATE, STATUS_FLAG_DESC, ALLOTMENT_ORDER_NO, VACATION_ON, 
 VACATION_FLAG, STATUS_FLAG)
AS 
SELECT   a.RENT_VAC_DOCUMENT_NO,
            a.RENT_VAC_AMEND_NO,
            a.APPLICATION_NO,
            a.APPLICATION_DATE,
            a.APPLICANT_NAME,
            (SELECT   AGENT_NM
               FROM   PO_MH_AGENT
              WHERE   PARTY_CD = a.PARTY_CODE)
               PARTY_NAME,
               ALLOTMENT_ORDER_DATE, 
            DECODE (a.STATUS_FLAG,
                    'D',
                    'Draft',
                    'S',
                    'Submit',
                    'A',
                    'Approved',
                    'R',
                    'Rejected',
                    'T',
                    'Return')
               STATUS_FLAG_DESC,
            a.ALLOTMENT_ORDER_NO,VACATION_ON,
            a.VACATION_FLAG,
            a.STATUS_FLAG
     FROM   PO_T_RENT_VAC_TR a
    WHERE   a.VACATION_FLAG = 'N' order by RENT_VAC_DOCUMENT_NO desc
/



