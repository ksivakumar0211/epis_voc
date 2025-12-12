CREATE OR REPLACE TRIGGER EPISVOC."UP_SERVICE_PLAN_FOR_BERTH_TGR"
   AFTER INSERT
   ON episvoc.vs_td_berth_program
   FOR EACH ROW
DECLARE
   l_cnt1   NUMBER;
BEGIN
   IF :NEW.berth_type_flag = 'C'
   THEN
      SELECT COUNT (*)
        INTO l_cnt1
        FROM vs_th_service_actual
       WHERE calinv_vcn = (SELECT calinv_vcn
                             FROM vs_vsinfo_endr_vw
                            WHERE vessel_no = :NEW.vessel_no);

      IF l_cnt1 = 0
      THEN
         INSERT INTO vs_th_service_actual
                     (calinv_vcn, vessel_no, vsl_type_cd, created_by,
                      created_on, zone_id)
            SELECT calinv_vcn, vessel_no, vsl_type_cd, 'ADMIN', SYSDATE,
                   zone_id
              FROM vs_th_service_plan
             WHERE calinv_vcn = (SELECT calinv_vcn
                                   FROM vs_vsinfo_endr_vw
                                  WHERE vessel_no = :NEW.vessel_no);
      END IF;

      INSERT INTO vs_td_service_actual_st
                  (calinv_vcn,
                   actual_serv_id,
                   actual_serv_amendment_no, party_cd, service_cd,
                   total_qty,
                   uom_cd, del_flag, location_cd1, location_cd2,
                   berth_type_flag, start_date, end_date,
                   created_by, created_on, ref_calinv_vcn, not_utilized_flag,approved
                  )
           VALUES ((SELECT calinv_vcn
                      FROM vs_vsinfo_endr_vw
                     WHERE vessel_no = :NEW.vessel_no),
                   vs_serviceplan_key_gen_fn (:NEW.meeting_date,
                                              'REF',
                                              'VS_TD_SERVICE_ACTUAL_ST',
                                              'ACTUAL_SERV_ID'
                                             ),
                   0, NULL, 'S/9',
                   CEIL (((:NEW.meeting_date + 1) - :NEW.meeting_date) * 24),
                   'U/6', 'N', NULL, :NEW.loc_cd_to,
                   NULL, :NEW.meeting_date, (:NEW.meeting_date + 1),
                   'ADMIN', SYSDATE, (SELECT calinv_vcn
                                        FROM vs_vsinfo_endr_vw
                                       WHERE vessel_no = :NEW.vessel_no), 'Y','C'
                  );
   END IF;
END;
/




