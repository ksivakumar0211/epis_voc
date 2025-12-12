CREATE OR REPLACE PROCEDURE "RPT_CH006_PROC" (
   p_recordset      OUT sys_refcursor,
   p_date               DATE DEFAULT NULL ,
   p_shift              VARCHAR2 DEFAULT NULL ,
   p_subreport_id       NUMBER
)
IS
   l_report   NUMBER;
   l_demand   NUMBER;
   l_actual   NUMBER;
   l_chng     NUMBER;
   l_attnd    NUMBER;
BEGIN
   IF p_subreport_id = 1
   THEN
      DELETE FROM   rpt_ch006_temp;

      DELETE FROM   chlp_th_brth_wise_gng_demand;

      DELETE FROM   chlp_td_brth_wise_gng_demand;

      chlp_demand_supply_proc.gang_allocation (p_shift, p_date, 'ADMIN');

      FOR i
      IN (  SELECT   b.designation_id,
                     b.designation_name,
                     COUNT (a.employee_roll) roll
              FROM   chlp_t_next_day_priority_dtls a,
                     chlp_m_designation b,
                     chlp_m_yrly_shift_roster_dtls c,
                     chlp_m_employee d
             WHERE       a.designation_id = b.designation_id
                     AND d.employee_roll = a.employee_roll
                     --AND d.act_deact_flag IN ('N','S')
                     AND c.employee_roll = a.employee_roll
                     AND c.shift_id = a.shift_id
                     AND TRUNC (c.current_shift_date) =
                           TRUNC (a.roll_call_date)
                     AND c.is_weekly_off_day = 'N'
                     AND trunc(roll_call_date) = p_date
                     AND a.shift_id = p_shift
          GROUP BY   b.designation_id, b.designation_name)
      LOOP
         SELECT   COUNT (a.employee_roll) report
           INTO   l_report
           FROM   chlp_t_emp_attendance_dtls a, chlp_m_employee b
          WHERE       a.employee_roll = b.employee_roll
                  AND b.designation_id = i.designation_id
                  AND TRUNC (a.attendance_date) = p_date
                  AND a.shift_id = p_shift;



         SELECT   COUNT (b.employee_roll) demand
           INTO   l_demand
           FROM   chlp_th_brth_wise_gng_demand a,
                  chlp_td_brth_wise_gng_demand b
          WHERE       a.berth_gang_allot_id = b.berth_gang_allot_id
                  AND a.shift_id = p_shift
                  AND TRUNC (a.date_of_allotment) = p_date
                  AND b.desig_id_in_operation = i.designation_id
                  AND b.desig_id_in_operation = b.desig_id_actual;

         /* SELECT COUNT (*) DEMAND
            INTO l_demand
            FROM chlp_th_agent_indent_info a, chlp_td_agent_indent_info_vw b
           WHERE a.indent_code = b.indent_code
             AND b.designation = i.designation_id
             AND a.actual_date_of_work = p_date
             AND a.working_shift = p_shift;*/

         SELECT   COUNT (b.employee_roll) actual
           INTO   l_actual
           FROM   chlp_th_brth_wise_gng_altmnt a,
                  chlp_td_brthwse_gng_altmnt_rol b
          WHERE       a.berth_gang_allot_id = b.berth_gang_allot_id
                  AND a.shift_id = p_shift
                  AND TRUNC (a.date_of_allotment) = p_date
                  AND b.desig_id_in_operation = i.designation_id
                  AND b.desig_id_in_operation = b.desig_id_actual;

         SELECT   COUNT (b.employee_roll) chng
           INTO   l_chng
           FROM   chlp_th_brth_wise_gng_altmnt a,
                  chlp_td_brthwse_gng_altmnt_rol b
          WHERE       a.berth_gang_allot_id = b.berth_gang_allot_id
                  AND a.shift_id = p_shift
                  AND TRUNC (a.date_of_allotment) = p_date
                  AND b.desig_id_in_operation = i.designation_id
                  AND b.desig_id_in_operation <> b.desig_id_actual;

         SELECT   COUNT (b.employee_roll) attnd
           INTO   l_attnd
           FROM   chlp_th_brth_wise_gng_altmnt a,
                  chlp_td_brthwse_gng_altmnt_rol b
          WHERE       a.berth_gang_allot_id = b.berth_gang_allot_id
                  AND a.shift_id = p_shift
                  AND TRUNC (a.date_of_allotment) = p_date
                  AND b.desig_id_actual = i.designation_id;

         INSERT INTO rpt_ch006_temp (ctegory,
                                     roll,
                                     report,
                                     dmand,
                                     actual,
                                     attnd,
                                     chng,
                                     trans_date,
                                     trans_day,
                                     shift)
           VALUES   (i.designation_name,
                     i.roll,
                     l_report,
                     l_demand,
                     l_actual,
                     l_attnd,
                     l_chng,
                     p_date,
                     TO_CHAR (p_date, 'Day'),
                     p_shift);
      END LOOP;

      COMMIT;

      OPEN p_recordset FOR SELECT   * FROM rpt_ch006_temp 
      order by  decode(CTEGORY,'On-Board Supervisor',1,'Tally Clerk',2,'Maistry',3,'Winchman',4,'Signal Man',5,'Mazdoor',6,7);
   ELSIF p_subreport_id = 2
   THEN
      DELETE FROM   rpt_ch006_temp1;

      INSERT INTO rpt_ch006_temp1
         SELECT   (SELECT   designation_name
                     FROM   chlp_m_designation
                    WHERE   designation_id = b.desig_id_in_operation)
                     desig_in_operation,
                  (SELECT   designation_name
                     FROM   chlp_m_designation
                    WHERE   designation_id = b.desig_id_actual)
                     desig_in_actual,
                  b.employee_roll
           FROM   chlp_th_brth_wise_gng_altmnt a,
                  chlp_td_brthwse_gng_altmnt_rol b
          WHERE       a.berth_gang_allot_id = b.berth_gang_allot_id
                  AND a.shift_id = p_shift
                  AND TRUNC (a.date_of_allotment) = p_date
                  AND b.desig_id_in_operation <> b.desig_id_actual;

      COMMIT;

      OPEN p_recordset FOR SELECT   decode(DESIG_IN_OPERATION,'On-Board Supervisor',1,'Tally Clerk',2,'Maistry',3,'Winchman',4,'Signal Man',5,'Mazdoor',6,7)DESIG_IN_OPERATION_cd,
      DESIG_IN_OPERATION, desig_in_actual, employee_id  FROM rpt_ch006_temp1
      order by  decode(DESIG_IN_OPERATION,'On-Board Supervisor',1,'Tally Clerk',2,'Maistry',3,'Winchman',4,'Signal Man',5,'Mazdoor',6,7);
      
   END IF;
END; 
/

