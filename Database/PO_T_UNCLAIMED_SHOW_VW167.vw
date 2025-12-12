CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_UNCLAIMED_SHOW_VW167
(UNCLAIMED_ID, IA_EA_NO, ITEM_NO, LOGSHEET_ID, CARGO_LOG_SRLNO, 
 CARGO_ADMISION_DOC_NO, DC_DOC_NUMBER, UNCLAIMED_FROM, UNCLAIMED_UPTO, UNCLAIMED_ACTIVITY)
AS 
SELECT   UNCLAIMED_ID,
            IA_EA_NO,
            ITEM_NO,
            LOGSHEET_ID,
            CARGO_LOG_SRLNO,
            CARGO_ADMISION_DOC_NO,
            DC_DOC_NUMBER,
            TO_CHAR (UNCLAIMED_FROM, 'dd-mm-rrrr') UNCLAIMED_FROM,
            TO_CHAR (UNCLAIMED_UPTO, 'dd-mm-rrrr') UNCLAIMED_UPTO,
            DECODE (UNCLAIMED_activity,
                    'Y',
                    'Operated',
                    'N',
                    'Not Operated')
               UNCLAIMED_activity
     FROM   PO_T_UNCLAIMED_CARGO
    WHERE   UNCLAIMED_closure = 'N' order by UNCLAIMED_ID desc
/



