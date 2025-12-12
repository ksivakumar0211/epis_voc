CREATE OR REPLACE PROCEDURE EPISVOC.vs_tug_data_process (p_vessel_no VARCHAR2)
AS
   l_cnt1               NUMBER;
   l_cnt4               NUMBER;
   l_end_man_code       VARCHAR2 (10);
   l_actual_serv_id     VARCHAR2 (20);
   l_cnt3               NUMBER             := 1;

   TYPE obj_actual_serv_id IS TABLE OF vs_td_service_actual.actual_serv_id%TYPE;

   tab_actual_serv_id   obj_actual_serv_id := obj_actual_serv_id ();
BEGIN
   SELECT COUNT (*)
     INTO l_cnt1
     FROM vs_th_service_actual a, vs_vsinfo_vw b
    WHERE a.calinv_vcn = b.calinv_vcn AND b.vessel_no = p_vessel_no;

   IF l_cnt1 = 0
   THEN
      INSERT INTO vs_th_service_actual
                  (calinv_vcn, vessel_no, vsl_type_cd, created_by,
                   created_on, zone_id)
         SELECT a.calinv_vcn, a.vessel_no, a.vsl_type_cd, 'ADMIN', SYSDATE,
                a.zone_id
           FROM vs_th_service_plan a, vs_vsinfo_vw b
          WHERE a.calinv_vcn = b.calinv_vcn AND b.vessel_no = p_vessel_no;
   END IF;

   SELECT end_man_code
     INTO l_end_man_code
     FROM vs_m_services
    WHERE service_cd = 'S/16';

   SELECT COUNT (DISTINCT actual_serv_id)
     INTO l_cnt4
     FROM vs_td_service_actual a, vs_vsinfo_vw b, vs_m_services c
    WHERE a.calinv_vcn = b.calinv_vcn
      AND c.service_cd = a.service_cd
      AND b.vessel_no = p_vessel_no
      AND c.service_type_cd = 'ST/8';

   IF l_cnt4 > 0
   THEN
      SELECT DISTINCT actual_serv_id
      BULK COLLECT INTO tab_actual_serv_id
                 FROM vs_td_service_actual a, vs_vsinfo_vw b, vs_m_services c
                WHERE a.calinv_vcn = b.calinv_vcn
                  AND c.service_cd = a.service_cd
                  AND b.vessel_no = p_vessel_no
                  AND c.service_type_cd = 'ST/8';

      FORALL j IN tab_actual_serv_id.FIRST .. tab_actual_serv_id.LAST
         DELETE FROM vs_td_service_actual
               WHERE actual_serv_id = tab_actual_serv_id (j);
   END IF;

   FOR i IN (SELECT a.party_cd, a.start_time, a.end_time, b.calinv_vcn,
                    c.service_cd
               FROM vs_t_tug_utilization a, vs_vsinfo_vw b, vs_m_tug c
              WHERE a.vessel_no = b.vessel_no
                AND a.tug_cd = c.tug_cd
                AND b.vessel_no = p_vessel_no
                AND a.party_cd IS NOT NULL)
   LOOP
      IF l_cnt4 = 0
      THEN
         l_actual_serv_id :=
            vs_serviceplan_key_gen_fn (i.start_time,
                                       l_end_man_code,
                                       'VS_TD_SERVICE_ACTUAL',
                                       'ACTUAL_SERV_ID'
                                      );
      ELSE
         IF tab_actual_serv_id.COUNT >= l_cnt3
         THEN
            l_actual_serv_id := tab_actual_serv_id (l_cnt3);
         ELSE
            l_actual_serv_id :=
               vs_serviceplan_key_gen_fn (i.start_time,
                                          l_end_man_code,
                                          'VS_TD_SERVICE_ACTUAL',
                                          'ACTUAL_SERV_ID'
                                         );
         END IF;
      END IF;

      INSERT INTO vs_td_service_actual
                  (calinv_vcn, actual_serv_id, actual_serv_amendment_no,
                   party_cd, service_cd,
                   total_qty, uom_cd, del_flag,
                   start_date, end_date, created_by, created_on,
                   ref_calinv_vcn
                  )
           VALUES (i.calinv_vcn, l_actual_serv_id, 0,
                   i.party_cd, i.service_cd,
                   CEIL ((i.end_time - i.start_time) * 24), 'U/6', 'N',
                   i.start_time, i.end_time, 'ADMIN', SYSDATE,
                   i.calinv_vcn
                  );

      l_cnt3 := l_cnt3 + 1;
   END LOOP;
END vs_tug_data_process; 
/

