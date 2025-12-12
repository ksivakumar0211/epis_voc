CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_NON_ALLOCATED_EMP_VW
(EMPLOYEE_ROLL, ROLL_NO, PRIORITY_SRL, DESIGNATION_ID, DESIGNATION_NAME, 
 EMPLOYEE_NAME)
AS 
SELECT   a.employee_roll,
              d.roll_no,
              d.employee_name,
              n.priority_srl,
              n.designation_id,
              c.designation_name
       FROM   chlp_t_next_day_priority_dtls n,
              chlp_t_emp_attendance_dtls a,
              chlp_m_employee d,
              (SELECT   VALUE
                 FROM   system_parameters
                WHERE   description = 'LAST SHIFT FOR GANG ALLOCATION') b,
              chlp_m_designation c
      WHERE       n.employee_roll = a.employee_roll
              AND a.employee_roll = d.employee_roll
              AND TRUNC (n.roll_call_date) = TRUNC (a.attendance_date)
              AND TRUNC (a.attendance_date) = TRUNC (SYSDATE)
              AND n.shift_id = b.VALUE
              AND n.designation_id = c.designation_id
              --and n.designation_id = l_designation
              AND a.employee_roll NOT IN
                       (SELECT   r.employee_roll
                          FROM   chlp_td_brthwse_gng_altmnt_rol r,
                                 chlp_th_brth_wise_gng_altmnt g
                         WHERE   g.berth_gang_allot_id = r.berth_gang_allot_id
                                 AND TRUNC (g.date_of_allotment) =
                                       TRUNC (SYSDATE))
   ORDER BY   DECODE (c.short_desg,
                      'OBS', 1,
                      'TC', 2,
                      'MAI', 3,
                      'WM', 4,
                      'SM', 5,
                      'MAZ', 6,
                      7),
              n.priority_srl
/



