CREATE OR REPLACE PROCEDURE         "RPT_CH002_PROC" (
   p_recordset      OUT   sys_refcursor,
   p_date                 DATE DEFAULT NULL,
   p_subreport_id         NUMBER
)
IS
   l_tot_role             NUMBER               := 0;
   l_tot_reported         NUMBER               := 0;
   l_tot_posted           NUMBER               := 0;
   l_not_allocated        NUMBER               := 0;
   l_tot_absent           NUMBER               := 0;
   l_att_ondate           NUMBER               := 0;
   l_att_priv             NUMBER               := 0;
   l_tot_strn             NUMBER               := 0;
   l_prv_qty              NUMBER               := 0;

   TYPE obj_rpt_ch002_temp_1 IS TABLE OF rpt_ch002_temp_1%ROWTYPE;

   tab_rpt_ch002_temp_1   obj_rpt_ch002_temp_1 := obj_rpt_ch002_temp_1 ();
BEGIN
   IF p_subreport_id = 2
   THEN
      DELETE FROM rpt_ch002_temp_3;

      FOR i IN (SELECT   DECODE (d.cargo_cd,
                                 'CRG/00020', 'SALT',
                                 'CRG/00071', 'T.COAL',
                                 'CARGO'
                                ) berth,
                         SUM (b.qty) on_date_qty
                    FROM chlp_th_agent_indent_info a,
                         po_td_logsheet_gang_tr b,
                         chlp_mh_cargo_man_scal_dtls c,
                         vs_m_cargomst d
                   WHERE a.indent_code = b.indent_code
                     AND a.manning_scale_id = c.manning_scale_id
                     AND c.manning_cargo_type = d.cargo_cd
                     AND b.detaintion_type = 'W'
                     AND a.actual_date_of_work = p_date - 1
                GROUP BY DECODE (d.cargo_cd,
                                 'CRG/00020', 'SALT',
                                 'CRG/00071', 'T.COAL',
                                 'CARGO'
                                )
                ORDER BY DECODE (d.cargo_cd,
                                 'CRG/00020', 'SALT',
                                 'CRG/00071', 'T.COAL',
                                 'CARGO'
                                ))
      LOOP
         BEGIN
            SELECT a.prv_date_qty
              INTO l_prv_qty
              FROM (SELECT   DECODE (d.cargo_cd,
                                     'CRG/00020', 'SALT',
                                     'CRG/00071', 'T.COAL',
                                     'CARGO'
                                    ) berth,
                             SUM (b.qty) prv_date_qty
                        FROM chlp_th_agent_indent_info a,
                             po_td_logsheet_gang_tr b,
                             chlp_mh_cargo_man_scal_dtls c,
                             vs_m_cargomst d
                       WHERE a.indent_code = b.indent_code
                         AND a.manning_scale_id = c.manning_scale_id
                         AND c.manning_cargo_type = d.cargo_cd
                         AND b.detaintion_type = 'W'
                         AND a.actual_date_of_work
                                BETWEEN TO_DATE (   '01-'
                                                 || TO_CHAR (p_date - 1,
                                                             'MON')
                                                 || '-'
                                                 || TO_CHAR (p_date - 1,
                                                             'RRRR'
                                                            ),
                                                 'DD-MON-RRRR'
                                                )
                                    AND p_date - 2
                    GROUP BY DECODE (d.cargo_cd,
                                     'CRG/00020', 'SALT',
                                     'CRG/00071', 'T.COAL',
                                     'CARGO'
                                    )) a
             WHERE a.berth = i.berth;
         EXCEPTION
            WHEN NO_DATA_FOUND
            THEN
               NULL;
         END;

         INSERT INTO rpt_ch002_temp_3
                     (berth, on_date,
                      up_date, daily_pos_date
                     )
              VALUES (i.berth, i.on_date_qty,
                      NVL (l_prv_qty, 0) + i.on_date_qty, p_date
                     );
      END LOOP;

      COMMIT;

      OPEN p_recordset FOR
         SELECT *
           FROM rpt_ch002_temp_3
          WHERE daily_pos_date = TO_DATE (p_date, 'dd/mm/rrrr');
   ELSIF p_subreport_id = 3
   THEN
      DELETE FROM rpt_ch002_temp_1;

      SELECT COUNT (a.employee_roll), COUNT (b.employee_roll)
        INTO l_tot_role, l_tot_reported
        FROM (SELECT *
                FROM chlp_t_emp_attendance_dtls
               WHERE TRUNC (attendance_date) = p_date - 1) b,
             (SELECT *
                FROM chlp_m_yrly_shift_roster_dtls
               WHERE is_weekly_off_day = 'N'
                 AND TRUNC (current_shift_date) = p_date - 1) a
       WHERE a.employee_roll = b.employee_roll(+);

      tab_rpt_ch002_temp_1.EXTEND ();
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).details := 'TOTAL ROLL';
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).no_emp := l_tot_role;
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).daily_pos_date :=
                                                                        p_date;
      tab_rpt_ch002_temp_1.EXTEND ();
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).details :=
                                                                'TOTAL ABSENT';
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).no_emp :=
                                                   l_tot_role - l_tot_reported;
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).percentage :=
         ROUND (  (  (l_tot_role - l_tot_reported)
                   / CASE
                        WHEN l_tot_role = 0
                           THEN 1
                        ELSE l_tot_role
                     END
                  )
                * 100,
                0
               );
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).daily_pos_date :=
                                                                        p_date;
      tab_rpt_ch002_temp_1.EXTEND ();
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).details :=
                                                              'TOTAL REPORTED';
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).no_emp :=
                                                                l_tot_reported;
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).percentage :=
         ROUND (  (  (l_tot_reported)
                   / CASE
                        WHEN l_tot_role = 0
                           THEN 1
                        ELSE l_tot_role
                     END
                  )
                * 100,
                0
               );
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).daily_pos_date :=
                                                                        p_date;

      BEGIN
         SELECT COUNT (b.employee_roll)
           INTO l_tot_posted
           FROM chlp_th_brth_wise_gng_altmnt a,
                chlp_td_brthwse_gng_altmnt_rol b
          WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
            AND TRUNC (a.date_of_allotment) = p_date - 1;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            NULL;
      END;

      tab_rpt_ch002_temp_1.EXTEND ();
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).details :=
                                                                'TOTAL POSTED';
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).no_emp := l_tot_posted;
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).percentage :=
         ROUND (  ((l_tot_posted) / CASE
                      WHEN l_tot_role = 0
                         THEN 1
                      ELSE l_tot_role
                   END
                  )
                * 100,
                0
               );
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).daily_pos_date :=
                                                                        p_date;
      tab_rpt_ch002_temp_1.EXTEND ();
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).details :=
                                                              'TOTAL ATTENDANCE';
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).no_emp :=
                                                 l_tot_reported - l_tot_posted;
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).percentage :=
         ROUND (  (  (l_tot_reported - l_tot_posted)
                   / CASE
                        WHEN l_tot_role = 0
                           THEN 1
                        ELSE l_tot_role
                     END
                  )
                * 100,
                0
               );
      tab_rpt_ch002_temp_1 (tab_rpt_ch002_temp_1.LAST).daily_pos_date :=
                                                                        p_date;
      FORALL i IN tab_rpt_ch002_temp_1.FIRST .. tab_rpt_ch002_temp_1.LAST
         INSERT INTO rpt_ch002_temp_1
              VALUES tab_rpt_ch002_temp_1 (i);
      COMMIT;

      OPEN p_recordset FOR
         SELECT *
           FROM rpt_ch002_temp_1
          WHERE daily_pos_date = TO_DATE (p_date, 'dd/mm/rrrr');
   ELSIF p_subreport_id = 4
   THEN
      DELETE FROM rpt_ch002_temp_2;

      FOR i IN (SELECT COALESCE (b.desig_id_actual,
                                 a.desig_id_actual
                                ) desig_id_actual,
                       NVL (b.on_date, 0) on_date,
                       NVL (a.posted_prev, 0) posted_prev
                  FROM (SELECT   COUNT (b.employee_roll) posted_prev,
                                 b.desig_id_actual
                            FROM chlp_th_brth_wise_gng_altmnt a,
                                 chlp_td_brthwse_gng_altmnt_rol b
                           WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                             AND TRUNC (a.date_of_allotment)
                                    BETWEEN TO_DATE (   '01-'
                                                     || TO_CHAR (p_date - 1,
                                                                 'MON'
                                                                )
                                                     || '-'
                                                     || TO_CHAR (p_date - 1,
                                                                 'RRRR'
                                                                ),
                                                     'DD-MON-RRRR'
                                                    )
                                        AND p_date - 2
                        GROUP BY b.desig_id_actual) a
                       FULL OUTER JOIN
                       (SELECT   COUNT (b.employee_roll) on_date,
                                 b.desig_id_actual
                            FROM chlp_th_brth_wise_gng_altmnt a,
                                 chlp_td_brthwse_gng_altmnt_rol b
                           WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                             AND TRUNC (a.date_of_allotment) = p_date - 1
                        GROUP BY b.desig_id_actual) b
                       ON a.desig_id_actual = b.desig_id_actual
                       )
      LOOP
         SELECT COUNT (a.employee_roll)
           INTO l_att_ondate
           FROM chlp_t_emp_attendance_dtls a, chlp_m_employee b
          WHERE a.employee_roll = b.employee_roll
            AND b.designation_id = i.desig_id_actual
            AND TRUNC (attendance_date) = p_date - 1;

         SELECT COUNT (a.employee_roll)
           INTO l_att_priv
           FROM chlp_t_emp_attendance_dtls a, chlp_m_employee b
          WHERE a.employee_roll = b.employee_roll
            AND b.designation_id = i.desig_id_actual
            AND TRUNC (attendance_date) BETWEEN TO_DATE (   '01-'
                                                         || TO_CHAR (p_date
                                                                     - 1,
                                                                     'MON'
                                                                    )
                                                         || '-'
                                                         || TO_CHAR (p_date
                                                                     - 1,
                                                                     'RRRR'
                                                                    ),
                                                         'DD-MON-RRRR'
                                                        )
                                            AND p_date - 2;

         SELECT COUNT (employee_roll)
           INTO l_tot_strn
           FROM chlp_m_employee
          WHERE act_deact_flag = 'N' AND designation_id = i.desig_id_actual;

         INSERT INTO rpt_ch002_temp_2
            SELECT designation_name, i.on_date, i.posted_prev,
                   i.on_date + i.posted_prev,
                   (  (i.on_date + i.posted_prev)
                    / CASE
                         WHEN l_tot_strn = 0
                            THEN 1
                         ELSE l_tot_strn
                      END
                   ),
                   l_att_ondate - i.on_date, l_att_priv - i.posted_prev,
                   (l_att_ondate + l_att_priv) - (i.on_date + i.posted_prev),
                     (  (l_att_ondate + l_att_priv)
                      - (i.on_date + i.posted_prev)
                     )
                   / CASE
                        WHEN l_tot_strn = 0
                           THEN 1
                        ELSE l_tot_strn
                     END,
                   p_date,short_desg
              FROM chlp_m_designation
             WHERE designation_id = i.desig_id_actual;
             
      END LOOP;

      COMMIT;

      OPEN p_recordset FOR
         SELECT *
           FROM rpt_ch002_temp_2
          WHERE daily_pos_date = TO_DATE (p_date, 'dd/mm/rrrr')
          ORDER BY DECODE(short_desg,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6);
   END IF;
END; 
/

