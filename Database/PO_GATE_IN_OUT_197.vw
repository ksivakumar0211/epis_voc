CREATE OR REPLACE FORCE VIEW EPISVOC.PO_GATE_IN_OUT_197
(DOCUMENT_NO, DOCUMENT_TYPE, PERSON_VEHICLE, VALID_FROM, VALID_TILL)
AS 
SELECT   DOCUMENT_NO,
              DOCUMENT_TYPE,
              PERSON_VEHICLE,
              VALID_FROM,
              VALID_TILL
       FROM   (SELECT   PERMIT_DOCUMENT_NUMBER DOCUMENT_NO,
                        'PERMIT' DOCUMENT_TYPE,
                        APPLICANT_NAME PERSON_VEHICLE,
                        VALID_FROM,
                        VALID_TILL
                 FROM   PO_TH_PERMIT_TR A
                WHERE   NVL(PERMIT_APPL_CLOSURE,'N') <> 'Y'
               UNION
               SELECT   LICENSE_DOCUMENT_NUMBER DOCUMENT_NO,
                        'LICENSE' DOCUMENT_TYPE,
                        APPLICANT_NAME PERSON_VEHICLE,
                        VALID_FROM,
                        VALID_TILL
                 FROM   PO_TH_LICENSE_TR A
                WHERE   NVL(LICENSE_CLOSURE,'N') <> 'Y'
               UNION
               SELECT   TOLL_DOCUMENT_NUMBER DOCUMENT_NO,
                        'TOLL' DOCUMENT_TYPE,
                        VEHICLE_NO PERSON_VEHICLE,
                        TOLL_DATE VALID_FROM,
                        TOLL_DATE VALID_TILL
                 FROM   PO_T_TOLL_TR A)
   ORDER BY   DOCUMENT_NO DESC
/



