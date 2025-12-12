CREATE OR REPLACE PROCEDURE EPISVOC.rpt_ch026_proc_roster (
   p_recordset   OUT   sys_refcursor,
   p_date              DATE DEFAULT NULL,
   p_shift             VARCHAR2 DEFAULT NULL,
   p_desig             VARCHAR2
)
IS
   l_weekly_off    NUMBER;
   l_strength      NUMBER;
   l_festoff       NUMBER;
   l_roll          NUMBER;
   l_max_page      NUMBER;
   l_max_rowno     NUMBER;
   l_temprow       NUMBER;
   l_count_page2   NUMBER;

---ROSTER Report Procedure
   CURSOR c1
   IS
      SELECT   c.roll_no employee_roll, d.designation_name designation_id
          FROM chlp_m_yrly_shift_roster_dtls a,
               chlp_m_employee b,
               chlp_t_next_day_priority_dtls c,
               chlp_m_designation d
         WHERE a.employee_roll = b.employee_roll
           AND c.designation_id = d.designation_id
           AND a.employee_roll(+) = c.employee_roll
           AND TRUNC (a.current_shift_date) = TRUNC (c.roll_call_date)
           AND a.shift_id = c.shift_id
           AND a.is_weekly_off_day = 'N'
           AND TO_DATE (c.roll_call_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')
           AND c.shift_id = p_shift
           AND d.short_desg = p_desig
      ORDER BY d.designation_id, c.priority_srl;

   CURSOR c2
   IS
      SELECT employee_roll, designation_id
        FROM (SELECT   c.roll_no employee_roll,
                       d.designation_name designation_id
                  FROM chlp_m_yrly_shift_roster_dtls a,
                       chlp_m_employee b,
                       chlp_t_next_day_priority_dtls c,
                       chlp_m_designation d
                 WHERE a.employee_roll = b.employee_roll
                   AND c.designation_id = d.designation_id
                   AND a.employee_roll(+) = c.employee_roll
                   AND TRUNC (a.current_shift_date) = TRUNC (c.roll_call_date)
                   AND a.shift_id = c.shift_id
                   AND a.is_weekly_off_day = 'N'
                   AND TO_DATE (c.roll_call_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')
                   AND c.shift_id = p_shift
                   AND d.short_desg = p_desig
              ORDER BY d.designation_id, c.priority_srl)
       WHERE employee_roll NOT IN (
                SELECT NVL (col1, '0')
                  FROM rpt_ch026_temp_roster
                UNION
                SELECT NVL (col3, '0')
                  FROM rpt_ch026_temp_roster
                UNION
                SELECT NVL (col5, '0')
                  FROM rpt_ch026_temp_roster
                UNION
                SELECT NVL (col7, '0')
                  FROM rpt_ch026_temp_roster);

   l_counter       NUMBER         := 1;
   l_max_row       NUMBER         := 21;
   l_desig         VARCHAR2 (100);
   l_prev_desig    VARCHAR2 (100) := ' ';
   l_srl_no        NUMBER         := 0;
BEGIN
   DELETE FROM rpt_ch026_temp_roster;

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
            /* if l_desig<>l_prev_desig then
              l_srl_no  :=0;
                 insert into RPT_CH026_TEMP_ROSTER(page_no,col1,col2,row_no)
                 values(1,l_desig,'',l_counter);
             l_prev_desig:=i.DESIGNATION_ID;
             l_counter:=l_counter+1;
             end if;*/
            l_srl_no := l_srl_no + 1;

            INSERT INTO rpt_ch026_temp_roster
                        (page_no, col1, col2, row_no
                        )
                 VALUES (1, i.employee_roll, '', l_counter
                        );
         ELSIF l_counter > l_max_row AND l_counter <= l_max_row * 2
         THEN
            /*   if l_desig<>l_prev_desig then
               l_srl_no  :=0;
                  update RPT_CH026_TEMP_ROSTER
                  set col3=l_desig,col4=''
                  where  row_no=l_counter-l_max_row;
                  l_counter:=l_counter+1;
              l_prev_desig:=i.DESIGNATION_ID;
              end if;*/
            l_srl_no := l_srl_no + 1;

            UPDATE rpt_ch026_temp_roster
               SET col3 = i.employee_roll,
                   col4 = ''
             WHERE row_no = l_counter - l_max_row;
         ELSIF l_counter > l_max_row * 2 AND l_counter <= l_max_row * 3
         THEN
            /*  if l_desig<>l_prev_desig then
              l_srl_no  :=0;
                 update RPT_CH026_TEMP_ROSTER
                 set col5=l_desig,col6=''
                 where  row_no=l_counter-(l_max_row*2);
                 l_counter:=l_counter+1;
                 l_prev_desig:=i.DESIGNATION_ID;
             end if;*/
            l_srl_no := l_srl_no + 1;

            UPDATE rpt_ch026_temp_roster
               SET col5 = i.employee_roll,
                   col6 = ''
             WHERE row_no = l_counter - (l_max_row * 2);
         ELSIF l_counter > l_max_row * 3 AND l_counter <= l_max_row * 4
         THEN
            /*  if l_desig<>l_prev_desig then
              l_srl_no  :=0;
                 update RPT_CH026_TEMP_ROSTER
                 set col7=l_desig,col8=''
                 where  row_no=l_counter-(l_max_row*3);
                 l_counter:=l_counter+1;
             l_prev_desig:=i.DESIGNATION_ID;
             end if;*/
            l_srl_no := l_srl_no + 1;

            UPDATE rpt_ch026_temp_roster
               SET col7 = i.employee_roll,
                   col8 = ''
             WHERE row_no = l_counter - (l_max_row * 3);
         ELSE
            EXIT;
         END IF;

         l_counter := l_counter + 1;
      END IF;
   END LOOP;

   l_max_rowno := 0;

   SELECT MAX (row_no)
     INTO l_max_rowno
     FROM rpt_ch026_temp_roster
    WHERE page_no = 2 AND row_no < 22;

   IF l_max_rowno < 21
   THEN
      l_temprow := l_max_rowno + 1;

      WHILE l_temprow <= 21
      LOOP
         INSERT INTO rpt_ch026_temp_roster
              VALUES (1, '', '', '', '', '', '', '', '', l_temprow, NULL,
                      NULL, NULL);

         l_temprow := l_temprow + 1;
      END LOOP;
   END IF;

   COMMIT;
   l_counter := 1;

--l_prev_desig:=' ';
--l_srl_no  :=0;
   SELECT COUNT (employee_roll)
     INTO l_count_page2
     FROM (SELECT   c.roll_no employee_roll,
                    d.designation_name designation_id
               FROM chlp_m_yrly_shift_roster_dtls a,
                    chlp_m_employee b,
                    chlp_t_next_day_priority_dtls c,
                    chlp_m_designation d
              WHERE a.employee_roll = b.employee_roll
                AND c.designation_id = d.designation_id
                AND a.employee_roll(+) = c.employee_roll
                AND TRUNC (a.current_shift_date) = TRUNC (c.roll_call_date)
                AND a.shift_id = c.shift_id
                AND a.is_weekly_off_day = 'N'
                AND TO_DATE (c.roll_call_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')
                AND c.shift_id = p_shift
                AND d.short_desg = p_desig
           ORDER BY d.designation_id, c.priority_srl)
    WHERE employee_roll NOT IN (
             SELECT NVL (col1, '0')
               FROM rpt_ch026_temp_roster
             UNION
             SELECT NVL (col3, '0')
               FROM rpt_ch026_temp_roster
             UNION
             SELECT NVL (col5, '0')
               FROM rpt_ch026_temp_roster
             UNION
             SELECT NVL (col7, '0')
               FROM rpt_ch026_temp_roster);

   IF l_count_page2 > 0
   THEN
      INSERT INTO rpt_ch026_temp_roster
           VALUES ('1', '', '', '', '', '--1--', '', '', '', '22', NULL,
                   NULL, NULL);
   END IF;

   FOR i IN c2
   LOOP
      l_desig := i.designation_id;

--page 2   start
      IF l_counter <= l_max_row
      THEN
         /*  if l_desig<>l_prev_desig then
            l_srl_no  :=0;
               insert into RPT_CH026_TEMP_ROSTER(page_no,col1,col2,row_no)
               values(2,l_desig,'',l_counter);
           l_prev_desig:=i.DESIGNATION_ID;
           l_counter:=l_counter+1;
           end if;*/
         l_srl_no := l_srl_no + 1;

         INSERT INTO rpt_ch026_temp_roster
                     (page_no, col1, col2, row_no
                     )
              VALUES (2, i.employee_roll, '', l_counter
                     );
      ELSIF l_counter > l_max_row AND l_counter <= l_max_row * 2
      THEN
         /*  if l_desig<>l_prev_desig then
           l_srl_no  :=0;
              update RPT_CH026_TEMP_ROSTER
              set col3=l_desig,col4=''
              where  row_no=l_counter-l_max_row and page_no=2;
              l_counter:=l_counter+1;
          l_prev_desig:=i.DESIGNATION_ID;
          end if;*/
         l_srl_no := l_srl_no + 1;

         UPDATE rpt_ch026_temp_roster
            SET col3 = i.employee_roll,
                col4 = ''
          WHERE row_no = l_counter - l_max_row AND page_no = 2;
      ELSIF l_counter > l_max_row * 2 AND l_counter <= l_max_row * 3
      THEN
         /*  if l_desig<>l_prev_desig then
           l_srl_no  :=0;
              update RPT_CH026_TEMP_ROSTER
              set col5=l_desig,col6=''
              where  row_no=l_counter-(l_max_row*2) and page_no=2;
              l_counter:=l_counter+1;
              l_prev_desig:=i.DESIGNATION_ID;
          end if;*/
         l_srl_no := l_srl_no + 1;

         UPDATE rpt_ch026_temp_roster
            SET col5 = i.employee_roll,
                col6 = ''
          WHERE row_no = l_counter - (l_max_row * 2) AND page_no = 2;
      ELSIF l_counter > l_max_row * 3 AND l_counter <= l_max_row * 4
      THEN
         /*  if l_desig<>l_prev_desig then
           l_srl_no  :=0;
              update RPT_CH026_TEMP_ROSTER
              set col7=l_desig,col8=''
              where  row_no=l_counter-(l_max_row*3) and page_no=2;
              l_counter:=l_counter+1;
          l_prev_desig:=i.DESIGNATION_ID;
          end if;*/
         l_srl_no := l_srl_no + 1;

         UPDATE rpt_ch026_temp_roster
            SET col7 = i.employee_roll,
                col8 = ''
          WHERE row_no = l_counter - (l_max_row * 3) AND page_no = 2;
      ELSE
         EXIT;
      END IF;

      l_counter := l_counter + 1;
   END LOOP;

   l_max_rowno := 0;

   SELECT MAX (row_no)
     INTO l_max_rowno
     FROM rpt_ch026_temp_roster
    WHERE page_no = 1 AND row_no < 22;

   IF l_max_rowno < 21
   THEN
      l_temprow := l_max_rowno + 1;

      WHILE l_temprow <= 21
      LOOP
         INSERT INTO rpt_ch026_temp_roster
              VALUES (1, '', '', '', '', '', '', '', '', l_temprow, NULL,
                      NULL, NULL);

         l_temprow := l_temprow + 1;
      END LOOP;
   END IF;

   SELECT COUNT (*)
     INTO l_strength
     FROM chlp_m_yrly_shift_roster_dtls a,
          chlp_m_employee b,
          chlp_m_designation d,
          (SELECT *
             FROM chlp_t_next_day_priority_dtls
            WHERE TO_DATE (roll_call_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')) e
    WHERE a.employee_roll = b.employee_roll
      AND e.employee_roll = b.employee_roll
      AND e.designation_id = d.designation_id
      AND TO_DATE (a.current_shift_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')
      AND d.short_desg = p_desig
      AND a.shift_id = p_shift;

   SELECT COUNT (*)
     INTO l_weekly_off
     FROM chlp_m_yrly_shift_roster_dtls a,
          chlp_m_employee b,
          chlp_m_designation d,
          (SELECT *
             FROM chlp_t_next_day_priority_dtls
            WHERE TO_DATE (roll_call_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')) e
    WHERE a.employee_roll = b.employee_roll
      AND e.employee_roll = b.employee_roll
      AND e.designation_id = d.designation_id
      AND TO_DATE (a.current_shift_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')
      AND a.is_weekly_off_day = 'Y'
      AND d.short_desg = p_desig
      AND a.shift_id = p_shift;

   SELECT COUNT (*)
     INTO l_roll
     FROM chlp_m_yrly_shift_roster_dtls a,
          chlp_m_employee b,
          chlp_m_designation d,
          (SELECT *
             FROM chlp_t_next_day_priority_dtls
            WHERE TO_DATE (roll_call_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')) e
    WHERE a.employee_roll = b.employee_roll
      AND e.employee_roll = b.employee_roll
      AND e.designation_id = d.designation_id
      AND TO_DATE (a.current_shift_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')
      AND a.is_weekly_off_day = 'N'
      AND d.short_desg = p_desig
      AND a.shift_id = p_shift;

   SELECT COUNT (*)
     INTO l_festoff
     FROM chlp_m_yearly_holiday_list
    WHERE TO_DATE (holiday_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr');

   SELECT MAX (page_no)
     INTO l_max_page
     FROM rpt_ch026_temp_roster;

   INSERT INTO rpt_ch026_temp_roster
        VALUES (l_max_page, '', '', '', '', '', '', '', '', '22', NULL, NULL,
                NULL);

   INSERT INTO rpt_ch026_temp_roster
        VALUES (l_max_page, '', '', '', '', '', '', '', '', '23', NULL, NULL,
                NULL);

   INSERT INTO rpt_ch026_temp_roster
        VALUES (l_max_page, 'STRENGTH  ', '' || '*-', l_strength,
                'ABSENT' || '*-', '0', '', 'BOOKED BY', '*-', '24', NULL,
                NULL, NULL);

   INSERT INTO rpt_ch026_temp_roster
        VALUES (l_max_page, 'WEEKLY OFF', '' || '*-', l_weekly_off,
                'REPORT' || '*-', '0', '', 'DS TO RS CH', '*-', '25', NULL,
                NULL, NULL);

   INSERT INTO rpt_ch026_temp_roster
        VALUES (l_max_page, 'FEST. OFF ', '' || '*-', l_festoff,
                'ONDATE' || '*-', '0', '', 'Sr.Assistant', '*-', '26', NULL,
                NULL, NULL);

   INSERT INTO rpt_ch026_temp_roster
        VALUES (l_max_page, 'ROLL      ', '' || '*-', l_roll,
                'ATTND ' || '*-', '0', '', '', '', '27', NULL, NULL, NULL);

   COMMIT;

   UPDATE rpt_ch026_temp_roster
      SET v_date = TO_CHAR (p_date, 'DD/MM/RRRR'),
          v_day = TO_CHAR (p_date, 'Day'),
          v_shift =
                 DECODE (p_shift,
                         1, 'I SHIFT',
                         2, 'II SHIFT',
                         3, 'III SHIFT'
                        );

   COMMIT;

   OPEN p_recordset FOR
      SELECT   page_no, col1, col2, col3, col4, col5, col6, col7, col8,
               row_no, v_date, v_day, v_shift,
                 (SELECT COUNT (row_no)
                    FROM rpt_ch026_temp_roster
                   WHERE col2 IS NOT NULL)
               + (SELECT COUNT (row_no)
                    FROM rpt_ch026_temp_roster
                   WHERE col4 IS NOT NULL)
               + (SELECT COUNT (row_no)
                    FROM rpt_ch026_temp_roster
                   WHERE col6 IS NOT NULL)
               + (SELECT COUNT (row_no)
                    FROM rpt_ch026_temp_roster
                   WHERE col8 IS NOT NULL) total_abs_cnt
          FROM rpt_ch026_temp_roster
      ORDER BY page_no, row_no;
END; 
/

