CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_UNCLAIMED_LOG_VW165
(LOG_SHEET_NO, CARGO_LOG_SRLNO, LOGSHEET_DATE, VCN, SHIFT, 
 LOCATION_NAME, PURPOSE, CARGO_DESC, HAZARDOUS_FLG, CARGO_OF_OTH_PORT)
AS 
SELECT   a.LOG_SHEET_NO,
            b.CARGO_LOG_SRLNO,
            TO_CHAR (a.LOGSHEET_DATE, 'dd-mm-rrrr') LOGSHEET_DATE,
            a.VCN,
            a.SHIFT,
            (SELECT   LOCATION_NAME
               FROM   VS_MH_LOCMASTER
              WHERE   LOCATION_CD = a.LOCATION)
               LOCATION_NAME,
            DECODE (b.IMP_EXP_TRANS_FLG,
                    'I', 'IMPORT',
                    'EXPORT', 'T',
                    'TRANSSHIPMENT')
               PURPOSE,
            b.CARGO_DESC,
            b.HAZARDOUS_FLG,
            b.CARGO_OF_OTH_PORT
     FROM   PO_TH_LOGSHEET_TR a, PO_TD_LOGSHEET_CAR_TR b
    WHERE       a.LOG_SHEET_NO = b.LOG_SHEET_NO
            AND a.LOGSHEET_FINAL = 'N'
            AND a.LOG_SHEET_CLOSER = 'N' order by LOG_SHEET_NO desc,
   CARGO_LOG_SRLNO
/



