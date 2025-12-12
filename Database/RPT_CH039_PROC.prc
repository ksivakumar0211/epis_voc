CREATE OR REPLACE PROCEDURE "RPT_CH039_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_from_date         VARCHAR2 DEFAULT NULL,
   p_to_date           VARCHAR2 DEFAULT NULL,
   p_operation         VARCHAR2 DEFAULT NULL
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT   a.incentive_dt trans_date, d.man_agent_code empl,a.datum,
               a.tot_ton_handled ton, a.incentive_amt piece_rate,
               (a.dust_allow + a.crane_allow) other_alwn,
               (SELECT priority_srl_no
                  FROM chlp_m_day_wise_brth_priority
                 WHERE position_cd = a.berth_id
                   AND day_of_the_week =
                                        TRIM (TO_CHAR (a.incentive_dt, 'DAY')))
                                                                         pos,
               (SELECT roll_no
                  FROM chlp_t_next_day_priority_dtls
                 WHERE employee_roll = a.emp_no
                   AND TRUNC (roll_call_date) = TRUNC (a.incentive_dt)) roll,
               a.shift shift, (SELECT cargo_cd_desc
                                 FROM vs_m_cargomst
                                WHERE cargo_cd = a.cargo) crg,
               (SELECT vessel_no
                  FROM vs_vsinfo_vw
                 WHERE calinv_vcn = a.vcn) vesl,
               (SELECT time_rate_allow
                  FROM chlp_endr_calc_param
                 WHERE employee_no = a.emp_no
                   AND TRUNC (date_of_calc) = TRUNC (a.incentive_dt))
                                                                   time_rate,
                 NVL((SELECT night_allow
                  FROM chlp_t_sap_allowance
                 WHERE employee_no = a.emp_no
                   AND TRUNC (date_of_calc) = TRUNC (a.incentive_dt)),0)
                                                                     nt_alwn,
                 NVL((SELECT holiday_ot_allow
                  FROM chlp_t_sap_allowance
                 WHERE employee_no = a.emp_no
                   AND TRUNC (date_of_calc) = TRUNC (a.incentive_dt)),0)
                                                                     ot_alwn,
                 NVL((SELECT cat_chng_allow
                  FROM chlp_t_sap_allowance
                 WHERE employee_no = a.emp_no
                   AND TRUNC (date_of_calc) = TRUNC (a.incentive_dt)),0)
                                                                    cat_alwn
          FROM chlp_t_incentive_allowance_st a, po_mh_agent d
         WHERE d.party_cd = a.stevedor_agent
           AND (TO_DATE (a.incentive_dt, 'dd-mm-rrrr'))
                  BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
                      AND TO_DATE (p_to_date, 'dd-mm-rrrr')
           AND DECODE(a.type_of_indent,'L','S',a.type_of_indent) = p_operation
      ORDER BY a.emp_no, TO_DATE (a.incentive_dt);
END; 
/

