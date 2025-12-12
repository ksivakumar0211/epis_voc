CREATE OR REPLACE FUNCTION EPISVOC.vs_day_wise_berth_info
   RETURN vs_day_wise_berth_info_tab
   PIPELINED
IS
   --l_vs_day_wise_berth_info_obj vs_day_wise_berth_info_obj();
   l_count   NUMBER := 0;
BEGIN
   FOR i
   IN (SELECT   *
         FROM   (SELECT   RANK ()
                             OVER (PARTITION BY a.vessel_no
                                   ORDER BY a.shifting_sl_no)
                             req_order,
                          a.vessel_no,
                          a.loc_cd_to,
                          b.vessel_name,
                          b.party_cd,
                          NVL (actual_time_in, actual_time_out)
                             actual_time_in,
                          LEAD(a.actual_time_out)
                             OVER (PARTITION BY a.vessel_no
                                   ORDER BY a.shifting_sl_no)
                             actual_time_out
                   FROM   vs_td_berth_actual a, vs_vsinfo_vw b
                  WHERE   a.vessel_no = b.vessel_no)
        WHERE   actual_time_out IS NOT NULL)
   LOOP
      WHILE TRUNC (i.actual_time_out) >= TRUNC (i.actual_time_in + l_count)
      LOOP
         PIPE ROW (vs_day_wise_berth_info_obj (
                      i.vessel_no,
                      i.loc_cd_to,
                      i.vessel_name,
                      i.party_cd,
                      CASE
                         WHEN l_count = 0
                         THEN
                            i.actual_time_in
                         ELSE
                            TO_DATE (
                               TO_CHAR (i.actual_time_in + l_count,
                                        'dd-mm-rrrr')
                               || ' 00:00:00',
                               'dd-mm-rrrr hh24:mi:ss'
                            )
                      END,
                      CASE
                         WHEN TRUNC (i.actual_time_out) =
                                 TRUNC (i.actual_time_in + l_count)
                         THEN
                            i.actual_time_out
                         ELSE
                            TO_DATE (
                               TO_CHAR (i.actual_time_in + l_count,
                                        'dd-mm-rrrr')
                               || ' 23:59:59',
                               'dd-mm-rrrr hh24:mi:ss'
                            )
                      END
                   ));
         l_count := l_count + 1;
      END LOOP;

      l_count := 0;
   END LOOP;
END; 
/

