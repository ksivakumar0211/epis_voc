CREATE OR REPLACE PROCEDURE EPISVOC.rpt_ch007_proc_posting_roster (
   p_recordset   OUT   sys_refcursor,
   p_date              DATE DEFAULT NULL,
   p_shift             VARCHAR2 DEFAULT NULL
)
IS
   l_weekly_off   NUMBER;
   l_strength     NUMBER;
   l_festoff      NUMBER;
   l_roll         NUMBER;
   l_max_page     NUMBER;
   --pp_date      date:='19-11-12';
   pp_date        VARCHAR2 (20)  := TO_CHAR (p_date, 'DD-MON-RRRR');

   ---ROSTER Report Procedure
   CURSOR c1
   IS
      SELECT roll_no employee_roll, empl, berth, designation_id
        FROM (SELECT   h.roll_no,
                       CASE
                          WHEN DECODE (NVL (b.is_reliever, 'N'),
                                       'Y', 'R',
                                       'N'
                                      ) = 'R'
                             THEN    i.man_agent_code
                                  || '-'
                                  || DECODE (NVL (b.is_reliever, 'N'),
                                             'Y', 'R',
                                             'N'
                                            )
                                  || '/'
                          ELSE    i.man_agent_code
                               || '-'
                               || /*RANK () OVER (PARTITION BY g.priority_srl_no, d.designation_name ORDER BY DECODE
                                                           (b.desig_id_actual,
                                                            '00005000', 1,
                                                            '00005003', 2,
                                                            '00005001', 3,
                                                            '00005002', 4,
                                                            '00005004', 5,
                                                            6
                                                           ),
                                   h.priority_srl)*/ a.gang_number
                               || '/'||DECODE(a.type_of_indent,'S',DECODE(a.hook_point,'C','CF','SH'),' ')
                       END empl,
                       '-' || e.position_name berth,
                       UPPER (d.designation_name) designation_id
                  FROM chlp_th_brth_wise_gng_altmnt a,
                       chlp_td_brthwse_gng_altmnt_rol b,
                       chlp_m_employee c,
                       chlp_m_designation d,
                       vs_md_loc_position e,
                       chlp_th_agent_indent_info f,
                       (SELECT position_cd, priority_srl_no
                          FROM chlp_m_day_wise_brth_priority
                         WHERE day_of_the_week =
                                  TRIM (TO_CHAR (TO_DATE (pp_date,
                                                          'DD-MON-RRRR'
                                                         ),
                                                 'DAY'
                                                )
                                       )) g,
                       chlp_t_next_day_priority_dtls h,
                       po_mh_agent i
                 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                   AND f.stevedor_agent = i.party_cd
                   AND TRUNC (h.roll_call_date) = TRUNC (a.date_of_allotment)
                   AND h.shift_id = a.shift_id
                   AND h.employee_roll = b.employee_roll
                   AND b.employee_roll = c.employee_roll
                   AND b.desig_id_in_operation = d.designation_id
                   AND a.berth_code = e.position_cd(+)
                   AND g.position_cd(+) = a.berth_code
                   AND a.indent_code = f.indent_code
                   AND TRUNC (a.date_of_allotment) =
                                               TO_DATE (pp_date, 'DD/MM/RRRR')
                   AND a.shift_id = p_shift
              ORDER BY DECODE (d.short_desg,
                               'WM', 4,
                               'OBS', 1,
                               'SM', 5,
                               'MAI', 3,
                               'TC', 2,
                               'MAZ', 6
                              ),
                       g.priority_srl_no,
                       DECODE (b.desig_id_actual,
                               '00005000', 1,
                               '00005003', 2,
                               '00005001', 3,
                               '00005002', 4,
                               '00005004', 5,
                               6
                              ),
                       h.priority_srl);

   CURSOR c2
   IS
      SELECT employee_roll, empl, berth, designation_id
        FROM (SELECT   h.roll_no employee_roll,
                       CASE
                          WHEN DECODE (NVL (b.is_reliever, 'N'),
                                       'Y', 'R',
                                       'N'
                                      ) = 'R'
                             THEN    i.man_agent_code
                                  || '-'
                                  || DECODE (NVL (b.is_reliever, 'N'),
                                             'Y', 'R',
                                             'N'
                                            )
                                  || '/'
                          ELSE    i.man_agent_code
                               || '-'
                               || /*RANK () OVER (PARTITION BY g.priority_srl_no, d.designation_name ORDER BY DECODE
                                                           (b.desig_id_actual,
                                                            '00005000', 1,
                                                            '00005003', 2,
                                                            '00005001', 3,
                                                            '00005002', 4,
                                                            '00005004', 5,
                                                            6
                                                           ),
                                   h.priority_srl)*/ a.gang_number
                               || '/'||DECODE(a.type_of_indent,'S',DECODE(a.hook_point,'C','CF','SH'),' ')
                       END empl,
                       '-' || e.position_name berth,
                       UPPER (d.designation_name) designation_id
                  FROM chlp_th_brth_wise_gng_altmnt a,
                       chlp_td_brthwse_gng_altmnt_rol b,
                       chlp_m_employee c,
                       chlp_m_designation d,
                       vs_md_loc_position e,
                       chlp_th_agent_indent_info f,
                       (SELECT position_cd, priority_srl_no
                          FROM chlp_m_day_wise_brth_priority
                         WHERE day_of_the_week =
                                  TRIM (TO_CHAR (TO_DATE (pp_date,
                                                          'DD-MON-RRRR'
                                                         ),
                                                 'DAY'
                                                )
                                       )) g,
                       chlp_t_next_day_priority_dtls h,
                       po_mh_agent i
                 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                   AND f.stevedor_agent = i.party_cd
                   AND TRUNC (h.roll_call_date) = TRUNC (a.date_of_allotment)
                   AND h.shift_id = a.shift_id
                   AND h.employee_roll = b.employee_roll
                   AND b.employee_roll = c.employee_roll
                   AND b.desig_id_in_operation = d.designation_id
                   AND a.berth_code = e.position_cd(+)
                   AND g.position_cd(+) = a.berth_code
                   AND a.indent_code = f.indent_code
                   AND TRUNC (a.date_of_allotment) =
                                               TO_DATE (pp_date, 'DD/MM/RRRR')
                   AND a.shift_id = p_shift
              ORDER BY DECODE (d.short_desg,
                               'WM', 4,
                               'OBS', 1,
                               'SM', 5,
                               'MAI', 3,
                               'TC', 2,
                               'MAZ', 6
                              ),
                       g.priority_srl_no,
                       DECODE (b.desig_id_actual,
                               '00005000', 1,
                               '00005003', 2,
                               '00005001', 3,
                               '00005002', 4,
                               '00005004', 5,
                               6
                              ),
                       h.priority_srl)
       WHERE employee_roll NOT IN (
                SELECT NVL (col2, '0')
                  FROM rpt_ch007_temp_posting_roster
                UNION
                SELECT NVL (col3, '0')
                  FROM rpt_ch007_temp_posting_roster
                UNION
                SELECT NVL (col4, '0')
                  FROM rpt_ch007_temp_posting_roster
                UNION
                SELECT NVL (col6, '0')
                  FROM rpt_ch007_temp_posting_roster
                UNION
                SELECT NVL (col7, '0')
                  FROM rpt_ch007_temp_posting_roster
                UNION
                SELECT NVL (col8, '0')
                  FROM rpt_ch007_temp_posting_roster
                UNION
                SELECT NVL (col10, '0')
                  FROM rpt_ch007_temp_posting_roster
                UNION
                SELECT NVL (col11, '0')
                  FROM rpt_ch007_temp_posting_roster
                UNION
                SELECT NVL (col12, '0')
                  FROM rpt_ch007_temp_posting_roster);

   l_counter      NUMBER         := 1;
   l_max_row      NUMBER         := 39;
   l_desig        VARCHAR2 (100);
   l_prev_desig   VARCHAR2 (100) := ' ';
   l_srl_no       NUMBER         := 0;
