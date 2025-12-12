CREATE OR REPLACE PACKAGE BODY EPISVOC.vs_endr_data_gen_zoneb_pkg
AS
   PROCEDURE inward_service_plan (
      p_calinv_vcn              VARCHAR2,
      p_ref_vessel_no           VARCHAR2,
      p_movement_purpose_flag   VARCHAR2,
      p_cold_move_flag          VARCHAR2,
      p_vessel_no               VARCHAR2,
      p_from_location_cd        VARCHAR2,
      p_to_location_cd          VARCHAR2,
      p_start_dt                DATE,
      p_end_dt                  DATE,
      p_movement_type           VARCHAR2
   )
   IS
      l_cnt1               NUMBER;
      l_actual_serv_id     VARCHAR2 (20);
      l_anchorage_dt       DATE;
      l_ballast_cargo_bc   VARCHAR2 (1);
   BEGIN
      BEGIN
         SELECT anchorage_dt
           INTO l_anchorage_dt
           FROM vs_t_vessel_arrival
          WHERE calinv_vcn = p_calinv_vcn;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_anchorage_dt := NULL;
      END;
      
       begin
      
      select NVL(BALLAST_RESHIP_UNSHIP_FLAG,'G') into l_ballast_cargo_bc  from VS_TD_SERVICE_PLAN a where a.CALINV_VCN = p_calinv_vcn and a.SERVICE_CD = 'S/6'
      and a.SERV_REQ_AMENDMENT_NO = (select max(SERV_REQ_AMENDMENT_NO) from VS_TD_SERVICE_PLAN b
      where b.CALINV_VCN = a.CALINV_VCN and  b.SERVICE_CD = 'S/6' and b.DEL_FLAG = 'N')
      and  a.DEL_FLAG = 'N';
      
      exception
      when NO_DATA_FOUND then
      
      l_ballast_cargo_bc := 'G';
      
      end;

      /* SELECT   CV.ballast_cargo_bc
         INTO   l_ballast_cargo_bc
         FROM   vs_th_berman_voyage_pcs bh,
                vs_td_berman_berth_pcs bb,
                po_t_calinv_pcs CV
        WHERE       bh.berman_document_number = bb.berman_document_number
                AND bh.berman_ammendment_number = bb.berman_ammendment_number
                AND bh.berman_vcn = CV.calinv_vcn
                AND CV.calinv_amendment_number =
                      (SELECT   MAX (calinv_amendment_number)
                         FROM   po_t_calinv_pcs
                        WHERE   calinv_vcn = CV.calinv_vcn)
                AND bh.berman_vcn = p_calinv_vcn;*/
      SELECT COUNT (*)
        INTO l_cnt1
        FROM vs_th_service_actual
       WHERE calinv_vcn = p_calinv_vcn;

      IF l_cnt1 = 0
      THEN
         INSERT INTO vs_th_service_actual
                     (calinv_vcn, vessel_no, vsl_type_cd, created_by,
                      created_on, zone_id)
            SELECT calinv_vcn, vessel_no, vsl_type_cd, 'ADMIN', SYSDATE,
                   zone_id
              FROM vs_th_service_plan
             WHERE calinv_vcn = p_calinv_vcn;
      END IF;

      l_actual_serv_id :=
         vs_serviceplan_key_gen_fn (COALESCE (l_anchorage_dt, p_start_dt),
                                    'REF',
                                    'VS_TD_SERVICE_ACTUAL_ST',
                                    'ACTUAL_SERV_ID',
                                    g_counter
                                   );
      g_counter := g_counter + 1;

      INSERT INTO vs_t_end_certf_st
                  (calinv_vcn, actual_serv_id, actual_serv_amendment_no,
                   party_cd, service_cd, total_qty, uom_cd, del_flag,
                   ballast_reship_unship_flag, created_by, created_on,
                   start_date, pilotage_certf_no, ref_calinv_vcn)
         SELECT p_calinv_vcn, l_actual_serv_id, 0, NULL, 'S/6', grt_mt,
                'U/126', 'N', l_ballast_cargo_bc, 'ADMIN', SYSDATE,
                COALESCE (l_anchorage_dt, p_start_dt), p_calinv_vcn,
                p_calinv_vcn
           FROM vs_vsinfo_endr_vw
          WHERE calinv_vcn = p_calinv_vcn;
   END inward_service_plan;

   PROCEDURE outward_service_plan (
      p_calinv_vcn              VARCHAR2,
      p_ref_vessel_no           VARCHAR2,
      p_movement_purpose_flag   VARCHAR2,
      p_cold_move_flag          VARCHAR2,
      p_vessel_no               VARCHAR2,
      p_from_location_cd        VARCHAR2,
      p_to_location_cd          VARCHAR2,
      p_start_dt                DATE,
      p_end_dt                  DATE,
      p_movement_type           VARCHAR2
   )
   IS
      l_cnt1                   NUMBER;
      l_actual_serv_id         VARCHAR2 (20);
      l_wharf_crane_avl_flag   VARCHAR2 (1);
      l_service_cd             vs_td_service_plan.service_cd%TYPE;
   BEGIN
      SELECT wharf_crane_avl_flag
        INTO l_wharf_crane_avl_flag
        FROM vs_mh_locmaster
       WHERE location_cd = g_to_location_cd;

      SELECT COUNT (*)
        INTO l_cnt1
        FROM vs_th_service_actual
       WHERE calinv_vcn = p_calinv_vcn;

      IF l_cnt1 = 0
      THEN
         INSERT INTO vs_th_service_actual
                     (calinv_vcn, vessel_no, vsl_type_cd, created_by,
                      created_on, zone_id)
            SELECT calinv_vcn, vessel_no, vsl_type_cd, 'ADMIN', SYSDATE,
                   zone_id
              FROM vs_th_service_plan
             WHERE calinv_vcn = p_calinv_vcn;
      END IF;

      SELECT service_cd
        INTO l_service_cd
        FROM (SELECT   a.service_cd
                  FROM vs_td_service_plan a
                 WHERE a.calinv_vcn = p_calinv_vcn
                   AND a.service_cd IN (SELECT service_cd
                                          FROM vs_m_services
                                         WHERE service_type_cd = 'ST/23')
                   AND a.serv_req_amendment_no =
                          (SELECT MAX (c.serv_req_amendment_no)
                             FROM vs_td_service_plan c
                            WHERE c.serv_req_id = a.serv_req_id
                              AND c.calinv_vcn = a.calinv_vcn)
              ORDER BY a.start_date) o
       WHERE ROWNUM = 1;

      INSERT INTO vs_t_end_certf_st
                  (calinv_vcn,
                   actual_serv_id,
                   actual_serv_amendment_no, party_cd, service_cd,
                   total_qty, uom_cd, del_flag, location_cd1,
                   location_cd2, port_premisis_flag, start_date, end_date,
                   created_by, created_on, pilotage_certf_no,
                   wharf_crane_avl_flag, ref_calinv_vcn, vessel_rotation
                  )
           VALUES (p_calinv_vcn,
                   vs_serviceplan_key_gen_fn (g_start_dt,
                                              'REF',
                                              'VS_TD_SERVICE_ACTUAL_ST',
                                              'ACTUAL_SERV_ID',
                                              g_counter
                                             ),
                   0, NULL, l_service_cd,
                   CEIL ((p_end_dt - g_start_dt) * 24), 'U/6', 'N', NULL,
                   g_to_location_cd, g_berth_type_flag, g_start_dt, p_end_dt,
                   'ADMIN', SYSDATE, p_calinv_vcn,
                   l_wharf_crane_avl_flag, p_calinv_vcn, g_rotation
                  );

      g_counter := g_counter + 1;
   END outward_service_plan;

   PROCEDURE vs_endr_data_gen (p_vessel_no IN VARCHAR2)
   IS
      l_actual_serv_id            VARCHAR2 (20);
      l_sailed_date               DATE;
      l_anchorage_dt              DATE;
      l_calinv_vcn                VARCHAR2 (20);
      l_cnt                       NUMBER;
      l_cnt1                      NUMBER;

      TYPE vs_certf_process_data IS RECORD (
         vessel_no               VARCHAR2 (20),
         cold_move_flag          VARCHAR2 (1),
         from_location_cd        VARCHAR2 (10),
         to_location_cd          VARCHAR2 (10),
         start_dt                DATE,
         end_date                DATE,
         ref_vessel_no           VARCHAR2 (20),
         movement_purpose_flag   VARCHAR2 (1),
         movement_type           VARCHAR2 (1),
         berth_type_flag         VARCHAR2 (1),
         calinv_vcn              VARCHAR2 (20)
      );

      TYPE vs_certf_process_data_obj IS TABLE OF vs_certf_process_data;

      vs_certf_process_data_tab   vs_certf_process_data_obj;
   BEGIN
      SELECT   c.vessel_no,
               DECODE (a.movement_type_flag, 'C', 'Y', 'N') cold_move_flag,
               a.loc_cd_from,
               a.loc_cd_to,
               a.actual_time_in start_dt,
               a.actual_time_out end_date,
               a.ref_vessel_no,
               DECODE (a.movement_purpose_flag, 'P', 'Y', 'N')
                                                        movement_purpose_flag,
               a.movement_type,
               a.berth_type_flag,
               c.calinv_vcn
      BULK COLLECT INTO vs_certf_process_data_tab
          FROM vs_th_berth_actual c, vs_td_berth_actual a
         WHERE a.vessel_no = c.vessel_no AND c.vessel_no = p_vessel_no
      ORDER BY a.movement_type;

      FOR i IN
         vs_certf_process_data_tab.FIRST .. vs_certf_process_data_tab.LAST
      LOOP
         IF vs_certf_process_data_tab (i).movement_type = 'I'
         THEN
            inward_service_plan
                         (vs_certf_process_data_tab (i).calinv_vcn,
                          vs_certf_process_data_tab (i).ref_vessel_no,
                          vs_certf_process_data_tab (i).movement_purpose_flag,
                          vs_certf_process_data_tab (i).cold_move_flag,
                          vs_certf_process_data_tab (i).vessel_no,
                          vs_certf_process_data_tab (i).from_location_cd,
                          vs_certf_process_data_tab (i).to_location_cd,
                          vs_certf_process_data_tab (i).start_dt,
                          vs_certf_process_data_tab (i).end_date,
                          vs_certf_process_data_tab (i).movement_type
                         );
         ELSIF vs_certf_process_data_tab (i).movement_type = 'O'
         THEN
            outward_service_plan
                         (vs_certf_process_data_tab (i).calinv_vcn,
                          vs_certf_process_data_tab (i).ref_vessel_no,
                          vs_certf_process_data_tab (i).movement_purpose_flag,
                          vs_certf_process_data_tab (i).cold_move_flag,
                          vs_certf_process_data_tab (i).vessel_no,
                          vs_certf_process_data_tab (i).from_location_cd,
                          vs_certf_process_data_tab (i).to_location_cd,
                          vs_certf_process_data_tab (i).start_dt,
                          vs_certf_process_data_tab (i).end_date,
                          vs_certf_process_data_tab (i).movement_type
                         );
         END IF;

         g_from_location_cd := vs_certf_process_data_tab (i).from_location_cd;
         g_to_location_cd := vs_certf_process_data_tab (i).to_location_cd;
         g_start_dt := vs_certf_process_data_tab (i).start_dt;
         g_end_date := vs_certf_process_data_tab (i).end_date;
         g_berth_type_flag := vs_certf_process_data_tab (i).berth_type_flag;
         g_movement_type := vs_certf_process_data_tab (i).movement_type;
      END LOOP;
      
       UPDATE   vs_td_service_actual_st
         SET   approved = NULL
       WHERE   calinv_vcn = (SELECT   calinv_vcn
                               FROM   vs_vsinfo_endr_vw
                              WHERE   vessel_no = p_vessel_no)
                              AND bill_endr_no IS NULL;

      MERGE INTO vs_td_service_actual_st a
         USING vs_t_end_certf_st b
         ON (    a.pilotage_certf_no = b.pilotage_certf_no
             AND a.service_cd = b.service_cd
             AND NVL (a.anch_cnt, 1) = NVL (b.anch_cnt, 1))
         WHEN MATCHED THEN
            UPDATE
               SET a.calinv_vcn = b.calinv_vcn,
                   a.status_foreign_coastal = b.status_foreign_coastal,
                   a.total_qty = b.total_qty, a.uom_cd = b.uom_cd,
                   a.status_flag = b.status_flag, a.del_flag = b.del_flag,
                   a.no_of_tug_barge = b.no_of_tug_barge,
                   a.port_conv_flag = b.port_conv_flag,
                   a.location_cd1 = b.location_cd1,
                   a.location_cd2 = b.location_cd2,
                   a.cold_move_flag = b.cold_move_flag,
                   a.berth_type_flag = b.berth_type_flag,
                   a.port_premisis_flag = b.port_premisis_flag,
                   a.owned_by_port_flag = b.owned_by_port_flag,
                   a.ballast_reship_unship_flag = b.ballast_reship_unship_flag,
                   a.wharf_crane_avl_flag = b.wharf_crane_avl_flag,
                   a.created_by = b.created_by, a.created_on = b.created_on,
                   a.start_date = b.start_date, a.end_date = b.end_date,
                   a.vessel_rotation = b.vessel_rotation,
                   a.ref_calinv_vcn = b.ref_calinv_vcn,
                   a.approved = 'A'
         WHEN NOT MATCHED THEN
            INSERT (calinv_vcn, actual_serv_id, actual_serv_amendment_no,
                    status_foreign_coastal, total_qty, uom_cd, status_flag,
                    del_flag, no_of_tug_barge, port_conv_flag, location_cd1,
                    location_cd2, cold_move_flag, berth_type_flag,
                    port_premisis_flag, owned_by_port_flag,
                    ballast_reship_unship_flag, wharf_crane_avl_flag,
                    created_by, created_on, start_date, end_date,
                    ref_calinv_vcn, pilotage_certf_no, service_cd,
                    vessel_rotation, anch_cnt,approved)
            VALUES (b.calinv_vcn, b.actual_serv_id,
                    b.actual_serv_amendment_no, b.status_foreign_coastal,
                    b.total_qty, b.uom_cd, b.status_flag, b.del_flag,
                    b.no_of_tug_barge, b.port_conv_flag, b.location_cd1,
                    b.location_cd2, b.cold_move_flag, b.berth_type_flag,
                    b.port_premisis_flag, b.owned_by_port_flag,
                    b.ballast_reship_unship_flag, b.wharf_crane_avl_flag,
                    b.created_by, b.created_on, b.start_date, b.end_date,
                    b.ref_calinv_vcn, b.pilotage_certf_no, b.service_cd,
                    b.vessel_rotation, b.anch_cnt,'A');
                    
                    
          DELETE FROM   vs_td_service_actual_st
            WHERE   approved IS NULL
                    AND calinv_vcn = (SELECT   calinv_vcn
                                        FROM   vs_vsinfo_endr_vw
                                       WHERE   vessel_no = p_vessel_no)
                                       AND bill_endr_no IS NULL;

      DELETE FROM vs_t_end_certf_st;
   --END IF;
   END;

   FUNCTION vs_serviceplan_key_gen_fn (
      p_gen_date    IN   DATE DEFAULT SYSDATE,
      p_prefix      IN   VARCHAR2,
      p_table_nm         VARCHAR2,
      p_column_nm        VARCHAR2,
      p_counter          NUMBER
   )
      RETURN VARCHAR2
   IS
      l_transaction_no   VARCHAR2 (20);
      l_month            VARCHAR2 (2);
      l_year             VARCHAR2 (2);
      l_ret_year         VARCHAR2 (5);
      l_srl_no           VARCHAR2 (7);
      l_sql              LONG;
   BEGIN
      /*  PREFIX  -- > TRN  */
      BEGIN
         SELECT TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'MM'),
                TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'RR')
           INTO l_month,
                l_year
           FROM DUAL;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            raise_application_error (-20001, 'Wrong Date Parameters....');
      END;

      IF l_month IN ('01', '02', '03')
      THEN
         l_ret_year := TO_CHAR (TO_NUMBER (l_year) - 1) || '-' || l_year;
      ELSE
         l_ret_year := l_year || '-' || TO_CHAR (TO_NUMBER (l_year) + 1);
      END IF;

      BEGIN
         EXECUTE IMMEDIATE    'SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('
                           || p_column_nm
                           || ',7,4))),0) + 1)'
                           || '+'
                           || p_counter
                           || ',4,0)
            FROM '
                           || p_table_nm
                           || ' where SUBSTR('
                           || p_column_nm
                           || ',1,5) = '
                           || ''''
                           || l_ret_year
                           || ''''
                           || ' AND '
                           || p_column_nm
                           || ' LIKE '
                           || ''''
                           || '%'
                           || p_prefix
                           || ''''
                      INTO l_srl_no;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_srl_no := '0001';
      END;

      l_transaction_no := l_ret_year || '/' || l_srl_no || '/' || p_prefix;
      RETURN (l_transaction_no);
   END vs_serviceplan_key_gen_fn;
END vs_endr_data_gen_zoneb_pkg; 
/

