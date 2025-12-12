CREATE OR REPLACE PACKAGE BODY "CHLP_GANG_WISE_INCENTIVE"
AS
 FUNCTION calculate (p_cal_str VARCHAR2)
 RETURN NUMBER
 IS
 v_return NUMBER;
 BEGIN
 EXECUTE IMMEDIATE 'select ' || p_cal_str || ' from dual'
 INTO v_return;

 RETURN ROUND (v_return, 2);
 END calculate;

 FUNCTION get_traffic_incentive_slab (
 f_cargo_cd VARCHAR2,
 f_operation_type VARCHAR2,
 f_qty NUMBER,
 f_slab_no NUMBER
 )
 --subhabrata
 RETURN VARCHAR
 IS
 l_datum NUMBER;
 l_incentive_amt NUMBER (14, 5) := 0;
 l_factor NUMBER (14, 5) := 0;
 l_datum_1l NUMBER;
 l_datum_1h NUMBER;
 l_datum_2l NUMBER;
 l_datum_2h NUMBER;
 l_datum_3l NUMBER;
 l_datum_3h NUMBER;
 l_slab1 NUMBER;
 l_slab2 NUMBER;
 l_slab3 NUMBER;
 l_qty1 NUMBER := 0;
 l_qty2 NUMBER := 0;
 l_qty3 NUMBER := 0;
 l_slab VARCHAR2 (100);
 BEGIN
 BEGIN
 SELECT datum
 INTO l_datum
 FROM chlp_m_cargo_traffic_datum a
 WHERE a.cargo_cd = f_cargo_cd
 AND a.operation_type = f_operation_type
 AND act_deact_flag = 'N';
 EXCEPTION
 WHEN OTHERS
 THEN
 l_datum := 0;
 END;

 -- l_datum:=100;
 l_datum_1l := l_datum + 1;
 l_datum_1h := l_datum * 1.2;
 l_datum_2l := l_datum_1h + 1;
 l_datum_2h := l_datum * 1.4;
 l_datum_3l := l_datum_2h + 1;
 l_datum_3h := 99999999;
 l_slab1 := 0.30;
 l_slab2 := 0.36;
 l_slab3 := 0.44;

 IF f_slab_no = 1
 THEN
 l_slab := CEIL (l_datum_1l) || '-' || CEIL (l_datum_1h);
 ELSIF f_slab_no = 2
 THEN
 l_slab := CEIL (l_datum_2l) || '-' || CEIL (l_datum_2h);
 ELSIF f_slab_no = 3
 THEN
 l_slab := CEIL (l_datum_3l) || '-' || 'Above';
 END IF;

 RETURN l_slab;
 END;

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

 SELECT calculate (REPLACE (REPLACE (text, 'BASE RATE', l_base_rate),
 'ACTUAL DATUM',
 p_datum
 )
 )
 INTO l_work_rate
 FROM system_parameters
 WHERE description = 'WORKING RATE FOR CHLP INSENTIVE';

 SELECT calculate (REPLACE (text, 'ACTUAL DATUM', p_datum))
 INTO l_f_slab
 FROM system_parameters
 WHERE description = 'FIRST SLAB FOR CHLP INSENTIVE';

 SELECT calculate (REPLACE (REPLACE (REPLACE (text,
 'ACTUAL DATUM',
 p_datum
 ),
 'CACULATED DATUM',
 p_cal_gang_datum
 ),
 ' FIRST SLAB',
 l_f_slab
 )
 )
 INTO l_s_slab
 FROM system_parameters
 WHERE description = 'SECOND SLAB FOR CHLP INSENTIVE';

 SELECT calculate (REPLACE (REPLACE (text, 'WORK RATE', l_work_rate),
 'FIRST SLAB',
 l_f_slab
 )
 )
 INTO l_p_r_f_slab
 FROM system_parameters
 WHERE description = 'PIECE RATE FOR FIRST SLAB CHLP INSENTIVE';

 SELECT calculate (REPLACE (REPLACE (text, 'WORK RATE', l_work_rate),
 'SECOND SLAB',
 l_s_slab
 )
 )
 INTO l_p_r_s_slab
 FROM system_parameters
 WHERE description = 'PIECE RATE FOR SECOND SLAB CHLP INSENTIVE';

 IF l_p_r_s_slab < 0
 THEN
 l_p_r_s_slab := 0;

 SELECT calculate (REPLACE (REPLACE (text, 'WORK RATE', l_work_rate),
 'FIRST SLAB',
 (p_cal_gang_datum - p_datum
 )
 )
 )
 INTO l_p_r_f_slab
 FROM system_parameters
 WHERE description = 'PIECE RATE FOR FIRST SLAB CHLP INSENTIVE';
 END IF;

 l_total_p_rate := l_p_r_f_slab + l_p_r_s_slab;
 RETURN l_total_p_rate;
 END incentive_for_gang;

 /*procedure incentive_for_ps
 AS
 l_base_rate NUMBER;
 l_work_rate NUMBER;
 l_f_slab NUMBER;
 l_s_slab NUMBER;
 l_p_r_f_slab NUMBER;
 l_p_r_s_slab NUMBER;
 l_total_p_rate NUMBER;
 l_sql long;

 TYPE vessel_level_amt_ref IS RECORD (
 vcn VARCHAR2 (20),
 date_of_allotment DATE,
 amt NUMBER
 );

 TYPE vessel_level_amt_tab_ref IS TABLE OF vessel_level_amt_ref;

 TYPE chlp_incentive_calculate_ref IS TABLE OF chlp_incentive_calculate_st%ROWTYPE;

 vessel_level_amt_tab vessel_level_amt_tab_ref
 := vessel_level_amt_tab_ref
 ();
 chlp_incentive_calculate_tab chlp_incentive_calculate_ref
 := chlp_incentive_calculate_ref
 ();
 null;
 BEGIN

 null;


 end incentive_for_ps;*/
 FUNCTION get_traffic_incentive (
 f_cargo_cd VARCHAR2,
 f_operation_type VARCHAR2,
 f_qty NUMBER,
 f_process_wage NUMBER
 ) --subhabrata
 RETURN NUMBER
 IS
 l_datum NUMBER;
 l_incentive_amt NUMBER (14, 5) := 0;
 l_factor NUMBER (14, 5) := 0;
 BEGIN
 BEGIN
 SELECT datum
 INTO l_datum
 FROM chlp_m_cargo_traffic_datum a
 WHERE a.cargo_cd = f_cargo_cd
 AND a.operation_type = f_operation_type
 AND act_deact_flag = 'N';
 EXCEPTION
 WHEN OTHERS
 THEN
 l_datum := 0;
 END;

 IF l_datum > 0
 THEN
 l_factor := f_process_wage / l_datum;
 l_incentive_amt := ROUND (((f_qty - l_datum) * l_factor));
 END IF;

 RETURN l_incentive_amt;
 END;

 FUNCTION get_traffic_incentive_slab_amt (
 f_cargo_cd VARCHAR2,
 f_operation_type VARCHAR2,
 f_qty NUMBER
 ) --subhabrata
 RETURN NUMBER
 IS
 l_datum NUMBER;
 l_incentive_amt NUMBER (14, 5) := 0;
 l_factor NUMBER (14, 5) := 0;
 l_datum_1l NUMBER;
 l_datum_1h NUMBER;
 l_datum_2l NUMBER;
 l_datum_2h NUMBER;
 l_datum_3l NUMBER;
 l_datum_3h NUMBER;
 l_slab1 NUMBER;
 l_slab2 NUMBER;
 l_slab3 NUMBER;
 l_qty1 NUMBER := 0;
 l_qty2 NUMBER := 0;
 l_qty3 NUMBER := 0;
 BEGIN
 BEGIN
 SELECT datum
 INTO l_datum
 FROM chlp_m_cargo_traffic_datum a
 WHERE a.cargo_cd = f_cargo_cd
 AND a.operation_type = f_operation_type
 AND act_deact_flag = 'N';
 EXCEPTION
 WHEN OTHERS
 THEN
 l_datum := 0;
 END;

 -- l_datum:=100;
 l_datum_1l := l_datum + 1;
 l_datum_1h := l_datum * 1.2;
 l_datum_2l := l_datum_1h + 1;
 l_datum_2h := l_datum * 1.4;
 l_datum_3l := l_datum_2h + 1;
 l_datum_3h := 99999999;
 l_slab1 := 0.30;
 l_slab2 := 0.36;
 l_slab3 := 0.44;
 l_qty1 := f_qty - l_datum;

 IF l_qty1 > 0
 THEN
 l_incentive_amt :=
 l_incentive_amt
 + (l_datum_1h - (l_datum_1l - 1)) * l_slab1;
 l_qty2 := l_qty1 - (l_datum_1h - (l_datum_1l - 1));

 IF l_qty2 > 0
 THEN
 l_incentive_amt :=
 l_incentive_amt
 + (l_datum_2h - (l_datum_2l - 1)) * l_slab2;
 l_qty3 := l_qty2 - (l_datum_2h - (l_datum_2l - 1));

 IF l_qty3 > 0
 THEN
 l_incentive_amt :=
 l_incentive_amt
 + (f_qty - (l_datum_3l - 1)) * l_slab3;
 END IF;
 END IF;
 ELSE
 l_incentive_amt := 0;
 END IF;

 IF l_datum = 0
 THEN
 l_incentive_amt := 0;
 RETURN 0;
 ELSE
 RETURN CEIL (l_incentive_amt);
 END IF;
 END;

 PROCEDURE incentive_for_po (f_trans_date DATE) --subhabrata
 IS
 l_avg_total_basic NUMBER;
 l_da_pct NUMBER;
 l_da NUMBER;
 l_total_pay_plus_da NUMBER;
 l_avg_pay_plus_da NUMBER;
 l_process_wage NUMBER;
 BEGIN
 SELECT ROUND ( ( basic1
 + basic2
 + basic3
 + basic4
 + basic5
 + basic6
 + basic7
 + basic8
 + basic9
 + basic10
 )
 / 10
 )
 INTO l_avg_total_basic
 FROM chlp_m_traffic_avg_basic
 WHERE del_flag = 'N';

 SELECT ROUND (((l_avg_total_basic * da_percentage) / 100)),
 da_percentage
 INTO l_da,
 l_da_pct
 FROM chlp_m_traffic_da
 WHERE del_flag = 'N';

 l_total_pay_plus_da := l_avg_total_basic + l_da;
 l_avg_pay_plus_da := ROUND (((l_avg_total_basic + l_da) / 30));
 l_process_wage := ROUND ((l_avg_pay_plus_da * 0.25));

 DELETE FROM chlp_t_traffic_incentive_st
 WHERE TO_DATE (process_date, 'dd/mm/rrrr') =
 TO_DATE (f_trans_date, 'dd/mm/rrrr');

 ---Supervisor ----
 INSERT INTO chlp_t_traffic_incentive_st
 (transaction_id, transaction_date, process_date, shift,
 LOCATION, emp_no, designation, cargo_cd, qty,
 operation_type, avg_total_basic, da_pct, da,
 total_pay_plus_da, avg_pay_plus_da, process_wage,
 incentive_amount, remarks)
 SELECT TO_CHAR (SYSDATE, 'DDMMRRRRHHMISS'), SYSDATE,
 h.logsheet_date, h.shift, h.LOCATION, e.empno, e.job job,
 g.cargo_desc, SUM (g.qty), g.sling_grab operation_type,
 l_avg_total_basic, l_da_pct, l_da, l_total_pay_plus_da,
 l_avg_pay_plus_da, l_process_wage,
 chlp_gang_wise_incentive.get_traffic_incentive_slab_amt
 (g.cargo_desc,
 g.sling_grab,
 SUM (g.qty)
 ),
 ''
 FROM po_th_logsheet_tr h,
 po_td_logsheet_car_tr g,
 po_td_logsheet_emp_tr e
 WHERE h.log_sheet_no = e.log_sheet_no
 AND h.log_sheet_no = g.log_sheet_no
 AND h.zone_id = 'ZONE/1'
 AND cargo_desc IN (SELECT cargo_cd
 FROM chlp_m_cargo_traffic_datum
 WHERE datum > 0)
 AND TO_DATE (logsheet_date, 'dd/mm/rrrr') =
 TO_DATE (f_trans_date, 'dd/mm/rrrr')
 AND h.logsheet_date NOT IN (SELECT process_date
 FROM chlp_t_traffic_incentive)
 AND job IN ('00005277')
 GROUP BY h.logsheet_date,
 h.shift,
 h.LOCATION,
 e.empno,
 e.job,
 g.cargo_desc,
 g.sling_grab;

 ---ODC ----
 INSERT INTO chlp_t_traffic_incentive_st
 (transaction_id, transaction_date, process_date, shift,
 LOCATION, emp_no, designation, cargo_cd, qty,
 operation_type, avg_total_basic, da_pct, da,
 total_pay_plus_da, avg_pay_plus_da, process_wage,
 incentive_amount, remarks)
 SELECT TO_CHAR (SYSDATE, 'DDMMRRRRHHMISS'), SYSDATE,
 h.logsheet_date, h.shift, h.LOCATION, e.empno, e.job job,
 g.cargo_desc, SUM (g.qty), g.sling_grab operation_type,
 l_avg_total_basic, l_da_pct, l_da, l_total_pay_plus_da,
 l_avg_pay_plus_da, l_process_wage,
 chlp_gang_wise_incentive.get_traffic_incentive_slab_amt
 (g.cargo_desc,
 g.sling_grab,
 SUM (g.qty)
 )
 / NVL ((SELECT DECODE (COUNT (DISTINCT empno),
 0, 1,
 COUNT (DISTINCT empno)
 )
 FROM po_td_logsheet_emp_tr e1
 WHERE e1.log_sheet_no = e.log_sheet_no
 AND job IN ('00005168')),
 1
 ),
 ''
 FROM po_th_logsheet_tr h,
 po_td_logsheet_car_tr g,
 po_td_logsheet_emp_tr e
 WHERE h.log_sheet_no = e.log_sheet_no
 AND h.log_sheet_no = g.log_sheet_no
 AND h.zone_id = 'ZONE/1'
 AND cargo_desc IN (SELECT cargo_cd
 FROM chlp_m_cargo_traffic_datum
 WHERE datum > 0)
 AND TO_DATE (logsheet_date, 'dd/mm/rrrr') =
 TO_DATE (f_trans_date, 'dd/mm/rrrr')
 AND h.logsheet_date NOT IN (SELECT process_date
 FROM chlp_t_traffic_incentive)
 AND job IN ('00005168')
 GROUP BY e.log_sheet_no,
 h.logsheet_date,
 h.shift,
 h.LOCATION,
 e.empno,
 e.job,
 g.cargo_desc,
 g.sling_grab,
 odc_id;

 ---OPERATOR ----
 INSERT INTO chlp_t_traffic_incentive_st
 (transaction_id, transaction_date, process_date, shift,
 LOCATION, emp_no, designation, cargo_cd, qty,
 operation_type, avg_total_basic, da_pct, da,
 total_pay_plus_da, avg_pay_plus_da, process_wage,
 incentive_amount, remarks)
 SELECT TO_CHAR (SYSDATE, 'DDMMRRRRHHMISS'), SYSDATE,
 h.logsheet_date, h.shift, h.LOCATION, operator_id empno,
 (SELECT job
 FROM po_td_logsheet_emp_tr
 WHERE empno = operator_id) job, g.cargo_desc, SUM (g.qty),
 g.sling_grab operation_type, l_avg_total_basic, l_da_pct,
 l_da, l_total_pay_plus_da, l_avg_pay_plus_da,
 l_process_wage,
 chlp_gang_wise_incentive.get_traffic_incentive_slab_amt
 (g.cargo_desc,
 g.sling_grab,
 SUM (g.qty)
 ),
 ''
 FROM po_th_logsheet_tr h, po_td_logsheet_car_tr g
 WHERE h.log_sheet_no = g.log_sheet_no
 AND h.zone_id = 'ZONE/1'
 AND TO_DATE (logsheet_date, 'dd/mm/rrrr') =
 TO_DATE (f_trans_date, 'dd/mm/rrrr')
 AND h.logsheet_date NOT IN (SELECT process_date
 FROM chlp_t_traffic_incentive)
 AND cargo_desc IN (SELECT cargo_cd
 FROM chlp_m_cargo_traffic_datum
 WHERE datum > 0)
 AND operator_id IS NOT NULL
 GROUP BY h.logsheet_date,
 h.shift,
 h.LOCATION,
 operator_id,
 --e.job,
 g.cargo_desc,
 g.sling_grab,
 operator_id;

 COMMIT;
 EXCEPTION
 WHEN OTHERS
 THEN
 ROLLBACK;
 END;

 PROCEDURE gen_incentive_for_po (
 f_monthyear VARCHAR2,
 f_from_date OUT VARCHAR2,
 f_to_date OUT VARCHAR2
 ) --Subhabrata
 IS
 l_from_date VARCHAR2 (20);
 l_to_date VARCHAR2 (20);
 l_month VARCHAR2 (2);
 l_year VARCHAR2 (4);
 l_temp_date DATE;
 l_from_dt DATE;
 l_to_dt DATE;
 BEGIN
 -- po_process_pkg.PO_ERROR_TRAP(f_monthyear);
 -- po_process_pkg.PO_ERROR_TRAP(f_from_date);
 -- po_process_pkg.PO_ERROR_TRAP(f_to_date);
 --
 l_month := SUBSTR (f_monthyear, 1, 2);
 l_year := SUBSTR (f_monthyear, 3, 4);
 l_from_date := '01/' || l_month || '/' || l_year;
 /*IF l_month = '12'
 THEN
 l_to_date :=
 '20/'
 || TO_CHAR (TO_NUMBER (l_month) + 1)
 || '/'
 || TO_CHAR (TO_NUMBER (l_year) + 1);
 ELSE
 l_to_date :=
 '20/' || TO_CHAR (TO_NUMBER (l_month) + 1) || '/'
 || l_year;
 END IF;*/
 l_from_dt := TO_DATE (l_from_date, 'dd/mm/rrrr');
 --l_to_dt := TO_DATE (l_to_date, 'dd/mm/rrrr');
 l_to_dt := LAST_DAY (l_from_dt);
 l_temp_date := l_from_dt;
 f_from_date := l_from_date;
 f_to_date := l_to_date;

 WHILE l_temp_date <= l_to_dt
 LOOP
 incentive_for_po (l_temp_date);
 l_temp_date := l_temp_date + 1;
 END LOOP;
 END;

 PROCEDURE gen_confirm_incentive_po (
 f_monthyear VARCHAR2,
 f_action_flag VARCHAR
 ) --subhabrata
 IS
 l_from_date VARCHAR2 (20);
 l_to_date VARCHAR2 (20);
 l_month VARCHAR2 (2);
 l_year VARCHAR2 (4);
 l_temp_date DATE;
 l_from_dt DATE;
 l_to_dt DATE;
 BEGIN
 l_month := SUBSTR (f_monthyear, 1, 2);
 l_year := SUBSTR (f_monthyear, 3, 4);
 l_from_date := '21/' || l_month || '/' || l_year;

 IF l_month = '12'
 THEN
 l_to_date :=
 '20/'
 || TO_CHAR (TO_NUMBER (l_month) + 1)
 || '/'
 || TO_CHAR (TO_NUMBER (l_year) + 1);
 ELSE
 l_to_date :=
 '20/' || TO_CHAR (TO_NUMBER (l_month) + 1) || '/'
 || l_year;
 END IF;

 l_from_dt := TO_DATE (l_from_date, 'dd/mm/rrrr');
 l_to_dt := TO_DATE (l_to_date, 'dd/mm/rrrr');

 IF f_action_flag = 'C'
 THEN
 DELETE FROM chlp_t_traffic_incentive
 WHERE transaction_date BETWEEN l_from_dt AND l_to_dt;

 INSERT INTO chlp_t_traffic_incentive
 SELECT *
 FROM chlp_t_traffic_incentive_st;

 UPDATE po_th_logsheet_tr
 SET log_sheet_activity = 'Y'
 WHERE logsheet_date IN (SELECT process_date
 FROM chlp_t_traffic_incentive_st);

 DELETE FROM chlp_t_traffic_incentive_st;
 ELSE
 DELETE FROM chlp_t_traffic_incentive_st;
 END IF;
 EXCEPTION
 WHEN OTHERS
 THEN
 raise_application_error (-20000, 'Error in incentive generation');
 END;

 FUNCTION chlp_supv_wise_gang (
 f_date VARCHAR2,
 f_shift VARCHAR2,
 f_empno VARCHAR2,
 f_operation_type VARCHAR2
 )
 RETURN VARCHAR2
 IS
 CURSOR c1
 IS
 SELECT e.gang_no
 FROM po_th_logsheet_tr h,
 po_td_logsheet_emp_tr e,
 po_td_logsheet_gang_tr g
 WHERE h.log_sheet_no = e.log_sheet_no
 AND h.log_sheet_no = g.log_sheet_no
 AND h.log_sheet_activity = 'Y'
 AND e.gang_no = g.gang_no
 AND TO_DATE (logsheet_date, 'dd/mm/rrrr') =
 TO_DATE (f_date, 'dd/mm/rrrr')
 AND shift = f_shift
 AND empno = f_empno
 AND operation_type = f_operation_type;

 l_g_str VARCHAR2 (1000);
 BEGIN
 FOR i IN c1
 LOOP
 l_g_str := l_g_str || 'G' || TO_CHAR (TO_NUMBER (i.gang_no)) || ',';
 END LOOP;

 l_g_str := SUBSTR (l_g_str, 1, LENGTH (l_g_str) - 1);
 RETURN l_g_str;
 END;

 PROCEDURE gen_incentive_for_gang ( --f_monthyear VARCHAR2,
 f_from_date /*OUT */ VARCHAR2,
 f_to_date /*OUT*/ VARCHAR2
 ) --Subhabrata
 IS
 l_from_date VARCHAR2 (20);
 l_to_date VARCHAR2 (20);
 l_month VARCHAR2 (2);
 l_year VARCHAR2 (4);
 l_temp_date DATE;
 l_from_dt DATE;
 l_to_dt DATE;
 l_err_cnt NUMBER;

 TYPE chlp_incentive_calculate_ref IS TABLE OF chlp_incentive_calculate_st%ROWTYPE;

 chlp_incentive_calculate_tab chlp_incentive_calculate_ref
 := chlp_incentive_calculate_ref
 ();
 BEGIN
 /* l_month := SUBSTR (f_monthyear, 1, 2);
 l_year := SUBSTR (f_monthyear, 3, 4);
 l_from_date := '21/' || l_month || '/' || l_year;

 IF l_month = '12'
 THEN
 l_to_date :=
 '20/'
 || TO_CHAR (TO_NUMBER (1))
 || '/'
 || TO_CHAR (TO_NUMBER (l_year) + 1);
 ELSE
 l_to_date :=
 '20/' || TO_CHAR (TO_NUMBER (l_month) + 1) || '/' || l_year;
 END IF;*/
 l_from_dt := TO_DATE (f_from_date, 'dd/mm/rrrr');
 --TO_DATE (l_from_date, 'dd/mm/rrrr');
 l_to_dt := TO_DATE (f_to_date, 'dd/mm/rrrr');

 --TO_DATE (l_to_date, 'dd/mm/rrrr');
 DELETE FROM chlp_incentive_calculate_st;

 DELETE FROM chlp_t_incentive_allowance_st;

 DELETE FROM chlp_err_log_tab
 WHERE err_code = 'INCENTIVE';

 FOR i IN
 (SELECT DISTINCT b.berth_gang_allot_id, b.shift_id, b.hook_point,
 b.berth_code, b.vcn, b.type_of_indent,
 NVL (f.dust_ind, 'N') is_dust_allow,
 DECODE (b.mode_of_operation,
 'MP/0000028', 'Y',
 'MP/0000029', 'Y',
 'MP/0000030', 'L',
 'N'
 ) is_crane_allow,
 b.date_of_allotment, d.datum, d.commodity_id,
 c.stevedor_agent, d.cargo_cd,
 chlp_gang_wise_qty_handle
 (b.date_of_allotment,
 b.shift_id,
 b.vcn,
 b.berth_gang_allot_id,
 b.berth_code
 ) cal_gang_datum,
 (SELECT COUNT (*)
 FROM chlp_td_brthwse_gng_altmnt_rol
 WHERE berth_gang_allot_id =
 b.berth_gang_allot_id
 AND NVL (is_reliever, 'N') = 'N'
 AND NVL (work_level, 'G') = 'G') no_of_emp
 FROM chlp_th_brth_wise_gng_altmnt b,
 chlp_th_agent_indent_info c,
 chlp_th_adv_levy_chg e,
 chlp_m_cargo_op_type f,
 chlp_m_cargo_manscale_datum d
 WHERE b.indent_code = c.indent_code
 AND c.commodity_id = d.commodity_id
 AND c.levy_cd = e.tran_no
 AND e.neture_of_cargo = f.operation_cd(+)
 AND b.act_deact_flag = 'N'
 AND b.date_of_allotment BETWEEN l_from_dt AND l_to_dt)
 LOOP
 chlp_incentive_calculate_tab.EXTEND;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).berth_gang_allot_id :=
 i.berth_gang_allot_id;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).vcn :=
 i.vcn;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).type_of_indent :=
 i.type_of_indent;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).is_dust_allow :=
 CASE
 WHEN i.is_dust_allow = 'Y' AND i.cal_gang_datum > 0
 THEN 10
 ELSE 0
 END;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).is_crane_allow :=
 CASE
 WHEN i.is_crane_allow = 'Y' AND i.cal_gang_datum > 0
 THEN 10
 ELSE 0
 END;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).hook_point :=
 i.hook_point;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).date_of_allotment :=
 i.date_of_allotment;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).datum :=
 i.datum;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).cal_gang_datum :=
 i.cal_gang_datum;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).no_of_emp :=
 i.no_of_emp;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).amt_per_gang :=
 CASE
 WHEN incentive_for_gang (i.datum, i.cal_gang_datum) < 0
 THEN 0
 ELSE incentive_for_gang (i.datum, i.cal_gang_datum)
 END;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).shift_id :=
 i.shift_id;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).stevedor_agent :=
 i.stevedor_agent;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).cargo_cd :=
 i.cargo_cd;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).commodity_id :=
 i.commodity_id;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).nl_flag :=
 CASE
 WHEN i.is_crane_allow = 'L'
 THEN 'Y'
 ELSE 'N'
 END;
 chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).berth_id :=
 i.berth_code;
 END LOOP;

 FORALL j IN chlp_incentive_calculate_tab.FIRST .. chlp_incentive_calculate_tab.LAST
 INSERT INTO chlp_incentive_calculate_st
 VALUES chlp_incentive_calculate_tab (j);

 --COMMIT;
 INSERT INTO chlp_t_incentive_allowance_st
 SELECT a.vcn, b.employee_roll, b.desig_id_actual,
 b.desig_id_in_operation,
 TRUNC (a.date_of_allotment) date_of_allotment, a.shift_id,
 a.cal_gang_datum,
 ROUND ( /*(*/a.amt_per_gang /* / a.no_of_emp)*/,
 2) incentive_amt,
 a.is_dust_allow dust_allow,
 CASE
 WHEN b.desig_id_in_operation <> '00005003'
 THEN 0
 ELSE a.is_crane_allow
 END crane_allow,
 'ADMIN', SYSDATE, NULL, NULL, a.stevedor_agent, a.cargo_cd,
 a.type_of_indent, a.berth_id
 FROM chlp_incentive_calculate_st a,
 chlp_td_brthwse_gng_altmnt_rol b
 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
 AND b.work_level IS NULL;

 FOR k IN (SELECT a.vcn, a.date_of_allotment, a.shift_id,
 a.type_of_indent, a.stevedor_agent, a.cargo_cd, a.amt,
 a.crane_allow, a.dust_allow, b.amt amt_wm,
 b.crane_allow crane_allow_wm,
 b.dust_allow dust_allow_wm
 FROM (SELECT vcn, type_of_indent,
 TRUNC (date_of_allotment) date_of_allotment,
 shift_id, stevedor_agent, cargo_cd,
 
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
 (SELECT vcn,
 TRUNC (date_of_allotment) date_of_allotment,
 shift_id, stevedor_agent, cargo_cd,
 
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
 cargo_cd
 -- commodity_id
 ) b
 WHERE ( a.vcn = b.vcn(+)
 AND a.date_of_allotment = b.date_of_allotment(+)
 AND a.shift_id = b.shift_id(+)
 AND a.stevedor_agent = b.stevedor_agent(+)
 AND a.cargo_cd = b.cargo_cd(+)
 ))
 LOOP
 INSERT INTO chlp_t_incentive_allowance_st
 SELECT k.vcn, a.employee_roll, a.desig_id_actual,
 a.desig_id_in_operation, k.date_of_allotment, k.shift_id,
 
 --ROUND (k.tot_ton_handled, 0),
 0,
 CASE
 WHEN a.desig_id_in_operation = '00005003'
 THEN ROUND (k.amt_wm, 2)
 ELSE ROUND (k.amt, 2)
 END
 /*incentive_for_gang (k.datum,
 ROUND (k.tot_ton_handled, 0))*/ /*
 k.incentive_amt*/
 ,
 CASE
 WHEN k.dust_allow > 0
 THEN 10
 ELSE 0
 END dust_allow,
 CASE
 WHEN a.desig_id_in_operation <> '00005003'
 THEN 0
 ELSE CASE
 WHEN k.crane_allow > 0
 THEN 10
 ELSE 0
 END
 END crane_allow,
 'ADMIN', SYSDATE, NULL, NULL, k.stevedor_agent,
 k.cargo_cd, k.type_of_indent, b.berth_code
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
 /* UNION
 SELECT b.vcn, b.employee_roll, b.desig_id_actual,
 b.desig_id_in_operation,
 TRUNC (a.date_of_allotment) date_of_allotment, a.shift_id,
 ROUND (AVG (a.cal_gang_datum), 0) cal_gang_datum,
 incentive_for_gang
 (AVG (a.datum),
 ROUND (AVG (a.cal_gang_datum), 0)
 )
 / (SELECT COUNT (*)
 FROM chlp_incentive_calculate_st c,
 chlp_td_brthwse_gng_altmnt_rol d
 WHERE c.berth_gang_allot_id = d.berth_gang_allot_id
 AND d.work_level = 'V'
 AND c.vcn = b.vcn) incentive_amt,
 SUM (a.is_dust_allow) dust_allow,
 CASE
 WHEN b.desig_id_in_operation <> '01000405'
 THEN 0
 ELSE SUM (a.is_crane_allow)
 END crane_allow,
 'ADMIN', SYSDATE, NULL, NULL,a.stevedor_agent, a.cargo_cd
 FROM (SELECT a.vcn, b.employee_roll, b.desig_id_actual,
 b.desig_id_in_operation, a.shift_id,
 a.stevedor_agent, a.cargo_cd
 FROM chlp_incentive_calculate_st a,
 chlp_td_brthwse_gng_altmnt_rol b
 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
 AND b.work_level = 'V') b,
 chlp_incentive_calculate_st a
 WHERE b.vcn = a.vcn
 GROUP BY b.vcn,
 b.employee_roll,
 b.desig_id_actual,
 b.desig_id_in_operation,
 a.shift_id,
 a.stevedor_agent,
 a.cargo_cd,
 TRUNC (a.date_of_allotment);*/

 -- f_from_date := l_from_dt;
 -- f_to_date := l_to_dt;
 END gen_incentive_for_gang;

 PROCEDURE gen_confirm_incentive_gang (
 p_from_date VARCHAR2,
 p_to_date VARCHAR2,
 p_action_flag VARCHAR
 ) --subhabrata
 IS
 l_from_date VARCHAR2 (20);
 l_to_date VARCHAR2 (20);
 BEGIN
 l_from_date := TO_DATE (p_from_date, 'dd/mm/rrrr');
 l_to_date := TO_DATE (p_to_date, 'dd/mm/rrrr');

 IF p_action_flag = 'C'
 THEN
 DELETE FROM chlp_t_incentive_allowance
 WHERE incentive_dt BETWEEN l_from_date AND l_to_date;

 INSERT INTO chlp_t_incentive_allowance
 SELECT vcn, emp_no, actual_desg, operatoin_desg, incentive_dt,
 shift, tot_ton_handled, incentive_amt, dust_allow,
 crane_allow, created_by, created_on, modified_by,
 modified_on, stevedor_agent, cargo
 FROM chlp_t_incentive_allowance_st;

 DELETE FROM chlp_t_incentive_allowance_st;
 ELSE
 DELETE FROM chlp_t_incentive_allowance_st;
 END IF;
 EXCEPTION
 WHEN OTHERS
 THEN
 raise_application_error (-20000, 'Error in incentive generation');
 END;

 FUNCTION chlp_gang_wise_qty_handle (
 p_handle_dt DATE,
 p_shift NUMBER,
 p_vcn VARCHAR2,
 p_gang_id VARCHAR2,
 p_berth_code VARCHAR2
 )
 RETURN NUMBER
 IS
 l_cargo_qty NUMBER := 0;
 l_wh_pos VARCHAR2 (4000);
 l_cnt NUMBER;
 l_vessel_no VARCHAR2 (50);
 BEGIN
 BEGIN
 SELECT cargo_qty
 INTO l_cargo_qty
 FROM chlp_data_sheet_wh
 WHERE gang_id = p_gang_id AND finalize = 'Y';
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 SELECT VALUE
 INTO l_wh_pos
 FROM system_parameters
 WHERE description = 'WAREHOUSE POSITION';

 IF INSTR (l_wh_pos, p_berth_code || ',') > 0
 THEN
 SELECT vessel_no
 INTO l_vessel_no
 FROM vs_vsinfo_vw
 WHERE calinv_vcn = p_vcn;

 l_cargo_qty := 0;
 chlp_err_log ('INCENTIVE',
 'GANG '
 || p_gang_id
 || ' NOT FOUND IN DATA SHEET FOR VCN '
 || p_vcn
 || '('
 || l_vessel_no
 || ')'
 || ' ON DATE '
 || p_handle_dt
 || ' ON SHIFT '
 || p_shift
 );
 ELSE
 FOR i IN
 (SELECT ROW_NUMBER () OVER (PARTITION BY a.type_of_indent ORDER BY a.berth_gang_allot_id)
 gang_number,
 a.berth_gang_allot_id
 FROM chlp_th_brth_wise_gng_altmnt a,
 chlp_th_agent_indent_info b,
 chlp_m_cargo_manscale_datum c
 WHERE a.date_of_allotment = p_handle_dt
 AND a.shift_id = p_shift
 AND a.vcn = p_vcn
 AND a.indent_code = b.indent_code
 AND b.commodity_id = c.commodity_id)
 LOOP
 IF i.berth_gang_allot_id = p_gang_id
 THEN
 BEGIN
 SELECT NVL (SUM (b.qty_mt), 0), COUNT (*)
 INTO l_cargo_qty, l_cnt
 FROM po_th_logsheet_tr a, po_td_logsheet_car_tr b
 WHERE a.log_sheet_no = b.log_sheet_no
 AND a.vcn = p_vcn
 AND a.shift = p_shift
 AND a.logsheet_date = p_handle_dt
 AND b.gang_no = i.gang_number
 AND a.log_sheet_activity = 'Y';
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_cargo_qty := 0;
 l_cnt := 0;
 END;

 IF l_cnt = 0
 THEN
 SELECT vessel_no
 INTO l_vessel_no
 FROM vs_vsinfo_vw
 WHERE calinv_vcn = p_vcn;

 chlp_err_log ('INCENTIVE',
 'GANG '
 || i.gang_number
 || ' NOT FOUND IN LOG SHEET FOR VCN '
 || p_vcn
 || '('
 || l_vessel_no
 || ')'
 || ' ON DATE '
 || p_handle_dt
 || ' ON SHIFT '
 || p_shift
 );
 END IF;
 END IF;
 END LOOP;
 END IF;
 END;

 RETURN l_cargo_qty;
 END;

 PROCEDURE chlp_err_log (err_code VARCHAR2, err_str VARCHAR2)
 AS
 PRAGMA AUTONOMOUS_TRANSACTION;
 BEGIN
 INSERT INTO chlp_err_log_tab
 VALUES (err_code, err_str);

 COMMIT;
 END chlp_err_log;
END EPISVOC.chlp_gang_wise_incentive; 
/

