CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_GATE_IN_TR_VW
(GATE_ID, GATE_IN_PERSON, PURPOSE_OF_VISIT, GATE_IN_TIME, OPERATION, 
 STATUS_FLAG, GATE_IN_DOCUMENT_NO)
AS 
SELECT   GATE_ID,
            GATE_IN_PERSON,
            PURPOSE_OF_VISIT,
            GATE_IN_TIME,
            (SELECT   MODE_OF_OPERATION
               FROM   CHLP_M_MODE_OF_OPERATION
              WHERE   MODE_OF_OPERATION_ID = a.OPERATION_CODE)
               OPERATION,
            DECODE (STATUS_FLAG,
                    'D',
                    'Draft',
                    'S',
                    'Submit')
               STATUS_FLAG,
            GATE_IN_DOCUMENT_NO
     FROM   PO_T_GATE_IN_TR A order by GATE_ID,GATE_IN_DOCUMENT_NO desc
/



