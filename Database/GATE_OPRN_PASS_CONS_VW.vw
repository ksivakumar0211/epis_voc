CREATE OR REPLACE FORCE VIEW EPISVOC.GATE_OPRN_PASS_CONS_VW
(MOVEMENT_DATE, GATE_SHIFT, LOC, VESSEL_NO, IA_EA_NO, 
 IN_OUT_FLAG, CARGO_CD_DESC, QTY, UOM_DESC, CHIT_NO, 
 GATEPASS_NO, PASS_DATE, SHIFT_CODE, PASS_DESCRIPTION, AMOUNT, 
 ST_AMOUNT, TOT_AMOUNT, GL_CODE)
AS 
(SELECT   CASE
                WHEN TO_DATE (TO_CHAR (MOVEMENT_DATE, 'hh24:mi'), 'hh24:mi') BETWEEN TO_DATE (
                                                                                        '06:00',
                                                                                        'hh24:mi'
                                                                                     )
                                                                                 AND  TO_DATE (
                                                                                         '23:59',
                                                                                         'hh24:mi'
                                                                                      )
                THEN
                   TRUNC (MOVEMENT_DATE)
                ELSE
                   TRUNC (MOVEMENT_DATE - 1)
             END
                MOVEMENT_DATE,
             CASE
                WHEN TO_DATE (TO_CHAR (MOVEMENT_DATE, 'hh24:mi'), 'hh24:mi') BETWEEN TO_DATE (
                                                                                        '06:00',
                                                                                        'hh24:mi'
                                                                                     )
                                                                                 AND  TO_DATE (
                                                                                         '14:00',
                                                                                         'hh24:mi'
                                                                                      )
                THEN
                   1
                WHEN TO_DATE (TO_CHAR (MOVEMENT_DATE, 'hh24:mi'), 'hh24:mi') BETWEEN TO_DATE (
                                                                                        '14:01',
                                                                                        'hh24:mi'
                                                                                     )
                                                                                 AND  TO_DATE (
                                                                                         '22:00',
                                                                                         'hh24:mi'
                                                                                      )
                THEN
                   2
                WHEN TO_DATE (TO_CHAR (MOVEMENT_DATE, 'hh24:mi'), 'hh24:mi') BETWEEN TO_DATE (
                                                                                        '22:01',
                                                                                        'hh24:mi'
                                                                                     )
                                                                                 AND  TO_DATE (
                                                                                         '23:59',
                                                                                         'hh24:mi'
                                                                                      )
                THEN
                   3
                ELSE
                   3
             END
                gate_shift,
             CASE A.IN_OUT_FLAG
                WHEN 'I' THEN A.TO_LOCATION
                ELSE A.FROM_LOCATION
             END
                loc,
             A.VESSEL_NO,
             A.IA_EA_NO,
             A.IN_OUT_FLAG,
             (SELECT   CARGO_CD_desc
                FROM   vs_m_cargomst
               WHERE   CARGO_CD = A.CARGO)
                AS CARGO_CD_desc,
             A.QTY,
             (SELECT   UOM_desc
                FROM   vs_m_uom
               WHERE   UOM_CD = A.UOM)
                AS uom_desc,
             a.chit_no,
             b.GATEPASS_NO,
             TO_DATE (B.CFS_DATE, 'dd-mm-yyyy') pass_date,
             B.SHIFT_CODE,
             (SELECT   PASS_DESCRIPTION
                FROM   PO_M_GATE_PASS_SOR_CR
               WHERE   RATE_ID = B.PASSRATE_CODE)
                AS PASS_DESCRIPTION,
             B.AMOUNT,
             B.ST_AMOUNT,
             B.TOT_AMOUNT,
             C.GL_CODE
      FROM   PO_T_GATE_MOVEMENT_CR a,
             PO_T_GATEPASS_LICENSE_CR b,
             PO_M_GATE_PASS_SOR_CR c
     WHERE       a.VEHICLE_NO = b.VEHICLE_PVT_EQUIP
             AND MOVEMENT_DATE BETWEEN b.VALID_FROM AND b.VALID_TO
             AND B.PASSRATE_CODE = C.RATE_ID)
/



