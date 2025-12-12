CREATE OR REPLACE FORCE VIEW EPISVOC.VS_MOVE_ACTUAL_VW
(MOVEMENT_TYPE, VESSEL_NO, BERTH_TO, IN_TIME, BERTH_OUT_TIME, 
 DURATION_IN_HOUR, BERTH_TYPE)
AS 
SELECT   DECODE (a.movement_type,
                   'I',
                   'Inward',
                   'S',
                   'Shifting',
                   'O',
                   'Outward')
              AS movement_type,
           a.vessel_no,
           CASE
              WHEN LEAD (
                      a.actual_time_out,
                      1
                   )
                      OVER (PARTITION BY a.vessel_no
                            ORDER BY a.vessel_no, a.shifting_sl_no) IS NULL
                   AND a.movement_type = 'O'
              THEN
                 (SELECT   man_loc_cd
                    FROM   vs_mh_locmaster
                   WHERE   location_cd = a.loc_cd_from)
              ELSE
                 (SELECT   man_loc_cd
                    FROM   vs_mh_locmaster
                   WHERE   location_cd = a.loc_cd_to)
           END
              AS berth_to,
           TO_CHAR (
              CASE
                 WHEN LEAD (
                         a.actual_time_out,
                         1
                      )
                         OVER (PARTITION BY a.vessel_no
                               ORDER BY a.vessel_no, a.shifting_sl_no) IS NULL
                      AND a.movement_type = 'O'
                 THEN
                    a.actual_time_out
                 ELSE
                    a.actual_time_in
              END,
              'dd-mm-rrrr HH24:MI'
           )
              in_time,
           TO_CHAR (
              LEAD (
                 a.actual_time_out,
                 1
              )
                 OVER (PARTITION BY a.vessel_no
                       ORDER BY a.vessel_no, a.shifting_sl_no),
              'dd-mm-rrrr HH24:MI'
           )
              berth_out_time,
           CEIL( (LEAD (
                     a.actual_time_out,
                     1
                  )
                     OVER (PARTITION BY a.vessel_no
                           ORDER BY a.vessel_no, a.shifting_sl_no)
                  - a.actual_time_in)
                * 24)
              duration_in_hour,
           DECODE (a.berth_type_flag,
                   'N',
                   'Normal',
                   'P',
                   'Priority',
                   'O',
                   'Ousting Priority')
              berth_type
    FROM   vs_th_berth_actual c, vs_td_berth_actual a
   WHERE   a.vessel_no = c.vessel_no
ORDER BY   a.vessel_no, a.shifting_sl_no
/



