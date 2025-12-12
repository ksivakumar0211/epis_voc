CREATE OR REPLACE FUNCTION EPISVOC.chlp_actual_levy_fn
   RETURN chlp_actual_levy_tab
   PIPELINED
IS
   l_process                VARCHAR2 (1);
   l_qty                    NUMBER;
   l_cnt_log                NUMBER;
   l_cnt_final_log          NUMBER;
   l_vessel_no              VARCHAR2 (10 BYTE);
   l_vessel_name            VARCHAR2 (50 BYTE);
   l_shipping_agent         VARCHAR2 (50 BYTE);
   l_cargo_cd_desc          VARCHAR2 (50 BYTE);
   l_stevedore_agent        VARCHAR2 (50 BYTE);
   l_activity_zone_desc     VARCHAR2 (100 BYTE);
   l_chlp_actual_levy_obj   chlp_actual_levy_obj;
BEGIN
   FOR i IN (SELECT   *
               FROM   chlp_th_adv_levy_chg a
              WHERE   NOT EXISTS (SELECT   *
                                    FROM   chlp_th_actual_levy
                                   WHERE   levy_cd = a.tran_no))
   LOOP
      IF i.op_area_code = 'SP/000007'
      THEN
         BEGIN
            SELECT DISTINCT  'Y'
              INTO   l_process
              FROM   po_t_vessel_complition_cr
             WHERE   vessel_no = (SELECT   vessel_no
                                    FROM   vs_t_vessel_number
                                   WHERE   calinv_vcn = i.vcn)
                     AND (cnf_start_time IS NOT NULL OR cnf_end_time IS NOT NULL);
         EXCEPTION
            WHEN NO_DATA_FOUND
            THEN
               l_process := 'N';
         END;
      ELSE
         BEGIN
            SELECT   'Y'
              INTO   l_process
              FROM   vs_t_vessel_number
             WHERE   calinv_vcn = i.vcn AND flg_sail_out = 'Y';
         EXCEPTION
            WHEN NO_DATA_FOUND
            THEN
               l_process := 'N';
         END;
      END IF;

      IF l_process = 'Y'
      THEN
         BEGIN
            SELECT   SUM (cargo_qty) qty,
                     COUNT (finalize) cnt_log,
                     SUM (CASE WHEN finalize = 'Y' THEN 1 ELSE 0 END)
                        cnt_final_log
              INTO   l_qty, l_cnt_log, l_cnt_final_log
              FROM   chlp_th_agent_indent_info b,
                     chlp_th_brth_wise_gng_altmnt c,
                     chlp_data_sheet_wh d
             WHERE       b.levy_cd = i.tran_no
                     AND c.indent_code = b.indent_code
                     AND c.berth_gang_allot_id = d.gang_id;
         EXCEPTION
            WHEN NO_DATA_FOUND
            THEN
               l_qty := 0;
               l_cnt_log := 0;
               l_cnt_final_log := 1;
         END;


         IF l_cnt_log = l_cnt_final_log
         THEN
            SELECT   vessel_no
              INTO   l_vessel_no
              FROM   vs_vsinfo_vw
             WHERE   calinv_vcn = i.vcn;

            SELECT   vessel_name
              INTO   l_vessel_name
              FROM   vs_vsinfo_vw
             WHERE   calinv_vcn = i.vcn;

            SELECT   agent_nm
              INTO   l_shipping_agent
              FROM   po_mh_agent
             WHERE   party_cd = i.shipping_agent;

            SELECT   cargo_cd_desc
              INTO   l_cargo_cd_desc
              FROM   vs_m_cargomst
             WHERE   cargo_cd = i.cargo_cd;

            SELECT   agent_nm
              INTO   l_stevedore_agent
              FROM   po_mh_agent
             WHERE   party_cd = i.stevedore_agent;

            IF i.sp_operation = 'Y'
            THEN
               SELECT   activity_zone_desc
                 INTO   l_activity_zone_desc
                 FROM   chlp_m_adv_levy_chg
                WHERE   activity_zone_flag = i.op_area_code;
            END IF;

            l_chlp_actual_levy_obj :=
               chlp_actual_levy_obj (i.vcn,
                                     l_vessel_no,
                                     l_vessel_name,
                                     i.shipping_agent,
                                     l_shipping_agent,
                                     i.cargo_cd,
                                     l_cargo_cd_desc,
                                     i.tran_no,
                                     i.tran_dt,
                                     i.stevedore_agent,
                                     l_stevedore_agent,
                                     CASE i.op_area_code
                                        WHEN 'SP/000007' THEN 'S'
                                        WHEN 'SP/000008' THEN 'L'
                                        ELSE i.type_of_operation
                                     END,
                                     i.sp_operation,
                                     l_activity_zone_desc,
                                     i.neture_of_cargo,
                                     i.op_area_code,
                                     l_qty);
            PIPE ROW (l_chlp_actual_levy_obj);

            l_vessel_no := NULL;
            l_vessel_name := NULL;
            l_shipping_agent := NULL;
            l_cargo_cd_desc := NULL;
            l_stevedore_agent := NULL;
            l_activity_zone_desc := NULL;
         END IF;
      END IF;
   END LOOP;
END; 
/

