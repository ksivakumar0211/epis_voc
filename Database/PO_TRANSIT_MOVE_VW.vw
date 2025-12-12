CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TRANSIT_MOVE_VW
(MOVEMENT_DATE, GATE_SHIFT, TRANSIT_MOVE_ID, IA_EA_NO, CHA_AGENT_NAME, 
 IN_OUT, NUMBER_OF_BAGS, CARGO, ADMISSION_QTY, DELIVERY_QTY, 
 LOC, CONSIGNEE, FILED_QTY, IMPORT_CARGO_COMMENCE_DATE, IMP_COMP_DATE, 
 EXPORT_CARGO_COMMENCE_DATE, EXP_COMP_DATE, PENALTY, TOTAL_DEMAND_RAISED)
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
             TRANSIT_MOVE_ID,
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
             C.qty_tons AS filed_qty,D.IMPORT_CARGO_COMMENCE_DATE,D.IMP_COMP_DATE,
             D.EXPORT_CARGO_COMMENCE_DATE,D.EXP_COMP_DATE,(select sum(e.PENALITY_AMT) from PO_DEMAND_NOTE_DATA e, PO_T_STORE_ORDER f 
             where E.ALLOTMENT_ORDER_NO=F.STORE_ORDER_ID and F.IA_EA_NO=B.IA_EA_NO ) as penalty,
             (select sum(GRAND_TOTAL_AMT) from PO_DEMAND_NOTE_DATA e, PO_T_STORE_ORDER f 
             where E.ALLOTMENT_ORDER_NO=F.STORE_ORDER_ID and F.IA_EA_NO=B.IA_EA_NO) as total_demand_raised
                          FROM   PO_T_TRANSIT_MOVEMENT_CR a,
             PO_TH_IA_EA b,
             PO_TD_IA_EA_CONV_CARGO c,
             PO_T_VESSEL_COMPLITION_CR d 
     WHERE   A.IA_EA_NO(+) = B.IA_EA_NO AND B.IA_EA_NO = C.IA_EA_NO
      and B.VESSEL_NO=D.VESSEL_NO 
     )
/



