CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_LICENSE_TR_1VW
(APPLICATION_NUMBER, APPLICATION_DATE, APPLICANT_NAME, LICENSE_CATEGORY, LICENSE_TYPE, 
 OPERATION, LICENSE_AREA_ID, VALID_FROM, VALID_TILL, STATUS_FLAG, 
 LICENSE_DOCUMENT_NUMBER, LICENSE_AMENDMENT_NUMBER, PARTY, APPROVAL_REJECTION_FLAG)
AS 
SELECT   APPLICATION_NUMBER,
            APPLICATION_DATE,
            APPLICANT_NAME,
            (SELECT   DESCRIPT
               FROM   PO_M_TABDET_PCS
              WHERE   TABTYPE = 'LC' AND FIELD_CODE = a.LICENSE_CATEGORY)
               LICENSE_CATEGORY,
            (SELECT   PERMIT_TYPE_DESC
               FROM   PO_M_PERMIT_TYPE
              WHERE   PERMIT_TYPE_ID = a.LICENSE_TYPE_ID)
               LICENSE_TYPE,
            (SELECT   MODE_OF_OPERATION
               FROM   CHLP_M_MODE_OF_OPERATION
              WHERE   MODE_OF_OPERATION_ID = a.OPERATION_CODE)
               OPERATION,
            (SELECT   PERMIT_AREA
               FROM   PO_M_PERMIT_AREA
              WHERE   PERMIT_AREA_ID = a.LICENSE_AREA_ID)
               LICENSE_AREA_ID,
            VALID_FROM,
            VALID_TILL,
            DECODE (STATUS_FLAG,
                    'D',
                    'Draft',
                    'S',
                    'Submit')
               STATUS_FLAG,
            LICENSE_DOCUMENT_NUMBER,
            LICENSE_AMENDMENT_NUMBER,
            (SELECT   AGENT_NM
               FROM   po_mh_agent
              WHERE   PARTY_CD = a.PARTY_CODE)
               PARTY,
            DECODE (APPROVAL_REJECTION_FLAG,
                    'A', 'Approved',
                    'R', 'Rejected',
                    'Pending')
               APPROVAL_REJECTION_FLAG
     FROM   PO_TH_LICENSE_TR a
    WHERE   STATUS_FLAG = 'S' order by LICENSE_DOCUMENT_NUMBER desc
/



