CREATE OR REPLACE FORCE VIEW EPISVOC.LOGSHEET_137
(IMP_EXP_TRANS_FLG, LOG_SHEET_NO, CARGO_LOG_SRLNO)
AS 
SELECT   DECODE (IMP_EXP_TRANS_FLG,
                    'I',
                    'Import',
                    'E',
                    'Export',
                    'T',
                    'Transhipment')
               IMP_EXP_TRANS_FLG, h.LOG_SHEET_NO, CARGO_LOG_SRLNO
     FROM   PO_TH_LOGSHEET_TR h, PO_TD_LOGSHEET_CAR_TR d
    WHERE       h.LOG_SHEET_NO = d.LOG_SHEET_NO
            AND NVL(h.LOG_SHEET_ACTIVITY,'N') = 'Y'
            AND h.LOG_SHEET_CLOSER = 'N' order by h.LOG_SHEET_NO desc, CARGO_LOG_SRLNO
/



