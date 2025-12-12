CREATE OR REPLACE PROCEDURE "RPT_CH025_PROC_1" (
   p_recordset   OUT   sys_refcursor,
   p_date              DATE,
   p_shift             NUMBER
)
IS
   CURSOR emp_list
   IS
      select ROLL_NO,chlp_roster_generation_pg.no_of_day_worked
                                        (a.employee_roll,
                                         TO_CHAR (p_date - 1, 'rrrr'),
                                         p_date - 1
                                        ) no_of_day_worked,
chlp_roster_generation_pg.no_of_day_not_atn
                                        (p_date - 1,
                                          a.employee_roll,
                                         TO_CHAR (p_date - 1, 'rrrr')   
                                        ) atn                                      
from
CHLP_M_YRLY_SHIFT_ROSTER_DTLS a,
CHLP_M_EMPLOYEE b
where
a.EMPLOYEE_ROLL = b.EMPLOYEE_ROLL
and a.IS_WEEKLY_OFF_DAY = 'Y'
and a.SHIFT_ID = p_shift
and trunc(a.CURRENT_SHIFT_DATE) = p_date;

   l_emp_list       emp_list%ROWTYPE;
   l_cnt            NUMBER             := 0;
   l_occerance      NUMBER             := 0;

   TYPE l_emp_obj IS RECORD (
      employee_roll        VARCHAR2 (50),
      designation_name     VARCHAR2 (50),
      no_of_working_days   NUMBER,
      attn                 NUMBER
   );

   TYPE l_temp_emp_obj IS TABLE OF l_emp_obj;

   l_temp_emp_tab   l_temp_emp_obj     := l_temp_emp_obj ();
   l_emp_no         VARCHAR2 (20);
   l_min_dt         DATE;
BEGIN
   DELETE FROM rpt_ch001_temp;

--select TRUNC(MIN(CURRENT_SHIFT_DATE)) into l_min_dt from chlp_m_yrly_shift_roster_dtls;
   OPEN emp_list;

   LOOP
      FETCH emp_list
       INTO l_emp_list;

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
      l_temp_emp_tab (l_temp_emp_tab.LAST).employee_roll :=
                                                           l_emp_list.roll_no;
      l_temp_emp_tab (l_temp_emp_tab.LAST).designation_name :=
                                                  l_emp_list.designation_name;
      l_temp_emp_tab (l_temp_emp_tab.LAST).no_of_working_days :=
         chlp_roster_generation_pg.no_of_day_worked
                                                   (l_emp_list.employee_roll,
                                                    TO_CHAR (p_date - 1,
                                                             'rrrr'
                                                            ),
                                                    p_date - 1
                                                   );
      l_temp_emp_tab (l_temp_emp_tab.LAST).attn :=
         chlp_roster_generation_pg.no_of_day_not_atn
                                                    (p_date - 1,
                                                     l_emp_list.employee_roll,
                                                     TO_CHAR (p_date - 1,
                                                              'rrrr'
                                                             )
                                                    );
   -- l_occerance := 0;
   END LOOP;

   CLOSE emp_list;

   FORALL i IN l_temp_emp_tab.FIRST .. l_temp_emp_tab.LAST
      INSERT INTO rpt_ch001_temp_st
           VALUES l_temp_emp_tab (i);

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
              designation_name, no_of_working_days, attn
         FROM rpt_ch001_temp_st)
   LOOP
      IF j.serial = 'N'
      THEN
         INSERT INTO rpt_ch001_temp
              VALUES (j.employee_roll, j.designation_name,
                      j.no_of_working_days, j.attn);
      ELSE
         IF j.sr_start = 'Y'
         THEN
            l_emp_no := j.employee_roll;
         ELSIF j.sr_end = 'Y'
         THEN
            INSERT INTO rpt_ch001_temp
                 VALUES (l_emp_no || '  -  ' || j.employee_roll,
                         j.designation_name, j.no_of_working_days, j.attn);
         END IF;
      END IF;
   END LOOP;

   COMMIT;

   OPEN p_recordset FOR
      SELECT *
        FROM rpt_ch025_temp;
END; 
/

