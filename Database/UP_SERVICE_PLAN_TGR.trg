CREATE OR REPLACE TRIGGER EPISVOC."UP_SERVICE_PLAN_TGR" 
   AFTER UPDATE OF cancel_flag
   ON episvoc.vs_t_vessel_number
   FOR EACH ROW
DECLARE
   l_anchorage_dt     DATE := NULL;
   l_cnt1             NUMBER;
   l_actual_serv_id   VARCHAR2 (20);
BEGIN
   IF :new.cancel_flag = 'Y'
   THEN
      BEGIN
         SELECT   anchorage_dt
           INTO   l_anchorage_dt
           FROM   vs_t_vessel_arrival
          WHERE   vessel_no = :new.vessel_no;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            NULL;
      END;

      IF l_anchorage_dt IS NULL
      THEN
         SELECT   COUNT ( * )
           INTO   l_cnt1
           FROM   vs_th_service_actual
          WHERE   calinv_vcn = :new.calinv_vcn;

         IF l_cnt1 = 0
         THEN
            INSERT INTO vs_th_service_actual (calinv_vcn,
                                              vessel_no,
                                              vsl_type_cd,
                                              created_by,
                                              created_on,
                                              zone_id)
               SELECT   calinv_vcn,
                        vessel_no,
                        vsl_type_cd,
                        'ADMIN',
                        SYSDATE,
                        zone_id
                 FROM   vs_th_service_plan
                WHERE   calinv_vcn = :new.calinv_vcn;
         END IF;

         FOR i
         IN (SELECT   a.calinv_vcn,
                      a.service_cd,
                      a.total_qty,
                      a.uom_cd,
                      a.status_flag,
                      a.del_flag,
                      a.no_of_tug_barge,
                      a.port_conv_flag,
                      a.loc_cat_cd1,
                      a.loc_cat_cd2,
                      a.location_cd1,
                      a.location_cd2,
                      a.cold_move_flag,
                      a.berth_type_flag,
                      a.port_premisis_flag,
                      a.owned_by_port_flag,
                      a.ballast_reship_unship_flag,
                      a.cargo_tonnage,
                      a.deck_cargo_tonnage,
                      a.last_visit_dt,
                      a.towage_flag,
                      a.wharf_crane_avl_flag,
                      a.nw_period_hday_flag,
                      a.priority_vessel_no,
                      'ADMIN',
                      SYSDATE,
                      a.start_date,
                      a.end_date,
                      a.more_than_10ton_flag,
                      a.harbour_type
               FROM   vs_td_service_plan a
              WHERE   calinv_vcn = :new.calinv_vcn AND del_flag = 'N'
                      AND serv_req_amendment_no =
                            (SELECT   MAX (c.serv_req_amendment_no)
                               FROM   vs_td_service_plan c
                              WHERE   c.serv_req_id = a.serv_req_id
                                      AND c.calinv_vcn = a.calinv_vcn))
         LOOP
            l_actual_serv_id :=
               vs_serviceplan_key_gen_fn (i.start_date,
                                          'REF',
                                          'VS_TD_SERVICE_ACTUAL_ST',
                                          'ACTUAL_SERV_ID');

            INSERT INTO vs_td_service_actual_st (
                                                    calinv_vcn,
                                                    actual_serv_id,
                                                    actual_serv_amendment_no,
                                                    service_cd,
                                                    total_qty,
                                                    uom_cd,
                                                    status_flag,
                                                    del_flag,
                                                    no_of_tug_barge,
                                                    port_conv_flag,
                                                    loc_cat_cd1,
                                                    loc_cat_cd2,
                                                    location_cd1,
                                                    location_cd2,
                                                    cold_move_flag,
                                                    berth_type_flag,
                                                    port_premisis_flag,
                                                    owned_by_port_flag,
                                                    ballast_reship_unship_flag,
                                                    cargo_tonnage,
                                                    deck_cargo_tonnage,
                                                    last_visit_dt,
                                                    towage_flag,
                                                    wharf_crane_avl_flag,
                                                    nw_period_hday_flag,
                                                    priority_vessel_no,
                                                    created_by,
                                                    created_on,
                                                    start_date,
                                                    end_date,
                                                    more_than_10ton_flag,
                                                    harbour_type,
                                                    ref_calinv_vcn
                       )
              VALUES   (
                           i.calinv_vcn,
                           l_actual_serv_id,
                           0,
                           i.service_cd,
                           CASE
                              WHEN i.service_cd = 'S/9' THEN 24
                              ELSE i.total_qty
                           END,
                           i.uom_cd,
                           i.status_flag,
                           i.del_flag,
                           i.no_of_tug_barge,
                           i.port_conv_flag,
                           i.loc_cat_cd1,
                           i.loc_cat_cd2,
                           i.location_cd1,
                           i.location_cd2,
                           i.cold_move_flag,
                           i.berth_type_flag,
                           i.port_premisis_flag,
                           i.owned_by_port_flag,
                           i.ballast_reship_unship_flag,
                           i.cargo_tonnage,
                           i.deck_cargo_tonnage,
                           i.last_visit_dt,
                           i.towage_flag,
                           i.wharf_crane_avl_flag,
                           i.nw_period_hday_flag,
                           i.priority_vessel_no,
                           'ADMIN',
                           SYSDATE,
                           i.start_date,
                           CASE
                              WHEN i.service_cd = 'S/9' THEN i.start_date + 1
                              ELSE i.end_date
                           END,
                           i.more_than_10ton_flag,
                           i.harbour_type,
                           i.calinv_vcn
                       );
         END LOOP;
      END IF;
   END IF;
END up_service_plan_tgr;
/




