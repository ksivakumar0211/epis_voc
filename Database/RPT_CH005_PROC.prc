CREATE OR REPLACE PROCEDURE "RPT_CH005_PROC" (
   p_recordset      OUT   sys_refcursor,
   p_date                 DATE DEFAULT NULL,
   p_shift                VARCHAR2 DEFAULT NULL,
   p_subreport_id         NUMBER
)
IS
   l_cnt                 NUMBER   := 1;
   l_cnt1                NUMBER   := 1;
   l_type_of_indent      CHAR (1);
   l_stevador_dmd_obs    NUMBER   := NULL;
   l_stevador_dmd_tc     NUMBER   := NULL;
   l_stevador_dmd_mas    NUMBER   := NULL;
   l_stevador_dmd_wm     NUMBER   := NULL;
   l_stevador_dmd_sm     NUMBER   := NULL;
   l_stevador_dmd_maz    NUMBER   := NULL;
   l_shore_dmd_tc        NUMBER   := NULL;
   l_shore_dmd_mas       NUMBER   := NULL;
   l_shore_dmd_maz       NUMBER   := NULL;
   l_stevador_sply_obs   NUMBER   := NULL;
   l_stevador_sply_tc    NUMBER   := NULL;
   l_stevador_sply_mas   NUMBER   := NULL;
   l_stevador_sply_wm    NUMBER   := NULL;
   l_stevador_sply_sm    NUMBER   := NULL;
   l_stevador_sply_maz   NUMBER   := NULL;
   l_shore_sply_tc       NUMBER   := NULL;
   l_shore_sply_mas      NUMBER   := NULL;
   l_shore_sply_maz      NUMBER   := NULL;
   l_date                DATE     := p_date;
