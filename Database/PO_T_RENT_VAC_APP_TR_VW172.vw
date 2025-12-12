CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_RENT_VAC_APP_TR_VW172
(RENT_VAC_DOCUMENT_NO, RENT_VAC_AMEND_NO, APPLICATION_NO, APPLICATION_DATE, APPLICANT_NAME, 
 PARTY_NAME, STATUS_FLAG_DESC, ALLOTMENT_ORDER_NO, VACATION_FLAG, STATUS_FLAG, 
 APPROVAL_REJECTION_FLAG_DESC, APPROVAL_REJECTION_FLAG, APPROVAL_REJECTION_DATE, APPROVAL_REJECTION_BY, PARTY_CODE, 
 VACATION_REASON, ROUTED_TO, FEEDBACK, ALLOTMENT_ORDER_DATE, VACATION_ORDER_NO, 
 VACATION_ON, RENT_REQ_DOCUMENT_NO, RENT_REQ_AMEND_NO, REJECTION_REASON)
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
            a.VACATION_FLAG,
            a.STATUS_FLAG,
            DECODE (a.APPROVAL_REJECTION_FLAG,
                    'A',
                    'Approved',
                    'R',
                    'Rejected',
                    'N',
                    'Pending')
               APPROVAL_REJECTION_FLAG_DESC,
            a.APPROVAL_REJECTION_FLAG,
            a.APPROVAL_REJECTION_DATE,
            a.APPROVAL_REJECTION_BY,
            PARTY_CODE,
            VACATION_REASON,
            ROUTED_TO,
            FEEDBACK,
            ALLOTMENT_ORDER_DATE,
            VACATION_ORDER_NO,
            VACATION_ON,
            RENT_REQ_DOCUMENT_NO,
            RENT_REQ_AMEND_NO,
            REJECTION_REASON
     FROM   PO_T_RENT_VAC_TR a
    WHERE   a.STATUS_FLAG IN ('S', 'A', 'R')
            AND NVL (VACATION_FLAG, 'N') <> 'Y' order by RENT_VAC_DOCUMENT_NO desc
/



