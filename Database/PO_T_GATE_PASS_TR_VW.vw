CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_GATE_PASS_TR_VW
(GATE_PASS_HOLDER, GATE_PASS_CATEGORY, GATE_PASS_TYPE, OPERATION, GATE_PASS_AREA, 
 GATE_NO, VALID_FROM, VALID_TILL, STATUS_FLAG, GATE_PASS_DOCUMENT_NUMBER)
AS 
SELECT   a.GATE_PASS_HOLDER,
            (SELECT   DESCRIPT
               FROM   PO_M_TABDET_PCS
              WHERE   TABTYPE = 'GP' AND FIELD_CODE = a.GATE_PASS_CATEGORY)
               GATE_PASS_CATEGORY,
            (SELECT   PERMIT_TYPE_DESC
               FROM   PO_M_PERMIT_TYPE
              WHERE   PERMIT_TYPE_ID = a.GATE_PASS_TYPE_ID)
               GATE_PASS_TYPE,
            (SELECT   MODE_OF_OPERATION
               FROM   CHLP_M_MODE_OF_OPERATION
              WHERE   MODE_OF_OPERATION_ID = a.OPERATION_CODE)
               OPERATION,
            (SELECT   PERMIT_AREA
               FROM   PO_M_PERMIT_AREA
              WHERE   PERMIT_AREA_ID = a.GATE_PASS_AREA_ID)
               GATE_PASS_AREA,
            a.GATE_NO,
            a.VALID_FROM,
            a.VALID_TILL,
            DECODE (STATUS_FLAG,
                    'D',
                    'Draft',
                    'S',
                    'Submit')
               STATUS_FLAG,
            GATE_PASS_DOCUMENT_NUMBER
     FROM   PO_T_GATE_PASS_TR a order by GATE_PASS_DOCUMENT_NUMBER
/



