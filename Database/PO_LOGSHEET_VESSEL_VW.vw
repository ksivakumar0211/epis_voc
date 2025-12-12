CREATE OR REPLACE FORCE VIEW EPISVOC.PO_LOGSHEET_VESSEL_VW
(BERTH, LOC_CD, CALINV_VCN, TIME_OUT, TIME_IN)
AS 
SELECT berth, loc_cd, calinv_vcn,
       CASE                                                         --time_out
          WHEN TO_DATE (time_out, 'DD-MM-RRRR HH24:MI') between
                            TO_DATE ('04-03-2013 14:00', 'DD-MM-RRRR HH24:MI')
          AND               TO_DATE ('04-03-2013 22:00', 'DD-MM-RRRR HH24:MI')
             THEN time_out
          ELSE TO_CHAR ('04-03-2013 22:00')
       END  time_out,
       CASE --time_in
          WHEN     TO_DATE (time_in, 'DD-MM-RRRR HH24:MI') between
                            TO_DATE ('04-03-2013 14:00', 'DD-MM-RRRR HH24:MI')
               AND          TO_DATE ('04-03-2013 22:00', 'DD-MM-RRRR HH24:MI')
             THEN time_in
          ELSE TO_CHAR ('04-03-2013 14:00')
       END time_in
  FROM (SELECT berth_to loc_cd, (SELECT location_name
                                   FROM vs_mh_locmaster
                                  WHERE man_loc_cd = berth_to) berth,
               d.calinv_vcn, in_time time_in, berth_out_time time_out
          FROM vs_berth_wise_vsl_mov_vw h, vs_vsinfo_vw d
         WHERE h.vessel_no = d.vessel_no)
/



