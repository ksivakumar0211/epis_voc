CREATE OR REPLACE PROCEDURE         "RPT_CH001_PROC" (
   p_recordset   OUT sys_refcursor,
   p_date            DATE,
   p_shift           NUMBER
)
IS
   CURSOR emp_list
   IS
        SELECT   a.employee_roll employee_roll,
                 d.roll_no,
                 c.designation_name,
                 c.designation_id,
                 d.no_of_working_days,
                 d.attn,
                 d.priority_srl,
                 c.short_desg
          FROM   chlp_m_employee a,
                 chlp_m_yrly_shift_roster_dtls b,
                 chlp_m_designation c,
                 (SELECT   *
                    FROM   chlp_t_next_day_priority_dtls
                   WHERE   TO_DATE (roll_call_date, 'dd/mm/rrrr') =
                              TO_DATE (p_date, 'dd/mm/rrrr')) d
         WHERE       TRUNC (b.current_shift_date) = p_date
                 AND b.employee_roll = d.employee_roll
                 AND b.shift_id = p_shift
                 AND a.employee_roll = b.employee_roll
                 AND b.is_weekly_off_day = 'N'
                 --AND a.act_deact_flag = 'N'
                 AND c.designation_id = d.designation_id
      ORDER BY   c.designation_name, d.priority_srl;

   l_emp_list       emp_list%ROWTYPE;
   l_cnt            NUMBER := 0;
   l_occerance      NUMBER := 0;

   TYPE l_emp_obj
   IS
      RECORD (
         employee_roll        VARCHAR2 (50),
         designation_name     VARCHAR2 (50),
         no_of_working_days   NUMBER,
         attn                 NUMBER,
         priority_no          NUMBER (3),
         short_desg           VARCHAR2 (5)
      );

   TYPE l_temp_emp_obj IS TABLE OF l_emp_obj;

   l_temp_emp_tab   l_temp_emp_obj := l_temp_emp_obj ();
   l_emp_no         VARCHAR2 (20);
   l_min_dt         DATE;
BEGIN
   DELETE FROM   rpt_ch001_temp;

   --select TRUNC(MIN(CURRENT_SHIFT_DATE)) into l_min_dt from chlp_m_yrly_shift_roster_dtls;
   OPEN emp_list;

   LOOP
      FETCH emp_list INTO   l_emp_list;

      EXIT WHEN emp_list%NOTFOUND;
      /*WHILE (l_min_dt <> (p_date-1) - l_occerance)
      LOOP
         SELECT COUNT (*)
           INTO l_cnt
           FROM chlp_td_brthwse_gng_altmnt_rol c,
                chlp_th_brth_wise_gng_altmnt d
          WHERE TRUNC (d.date_of_allotment) = (p_date-1) - l_occerance
            AND c.berth_gang_allot_id = d.berth_gang_allot_id
            AND c.desig_id_actual = l_emp_list.designation_id
            --and D.SHIFT_ID=p_shift
            AND c.employee_roll = l_emp_list.employee_roll;

         EXIT WHEN l_cnt = 1 ;
         l_occerance := l_occerance + 1;
      END LOOP;*/
      l_temp_emp_tab.EXTEND ();
      l_temp_emp_tab (l_temp_emp_tab.LAST).employee_roll := l_emp_list.roll_no;
      l_temp_emp_tab (l_temp_emp_tab.LAST).designation_name :=
         l_emp_list.designation_name;
      l_temp_emp_tab (l_temp_emp_tab.LAST).short_desg := l_emp_list.short_desg;
      l_temp_emp_tab (l_temp_emp_tab.LAST).no_of_working_days :=
         l_emp_list.no_of_working_days;
      l_temp_emp_tab (l_temp_emp_tab.LAST).attn := l_emp_list.attn;
      l_temp_emp_tab (l_temp_emp_tab.LAST).priority_no :=
         l_emp_list.priority_srl;
   -- l_occerance := 0;
   END LOOP;

   CLOSE emp_list;

   FORALL i IN l_temp_emp_tab.FIRST .. l_temp_emp_tab.LAST
      INSERT INTO rpt_ch001_temp_st
        VALUES   l_temp_emp_tab (i);

   FOR j
   IN (SELECT   employee_roll,
                CASE
                   WHEN employee_roll
                        - LAG (
                             employee_roll,
                             1
                          )
                             OVER (
                                PARTITION BY designation_name,
                                             no_of_working_days,
                                             attn
                                ORDER BY designation_name, priority_srl
                             ) = 1
                        OR LEAD (
                             employee_roll,
                             1
                          )
                             OVER (
                                PARTITION BY designation_name,
                                             no_of_working_days,
                                             attn
                                ORDER BY designation_name,  priority_srl
                             )
                          - employee_roll = 1
                   THEN
                      'Y'
                   ELSE
                      'N'
                END
                   serial,
                CASE
                   WHEN NVL (
                           employee_roll
                           - LAG (
                                employee_roll,
                                1
                             )
                                OVER (
                                   PARTITION BY designation_name,
                                                no_of_working_days,
                                                attn
                                   ORDER BY designation_name,  priority_srl
                                ),
                           0
                        ) <> 1
                   THEN
                      'Y'
                   ELSE
                      'N'
                END
                   sr_start,
                CASE
                   WHEN NVL (
                           LEAD (
                              employee_roll,
                              1
                           )
                              OVER (
                                 PARTITION BY designation_name,
                                              no_of_working_days,
                                              attn
                                 ORDER BY designation_name,  priority_srl
                              )
                           - employee_roll,
                           0
                        ) <> 1
                   THEN
                      'Y'
                   ELSE
                      'N'
                END
                   sr_end,
                designation_name,
                no_of_working_days,
                attn,
                priority_srl,
                short_desg
         FROM   rpt_ch001_temp_st)
   LOOP
      IF j.serial = 'N'
      THEN
         INSERT INTO rpt_ch001_temp
           VALUES   (j.employee_roll,
                     j.designation_name,
                     j.no_of_working_days,
                     j.attn,
                     j.priority_srl,
                     j.short_desg);
      ELSE
         IF j.sr_start = 'Y'
         THEN
            l_emp_no := j.employee_roll;
         ELSIF j.sr_end = 'Y'
         THEN
            INSERT INTO rpt_ch001_temp
              VALUES   (l_emp_no || '  -  ' || j.employee_roll,
                        j.designation_name,
                        j.no_of_working_days,
                        j.attn,
                        j.priority_srl,
                        j.short_desg);
         END IF;
      END IF;
   END LOOP;

   COMMIT;

   OPEN p_recordset FOR
        SELECT   *
          FROM   rpt_ch001_temp
      ORDER BY   priority_srl;
END; 
/

