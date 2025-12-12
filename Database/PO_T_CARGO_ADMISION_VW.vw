CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_CARGO_ADMISION_VW
(CARGO_ADMISION_DOC_NO, ADMISSION_DATE, EA_APPL_NO, EA_DATE, ADMISSION_QTY, 
 UOM, UOM_DESC, SB_NO, SB_DT, STATUS_FLAG)
AS 
SELECT   CARGO_ADMISION_DOC_NO,
            TO_CHAR (a.ADMISSION_DATE, 'dd-mm-rrrr') ADMISSION_DATE,
            a.EA_APPL_NO,
            TO_CHAR (a.EA_DATE, 'dd-mm-rrrr') EA_DATE,
            a.ADMISSION_QTY,
            a.UOM,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   UOM_CD = UOM)
               UOM_DESC,
            SB_NO,
            TO_CHAR (SB_DT, 'dd-mm-rrrr') SB_DT,
            DECODE (STATUS_FLAG,
                    'S',
                    'Submit',
                    'D',
                    'Draft')
               STATUS_FLAG
     FROM   PO_T_CARGO_ADMISION_TR a
    WHERE   CLOSURE_FLAG = 'N' order by CREATED_ON desc,CARGO_ADMISION_DOC_NO
/



