CREATE OR REPLACE PROCEDURE         "RPT_CH025_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_date              DATE,
   p_shift             NUMBER
)
IS
   l_emp_no   VARCHAR2 (20);
BEGIN
   DELETE FROM rpt_ch025_temp_st;

   DELETE FROM rpt_ch025_temp;

   COMMIT;

   INSERT INTO rpt_ch025_temp_st
               (employee_roll, no_of_working_days, attn, designation_name,
                short_desg,priority_srl)
      (SELECT d.roll_no employee_roll, d.no_of_working_days, d.attn,
              designation_name, short_desg,d.priority_srl
         FROM chlp_m_yrly_shift_roster_dtls a,
              chlp_m_employee b,
              chlp_m_designation desg,
              (SELECT *
                 FROM chlp_t_next_day_priority_dtls
                WHERE TO_DATE (roll_call_date, 'dd/mm/rrrr') =
                                                TO_DATE (p_date, 'dd/mm/rrrr')) d
        WHERE a.employee_roll = b.employee_roll
          AND b.employee_roll = d.employee_roll
          AND d.designation_id = desg.designation_id
          AND a.is_weekly_off_day = 'Y'
          AND a.shift_id = p_shift
          AND TRUNC (a.current_shift_date) = p_date)
      ORDER BY DECODE (short_desg,
                       'OBS', 1,
                       'TC', 2,
                       'MAI', 3,
                       'WM', 4,
                       'SM', 5,
                       6
                      ),
       d.no_of_working_days,
       d.attn DESC,
       employee_roll;

   FOR j IN
      (SELECT employee_roll,
              CASE
                 WHEN   employee_roll
                      - LAG (employee_roll, 1) OVER (PARTITION BY designation_name, no_of_working_days, attn ORDER BY designation_name,
                         employee_roll) = 1
                  OR   LEAD (employee_roll, 1) OVER (PARTITION BY designation_name, no_of_working_days, attn ORDER BY designation_name,
                        employee_roll)
                     - employee_roll = 1
                    THEN 'Y'
                 ELSE 'N'
              END serial,
              CASE
                 WHEN NVL
                        (  employee_roll
                         - LAG (employee_roll, 1) OVER (PARTITION BY designation_name, no_of_working_days, attn ORDER BY designation_name,
                            employee_roll),
                         0
                        ) <> 1
                    THEN 'Y'
                 ELSE 'N'
              END sr_start,
              CASE
                 WHEN NVL
                        (  LEAD (employee_roll, 1) OVER (PARTITION BY designation_name, no_of_working_days, attn ORDER BY designation_name,
                            employee_roll)
                         - employee_roll,
                         0
                        ) <> 1
                    THEN 'Y'
                 ELSE 'N'
              END sr_end,
              designation_name, no_of_working_days, attn, short_desg,priority_srl
         FROM rpt_ch025_temp_st)
   LOOP
      IF j.serial = 'N'
      THEN
         INSERT INTO rpt_ch025_temp
              VALUES (j.employee_roll, j.designation_name,
                      j.no_of_working_days, j.attn, j.short_desg,j.priority_srl);
      ELSE
         IF j.sr_start = 'Y'
         THEN
            l_emp_no := j.employee_roll;
         ELSIF j.sr_end = 'Y'
         THEN
            INSERT INTO rpt_ch025_temp
                 VALUES (l_emp_no || '  -  ' || j.employee_roll,
                         j.designation_name, j.no_of_working_days, j.attn,
                         j.short_desg,j.priority_srl);
         END IF;
      END IF;
   END LOOP;

   COMMIT;

   OPEN p_recordset FOR
      SELECT   *
          FROM rpt_ch025_temp
      ORDER BY 
      DECODE (short_desg,
                       'OBS', 6,
                       'TC', 1,
                       'MAI', 4,
                       'WM', 2,
                       'SM', 3,
                       5
                      ),
               no_of_working_days ASC,
               attn DESC,
               priority_srl;
END; 
/

