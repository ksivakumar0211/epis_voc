CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CARGO_LOGSHEET_SHOW_VW
(LOG_SHEET_NO, LOGSHEET_DATE, SHIFT, LOCATION, VCN, 
 VESSEL_NO)
AS 
SELECT   A.LOG_SHEET_NO,
            a.logsheet_date,
            (SELECT   SHIFT
               FROM   CHLP_M_SHIFT
              WHERE   SHIFT_ID = A.SHIFT)
               shift,
            (SELECT   POSITION_NAME
               FROM   VS_MD_LOC_POSITION
              WHERE   POSITION_CD = A.LOCATION)
               location,
            VCN,
            (SELECT   VESSEL_NAME
               FROM   PO_CALINV_VCN_VW
              WHERE   CALINV_VCN = A.VCN)
               VESSEL_NO
     FROM   PO_TH_LOGSHEET_TR a
    WHERE   LOG_SHEET_CLOSER = 'N' order by LOG_SHEET_NO desc
/