BEGIN
   IF p_subreport_id = 1
   THEN
      chlp_demand_supply_proc.gang_allocation (p_shift, l_date, 'ADMIN');

      DELETE FROM rpt_ch005_temp;

      FOR i IN (SELECT   a.position_name, a.position_cd,
                         a.actual_date_of_work, a.working_shift,
                         a.man_agent_code, a.stevedor_agent, a.vcn,
                         a.vessel_name, a.cargo_cd, a.cargo_cd_desc
                    FROM (SELECT d.position_name, a.position_cd,
                                 a.actual_date_of_work, a.working_shift,
                                 i.man_agent_code, a.stevedor_agent, a.vcn,
                                 b.vessel_name, c.cargo_cd, c.cargo_cd_desc,
                                 RANK () OVER (ORDER BY NVL
                                                           (j.priority_srl_no,
                                                            99999999
                                                           ),
                                  DECODE (a.type_of_indent,
                                          'N', 1,
                                          'S', 2,
                                          3
                                         )) sl
                            FROM chlp_th_agent_indent_info a,
                                 vs_vsinfo_endr_vw b,
                                 vs_m_cargomst c,
                                 vs_md_loc_position d,
                                 chlp_mh_cargo_man_scal_dtls e,
                                 po_mh_agent i,
                                 (SELECT *
                                    FROM chlp_m_day_wise_brth_priority
                                   WHERE day_of_the_week =
                                                TRIM (TO_CHAR (l_date, 'DAY'))) j
                           WHERE a.vcn = b.calinv_vcn
                             AND a.stevedor_agent = i.party_cd
                             AND a.position_cd = d.position_cd(+)
                             AND d.position_cd = j.position_cd(+)
                             AND a.manning_scale_id = e.manning_scale_id
                             AND e.manning_cargo_type = c.cargo_cd
                             AND a.actual_date_of_work = l_date
                             AND a.working_shift = p_shift) a
                GROUP BY a.position_name,
                         a.position_cd,
                         a.actual_date_of_work,
                         a.working_shift,
                         a.man_agent_code,
                         a.stevedor_agent,
                         a.vcn,
                         a.vessel_name,
                         a.cargo_cd,
                         a.cargo_cd_desc
                ORDER BY MAX (a.sl))
      LOOP
         FOR j IN (SELECT c.indent_code, c.type_of_indent
                     FROM chlp_th_agent_indent_info c,
                          chlp_mh_cargo_man_scal_dtls d,
                          vs_m_cargomst e
                    WHERE c.manning_scale_id = d.manning_scale_id
                      AND d.manning_cargo_type = e.cargo_cd
                      AND NVL (c.position_cd, 'X') = NVL (i.position_cd, 'X')
                      AND c.actual_date_of_work = i.actual_date_of_work
                      AND c.working_shift = i.working_shift
                      AND c.stevedor_agent = i.stevedor_agent
                      AND c.vcn = i.vcn
                      AND e.cargo_cd = i.cargo_cd)
         LOOP
            IF j.type_of_indent = 'N'
            THEN
               FOR k IN (SELECT   COUNT (b.employee_roll) cont_no,
                                  c.short_desg
                             FROM chlp_th_brth_wise_gng_demand a,
                                  chlp_td_brth_wise_gng_demand b,
                                  chlp_m_designation c
                            WHERE a.berth_gang_allot_id =
                                                         b.berth_gang_allot_id
                              AND b.desig_id_actual = c.designation_id
                              AND a.indent_code = j.indent_code
                         GROUP BY c.short_desg)
               LOOP
                  IF k.short_desg = 'OBS'
                  THEN
                     l_stevador_dmd_obs :=
                                       NVL (l_stevador_dmd_obs, 0)
                                       + k.cont_no;
                  ELSIF k.short_desg = 'TC'
                  THEN
                     l_stevador_dmd_tc :=
                                        NVL (l_stevador_dmd_tc, 0)
                                        + k.cont_no;
                  ELSIF k.short_desg = 'MAI'
                  THEN
                     l_stevador_dmd_mas :=
                                       NVL (l_stevador_dmd_mas, 0)
                                       + k.cont_no;
                  ELSIF k.short_desg = 'WM'
                  THEN
                     l_stevador_dmd_wm :=
                                        NVL (l_stevador_dmd_wm, 0)
                                        + k.cont_no;
                  ELSIF k.short_desg = 'SM'
                  THEN
                     l_stevador_dmd_sm :=
                                        NVL (l_stevador_dmd_sm, 0)
                                        + k.cont_no;
                  ELSIF k.short_desg = 'MAZ'
                  THEN
                     l_stevador_dmd_maz :=
                                       NVL (l_stevador_dmd_maz, 0)
                                       + k.cont_no;
                  END IF;
               END LOOP;

               FOR l IN (SELECT   COUNT (b.employee_roll) cont_no,
                                  c.short_desg
                             FROM chlp_th_brth_wise_gng_altmnt a,
                                  chlp_td_brthwse_gng_altmnt_rol b,
                                  chlp_m_designation c
                            WHERE a.berth_gang_allot_id =
                                                         b.berth_gang_allot_id
                              AND b.desig_id_actual = c.designation_id
                              AND a.indent_code = j.indent_code
                         GROUP BY c.short_desg)
               LOOP
                  IF l.short_desg = 'OBS'
                  THEN
                     l_stevador_sply_obs :=
                                      NVL (l_stevador_sply_obs, 0)
                                      + l.cont_no;
                  ELSIF l.short_desg = 'TC'
                  THEN
                     l_stevador_sply_tc :=
                                       NVL (l_stevador_sply_tc, 0)
                                       + l.cont_no;
                  ELSIF l.short_desg = 'MAI'
                  THEN
                     l_stevador_sply_mas :=
                                      NVL (l_stevador_sply_mas, 0)
                                      + l.cont_no;
                  ELSIF l.short_desg = 'WM'
                  THEN
                     l_stevador_sply_wm :=
                                       NVL (l_stevador_sply_wm, 0)
                                       + l.cont_no;
                  ELSIF l.short_desg = 'SM'
                  THEN
                     l_stevador_sply_sm :=
                                       NVL (l_stevador_sply_sm, 0)
                                       + l.cont_no;
                  ELSIF l.short_desg = 'MAZ'
                  THEN
                     l_stevador_sply_maz :=
                                      NVL (l_stevador_sply_maz, 0)
                                      + l.cont_no;
                  END IF;
               END LOOP;
               
               l_type_of_indent := j.type_of_indent;
               
            ELSIF j.type_of_indent = 'S'
            THEN
               FOR k IN (SELECT   COUNT (b.employee_roll) cont_no,
                                  c.short_desg
                             FROM chlp_th_brth_wise_gng_demand a,
                                  chlp_td_brth_wise_gng_demand b,
                                  chlp_m_designation c
                            WHERE a.berth_gang_allot_id =
                                                         b.berth_gang_allot_id
                              AND b.desig_id_actual = c.designation_id
                              AND a.indent_code = j.indent_code
                         GROUP BY c.short_desg)
               LOOP
                  IF k.short_desg = 'TC'
                  THEN
                     l_shore_dmd_tc := NVL (l_shore_dmd_tc, 0) + k.cont_no;
                  ELSIF k.short_desg = 'MAI'
                  THEN
                     l_shore_dmd_mas := NVL (l_shore_dmd_mas, 0) + k.cont_no;
                  ELSIF k.short_desg = 'MAZ'
                  THEN
                     l_shore_dmd_maz := NVL (l_shore_dmd_maz, 0) + k.cont_no;
                  END IF;
               END LOOP;

               FOR l IN (SELECT   COUNT (b.employee_roll) cont_no,
                                  c.short_desg
                             FROM chlp_th_brth_wise_gng_altmnt a,
                                  chlp_td_brthwse_gng_altmnt_rol b,
                                  chlp_m_designation c
                            WHERE a.berth_gang_allot_id =
                                                         b.berth_gang_allot_id
                              AND b.desig_id_actual = c.designation_id
                              AND a.indent_code = j.indent_code
                         GROUP BY c.short_desg)
               LOOP
                  IF l.short_desg = 'TC'
                  THEN
                     l_shore_sply_tc := NVL (l_shore_sply_tc, 0) + l.cont_no;
                  ELSIF l.short_desg = 'MAI'
                  THEN
                     l_shore_sply_mas := NVL (l_shore_sply_mas, 0)
                                         + l.cont_no;
                  ELSIF l.short_desg = 'MAZ'
                  THEN
                     l_shore_sply_maz := NVL (l_shore_sply_maz, 0)
                                         + l.cont_no;
                  END IF;
               END LOOP;

               l_type_of_indent := j.type_of_indent;
            ELSE
               FOR k IN (SELECT   COUNT (b.employee_roll) cont_no,
                                  c.short_desg
                             FROM chlp_th_brth_wise_gng_demand a,
                                  chlp_td_brth_wise_gng_demand b,
                                  chlp_m_designation c
                            WHERE a.berth_gang_allot_id =
                                                         b.berth_gang_allot_id
                              AND b.desig_id_actual = c.designation_id
                              AND a.indent_code = j.indent_code
                         GROUP BY c.short_desg)
               LOOP
                  IF k.short_desg = 'TC'
                  THEN
                     l_shore_dmd_tc := NVL (l_shore_dmd_tc, 0) + k.cont_no;
                  ELSIF k.short_desg = 'MAI'
                  THEN
                     l_shore_dmd_mas := NVL (l_shore_dmd_mas, 0) + k.cont_no;
                  ELSIF k.short_desg = 'MAZ'
                  THEN
                     l_shore_dmd_maz := NVL (l_shore_dmd_maz, 0) + k.cont_no;
                  END IF;
               END LOOP;

               FOR l IN (SELECT   COUNT (b.employee_roll) cont_no,
                                  c.short_desg
                             FROM chlp_th_brth_wise_gng_altmnt a,
                                  chlp_td_brthwse_gng_altmnt_rol b,
                                  chlp_m_designation c
                            WHERE a.berth_gang_allot_id =
                                                         b.berth_gang_allot_id
                              AND b.desig_id_actual = c.designation_id
                              AND a.indent_code = j.indent_code
                         GROUP BY c.short_desg)
               LOOP
                  IF l.short_desg = 'TC'
                  THEN
                     l_shore_sply_tc := NVL (l_shore_sply_tc, 0) + l.cont_no;
                  ELSIF l.short_desg = 'MAI'
                  THEN
                     l_shore_sply_mas := NVL (l_shore_sply_mas, 0)
                                         + l.cont_no;
                  ELSIF l.short_desg = 'MAZ'
                  THEN
                     l_shore_sply_maz := NVL (l_shore_sply_maz, 0)
                                         + l.cont_no;
                  END IF;
               END LOOP;

               INSERT INTO rpt_ch005_temp
                           (slno, berth, usr,
                            vessel_name, cargo,
                            stevador_dmd_obs, stevador_dmd_tc,
                            stevador_dmd_mas, stevador_dmd_wm,
                            stevador_dmd_sm, stevador_dmd_maz,
                            stevador_sply_obs, stevador_sply_tc,
                            stevador_sply_mas, stevador_sply_wm,
                            stevador_sply_sm, stevador_sply_maz,
                            shore_dmd_tc, shore_dmd_mas, shore_dmd_maz,
                            shore_sply_tc, shore_sply_mas,
                            shore_sply_maz, trans_date,
                            trans_day,
                            shift
                           )
                    VALUES (l_cnt + l_cnt1, 'CB' || l_cnt1, i.man_agent_code,
                            i.vessel_name, i.cargo_cd_desc,
                            l_stevador_dmd_obs, l_stevador_dmd_tc,
                            l_stevador_dmd_mas, l_stevador_dmd_wm,
                            l_stevador_dmd_sm, l_stevador_dmd_maz,
                            l_stevador_sply_obs, l_stevador_sply_tc,
                            l_stevador_sply_mas, l_stevador_sply_wm,
                            l_stevador_sply_sm, l_stevador_sply_maz,
                            l_shore_dmd_tc, l_shore_dmd_mas, l_shore_dmd_maz,
                            l_shore_sply_tc, l_shore_sply_mas,
                            l_shore_sply_maz, i.actual_date_of_work,
                            TRIM (TO_CHAR (i.actual_date_of_work, 'DAY')),
                            i.working_shift
                           );

               l_shore_dmd_tc := NULL;
               l_shore_dmd_mas := NULL;
               l_shore_dmd_maz := NULL;
               l_shore_sply_tc := NULL;
               l_shore_sply_mas := NULL;
               l_shore_sply_maz := NULL;
               l_cnt1 := l_cnt1 + 1;
               l_type_of_indent := j.type_of_indent;
            END IF;
         END LOOP;

         IF l_type_of_indent <> 'L'
         THEN
            INSERT INTO rpt_ch005_temp
                        (slno, berth, usr,
                         vessel_name, cargo, stevador_dmd_obs,
                         stevador_dmd_tc, stevador_dmd_mas,
                         stevador_dmd_wm, stevador_dmd_sm,
                         stevador_dmd_maz, stevador_sply_obs,
                         stevador_sply_tc, stevador_sply_mas,
                         stevador_sply_wm, stevador_sply_sm,
                         stevador_sply_maz, shore_dmd_tc,
                         shore_dmd_mas, shore_dmd_maz, shore_sply_tc,
                         shore_sply_mas, shore_sply_maz,
                         trans_date,
                         trans_day,
                         shift
                        )
                 VALUES (l_cnt, i.position_name, i.man_agent_code,
                         i.vessel_name, i.cargo_cd_desc, l_stevador_dmd_obs,
                         l_stevador_dmd_tc, l_stevador_dmd_mas,
                         l_stevador_dmd_wm, l_stevador_dmd_sm,
                         l_stevador_dmd_maz, l_stevador_sply_obs,
                         l_stevador_sply_tc, l_stevador_sply_mas,
                         l_stevador_sply_wm, l_stevador_sply_sm,
                         l_stevador_sply_maz, l_shore_dmd_tc,
                         l_shore_dmd_mas, l_shore_dmd_maz, l_shore_sply_tc,
                         l_shore_sply_mas, l_shore_sply_maz,
                         i.actual_date_of_work,
                         TRIM (TO_CHAR (i.actual_date_of_work, 'DAY')),
                         i.working_shift
                        );
         END IF;

         l_cnt := l_cnt + 1;
         l_stevador_dmd_obs := NULL;
         l_stevador_dmd_tc := NULL;
         l_stevador_dmd_mas := NULL;
         l_stevador_dmd_wm := NULL;
         l_stevador_dmd_sm := NULL;
         l_stevador_dmd_maz := NULL;
         l_shore_dmd_tc := NULL;
         l_shore_dmd_mas := NULL;
         l_shore_dmd_maz := NULL;
         l_stevador_sply_obs := NULL;
         l_stevador_sply_tc := NULL;
         l_stevador_sply_mas := NULL;
         l_stevador_sply_wm := NULL;
         l_stevador_sply_sm := NULL;
         l_stevador_sply_maz := NULL;
         l_shore_sply_tc := NULL;
         l_shore_sply_mas := NULL;
         l_shore_sply_maz := NULL;
      END LOOP;

      COMMIT;

      OPEN p_recordset FOR
         SELECT *
           FROM rpt_ch005_temp a                          /*,
                                          (SELECT *
                                             FROM chlp_m_day_wise_brth_priority
                                            WHERE day_of_the_week = TRIM (TO_CHAR (l_date, 'DAY'))) b,
                                          vs_md_loc_position c
                                    WHERE c.position_cd = b.position_cd(+) AND a.berth = c.position_name(+)
                                 ORDER BY b.priority_srl_no*/;
   ELSIF p_subreport_id = 2
   THEN
      DELETE FROM rpt_ch005_temp_1;

      INSERT INTO rpt_ch005_temp_1
         SELECT g.roll_no,
                (SELECT designation_name
                   FROM chlp_m_designation
                  WHERE designation_id = b.desig_id_actual) desig_id_actual,
                (SELECT designation_name
                   FROM chlp_m_designation
                  WHERE designation_id =
                                b.desig_id_in_operation)
                                                       desig_id_in_operation,
                f.position_name, i.man_agent_code, e.vessel_name,
                d.actual_date_of_work,
                TO_CHAR (d.actual_date_of_work, 'DAY'), d.working_shift
           FROM chlp_th_brth_wise_gng_altmnt a,
                chlp_td_brthwse_gng_altmnt_rol b,
                chlp_th_agent_indent_info d,
                vs_vsinfo_endr_vw e,
                vs_md_loc_position f,
                (SELECT *
                 FROM chlp_t_next_day_priority_dtls
                WHERE TO_DATE (roll_call_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')) g,
                po_mh_agent i
          WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
            AND d.stevedor_agent = i.party_cd
            AND b.employee_roll = g.employee_roll
            AND a.indent_code = d.indent_code
            AND d.position_cd = f.position_cd(+)
            AND d.vcn = e.calinv_vcn
            AND b.desig_id_actual <> b.desig_id_in_operation
            AND d.working_shift = p_shift
            AND TRUNC (d.actual_date_of_work) = p_date
            ORDER BY decode(desig_id_actual,'On-Board Supervisor',1,'Tally Clerk',2,'Maistry',3,'Winchman',4,'Signal Man',5,'Mazdoor',6,7), g.priority_srl;
            
      COMMIT;

      OPEN p_recordset FOR
         SELECT *
           FROM rpt_ch005_temp_1;
   END IF;
END; 
/

