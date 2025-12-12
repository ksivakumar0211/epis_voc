CREATE OR REPLACE PACKAGE BODY "CHLP_PIECE_RATE_CALC_PKG"
AS
 /******************************************************************************
 NAME: EPISVOC.chlp_piece_rate_calc_pkg
 PURPOSE:

 REVISIONS:
 Ver Date Author Description
 --------- ---------- --------------- ------------------------------------
 1.0 10/19/2012 1. Created this package body.
 ******************************************************************************/
 FUNCTION calculate (p_cal_str VARCHAR2)
 RETURN NUMBER
 IS
 v_return NUMBER;
 BEGIN
 EXECUTE IMMEDIATE 'select ' || p_cal_str || ' from dual' INTO v_return;

 RETURN ROUND (v_return, 2);
 END calculate;

 FUNCTION incentive_for_gang (p_datum NUMBER, p_cal_gang_datum NUMBER)
 RETURN NUMBER
 AS
 l_base_rate NUMBER;
 l_work_rate NUMBER;
 l_f_slab NUMBER;
 l_s_slab NUMBER;
 l_p_r_f_slab NUMBER;
 l_p_r_s_slab NUMBER;
 l_total_p_rate NUMBER;
 l_sql LONG;
 BEGIN
 SELECT calculate (text)
 INTO l_base_rate
 FROM system_parameters
 WHERE description = 'BASE RATE FOR CHLP INSENTIVE';

 SELECT calculate(REPLACE (REPLACE (text, 'BASE RATE', l_base_rate),
 'ACTUAL DATUM',
 p_datum))
 INTO l_work_rate
 FROM system_parameters
 WHERE description = 'WORKING RATE FOR CHLP INSENTIVE';

 SELECT calculate (REPLACE (text, 'ACTUAL DATUM', p_datum))
 INTO l_f_slab
 FROM system_parameters
 WHERE description = 'FIRST SLAB FOR CHLP INSENTIVE';

 SELECT calculate(REPLACE (
 REPLACE (REPLACE (text, 'ACTUAL DATUM', p_datum),
 'CACULATED DATUM',
 p_cal_gang_datum),
 ' FIRST SLAB',
 l_f_slab
 ))
 INTO l_s_slab
 FROM system_parameters
 WHERE description = 'SECOND SLAB FOR CHLP INSENTIVE';

 SELECT calculate(REPLACE (REPLACE (text, 'WORK RATE', l_work_rate),
 'FIRST SLAB',
 l_f_slab))
 INTO l_p_r_f_slab
 FROM system_parameters
 WHERE description = 'PIECE RATE FOR FIRST SLAB CHLP INSENTIVE';

 SELECT calculate(REPLACE (REPLACE (text, 'WORK RATE', l_work_rate),
 'SECOND SLAB',
 l_s_slab))
 INTO l_p_r_s_slab
 FROM system_parameters
 WHERE description = 'PIECE RATE FOR SECOND SLAB CHLP INSENTIVE';

 IF l_p_r_s_slab < 0
 THEN
 l_p_r_s_slab := 0;

 SELECT calculate(REPLACE (
 REPLACE (text, 'WORK RATE', l_work_rate),
 'FIRST SLAB',
 (p_cal_gang_datum - p_datum)
 ))
 INTO l_p_r_f_slab
 FROM system_parameters
 WHERE description = 'PIECE RATE FOR FIRST SLAB CHLP INSENTIVE';
 END IF;

 l_total_p_rate := l_p_r_f_slab + l_p_r_s_slab;
 RETURN l_total_p_rate;
 END incentive_for_gang;

 PROCEDURE chlp_piece_rate_calc_proc (p_levy_code IN VARCHAR2,
 p_piece_rate_amt OUT NUMBER,
 p_tot_piece_rate_amt OUT NUMBER,
 --p_dust_allow_amt OUT NUMBER,
 -- p_tot_dust_allow_amt OUT NUMBER,
 -- p_crane_allow_amt OUT NUMBER,
 --p_tot_crane_allow_amt OUT NUMBER,
 p_tot_time_rate_amt OUT NUMBER)
 AS
 l_piece_rate_amt NUMBER;


 TYPE chlp_incentive_calculate_ref
 IS
 TABLE OF chlp_incentive_calculate_st%ROWTYPE;

 chlp_incentive_calculate_tab chlp_incentive_calculate_ref
 := chlp_incentive_calculate_ref () ;
 BEGIN
 DELETE FROM chlp_incentive_calculate_st;

 DELETE FROM chlp_t_incentive_allowance_st;


 FOR i
 IN (SELECT DISTINCT
 b.berth_gang_allot_id,
 b.shift_id,
 b.hook_point,
 b.berth_code,
 b.vcn,
 b.type_of_indent,
 NVL (f.dust_ind, 'N') is_dust_allow,
 DECODE (b.mode_of_operation,
 'MP/0000028', 'Y',
 'MP/0000029', 'Y',
 'MP/0000030', 'L',
 'N')
 is_crane_allow,
 b.date_of_allotment,
 d.datum,
 d.commodity_id,
 c.stevedor_agent,
 d.cargo_cd,
 a.cargo_qty cal_gang_datum,
 (SELECT COUNT ( * )
 FROM chlp_td_brthwse_gng_altmnt_rol
 WHERE berth_gang_allot_id = b.berth_gang_allot_id
 AND NVL (is_reliever, 'N') = 'N'
 AND NVL (work_level, 'G') = 'G')
 no_of_emp
 FROM chlp_data_sheet_wh a,
 chlp_th_brth_wise_gng_altmnt b,
 chlp_th_agent_indent_info c,
 chlp_th_adv_levy_chg e,
 chlp_m_cargo_op_type f,
 chlp_m_cargo_manscale_datum d
 WHERE a.gang_id = b.berth_gang_allot_id
 AND b.indent_code = c.indent_code
 AND c.commodity_id = d.commodity_id
 AND c.levy_cd = e.tran_no
 AND e.neture_of_cargo = f.operation_cd(+)
 AND b.act_deact_flag = 'N'
 AND c.levy_cd = p_levy_code)
 LOOP
 chlp_incentive_calculate_tab.EXTEND;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).berth_gang_allot_id :=
 i.berth_gang_allot_id;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).vcn :=
 i.vcn;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).type_of_indent :=
 i.type_of_indent;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).is_dust_allow :=
 CASE
 WHEN i.is_dust_allow = 'Y' AND i.cal_gang_datum > 0 THEN 10
 ELSE 0
 END;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).is_crane_allow :=
 CASE
 WHEN i.is_crane_allow = 'Y' AND i.cal_gang_datum > 0 THEN 10
 ELSE 0
 END;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).hook_point :=
 i.hook_point;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).date_of_allotment :=
 i.date_of_allotment;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).datum :=
 i.datum;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).cal_gang_datum :=
 i.cal_gang_datum;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).no_of_emp :=
 i.no_of_emp;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).amt_per_gang :=
 CASE
 WHEN incentive_for_gang (i.datum, i.cal_gang_datum) < 0 THEN 0
 ELSE incentive_for_gang (i.datum, i.cal_gang_datum)
 END;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).shift_id :=
 i.shift_id;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).stevedor_agent :=
 i.stevedor_agent;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).cargo_cd :=
 i.cargo_cd;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).commodity_id :=
 i.commodity_id;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).nl_flag :=
 CASE WHEN i.is_crane_allow = 'L' THEN 'Y' ELSE 'N' END;
 chlp_incentive_calculate_tab (
 chlp_incentive_calculate_tab.LAST
 ).berth_id :=
 i.berth_code;
 END LOOP;

 FORALL j
 IN chlp_incentive_calculate_tab.FIRST .. chlp_incentive_calculate_tab.LAST
 INSERT INTO chlp_incentive_calculate_st
 VALUES chlp_incentive_calculate_tab (j);

 --COMMIT;
 INSERT INTO chlp_t_incentive_allowance_st
 SELECT a.vcn,
 b.employee_roll,
 b.desig_id_actual,
 b.desig_id_in_operation,
 TRUNC (a.date_of_allotment) date_of_allotment,
 a.shift_id,
 a.cal_gang_datum,
 ROUND ( /*(*/
 a.amt_per_gang /* / a.no_of_emp)*/
 , 2) incentive_amt,
 a.is_dust_allow dust_allow,
 CASE
 WHEN b.desig_id_in_operation <> '00005003' THEN 0
 ELSE a.is_crane_allow
 END
 crane_allow,
 'ADMIN',
 SYSDATE,
 NULL,
 NULL,
 a.stevedor_agent,
 a.cargo_cd,
 a.type_of_indent,
 a.berth_id
 FROM chlp_incentive_calculate_st a,
 chlp_td_brthwse_gng_altmnt_rol b
 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
 AND b.work_level IS NULL;

 FOR k
 IN (SELECT a.vcn,
 a.date_of_allotment,
 a.shift_id,
 a.type_of_indent,
 a.stevedor_agent,
 a.cargo_cd,
 a.amt,
 a.crane_allow,
 a.dust_allow,
 b.amt amt_wm,
 b.crane_allow crane_allow_wm,
 b.dust_allow dust_allow_wm
 FROM ( SELECT vcn,
 type_of_indent,
 TRUNC (date_of_allotment) date_of_allotment,
 shift_id,
 stevedor_agent,
 cargo_cd,
 --AVG (datum) datum,
 AVG (amt_per_gang) amt,
 SUM (is_crane_allow) crane_allow,
 SUM (is_dust_allow) dust_allow
 --AVG (cal_gang_datum) tot_ton_handled
 FROM chlp_incentive_calculate_st
 WHERE type_of_indent = 'N'
 GROUP BY vcn,
 TRUNC (date_of_allotment),
 shift_id,
 stevedor_agent,
 cargo_cd,
 -- commodity_id,
 type_of_indent) a,
 ( SELECT vcn,
 TRUNC (date_of_allotment) date_of_allotment,
 shift_id,
 stevedor_agent,
 cargo_cd,
 --AVG (datum) datum,
 AVG (amt_per_gang) amt,
 SUM (is_crane_allow) crane_allow,
 SUM (is_dust_allow) dust_allow
 --AVG (cal_gang_datum) tot_ton_handled
 FROM chlp_incentive_calculate_st
 WHERE type_of_indent = 'N' AND nl_flag = 'N'
 GROUP BY vcn,
 TRUNC (date_of_allotment),
 shift_id,
 stevedor_agent,
 cargo_cd -- commodity_id
 ) b
 WHERE ( a.vcn = b.vcn(+)
 AND a.date_of_allotment = b.date_of_allotment(+)
 AND a.shift_id = b.shift_id(+)
 AND a.stevedor_agent = b.stevedor_agent(+)
 AND a.cargo_cd = b.cargo_cd(+)))
 LOOP
 INSERT INTO chlp_t_incentive_allowance_st
 SELECT k.vcn,
 a.employee_roll,
 a.desig_id_actual,
 a.desig_id_in_operation,
 k.date_of_allotment,
 k.shift_id,
 --ROUND (k.tot_ton_handled, 0),
 0,
 CASE
 WHEN a.desig_id_in_operation = '00005003'
 THEN
 ROUND (k.amt_wm, 2)
 ELSE
 ROUND (k.amt, 2)
 END /*incentive_for_gang (k.datum,
 ROUND (k.tot_ton_handled, 0))*/
 /*
k.incentive_amt*/
 ,
 CASE WHEN k.dust_allow > 0 THEN 10 ELSE 0 END dust_allow,
 CASE
 WHEN a.desig_id_in_operation <> '00005003' THEN 0
 ELSE CASE WHEN k.crane_allow > 0 THEN 10 ELSE 0 END
 END
 crane_allow,
 'ADMIN',
 SYSDATE,
 NULL,
 NULL,
 k.stevedor_agent,
 k.cargo_cd,
 k.type_of_indent,
 b.berth_code
 FROM chlp_td_brthwse_gng_altmnt_rol a,
 chlp_th_brth_wise_gng_altmnt b,
 chlp_th_agent_indent_info c,
 chlp_m_cargo_manscale_datum d
 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
 AND a.work_level = 'V'
 AND TRUNC (b.date_of_allotment) = k.date_of_allotment
 AND b.shift_id = k.shift_id
 AND b.vcn = k.vcn
 AND b.indent_code = c.indent_code
 AND c.stevedor_agent = k.stevedor_agent
 AND c.commodity_id = d.commodity_id
 AND d.cargo_cd = k.cargo_cd;
 END LOOP;

 SELECT ROUND (SUM (incentive_amt), 0),
 ROUND (
 SUM (dust_allow) + SUM (crane_allow)
 + SUM( (CASE TO_NUMBER (a.shift)
 WHEN 3
 THEN
 (SELECT ROUND (time_rate_allow / 6, 2)
 FROM chlp_endr_calc_param
 WHERE employee_no = a.emp_no
 AND TRUNC (date_of_calc) =
 TRUNC (a.incentive_dt))
 ELSE
 0
 END))
 + SUM( (CASE
 WHEN (SELECT holiday_type
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) =
 TRUNC (a.incentive_dt)) = 'F'
 THEN
 (SELECT (ot_allow + time_rate_allow) * 3
 FROM chlp_endr_calc_param
 WHERE employee_no = a.emp_no
 AND TRUNC (date_of_calc) =
 TRUNC (a.incentive_dt))
 WHEN (SELECT holiday_type
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) =
 TRUNC (a.incentive_dt)) = 'N'
 THEN
 (SELECT (ot_allow + time_rate_allow) * 4
 FROM chlp_endr_calc_param
 WHERE employee_no = a.emp_no
 AND TRUNC (date_of_calc) =
 TRUNC (a.incentive_dt))
 ELSE
 0
 END)),
 0
 )
 INTO p_tot_piece_rate_amt, p_tot_time_rate_amt
 FROM chlp_t_incentive_allowance_st a;

 SELECT calculate (text)
 INTO p_piece_rate_amt
 FROM system_parameters
 WHERE description = 'BASE RATE FOR CHLP INSENTIVE';
 
 END chlp_piece_rate_calc_proc;
END EPISVOC.chlp_piece_rate_calc_pkg; 
/

