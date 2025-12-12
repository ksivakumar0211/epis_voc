CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CHPOE05_SB_PCS_VW145
(SB_NO, SB_DATE, EXPORTER_NAME, MARKS_NUMBERS, INVOICE_SERIAL_NUMBER, 
 ITEM_NO, ITC_HS, ITEM_DESCRIPTION, QUANTITY, UNIT_OF_MEASUREMENT, 
 FOB_VALUE)
AS 
(SELECT   b.SB_NO,
             TO_CHAR (b.SB_DATE, 'DD-MM-RRRR'),
             b.EXPORTER_NAME,
             b.MARKS_NUMBERS,
             a.INVOICE_SERIAL_NUMBER,
             a.ITEM_NO,
             a.ITC_HS,
             a.ITEM_DESCRIPTION,
             a.QUANTITY,
             (SELECT   UOM_DESC
                FROM   VS_M_UOM
               WHERE   UOM_CD = a.UNIT_OF_MEASUREMENT)
                UNIT_OF_MEASUREMENT,
             a.FOB_VALUE
      FROM   PO_TH_CHPOE05_SB_PCS b, PO_TD_CHPOE05_SB_PCS a
     WHERE   b.SB_NO NOT IN
                   (SELECT   b.SB_NO
                      FROM   PO_TH_CHPOE09_SHUT_OUT_PCS c
                     WHERE   b.SB_NO = c.SB_NO AND b.SB_DATE = c.SB_DATE)
             AND a.CHPOE05_DOCUMENT_NUMBER = b.CHPOE05_DOCUMENT_NUMBER
             AND a.CHPOE05_AMMEND_NUMBER = b.CHPOE05_AMMEND_NUMBER
             AND b.STATUS_FLAG = 'S'
             AND b.SB_CLOSURE = 'N') order by SB_NO desc
/



