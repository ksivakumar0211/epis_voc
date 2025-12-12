CREATE OR REPLACE procedure EPISVOC.RPT_PO101_PROC
(
 P_RECORDSET          OUT     SYS_REFCURSOR,
 p_date    varchar2,
 p_shift_id varchar2,
 p_location_cd varchar2
)
is
--gate in register 
begin

OPEN P_RECORDSET FOR
select * from (
        select a.MOVEMENT_DATE t_date,  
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
             END MOVEMENT_DATE,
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
            shift_id,GATE_ID location_cd,
            (select MAN_LOC_CD from po_cargo_move_loc_vw where LOCATION_CD=TO_LOCATION  ) LOCATION,
            GATE_MOVE_ID admission_chit,
            IA_EA_NO,
            VEHICLE_NO,
            initcap((select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO)) CARGO,
            QTY,
            NUMBER_OF_BAGS
            from PO_T_GATE_MOVEMENT_CR a
where IN_OUT_FLAG='I'
) x
where 
  CASE
   WHEN TO_CHAR (t_date, 'AM') = 'AM'
   AND shift_id = 3
    THEN TRUNC (t_date - 1)
    ELSE TRUNC(t_date)
    END
   =TO_DATE (p_date, 'DD/MM/RRRR')
and shift_id=nvl(p_shift_id,shift_id)
and location_cd =p_location_cd
order by t_date;

end; 
/

