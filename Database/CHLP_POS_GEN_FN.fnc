CREATE OR REPLACE FUNCTION EPISVOC.chlp_pos_gen_fn (
   p_employee_roll   VARCHAR2,
   p_date            DATE
)
   RETURN VARCHAR2
IS
   l_holiday_type   VARCHAR2 (50);
BEGIN
   BEGIN
      SELECT 'E'
        INTO l_holiday_type
        FROM chlp_m_yrly_shift_roster_dtls
       WHERE employee_roll = p_employee_roll
         AND TRUNC (current_shift_date) = TRUNC (p_date)
         AND is_weekly_off_day = 'Y';

      RETURN 'O';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         BEGIN
            SELECT leave_id
              INTO l_holiday_type
              FROM chlp_t_employee_leave_dtls
             WHERE employee_roll = p_employee_roll
               AND TRUNC (p_date) BETWEEN TRUNC (leave_from_date)
                                      AND TRUNC (leave_to_date);

            RETURN l_holiday_type;
         EXCEPTION
            WHEN NO_DATA_FOUND
            THEN
               BEGIN
                  SELECT 'E'
                    INTO l_holiday_type
                    FROM chlp_t_emp_attendance_dtls
                   WHERE employee_roll = p_employee_roll
                     AND TRUNC (attendance_date) = TRUNC (p_date);

                  BEGIN
                     SELECT 'E'
                       INTO l_holiday_type
                       FROM chlp_th_brth_wise_gng_altmnt a,
                            chlp_td_brthwse_gng_altmnt_rol b
                      WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                        AND TRUNC (a.date_of_allotment) = TRUNC (p_date)
                        AND b.employee_roll = p_employee_roll;

                     BEGIN
                        SELECT holiday_type
                          INTO l_holiday_type
                          FROM chlp_m_yearly_holiday_list
                         WHERE TRUNC (holiday_date) = TRUNC (p_date);

                        RETURN l_holiday_type;
                     EXCEPTION
                        WHEN NO_DATA_FOUND
                        THEN
                           RETURN 'W';
                     END;
                  EXCEPTION
                     WHEN NO_DATA_FOUND
                     THEN
                        RETURN 'R';
                  END;
               EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     RETURN 'A';
               END;
         END;
   END;
END; 
/