BEGIN
   po_process_pkg.po_error_trap (   TO_CHAR (SYSDATE, 'dd/mm/rrrr hh:mi:ss')
                                 || '--'
                                 || p_date
                                 || '--'
                                 || p_shift
                                );

   DELETE FROM rpt_ch007_temp_posting_roster;

   l_counter := 1;
   l_srl_no := 0;

   FOR i IN c1
   LOOP
      l_desig := i.designation_id;

      --page 1   start
      IF l_counter <= l_max_row * 4
      THEN
         IF l_counter <= l_max_row
         THEN
            IF l_desig <> l_prev_desig
            THEN
               l_srl_no := 0;

               INSERT INTO rpt_ch007_temp_posting_roster
                           (page_no, col1, col2, col3, col4, row_no
                           )
                    VALUES (1, l_desig, '', '', '', l_counter
                           );

               l_prev_desig := i.designation_id;
               l_counter := l_counter + 1;
            END IF;

            l_srl_no := l_srl_no + 1;

            INSERT INTO rpt_ch007_temp_posting_roster
                        (page_no, col1, col2, col3, col4,
                         row_no
                        )
                 VALUES (1, l_srl_no, i.employee_roll, i.empl, i.berth,
                         l_counter
                        );
         ELSIF l_counter > l_max_row AND l_counter <= l_max_row * 2
         THEN
            IF l_desig <> l_prev_desig
            THEN
               l_srl_no := 0;

               UPDATE rpt_ch007_temp_posting_roster
                  SET col5 = l_desig,
                      col6 = '',
                      col7 = '',
                      col8 = ''
                WHERE row_no = l_counter - l_max_row;

               l_counter := l_counter + 1;
               l_prev_desig := i.designation_id;
            END IF;

            l_srl_no := l_srl_no + 1;

            UPDATE rpt_ch007_temp_posting_roster
               SET col5 = l_srl_no,
                   col6 = i.employee_roll,
                   col7 = i.empl,
                   col8 = i.berth
             WHERE row_no = l_counter - l_max_row;
         ELSIF l_counter > l_max_row * 2 AND l_counter <= l_max_row * 3
         THEN
            IF l_desig <> l_prev_desig
            THEN
               l_srl_no := 0;

               UPDATE rpt_ch007_temp_posting_roster
                  SET col9 = l_desig,
                      col10 = '',
                      col11 = '',
                      col12 = ''
                WHERE row_no = l_counter - (l_max_row * 2);

               l_counter := l_counter + 1;
               l_prev_desig := i.designation_id;
            END IF;

            l_srl_no := l_srl_no + 1;

            UPDATE rpt_ch007_temp_posting_roster
               SET col9 = l_srl_no,
                   col10 = i.employee_roll,
                   col11 = i.empl,
                   col12 = i.berth
             WHERE row_no = l_counter - (l_max_row * 2);
         /*elsif   l_counter > l_max_row*3 and l_counter <= l_max_row*4 then
            if l_desig<>l_prev_desig then
            l_srl_no  :=0;
               update RPT_CH007_TEMP_POSTING_ROSTER
               set col7=l_desig,col8=''
               where  row_no=l_counter-(l_max_row*3);
               l_counter:=l_counter+1;
           l_prev_desig:=i.DESIGNATION_ID;
           end if;
           l_srl_no:=l_srl_no+1;
           update RPT_CH007_TEMP_POSTING_ROSTER
            set col7=l_srl_no,col8=i.EMPLOYEE_ROLL
            where  row_no=l_counter-(l_max_row*3);   */
         ELSE
            EXIT;
         END IF;

         l_counter := l_counter + 1;
      END IF;
   END LOOP;

   COMMIT;
   l_counter := 1;

   --l_prev_desig:=' ';
   --l_srl_no  :=0;
   FOR i IN c2
   LOOP
      l_desig := i.designation_id;

      --page 2   start
      IF l_counter <= l_max_row
      THEN
         IF l_desig <> l_prev_desig
         THEN
            l_srl_no := 0;

            INSERT INTO rpt_ch007_temp_posting_roster
                        (page_no, col1, col2, col3, col4, row_no
                        )
                 VALUES (2, l_desig, '', '', '', l_counter
                        );

            l_prev_desig := i.designation_id;
            l_counter := l_counter + 1;
         END IF;

         l_srl_no := l_srl_no + 1;

         INSERT INTO rpt_ch007_temp_posting_roster
                     (page_no, col1, col2, col3, col4, row_no
                     )
              VALUES (2, l_srl_no, i.employee_roll, i.empl, i.berth, l_counter
                     );
      ELSIF l_counter > l_max_row AND l_counter <= l_max_row * 2
      THEN
         IF l_desig <> l_prev_desig
         THEN
            l_srl_no := 0;

            UPDATE rpt_ch007_temp_posting_roster
               SET col5 = l_desig,
                   col6 = '',
                   col7 = '',
                   col8 = ''
             WHERE row_no = l_counter - l_max_row AND page_no = 2;

            l_counter := l_counter + 1;
            l_prev_desig := i.designation_id;
         END IF;

         l_srl_no := l_srl_no + 1;

         UPDATE rpt_ch007_temp_posting_roster
            SET col5 = l_srl_no,
                col6 = i.employee_roll,
                col7 = i.empl,
                col8 = i.berth
          WHERE row_no = l_counter - l_max_row AND page_no = 2;
      ELSIF l_counter > l_max_row * 2 AND l_counter <= l_max_row * 3
      THEN
         IF l_desig <> l_prev_desig
         THEN
            l_srl_no := 0;

            UPDATE rpt_ch007_temp_posting_roster
               SET col9 = l_desig,
                   col10 = '',
                   col11 = '',
                   col12 = ''
             WHERE row_no = l_counter - (l_max_row * 2) AND page_no = 2;

            l_counter := l_counter + 1;
            l_prev_desig := i.designation_id;
         END IF;

         l_srl_no := l_srl_no + 1;

         UPDATE rpt_ch007_temp_posting_roster
            SET col9 = l_srl_no,
                col10 = i.employee_roll,
                col11 = i.empl,
                col12 = i.berth
          WHERE row_no = l_counter - (l_max_row * 2) AND page_no = 2;
      /*elsif   l_counter > l_max_row*3 and l_counter <= l_max_row*4 then
         if l_desig<>l_prev_desig then
         l_srl_no  :=0;
            update RPT_CH007_TEMP_POSTING_ROSTER
            set col7=l_desig,col8=''
            where  row_no=l_counter-(l_max_row*3) and page_no=2;
            l_counter:=l_counter+1;
        l_prev_desig:=i.DESIGNATION_ID;
        end if;
        l_srl_no:=l_srl_no+1;
        update RPT_CH007_TEMP_POSTING_ROSTER
         set col7=l_srl_no,col8=i.EMPLOYEE_ROLL
         where  row_no=l_counter-(l_max_row*3) and page_no=2; */
      ELSE
         EXIT;
      END IF;

      l_counter := l_counter + 1;
   END LOOP;

   COMMIT;

   OPEN p_recordset FOR
      SELECT   page_no, col1, col2, col3, col4, col5, col6, col7, col8, col9,
               col10, col11, col12, row_no,
                 (SELECT COUNT (row_no)
                    FROM rpt_ch007_temp_posting_roster
                   WHERE col2 IS NOT NULL)
               + (SELECT COUNT (row_no)
                    FROM rpt_ch007_temp_posting_roster
                   WHERE col6 IS NOT NULL)
               + (SELECT COUNT (row_no)
                    FROM rpt_ch007_temp_posting_roster
                   WHERE col10 IS NOT NULL) total_posted_cnt
          FROM rpt_ch007_temp_posting_roster
      ORDER BY page_no, row_no;
END; 
/

