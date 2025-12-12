CREATE OR REPLACE TRIGGER EPISVOC."UP_SERVICE_PLAN"
   AFTER INSERT
   ON episvoc.po_td_reqvac_vessel_pcs
   FOR EACH ROW
DECLARE
   l_cfs_no                 vs_td_service_plan.serv_req_id%TYPE;
   l_status_flag            po_th_reqvac_pcs.status_flag%TYPE;
   l_vcn                    po_th_reqvac_pcs.vcn%TYPE;
   l_service_cd             vs_m_services.service_cd%TYPE;
   l_man_code               vs_m_services.man_code%TYPE;
   l_cnt                    NUMBER;
   l_location_cd            VARCHAR2 (10);
   l_ballast_cargo_bc       VARCHAR2 (1);
   l_wharf_crane_avl_flag   VARCHAR2 (1);
   l_cargo_tonnage          NUMBER (8, 2);
   l_norms                  NUMBER (8, 2);
BEGIN
   SELECT   status_flag, vcn
     INTO   l_status_flag, l_vcn
     FROM   po_th_reqvac_pcs
    WHERE   reqvac_document_number = :new.reqvac_document_number
            AND reqvac_amendment_number = :new.reqvac_amendment_number;

   IF l_status_flag = 'S'
   THEN
      SELECT   COUNT ( * )
        INTO   l_cnt
        FROM   vs_th_service_plan
       WHERE   calinv_vcn = l_vcn;

      IF l_cnt = 0
      THEN
         INSERT INTO vs_th_service_plan (calinv_vcn,
                                         vessel_no,
                                         vsl_type_cd,
                                         created_by,
                                         created_on,
                                         zone_id)
            SELECT   calinv_vcn,
                     vessel_no,
                     vessel_type,
                     'ADMIN',
                     SYSDATE,
                     zone_id
              FROM   vs_vsinfo_endr_vw
             WHERE   calinv_vcn = l_vcn;
      END IF;

      SELECT   service_cd, man_code
        INTO   l_service_cd, l_man_code
        FROM   vs_m_services
       WHERE   pcs_service_cd = :new.sub_service_type
               AND pcs_vsl_service_type_cd = :new.service_type;

      BEGIN
         SELECT   bb.location_cd, CV.ballast_cargo_bc
           INTO   l_location_cd, l_ballast_cargo_bc
           FROM   vs_th_berman_voyage_pcs bh,
                  vs_td_berman_berth_pcs bb,
                  po_t_calinv_pcs CV
          WHERE   bh.berman_document_number = bb.berman_document_number
                  AND bh.berman_ammendment_number =
                        bb.berman_ammendment_number
                  AND bh.berman_vcn = CV.calinv_vcn
                  AND CV.calinv_amendment_number =
                        (SELECT   MAX (calinv_amendment_number)
                           FROM   po_t_calinv_pcs
                          WHERE   calinv_vcn = CV.calinv_vcn)
                  AND bh.berman_vcn = l_vcn;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_location_cd := 'LOC/69';
            l_ballast_cargo_bc := 'G';
      END;

      IF l_man_code IN ('BHC', 'ANC', 'LTG', 'THC')
      THEN
         SELECT   CASE
                     WHEN SUBSTR (vessel_no, 1, 2) = 'ZB'
                     THEN
                        gn_tran_pk_zoneb_gen_fn (l_man_code,
                                                 'VS_TD_SERVICE_PLAN',
                                                 'SERV_REQ_ID',
                                                 4,
                                                 expected_arrival_date)
                     ELSE
                        vs_serviceplan_key_gen_fn (expected_arrival_date,
                                                   l_man_code,
                                                   'VS_TD_SERVICE_PLAN',
                                                   'SERV_REQ_ID')
                  END
           INTO   l_cfs_no
           FROM   vs_vsinfo_endr_vw
          WHERE   calinv_vcn = l_vcn;

         IF l_man_code = 'BHC'
         THEN
            SELECT   NVL (wharf_crane_avl_flag, 'N')
              INTO   l_wharf_crane_avl_flag
              FROM   vs_mh_locmaster
             WHERE   location_cd = l_location_cd;
         END IF;

         IF l_man_code = 'BHC'
         THEN
            BEGIN
               SELECT   a.cargo_tonnage, b.norms
                 INTO   l_cargo_tonnage, l_norms
                 FROM   (SELECT   *
                           FROM   po_t_calinv_pcs
                          WHERE   status_flag = 'S' AND calinv_vcn = l_vcn) a,
                        (SELECT   *
                           FROM   vs_m_cargomst
                          WHERE   del_flag = 'N') b
                WHERE   a.cargo_desc = b.cargo_cd_desc;
            EXCEPTION
               WHEN NO_DATA_FOUND
               THEN
                  l_cargo_tonnage := NULL;
                  l_norms := NULL;
            END;
         END IF;

         INSERT INTO vs_td_service_plan (calinv_vcn,
                                         serv_req_id,
                                         serv_req_amendment_no,
                                         party_cd,
                                         service_cd,
                                         total_qty,
                                         uom_cd,
                                         del_flag,
                                         location_cd1,
                                         location_cd2,
                                         created_by,
                                         created_on,
                                         start_date,
                                         end_date,
                                         wharf_crane_avl_flag,
                                         reqvac_document_number)
            SELECT   calinv_vcn,
                     l_cfs_no,
                     0,
                     party_cd,
                     l_service_cd,
                     CASE
                        WHEN l_cargo_tonnage IS NOT NULL
                             AND l_norms IS NOT NULL
                        THEN
                           DECODE (
                              l_man_code,
                              'BHC',
                              CASE
                                 WHEN CEIL (
                                         (l_cargo_tonnage / l_norms) * 24
                                      ) >
                                         CEIL( (expected_departure_date
                                                - expected_arrival_date)
                                              * 24)
                                 THEN
                                    CEIL ( (l_cargo_tonnage / l_norms) * 24)
                                 ELSE
                                    CEIL( (expected_departure_date
                                           - expected_arrival_date)
                                         * 24)
                              END,
                              :new.quantity_1
                           )
                        ELSE
                           DECODE (
                              l_man_code,
                              'BHC',
                              CEIL( (expected_departure_date
                                     - expected_arrival_date)
                                   * 24),
                              :new.quantity_1
                           )
                     END,
                     'U/6',
                     'N',
                     NULL,
                     DECODE (l_man_code, 'BHC', l_location_cd, NULL),
                     'ADMIN',
                     SYSDATE,
                     expected_arrival_date,
                     CASE
                        WHEN l_cargo_tonnage IS NOT NULL
                             AND l_norms IS NOT NULL
                        THEN
                           DECODE (
                              l_man_code,
                              'BHC',
                              CASE
                                 WHEN CEIL (
                                         (l_cargo_tonnage / l_norms) * 24
                                      ) >
                                         CEIL( (expected_departure_date
                                                - expected_arrival_date)
                                              * 24)
                                 THEN
                                    expected_arrival_date
                                    + CEIL ( (l_cargo_tonnage / l_norms)* 24)/24
                                 ELSE
                                    expected_departure_date
                              END,
                              expected_arrival_date + (:new.quantity_1 / 24)
                           )
                        ELSE
                           DECODE (
                              l_man_code,
                              'BHC',
                              expected_departure_date,
                              expected_arrival_date + (:new.quantity_1 / 24)
                           )
                     END,
                     l_wharf_crane_avl_flag,
                     :new.reqvac_document_number
              FROM   vs_vsinfo_endr_vw
             WHERE   calinv_vcn = l_vcn;
      ELSIF l_man_code IN ('PDS', 'PLT')
      THEN
         SELECT   CASE
                     WHEN SUBSTR (vessel_no, 1, 2) = 'ZB'
                     THEN
                        gn_tran_pk_zoneb_gen_fn (l_man_code,
                                                 'VS_TD_SERVICE_PLAN',
                                                 'SERV_REQ_ID',
                                                 4,
                                                 expected_arrival_date)
                     ELSE
                        vs_serviceplan_key_gen_fn (expected_arrival_date,
                                                   l_man_code,
                                                   'VS_TD_SERVICE_PLAN',
                                                   'SERV_REQ_ID')
                  END
           INTO   l_cfs_no
           FROM   vs_vsinfo_endr_vw
          WHERE   calinv_vcn = l_vcn;

         INSERT INTO vs_td_service_plan (calinv_vcn,
                                         serv_req_id,
                                         serv_req_amendment_no,
                                         party_cd,
                                         service_cd,
                                         total_qty,
                                         uom_cd,
                                         del_flag,
                                         location_cd1,
                                         location_cd2,
                                         created_by,
                                         created_on,
                                         start_date,
                                         end_date,
                                         ballast_reship_unship_flag,
                                         reqvac_document_number)
            SELECT   calinv_vcn,
                     l_cfs_no,
                     0,
                     party_cd,
                     l_service_cd,
                     grt_mt,
                     'U/126',
                     'N',
                     :new.from_location,
                     :new.to_location,
                     'ADMIN',
                     SYSDATE,
                     expected_arrival_date,
                     expected_departure_date,
                     DECODE (l_man_code,
                             'PDS',
                             DECODE (l_ballast_cargo_bc, 'B', 'B', 'G'),
                             NULL),
                     :new.reqvac_document_number
              FROM   vs_vsinfo_endr_vw
             WHERE   calinv_vcn = l_vcn;
      ELSIF l_man_code IN ('WSP')
      THEN
         SELECT   CASE
                     WHEN SUBSTR (vessel_no, 1, 2) = 'ZB'
                     THEN
                        gn_tran_pk_zoneb_gen_fn (l_man_code,
                                                 'VS_TD_SERVICE_PLAN',
                                                 'SERV_REQ_ID',
                                                 4,
                                                 expected_arrival_date)
                     ELSE
                        vs_serviceplan_key_gen_fn (expected_arrival_date,
                                                   l_man_code,
                                                   'VS_TD_SERVICE_PLAN',
                                                   'SERV_REQ_ID')
                  END
           INTO   l_cfs_no
           FROM   vs_vsinfo_endr_vw
          WHERE   calinv_vcn = l_vcn;

         INSERT INTO vs_td_service_plan (calinv_vcn,
                                         serv_req_id,
                                         serv_req_amendment_no,
                                         party_cd,
                                         service_cd,
                                         total_qty,
                                         uom_cd,
                                         del_flag,
                                         location_cd1,
                                         location_cd2,
                                         created_by,
                                         created_on,
                                         start_date,
                                         end_date,
                                         reqvac_document_number)
            SELECT   calinv_vcn,
                     l_cfs_no,
                     0,
                     party_cd,
                     l_service_cd,
                     :new.quantity_1,
                     'U/20',
                     'N',
                     :new.from_location,
                     :new.to_location,
                     'ADMIN',
                     SYSDATE,
                     expected_arrival_date,
                     expected_departure_date,
                     :new.reqvac_document_number
              FROM   vs_vsinfo_endr_vw
             WHERE   calinv_vcn = l_vcn;
      ELSE
         SELECT   CASE
                     WHEN SUBSTR (vessel_no, 1, 2) = 'ZB'
                     THEN
                        gn_tran_pk_zoneb_gen_fn (l_man_code,
                                                 'VS_TD_SERVICE_PLAN',
                                                 'SERV_REQ_ID',
                                                 4,
                                                 expected_arrival_date)
                     ELSE
                        vs_serviceplan_key_gen_fn (expected_arrival_date,
                                                   l_man_code,
                                                   'VS_TD_SERVICE_PLAN',
                                                   'SERV_REQ_ID')
                  END
           INTO   l_cfs_no
           FROM   vs_vsinfo_endr_vw
          WHERE   calinv_vcn = l_vcn;

         INSERT INTO vs_td_service_plan (calinv_vcn,
                                         serv_req_id,
                                         serv_req_amendment_no,
                                         party_cd,
                                         service_cd,
                                         del_flag,
                                         location_cd1,
                                         location_cd2,
                                         created_by,
                                         created_on,
                                         start_date,
                                         end_date,
                                         reqvac_document_number)
            SELECT   calinv_vcn,
                     l_cfs_no,
                     0,
                     party_cd,
                     l_service_cd,
                     'N',
                     :new.from_location,
                     :new.to_location,
                     'ADMIN',
                     SYSDATE,
                     expected_arrival_date,
                     expected_departure_date,
                     :new.reqvac_document_number
              FROM   vs_vsinfo_endr_vw
             WHERE   calinv_vcn = l_vcn;
      END IF;
   END IF;
END up_service_plan;
/




