CREATE OR REPLACE FORCE VIEW EPISVOC.PO_M_GATE_PASS_SOR_CR_VW
(RATE_CODE, PASS_DESCRIPTION, PASS_PERIOD, PASS_PERIOD_DESC, PASS_HEAD_COUNT, 
 PASS_HEAD_COUNT_DESC, PASS_RATE, IN_OUT, IN_OUT_DESC, CATEGORY_CD, 
 CATEGORY_DESC)
AS 
SELECT   RATE_ID rate_code,
              PASS_DESCRIPTION,
              PASS_PERIOD,
              DECODE (PASS_PERIOD,
                      'D',
                      'Daily',
                      'A',
                      'Annual',
                      'E',
                      'Others',
                      'W',
                      'Weekly',
                      'M',
                      'Monthly',
                      'H',
                      'Half-Yearly')
                 PASS_PERIOD_DESC,
              PASS_HEAD_COUNT,
              DECODE (PASS_HEAD_COUNT,
                      'E',
                      'Each',
                      'P',
                      'Per Head')
                 PASS_HEAD_COUNT_DESC,
              PASS_RATE,
              IN_OUT,
              DECODE (IN_OUT,
                      'I',
                      'Inside',
                      'O',
                      'Outside',
                      'MI',
                      'Manual In',
                      'MO',
                      'Manual Out',
                      'OT',
                      'Others')
                 IN_OUT_DESC,
              CATEGORY_CD,
              DECODE (CATEGORY_CD,
                      'I',
                      'Individual',
                      'V',
                      'Vehicle',
                      'E',
                      'Equipment')
                 CATEGORY_DESC
       FROM   PO_M_GATE_PASS_SOR_CR
      /*WHERE   RATE_ID NOT IN
                    ('TPPOM',
                     'TPPIM',
                     'OVPM',
                     'IVPM',
                     'AVPOM',
                     'AVPIM',
                     'LPI1M',
                     'LPO1M',
                     'LPO2M',
                     'PPIM',
                     'PPOM',
                     'LVPOM')*/
   ORDER BY   RATE_ID
/



