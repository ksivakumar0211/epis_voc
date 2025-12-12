CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_RENT_REQ_TR_VW93
(RENT_REQ_DOCUMENT_NO, RENT_REQ_AMEND_NO, APPLICATION_NO, APPLICATION_DATE, APPLICANT_NAME, 
 PARTY_NAME, RENT_START_DATE, RENT_END_DATE, NO_OF_PERIODS, STATUS_FLAG)
AS 
SELECT   a.RENT_REQ_DOCUMENT_NO,
              a.RENT_REQ_AMEND_NO,
              a.APPLICATION_NO,
              a.APPLICATION_DATE,
              a.APPLICANT_NAME,
              (SELECT   AGENT_NM
                 FROM   PO_MH_AGENT
                WHERE   PARTY_Cd = a.PARTY_CODE)
                 PARTY_NAME,
              a.RENT_START_DATE,
              a.RENT_END_DATE,
              a.NO_OF_PERIODS,
              DECODE (a.STATUS_FLAG,
                      'D',
                      'Draft',
                      'S',
                      'Submit')
                 STATUS_FLAG
       FROM   PO_T_RENT_REQ_TR a
      WHERE   APPROVAL_REJECTION_FLAG = 'A'
   ORDER BY   RENT_REQ_DOCUMENT_NO
/



