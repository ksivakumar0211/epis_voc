CREATE OR REPLACE FORCE VIEW EPISVOC.VS_BERTH_ACTUAL_VW
(VESSEL_NO, VESSEL_NAME, MOVEMENT_TYPE, BERTH_FROM, BERTH_TO, 
 START_DT, END_DATE, BERTH_TYPE, REF_VESSEL_NO)
AS 
SELECT   a.vessel_no, d.vessel_name,
         DECODE (a.movement_type,
                 'I', 'Inward',
                 'S', 'Shifting',
                 'O', 'Outward'
                ) AS movement_type,
         (SELECT man_loc_cd
            FROM vs_mh_locmaster
           WHERE location_cd = b.from_location_cd) AS berth_from,
         (SELECT man_loc_cd
            FROM vs_mh_locmaster
           WHERE location_cd = b.to_location_cd) AS berth_to, b.start_dt,
         b.end_date,
         DECODE (a.berth_type_flag,
                 'N', 'Normal',
                 'P', 'Priority',
                 'O', 'Ousting Priority'
                ) AS berth_type, 
                a.ref_vessel_no
    FROM vs_th_berth_actual c,
         vs_td_berth_actual a,
         vs_vsinfo_endr_vw d,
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
     AND d.vessel_no = a.vessel_no
--and a.vessel_no ='12-13/1179'
ORDER BY a.vessel_no, a.shifting_sl_no
/



