CREATE OR REPLACE PROCEDURE EPISVOC.rpt_ch010_proc_close_new (
   p_recordset   OUT sys_refcursor,
   p_date            DATE DEFAULT NULL ,
   p_shift           VARCHAR2 DEFAULT NULL
)
IS
   l_designation_name   VARCHAR2 (100);
   l_short_desg         VARCHAR2 (4);
   l_roll               NUMBER (5);
BEGIN
   DELETE FROM   rpt_ch010_proc;

   FOR i
   IN (SELECT   b.desig_id_in_operation designation_id, nvl(a.cnt_for_apply,0) cnt_for_apply, b.cnt_for_demand
  FROM   ( SELECT   b.desig_id_in_operation,
                     COUNT (b.employee_roll) cnt_for_apply
              FROM   chlp_th_brth_wise_gng_altmnt a,
                     chlp_td_brthwse_gng_altmnt_rol b
             WHERE   a.berth_gang_allot_id = b.berth_gang_allot_id
                     AND TO_DATE (a.date_of_allotment, 'dd/mm/yyyy') =
                           TO_DATE (p_date, 'dd/mm/yyyy')
                     AND a.shift_id = p_shift
                     AND b.desig_id_actual = b.desig_id_in_operation
          GROUP BY   b.desig_id_in_operation) a,
         (  SELECT   b.desig_id_in_operation,
                     COUNT (b.employee_roll) cnt_for_demand
              FROM   chlp_th_brth_wise_gng_altmnt a,
                     chlp_td_brthwse_gng_altmnt_rol b
             WHERE   a.berth_gang_allot_id = b.berth_gang_allot_id
                     AND TO_DATE (a.date_of_allotment, 'dd/mm/yyyy') =
                           TO_DATE (p_date, 'dd/mm/yyyy')
                     AND a.shift_id = p_shift
          GROUP BY   b.desig_id_in_operation) b
 WHERE   a.desig_id_in_operation(+) = b.desig_id_in_operation)
   LOOP
      IF i.cnt_for_demand > i.cnt_for_apply
      THEN
           SELECT   d.designation_name,
                    d.short_desg,
                    SUBSTR (MAX (TO_NUMBER (priority_srl || a.roll_no)),
                            LENGTH (MAX (priority_srl)) + 1)
                       roll
             INTO   l_designation_name, l_short_desg, l_roll
             FROM   chlp_t_next_day_priority_dtls a,
                    chlp_m_employee b,
                    (SELECT   *
                       FROM   chlp_m_yrly_shift_roster_dtls
                      WHERE   TO_DATE (current_shift_date, 'dd/mm/yyyy') =
                                 TO_DATE (p_date, 'dd/mm/yyyy')
                              AND shift_id = p_shift) c,
                    chlp_m_designation d
            WHERE       b.employee_roll = a.employee_roll
                    AND c.employee_roll = a.employee_roll
                    AND c.is_weekly_off_day = 'N'
                    AND TO_DATE (a.roll_call_date, 'dd/mm/yyyy') =
                          TO_DATE (p_date, 'dd/mm/yyyy')
                    AND a.shift_id = p_shift
                    AND a.designation_id = i.designation_id
                    AND a.designation_id = d.designation_id
         GROUP BY   d.designation_name, d.short_desg;
      ELSE
           SELECT   e.designation_name,
                    e.short_desg,
                    SUBSTR (MAX (TO_NUMBER (c.priority_srl || d.roll_no)),
                            LENGTH (MAX (c.priority_srl)) + 1)
                       roll
             INTO   l_designation_name, l_short_desg, l_roll
             FROM   chlp_th_brth_wise_gng_altmnt a,
                    chlp_td_brthwse_gng_altmnt_rol b,
                    chlp_t_next_day_priority_dtls c,
                    chlp_m_employee d,
                    chlp_m_designation e
            WHERE       a.berth_gang_allot_id = b.berth_gang_allot_id
                    AND b.employee_roll = d.employee_roll
                    AND TRUNC (a.date_of_allotment) = TRUNC (c.roll_call_date)
                    AND a.shift_id = c.shift_id
                    AND b.employee_roll = c.employee_roll
                    AND b.desig_id_actual = e.designation_id
                    AND b.desig_id_actual = i.designation_id
                    AND TO_DATE (a.date_of_allotment, 'dd/mm/yyyy') =
                          TO_DATE (p_date, 'dd/mm/yyyy')
                    AND a.shift_id = p_shift
         GROUP BY   e.designation_name, e.short_desg;
      END IF;

      INSERT INTO rpt_ch010_proc (designation_name, roll, short_desg)
        VALUES   (l_designation_name, l_roll, l_short_desg);
   END LOOP;

   COMMIT;

   OPEN p_recordset FOR
        SELECT   *
          FROM   rpt_ch010_proc
      ORDER BY   DECODE (short_desg,
                         'WM',
                         4,
                         'OBS',
                         1,
                         'SM',
                         5,
                         'MAI',
                         3,
                         'TC',
                         2,
                         'MAZ',
                         6);
END; 
/

