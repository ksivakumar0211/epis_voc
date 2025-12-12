CREATE OR REPLACE PROCEDURE "RPT_CH004_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_date              VARCHAR2 DEFAULT NULL,
   p_shift             VARCHAR2 DEFAULT NULL
)
IS
   l_cnt             NUMBER := 1;
   l_cnt1            NUMBER := 1;
   l_type_of_indent  CHAR(1) ;
   l_stevador_gang   NUMBER := NULL;
   l_stevador_obs    NUMBER := NULL;
   l_stevador_tc     NUMBER := NULL;
   l_stevador_mas    NUMBER := NULL;
   l_stevador_wm     NUMBER := NULL;
   l_stevador_sm     NUMBER := NULL;
   l_stevador_maz    NUMBER := NULL;
   l_shore_gang      NUMBER := NULL;
   l_shore_tc        NUMBER := NULL;
   l_shore_mas       NUMBER := NULL;
   l_shore_maz       NUMBER := NULL;
   l_date            DATE   := TO_DATE (p_date, 'dd/mm/rrrr');
BEGIN
   chlp_demand_supply_proc.gang_allocation (p_shift, l_date, 'ADMIN');

   DELETE FROM rpt_ch004_temp;

   FOR i IN (select a.position_name, a.position_cd,
                                       a.actual_date_of_work, a.working_shift,
                                       a.man_agent_code, a.stevedor_agent,
                                       a.vcn, a.vessel_name,a.vessel_no, a.cargo_cd,
                                       a.cargo_cd_desc
from
(SELECT d.position_name, a.position_cd,
                                       a.actual_date_of_work, a.working_shift,
                                       i.man_agent_code, a.stevedor_agent,
                                       a.vcn, b.vessel_name,b.vessel_no, c.cargo_cd,
                                       c.cargo_cd_desc,
rank() over( order by NVL (j.priority_srl_no, 99999999),
                                   DECODE (a.type_of_indent, 'N', 1, 'S', 2, 3)) sl                                     
                                  FROM chlp_th_agent_indent_info a,
                                       vs_vsinfo_endr_vw b,
                                       vs_m_cargomst c,
                                       vs_md_loc_position d,
                                       chlp_mh_cargo_man_scal_dtls e,
                                       po_mh_agent i,
                                       (SELECT *
                                          FROM chlp_m_day_wise_brth_priority
                                         WHERE day_of_the_week =
                                                  TRIM (TO_CHAR (l_date,
                                                                 'DAY')
                                                       )) j
                                 WHERE a.vcn = b.calinv_vcn
                                   AND a.stevedor_agent = i.party_cd
                                   AND a.position_cd = d.position_cd(+)
                                   AND d.position_cd = j.position_cd(+)
                                   AND a.manning_scale_id = e.manning_scale_id
                                   AND e.manning_cargo_type = c.cargo_cd
                                   AND a.actual_date_of_work = l_date
                                   AND a.working_shift = p_shift) a
group by 
a.position_name, a.position_cd,
                                       a.actual_date_of_work, a.working_shift,
                                       a.man_agent_code, a.stevedor_agent,
                                       a.vcn, a.vessel_name,a.vessel_no, a.cargo_cd,
                                       a.cargo_cd_desc                                                                           
order by max(a.sl))
   LOOP
      FOR j IN (SELECT   c.indent_code, c.type_of_indent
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
            FOR l IN (SELECT COUNT (a.berth_gang_allot_id) cont_no
                        FROM chlp_th_brth_wise_gng_demand a
                       WHERE a.indent_code = j.indent_code)
            LOOP
               l_stevador_gang := NVL (l_stevador_gang, 0) + l.cont_no;
            END LOOP;

            FOR k IN (SELECT   COUNT (b.employee_roll) cont_no, c.short_desg
                          FROM chlp_th_brth_wise_gng_demand a,
                               chlp_td_brth_wise_gng_demand b,
                               chlp_m_designation c
                         WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                           AND b.desig_id_actual = c.designation_id
                           AND a.indent_code = j.indent_code
                      GROUP BY c.short_desg)
            LOOP
               IF k.short_desg = 'OBS'
               THEN
                  l_stevador_obs := NVL (l_stevador_obs, 0) + k.cont_no;
               ELSIF k.short_desg = 'TC'
               THEN
                  l_stevador_tc := NVL (l_stevador_tc, 0) + k.cont_no;
               ELSIF k.short_desg = 'MAI'
               THEN
                  l_stevador_mas := NVL (l_stevador_mas, 0) + k.cont_no;
               ELSIF k.short_desg = 'WM'
               THEN
                  l_stevador_wm := NVL (l_stevador_wm, 0) + k.cont_no;
               ELSIF k.short_desg = 'SM'
               THEN
                  l_stevador_sm := NVL (l_stevador_sm, 0) + k.cont_no;
               ELSIF k.short_desg = 'MAZ'
               THEN
                  l_stevador_maz := NVL (l_stevador_maz, 0) + k.cont_no;
               END IF;
            END LOOP;
            
            l_type_of_indent := j.type_of_indent;
            
         ELSIF j.type_of_indent = 'S'
         THEN
            FOR l IN (SELECT COUNT (a.berth_gang_allot_id) cont_no
                        FROM chlp_th_brth_wise_gng_demand a
                       WHERE a.indent_code = j.indent_code)
            LOOP
               l_shore_gang := NVL (l_shore_gang, 0) + l.cont_no;
            END LOOP;

            FOR k IN (SELECT   COUNT (b.employee_roll) cont_no, c.short_desg
                          FROM chlp_th_brth_wise_gng_demand a,
                               chlp_td_brth_wise_gng_demand b,
                               chlp_m_designation c
                         WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                           AND b.desig_id_actual = c.designation_id
                           AND a.indent_code = j.indent_code
                      GROUP BY c.short_desg)
            LOOP
               IF k.short_desg = 'TC'
               THEN
                  l_shore_tc := NVL (l_shore_tc, 0) + k.cont_no;
               ELSIF k.short_desg = 'MAI'
               THEN
                  l_shore_mas := NVL (l_shore_mas, 0) + k.cont_no;
               ELSIF k.short_desg = 'MAZ'
               THEN
                  l_shore_maz := NVL (l_shore_maz, 0) + k.cont_no;
               END IF;
            END LOOP;
            
            l_type_of_indent := j.type_of_indent;
            
         ELSE
            FOR l IN (SELECT COUNT (a.berth_gang_allot_id) cont_no
                        FROM chlp_th_brth_wise_gng_demand a
                       WHERE a.indent_code = j.indent_code)
            LOOP
               l_shore_gang := NVL (l_shore_gang, 0) + l.cont_no;
            END LOOP;

            FOR k IN (SELECT   COUNT (b.employee_roll) cont_no, c.short_desg
                          FROM chlp_th_brth_wise_gng_demand a,
                               chlp_td_brth_wise_gng_demand b,
                               chlp_m_designation c
                         WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                           AND b.desig_id_actual = c.designation_id
                           AND a.indent_code = j.indent_code
                      GROUP BY c.short_desg)
            LOOP
               IF k.short_desg = 'TC'
               THEN
                  l_shore_tc := NVL (l_shore_tc, 0) + k.cont_no;
               ELSIF k.short_desg = 'MAI'
               THEN
                  l_shore_mas := NVL (l_shore_mas, 0) + k.cont_no;
               ELSIF k.short_desg = 'MAZ'
               THEN
                  l_shore_maz := NVL (l_shore_maz, 0) + k.cont_no;
               END IF;
            END LOOP;

            INSERT INTO rpt_ch004_temp
                        (slno, berth, usr,
                         vessel_operation, cargo, stevador_gang,
                         stevador_obs, stevador_tc, stevador_mas,
                         stevador_wm, stevador_sm, stevador_maz,
                         shore_gang, shore_tc, shore_mas, shore_maz,
                         trans_date,
                         trans_day,
                         shift,vessel_no
                        )
                 VALUES (l_cnt+l_cnt1, 'CB'||l_cnt1, i.man_agent_code,
                         i.vessel_name, i.cargo_cd_desc, l_stevador_gang,
                         l_stevador_obs, l_stevador_tc, l_stevador_mas,
                         l_stevador_wm, l_stevador_sm, l_stevador_maz,
                         l_shore_gang, l_shore_tc, l_shore_mas, l_shore_maz,
                         i.actual_date_of_work,
                         TRIM (TO_CHAR (i.actual_date_of_work, 'DAY')),
                         i.working_shift,
                         i.vessel_no
                        );

            l_shore_gang := NULL;
            l_shore_tc := NULL;
            l_shore_mas := NULL;
            l_shore_maz := NULL;
            l_cnt1 := l_cnt1 + 1;
            l_type_of_indent := j.type_of_indent;
            
         END IF;
         
      END LOOP;
      
      if l_type_of_indent <> 'L' then

      INSERT INTO rpt_ch004_temp
                  (slno, berth, usr, vessel_operation,
                   cargo, stevador_gang, stevador_obs,
                   stevador_tc, stevador_mas, stevador_wm,
                   stevador_sm, stevador_maz, shore_gang, shore_tc,
                   shore_mas, shore_maz, trans_date,
                   trans_day,
                   shift,
                   vessel_no
                  )
           VALUES (l_cnt, i.position_name, i.man_agent_code, i.vessel_name,
                   i.cargo_cd_desc, l_stevador_gang, l_stevador_obs,
                   l_stevador_tc, l_stevador_mas, l_stevador_wm,
                   l_stevador_sm, l_stevador_maz, l_shore_gang, l_shore_tc,
                   l_shore_mas, l_shore_maz, i.actual_date_of_work,
                   TRIM (TO_CHAR (i.actual_date_of_work, 'DAY')),
                   i.working_shift,
                   i.vessel_no
                  );
       end if;           

      l_cnt := l_cnt + 1;
      l_stevador_gang := NULL;
      l_stevador_obs := NULL;
      l_stevador_tc := NULL;
      l_stevador_mas := NULL;
      l_stevador_wm := NULL;
      l_stevador_sm := NULL;
      l_stevador_maz := NULL;
      l_shore_gang := NULL;
      l_shore_tc := NULL;
      l_shore_mas := NULL;
      l_shore_maz := NULL;
   END LOOP;

   COMMIT;

  OPEN p_recordset FOR
      SELECT slno, CASE
                WHEN berth IS NULL
                   THEN 'CB' || slno
                ELSE berth
             END berth, usr, vessel_operation, vessel_no, cargo, stevador_gang,
             stevador_obs, stevador_tc, stevador_mas, stevador_wm,
             stevador_sm, stevador_maz, shore_gang, shore_tc, shore_mas,
             shore_maz, trans_date, trans_day, shift
        FROM rpt_ch004_temp a                          /*,
                                       (SELECT *
                                          FROM chlp_m_day_wise_brth_priority
                                         WHERE day_of_the_week = TRIM (TO_CHAR (l_date, 'DAY'))) b,
                                       vs_md_loc_position c
                                 WHERE c.position_cd = b.position_cd(+) AND a.berth = c.position_name(+)
                              ORDER BY b.priority_srl_no*/;
END; 
/

