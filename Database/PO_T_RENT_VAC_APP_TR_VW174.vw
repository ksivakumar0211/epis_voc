CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_RENT_VAC_APP_TR_VW174
(RENT_VAC_DOCUMENT_NO, RENT_VAC_AMEND_NO, APPLICATION_NO, APPLICATION_DATE, APPLICANT_NAME, 
 PARTY_NAME, STATUS_FLAG_DESC, ALLOTMENT_ORDER_NO, VACATION_FLAG_DESC, VACATION_FLAG, 
 PARTY_CODE, VACATION_REASON, ROUTED_TO, FEEDBACK, ALLOTMENT_ORDER_DATE, 
 VACATION_ORDER_NO, VACATION_ON, RENT_REQ_DOCUMENT_NO, RENT_REQ_AMEND_NO, REJECTION_REASON, 
 STATUS_FLAG)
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
            DECODE (a.STATUS_FLAG,
                    'D',
                    'Draft',
                    'S',
                    'Submit',
                    'A',
                    'Approved',
                    'R',
                    'Rejected')
               STATUS_FLAG_DESC,
            a.ALLOTMENT_ORDER_NO,
            DECODE (a.VACATION_FLAG,
                    'Y',
                    'Yes',
                    'N',
                    'No')
               VACATION_FLAG_Desc,
            a.VACATION_FLAG,
            PARTY_CODE,
            VACATION_REASON,
            ROUTED_TO,
            FEEDBACK,
            ALLOTMENT_ORDER_DATE,
            VACATION_ORDER_NO,
            VACATION_ON,
            RENT_REQ_DOCUMENT_NO,
            RENT_REQ_AMEND_NO,
            REJECTION_REASON,
            a.STATUS_FLAG
     FROM   PO_T_RENT_VAC_TR a
    WHERE   a.STATUS_FLAG IN ('A') order by RENT_VAC_DOCUMENT_NO desc
/



