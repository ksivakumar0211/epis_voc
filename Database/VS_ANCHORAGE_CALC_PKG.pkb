CREATE OR REPLACE PACKAGE BODY EPISVOC.vs_anchorage_calc_pkg
AS
   FUNCTION anchorage_gen_main_fn (p_vessel_no IN VARCHAR2)
      RETURN NUMBER
   IS
      l_actual_serv_id            VARCHAR2 (20);
      l_sailed_date               DATE;
      l_anchorage_dt              DATE;
      l_calinv_vcn                VARCHAR2 (20);
      l_cnt                       NUMBER;
      l_cnt1                      NUMBER;
      l_out_mov_flg               VARCHAR2 (1);
      l_pilotage_certf_no         VARCHAR2 (20);
      l_end_date                  DATE;
      l_movement_type             VARCHAR2 (1);
      l_vessel_no                 VARCHAR2 (20);
      l_tot_anchorage_hour        NUMBER := 0;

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
                 b.start_dt,
                 b.end_date,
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
         l_out_mov_flg := 'N';

         FOR i IN vs_certf_process_data_tab.FIRST .. vs_certf_process_data_tab.LAST
         LOOP
            IF vs_certf_process_data_tab (i).movement_type = 'I'
               AND vs_certf_process_data_tab (i).direct_berth_flag <> 'Y'
            THEN
               BEGIN
                  SELECT   anchorage_dt
                    INTO   l_anchorage_dt
                    FROM   vs_t_vessel_arrival
                   WHERE   calinv_vcn =
                              vs_certf_process_data_tab (i).calinv_vcn;
               EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     l_anchorage_dt := NULL;
               END;


               l_tot_anchorage_hour :=
                  l_tot_anchorage_hour
                  + anchorage_gen_fn (
                       vs_certf_process_data_tab (i).calinv_vcn,
                       vs_certf_process_data_tab (i).pilotage_certf_no,
                       l_anchorage_dt,
                       vs_certf_process_data_tab (i).start_dt,
                       vs_certf_process_data_tab (i).movement_type,
                       vs_certf_process_data_tab (i).vessel_no
                    );
            ELSIF vs_certf_process_data_tab (i).movement_type = 'S' AND vs_certf_process_data_tab(i).from_location_cd = 'LOC/65'
            THEN
               l_out_mov_flg := 'Y';

               l_tot_anchorage_hour :=
                  l_tot_anchorage_hour
                  + anchorage_gen_fn (
                       vs_certf_process_data_tab (i).calinv_vcn,
                       vs_certf_process_data_tab (i).pilotage_certf_no,
                       g_end_date,
                       vs_certf_process_data_tab (i).start_dt,
                       vs_certf_process_data_tab (i).movement_type,
                       vs_certf_process_data_tab (i).vessel_no
                    );
            ELSIF vs_certf_process_data_tab (i).movement_type = 'S' AND vs_certf_process_data_tab(i).to_location_cd = 'LOC/65'
            THEN
               l_calinv_vcn := vs_certf_process_data_tab (i).calinv_vcn;
               l_pilotage_certf_no :=
                  vs_certf_process_data_tab (i).pilotage_certf_no;
               l_end_date := vs_certf_process_data_tab (i).end_date;
               l_movement_type := vs_certf_process_data_tab (i).movement_type;
               l_vessel_no := vs_certf_process_data_tab (i).vessel_no;
            ELSIF vs_certf_process_data_tab (i).movement_type = 'O' AND vs_certf_process_data_tab(i).actual_time_in IS NOT NULL
            THEN
               BEGIN
                  SELECT   sailed_date
                    INTO   l_sailed_date
                    FROM   vs_t_sail_out
                   WHERE   calinv_vcn =
                              vs_certf_process_data_tab (i).calinv_vcn;
               EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     l_sailed_date := NULL;
               END;

               l_out_mov_flg := 'Y';

               l_tot_anchorage_hour :=
                  l_tot_anchorage_hour
                  + anchorage_gen_fn (
                       vs_certf_process_data_tab (i).calinv_vcn,
                       vs_certf_process_data_tab (i).pilotage_certf_no,
                       vs_certf_process_data_tab (i).actual_time_in,
                       l_sailed_date,
                       vs_certf_process_data_tab (i).movement_type,
                       vs_certf_process_data_tab (i).vessel_no
                    );
            END IF;


            g_end_date := vs_certf_process_data_tab (i).end_date;
         END LOOP;

         IF l_out_mov_flg = 'N' AND l_pilotage_certf_no IS NOT NULL
         THEN
            BEGIN
               SELECT   sailed_date
                 INTO   l_sailed_date
                 FROM   vs_t_sail_out
                WHERE   calinv_vcn = l_calinv_vcn;
            EXCEPTION
               WHEN NO_DATA_FOUND
               THEN
                  l_sailed_date := NULL;
            END;

            l_tot_anchorage_hour :=
               l_tot_anchorage_hour
               + anchorage_gen_fn (l_calinv_vcn,
                                   l_pilotage_certf_no,
                                   l_end_date,
                                   l_sailed_date,
                                   l_movement_type,
                                   l_vessel_no);
         END IF;
      ELSE
         SELECT   COUNT ( * )
           INTO   l_cnt
           FROM   vs_th_berth_actual c, vs_td_berth_actual a
          WHERE   c.vessel_no = a.vessel_no AND c.vessel_no = p_vessel_no;

         IF l_cnt = 0
         THEN
            BEGIN
               SELECT   anchorage_dt
                 INTO   l_anchorage_dt
                 FROM   vs_t_vessel_arrival
                WHERE   vessel_no = p_vessel_no;
            EXCEPTION
               WHEN NO_DATA_FOUND
               THEN
                  NULL;
            END;

            SELECT   calinv_vcn
              INTO   l_calinv_vcn
              FROM   vs_vsinfo_endr_vw
             WHERE   vessel_no = p_vessel_no;

            BEGIN
               SELECT   sailed_date
                 INTO   l_sailed_date
                 FROM   vs_t_sail_out
                WHERE   calinv_vcn = l_calinv_vcn;
            EXCEPTION
               WHEN NO_DATA_FOUND
               THEN
                  l_sailed_date := NULL;
            END;

            IF l_anchorage_dt IS NOT NULL AND l_sailed_date IS NOT NULL
            THEN
               l_tot_anchorage_hour :=
                  l_tot_anchorage_hour
                  + anchorage_gen_fn (l_calinv_vcn,
                                      l_calinv_vcn,
                                      l_anchorage_dt,
                                      l_sailed_date,
                                      'I',
                                      p_vessel_no);
            END IF;
         END IF;
      END IF;

      RETURN l_tot_anchorage_hour;
   END anchorage_gen_main_fn;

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


   FUNCTION anchorage_gen_fn (p_calinv_vcn           VARCHAR2,
                              p_pilotage_certf_no    VARCHAR2,
                              p_start_dt             DATE,
                              p_end_dt               DATE,
                              p_movement_type        VARCHAR2,
                              p_vessel_no            VARCHAR2)
      RETURN NUMBER
   IS
      l_cnt1                   NUMBER;
      l_actual_serv_id         VARCHAR2 (20);
      l_lighterage_nd_dt       DATE;
      l_lighterage_st_dt       DATE;
      l_lighterage_hour        NUMBER;
      l_anchorage_hour         NUMBER := 0;

      TYPE obj_anc_final_time IS RECORD (st_dt_time DATE, end_dt_time DATE);

      TYPE tab_anc_final_time IS TABLE OF obj_anc_final_time;

      tab_anc_final_time_var   tab_anc_final_time := tab_anc_final_time ();
   BEGIN


      BEGIN
         SELECT   NVL (CEIL ( (completion_dt - commence_dt) * 24), 0),
                  commence_dt,
                  completion_dt
           INTO   l_lighterage_hour, l_lighterage_st_dt, l_lighterage_nd_dt
           FROM   vs_th_service_lighterage
          WHERE   vessel_no = p_vessel_no;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_lighterage_hour := -1;
      END;

      IF l_lighterage_hour = 0
      THEN
           SELECT   CEIL ( (MAX (operation_date) - MIN (operation_date)) * 24),
                    MIN (operation_date),
                    MAX (operation_date)
             INTO   l_lighterage_hour, l_lighterage_st_dt, l_lighterage_nd_dt
             FROM   vs_td_service_lighterage
            WHERE   vessel_no = p_vessel_no
         GROUP BY   vessel_no;
      END IF;



      IF l_lighterage_st_dt BETWEEN p_start_dt AND p_end_dt
      THEN
         tab_anc_final_time_var.EXTEND ();
         tab_anc_final_time_var (tab_anc_final_time_var.LAST).st_dt_time :=
            p_start_dt;
         tab_anc_final_time_var (tab_anc_final_time_var.LAST).end_dt_time :=
            l_lighterage_st_dt;
      END IF;

      IF l_lighterage_nd_dt BETWEEN p_start_dt AND p_end_dt
      THEN
         tab_anc_final_time_var.EXTEND ();
         tab_anc_final_time_var (tab_anc_final_time_var.LAST).st_dt_time :=
            l_lighterage_nd_dt;
         tab_anc_final_time_var (tab_anc_final_time_var.LAST).end_dt_time :=
            p_end_dt;
      ELSIF (l_lighterage_st_dt NOT BETWEEN p_start_dt AND p_end_dt AND l_lighterage_nd_dt NOT BETWEEN p_start_dt AND p_end_dt) OR (l_lighterage_st_dt IS NULL AND l_lighterage_nd_dt IS NULL)
      THEN
         tab_anc_final_time_var.EXTEND ();
         tab_anc_final_time_var (tab_anc_final_time_var.LAST).st_dt_time :=
            p_start_dt;
         tab_anc_final_time_var (tab_anc_final_time_var.LAST).end_dt_time :=
            p_end_dt;
      END IF;

      FOR l IN tab_anc_final_time_var.FIRST .. tab_anc_final_time_var.LAST
      LOOP
         IF CEIL( (tab_anc_final_time_var (l).end_dt_time
                   - tab_anc_final_time_var (l).st_dt_time)
                 * 24) > 0
         THEN
            l_anchorage_hour :=
               l_anchorage_hour
               + CEIL(round( (tab_anc_final_time_var (l).end_dt_time
                        - tab_anc_final_time_var (l).st_dt_time)
                      * 24,2));
         END IF;
      END LOOP;

      RETURN NVL(l_anchorage_hour,0);
   END anchorage_gen_fn;
END vs_anchorage_calc_pkg; 
/

