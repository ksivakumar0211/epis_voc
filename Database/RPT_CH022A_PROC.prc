CREATE OR REPLACE PROCEDURE "RPT_CH022A_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_from_dt               date ,
p_to_dt              date )
is

begin
OPEN P_RECORDSET FOR 
SELECT   a.roll_call_date incentive_dt, d.man_agent_code, a.tot_ton_handled,
         a.incentive_amt, a.dust_allow, a.crane_allow,
         (SELECT employee_name
            FROM chlp_m_employee
           WHERE employee_roll = a.employee_roll) employee_name,
         c.designation_name, (SELECT gpf_no
                                FROM chlp_m_employee
                               WHERE employee_roll = a.employee_roll) gpf_no,
         e.roll_no, a.employee_roll, a.pos pos,
         (SELECT night_allow
            FROM chlp_t_sap_allowance
           WHERE employee_no = a.employee_roll
             AND TRUNC (date_of_calc) = TRUNC (a.roll_call_date)) night_alwn,
         (SELECT holiday_ot_allow
            FROM chlp_t_sap_allowance
           WHERE employee_no = a.employee_roll
             AND TRUNC (date_of_calc) = TRUNC (a.roll_call_date)) holiday_alwn,
         (SELECT cat_chng_allow
            FROM chlp_t_sap_allowance
           WHERE employee_no = a.employee_roll
             AND TRUNC (date_of_calc) = TRUNC (a.roll_call_date)) cat_chg_alwn
    FROM (SELECT *
            FROM chlp_t_incentive_allowance a,
                 (SELECT employee_roll, roll_call_date, designation_id,
                         roll_no,
                         chlp_pos_gen_fn (employee_roll, roll_call_date) pos
                    FROM chlp_t_next_day_priority_dtls
                   WHERE (TO_DATE (roll_call_date, 'dd/mm/rrrr'))
                            BETWEEN p_from_dt
                                AND p_to_dt) b
           WHERE (b.employee_roll = a.emp_no(+) AND b.roll_call_date = a.incentive_dt(+))) a,
         chlp_m_designation c,
         po_mh_agent d,
         chlp_m_employee e
   WHERE c.designation_id = e.designation_id
     AND d.party_cd(+) = a.stevedor_agent
     AND (TO_DATE (a.roll_call_date, 'dd/mm/rrrr')) BETWEEN p_from_dt
                                                        AND p_to_dt
     --and  e.DESIGNATION_ID=a.designation_id
     and e.employee_roll=a.employee_roll                                                      
ORDER BY a.employee_roll,TO_DATE (a.roll_call_date);
 end; 
/

