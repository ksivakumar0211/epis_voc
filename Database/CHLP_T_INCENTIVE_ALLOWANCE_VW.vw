CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_T_INCENTIVE_ALLOWANCE_VW
(CARGO_CD_DESC, VCN, CARGO, EMP_NO, ACTUAL_DESG, 
 OPERATOIN_DESG, INCENTIVE_DT, SHIFT, TOT_TON_HANDLED, INCENTIVE_AMT, 
 DUST_ALLOW, CRANE_ALLOW, CREATED_BY, CREATED_ON, MODIFIED_BY, 
 MODIFIED_ON, DAY_MONTH, NIGHT_ALWN, HOLIDAY_ALWN, CAT_CHG_ALWN)
AS 
SELECT b.cargo_cd_desc, a."VCN", a."CARGO", a."EMP_NO", a."ACTUAL_DESG",
          a."OPERATOIN_DESG", a."INCENTIVE_DT", a."SHIFT",
          a."TOT_TON_HANDLED", a."INCENTIVE_AMT", a."DUST_ALLOW",
          a."CRANE_ALLOW", a."CREATED_BY", a."CREATED_ON", a."MODIFIED_BY",
          a."MODIFIED_ON",to_char(ADD_MONTHS(a."INCENTIVE_DT",1),'MONTH') day_month,
          (SELECT night_allow
            FROM chlp_t_sap_allowance
           WHERE employee_no = a.EMP_NO
             AND TRUNC (date_of_calc) = TRUNC (a.INCENTIVE_DT)) night_alwn,
         (SELECT holiday_ot_allow
            FROM chlp_t_sap_allowance
           WHERE employee_no = a.EMP_NO
             AND TRUNC (date_of_calc) = TRUNC (a.INCENTIVE_DT)) holiday_alwn,
         (SELECT cat_chng_allow
            FROM chlp_t_sap_allowance
           WHERE employee_no = a.EMP_NO
             AND TRUNC (date_of_calc) = TRUNC (a.INCENTIVE_DT)) cat_chg_alwn
     FROM chlp_t_incentive_allowance a, vs_m_cargomst b
    WHERE a.cargo = b.cargo_cd
/



