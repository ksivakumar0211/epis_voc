CREATE OR REPLACE FORCE VIEW EPISVOC.VS_BERTH_WISE_VSL_MOV_VW
(MOVEMENT_TYPE, VESSEL_NO, BERTH_TO, IN_TIME, BERTH_OUT_TIME, 
 DURATION_IN_HOUR, BERTH_TYPE)
AS 
SELECT   DECODE (a.movement_type,
                 'I', 'Inward',
                 'S', 'Shifting',
                 'O', 'Outward'
                ) AS movement_type,
         a.vessel_no,
         CASE
            WHEN LEAD (b.start_dt, 1) OVER (PARTITION BY a.vessel_no ORDER BY a.vessel_no,
                 a.shifting_sl_no) IS NULL
            AND a.movement_type = 'O'
               THEN (SELECT man_loc_cd
                       FROM vs_mh_locmaster
                      WHERE location_cd = b.from_location_cd)
            ELSE (SELECT man_loc_cd
                    FROM vs_mh_locmaster
                   WHERE location_cd = b.to_location_cd)
         END AS berth_to,
         TO_CHAR
            (CASE
                WHEN LEAD (b.start_dt, 1) OVER (PARTITION BY a.vessel_no ORDER BY a.vessel_no,
                     a.shifting_sl_no) IS NULL
                AND a.movement_type = 'O'
                   THEN b.start_dt
                ELSE b.end_date
             END,
             'dd-mm-rrrr HH24:MI'
            ) in_time,
         TO_CHAR
            (LEAD (b.start_dt, 1) OVER (PARTITION BY a.vessel_no ORDER BY a.vessel_no,
              a.shifting_sl_no),
             'dd-mm-rrrr HH24:MI'
            ) berth_out_time,
         CEIL
            (  (  LEAD (b.start_dt, 1) OVER (PARTITION BY a.vessel_no ORDER BY a.vessel_no,
                   a.shifting_sl_no)
                - b.end_date
               )
             * 24
            ) duration_in_hour,
            decode(a.berth_type_flag,'N','Normal','P','Priority','O','Ousting Priority') berth_type
    FROM vs_th_berth_actual c,
         vs_td_berth_actual a,
         TABLE
            (vs_endr_data_gen_pkg.vs_fetch_certf_data_fn
                                              (CURSOR (SELECT movement_type,
                                                              vessel_no,
                                                              shifting_sl_no
                                                         FROM vs_td_berth_actual
                                                        WHERE vessel_no =
                                                                   a.vessel_no
                                                      )
                                              )
            ) b
   WHERE a.vessel_no = b.vessel_no
     AND a.shifting_sl_no = b.shifting_sl_no
     AND a.vessel_no = c.vessel_no 
ORDER BY a.vessel_no, a.shifting_sl_no
/



