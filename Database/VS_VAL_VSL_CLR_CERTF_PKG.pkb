CREATE OR REPLACE PACKAGE BODY EPISVOC.vs_val_vsl_clr_certf_pkg
AS
   FUNCTION vs_val_vsl_clr_certf_fn (p_vessel_no VARCHAR2)
      RETURN VARCHAR2
   IS
      l_anch_hr_asst         NUMBER := 0;
      l_shift_cnt_asst       NUMBER := 0;
      l_cold_move_cnt_asst   NUMBER := 0;
      l_berth_hire_hr_asst   NUMBER := 0;
      l_priority_cnt_asst    NUMBER := 0;
      l_msg                  VARCHAR2 (500) := NULL;
   BEGIN
      FOR i
      IN (SELECT   NVL (b.berth_hire_hour, 0) berth_hire_hour,
                   b.service_cd,
                   a.cold_move_flag,
                   a.berth_type_flag
            FROM   vs_td_service_plan a, vs_td_bill_asst b
           WHERE   a.serv_req_id = b.serv_req_id
                   AND a.serv_req_amendment_no =
                         (SELECT   MAX (serv_req_amendment_no)
                            FROM   vs_td_service_plan
                           WHERE   serv_req_id = a.serv_req_id)
                   AND a.calinv_vcn = (SELECT   calinv_vcn
                                         FROM   vs_vsinfo_vw
                                        WHERE   vessel_no = p_vessel_no))
      LOOP
         IF i.service_cd IN
                  ('S/9',
                   'S/52',
                   'S/53',
                   'S/54',
                   'S/55',
                   'S/56',
                   'S/57',
                   'S/58',
                   'S/60')
         THEN
            l_berth_hire_hr_asst := l_berth_hire_hr_asst + i.berth_hire_hour;

            IF i.berth_type_flag IN ('P', 'O')
            THEN
               l_priority_cnt_asst := l_priority_cnt_asst + 1;
            END IF;
         ELSIF i.service_cd IN ('S/14')
         THEN
            l_shift_cnt_asst := l_shift_cnt_asst + 1;

            IF i.cold_move_flag = 'Y'
            THEN
               l_cold_move_cnt_asst := l_cold_move_cnt_asst + 1;
            END IF;
         ELSIF i.service_cd IN ('S/11', 'S/49', 'S/50', 'S/107', 'S/108')
         THEN
            IF i.cold_move_flag = 'Y'
            THEN
               l_cold_move_cnt_asst := l_cold_move_cnt_asst + 1;
            END IF;
         ELSIF i.service_cd IN ('S/18')
         THEN
            l_anch_hr_asst := l_anch_hr_asst + i.berth_hire_hour;
         END IF;
      END LOOP;


      vs_endr_data_gen (p_vessel_no);

      IF l_berth_hire_hr_asst < g_berth_hire_hr_endr
      THEN
         l_msg := l_msg || 'Additional Berth Hire assessment is pending'||'</br>';
      END IF;

      IF l_anch_hr_asst < g_anch_hr_endr AND g_anch_hr_endr > 12
      THEN
         l_msg := l_msg || 'Anchorage Charges assessment is pending'||'</br>';
      END IF;

      IF l_shift_cnt_asst < g_shift_cnt_endr
      THEN
         l_msg := l_msg || 'Shifting Charges assessment is pending'||'</br>';
      END IF;

      IF l_cold_move_cnt_asst < g_cold_move_cnt_endr
      THEN
         l_msg := l_msg || 'Cold Move Charges assessment is pending'||'</br>';
      END IF;

      IF l_priority_cnt_asst < g_priority_cnt_endr
      THEN
         l_msg := l_msg || 'Priority Charges assessment is pending'||'</br>';
      END IF;

      RETURN  'T' ;--nvl(l_msg,'T');  --'T';
   END vs_val_vsl_clr_certf_fn;

   FUNCTION vs_fetch_certf_data_fn (p_sql sys_refcursor)
      RETURN vs_certf_data_tab
      PIPELINED
      PARALLEL_ENABLE(PARTITION p_sql BY ANY)
   IS
      l_vs_certf_data    vs_certf_data;
      l_movement_type    vs_td_berth_actual.movement_type%TYPE;
      l_vessel_no        vs_td_berth_actual.vessel_no%TYPE;
      l_shifting_sl_no   vs_td_berth_actual.shifting_sl_no%TYPE;
   BEGIN
      LOOP
         FETCH p_sql INTO   l_movement_type, l_vessel_no, l_shifting_sl_no;

         EXIT WHEN p_sql%NOTFOUND;

         IF l_movement_type = 'I'
         THEN
            SELECT   vs_certf_data (iw_pilotage_certf_no,
                                    vessel_no,
                                    shifting_sl_no,
                                    cold_move_flag,
                                    from_location_cd,
                                    to_location_cd,
                                    deten_from_dt,
                                    deten_upto_dt,
                                    pilot_board_dt,
                                    vessel_along_berth_dt,
                                    direct_berth_flag)
              INTO   l_vs_certf_data
              FROM   vs_t_iw_pilotage_certf
             WHERE   vessel_no = l_vessel_no
                     AND shifting_sl_no = l_shifting_sl_no;

            PIPE ROW (l_vs_certf_data);
         ELSIF l_movement_type = 'S'
         THEN
            SELECT   vs_certf_data (shift_pilotage_certf_no,
                                    vessel_no,
                                    shifting_sl_no,
                                    cold_move_flag,
                                    from_location_cd,
                                    to_location_cd,
                                    deten_from_dt,
                                    deten_upto_dt,
                                    vessel_vacate_dt,
                                    vessel_secured_dt,
                                    NULL)
              INTO   l_vs_certf_data
              FROM   vs_t_shift_pilotage_certf
             WHERE   vessel_no = l_vessel_no
                     AND shifting_sl_no = l_shifting_sl_no;

            PIPE ROW (l_vs_certf_data);
         ELSIF l_movement_type = 'O'
         THEN
            SELECT   vs_certf_data (ow_pilotage_certf_no,
                                    vessel_no,
                                    shifting_sl_no,
                                    cold_move_flag,
                                    from_location_cd,
                                    to_location_cd,
                                    deten_from_dt,
                                    deten_upto_dt,
                                    berth_vacate_dt,
                                    pilot_disem_dt,
                                    NULL)
              INTO   l_vs_certf_data
              FROM   vs_t_ow_pilotage_certf
             WHERE   vessel_no = l_vessel_no
                     AND shifting_sl_no = l_shifting_sl_no;

            PIPE ROW (l_vs_certf_data);
         END IF;
      END LOOP;

      CLOSE p_sql;

      RETURN;
   END vs_fetch_certf_data_fn;

   PROCEDURE vs_endr_data_gen (p_vessel_no IN VARCHAR2)
   IS
      TYPE vs_certf_process_data
      IS
         RECORD (
            pilotage_certf_no       VARCHAR2 (20),
            vessel_no               VARCHAR2 (20),
            cold_move_flag          VARCHAR2 (1),
            from_location_cd        VARCHAR2 (10),
            to_location_cd          VARCHAR2 (10),
            deten_from_dt           DATE,
            deten_upto_dt           DATE,
            start_dt                DATE,
            end_date                DATE,
            direct_berth_flag       VARCHAR2 (1),
            actual_time_in          DATE,
            ref_vessel_no           VARCHAR2 (20),
            movement_purpose_flag   VARCHAR2 (1),
            movement_type           VARCHAR2 (1),
            berth_type_flag         VARCHAR2 (1),
            calinv_vcn              VARCHAR2 (20)
         );

      TYPE vs_certf_process_data_obj IS TABLE OF vs_certf_process_data;

      vs_certf_process_data_tab   vs_certf_process_data_obj;
   BEGIN
        SELECT   b.pilotage_certf_no,
                 b.vessel_no,
                 DECODE (b.cold_move_flag, 'C', 'Y', 'N') cold_move_flag,
                 b.from_location_cd,
                 b.to_location_cd,
                 b.deten_from_dt,
                 b.deten_upto_dt,
                 b.end_date start_dt,
                 LEAD (b.start_dt) OVER (ORDER BY a.shifting_sl_no) end_date,
                 b.direct_berth_flag,
                 a.actual_time_in,
                 a.ref_vessel_no,
                 DECODE (a.movement_purpose_flag, 'P', 'Y', 'N')
                    movement_purpose_flag,
                 a.movement_type,
                 a.berth_type_flag,
                 c.calinv_vcn
          BULK   COLLECT
          INTO   vs_certf_process_data_tab
          FROM   vs_th_berth_actual c,
                 vs_td_berth_actual a,
                 table(vs_fetch_certf_data_fn(cursor(SELECT   movement_type,
                                                              vessel_no,
                                                              shifting_sl_no
                                                       FROM   vs_td_berth_actual
                                                      WHERE   vessel_no =
                                                                 p_vessel_no))) b
         WHERE       a.vessel_no = b.vessel_no
                 AND a.shifting_sl_no = b.shifting_sl_no
                 AND a.vessel_no = c.vessel_no
      ORDER BY   a.shifting_sl_no;

      IF vs_certf_process_data_tab.COUNT > 0
      THEN
         FOR i IN vs_certf_process_data_tab.FIRST .. vs_certf_process_data_tab.LAST
         LOOP
            IF vs_certf_process_data_tab (i).movement_type <> 'O'
            THEN
               g_berth_hire_hr_endr :=
                  g_berth_hire_hr_endr
                  + CEIL(TO_CHAR (
                            (vs_certf_process_data_tab (i).end_date
                             - vs_certf_process_data_tab (i).start_dt)
                            * 24,
                            '9999.99'
                         ));

               IF vs_certf_process_data_tab (i).movement_type = 'S'
               THEN
                  g_shift_cnt_endr := g_shift_cnt_endr + 1;
               END IF;


               IF vs_certf_process_data_tab (i).cold_move_flag = 'Y'
               THEN
                  g_cold_move_cnt_endr := g_cold_move_cnt_endr + 1;
               END IF;

               IF vs_certf_process_data_tab (i).berth_type_flag IN ('P', 'O')
               THEN
                  g_priority_cnt_endr := g_priority_cnt_endr + 1;
               END IF;
            ELSIF vs_certf_process_data_tab (i).movement_type = 'O'
            THEN
               IF vs_certf_process_data_tab (i).cold_move_flag = 'Y'
               THEN
                  g_cold_move_cnt_endr := g_cold_move_cnt_endr + 1;
               END IF;


               IF vs_certf_process_data_tab (i).berth_type_flag IN ('P', 'O')
               THEN
                  g_priority_cnt_endr := g_priority_cnt_endr + 1;
               END IF;
            END IF;
         END LOOP;
      END IF;
   END vs_endr_data_gen;
END vs_val_vsl_clr_certf_pkg; 
/

