CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CARGO_MOVE_VW
(VESSEL_NO, MOVEMENT_DATE, GATE_SHIFT, CARGO_MOVE_ID, IA_EA_NO, 
 CHA_AGENT_NAME, IN_OUT, NUMBER_OF_BAGS, CARGO, ADMISSION_QTY, 
 DELIVERY_QTY, LOC, CONSIGNEE, FILED_QTY)
AS 
(SELECT (select distinct y.VESSEL_NO from PO_TH_IA_EA y where y.IA_EA_NO=A.IA_EA_NO) as vessel_no,
    CASE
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
             CARGO_MOVE_ID,
             a.IA_EA_NO,
             (SELECT   AGENT_NM
                FROM   PO_MH_AGENT
               WHERE   PARTY_CD = B.PARTY_CD)
                AS CHA_agent_name,
             DECODE (IN_OUT_FLAG, 'I', 'Admission', 'Deleivery') AS in_out,
             NUMBER_OF_BAGS,
             (SELECT   CARGO_CD_desc
                FROM   vs_m_cargomst
               WHERE   CARGO_CD = CARGO)
                AS cargo,
             DECODE (IN_OUT_FLAG, 'I', qty) AS admission_qty,
             DECODE (IN_OUT_FLAG, 'O', qty) AS delivery_qty,
             DECODE (IN_OUT_FLAG,
                     'O', (SELECT   LOCATION_NAME
                             FROM   vs_mh_locmaster
                            WHERE   LOCATION_CD = FROM_LOCATION),
                     (SELECT   LOCATION_NAME
                        FROM   vs_mh_locmaster
                       WHERE   LOCATION_CD = TO_LOCATION))
                AS loc,
             (SELECT   AGENT_NM
                FROM   PO_MH_AGENT
               WHERE   PARTY_CD = B.CONSIGNEE)
                AS consignee,
             C.qty_tons AS filed_qty
      FROM   PO_T_CARGO_MOVEMENT_CR a,
             PO_TH_IA_EA b,
             PO_TD_IA_EA_CONV_CARGO c
     WHERE   A.IA_EA_NO = B.IA_EA_NO AND B.IA_EA_NO = C.IA_EA_NO)
/



