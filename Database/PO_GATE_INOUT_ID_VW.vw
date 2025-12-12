CREATE OR REPLACE FORCE VIEW EPISVOC.PO_GATE_INOUT_ID_VW
(GATE_OPERATION_DATE, SHIFT, SHIFT_NAME, GATE_ID, GATE_NAME, 
 GATE_SUPERVISOR, GATE_SENTRY, CLOSURE_FLG)
AS 
(SELECT   p.GATE_OPERATION_DATE,
             SHIFT,
             (SELECT   shift_name
                FROM   CHLP_M_SHIFT
               WHERE   SHIFT_ID = p.shift)
                shift_name,
             p.GATE_ID,
             t.DESCRIPT,
             p.GATE_SUPERVISOR,
             p.GATE_SENTRY,
             DECODE (p.CLOSURE_FLG,
                     'O',
                     'Open',
                     'C',
                     'Close')
                CLOSURE_FLG
      FROM   PO_T_GATE_OPERATION p, PO_M_TABDET_PCS t
     WHERE       p.CLOSURE_FLG = 'O'
             AND t.TABTYPE = 'GATE'
             AND p.GATE_ID = t.SHORT_NAME) ORDER BY GATE_OPERATION_DATE DESC,SHIFT,GATE_ID
/



