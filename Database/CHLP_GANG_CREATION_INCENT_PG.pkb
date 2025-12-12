CREATE OR REPLACE PACKAGE BODY "CHLP_GANG_CREATION_INCENT_PG"
IS
 -- Author : ARNAB
 -- Created : 6/17/2012 6:20:20 PM
 -- Purpose : This Package will deals with CHLP Gang Creation and Incentive calculation

 --need to do*************
 --- berth_gang_allot_id creation
 ---- actual vs operaton designation
 ---- s/m mis desig
 FUNCTION selection_of_roll_fn (
 p_designation VARCHAR2,
 p_date DATE,
 p_shift NUMBER,
 p_lock CHAR
 )
 RETURN VARCHAR2
 IS
 l_output_str VARCHAR2 (500);
 l_roll_number VARCHAR2 (50);
 l_designation VARCHAR2 (20);
 BEGIN
 SELECT text
 INTO l_output_str
 FROM system_parameters
 WHERE module_name = 'CHLP'
 AND description = 'GANG EMPLOYEE REPLACEMENT'
 AND active = 'Y'
 AND VALUE = p_designation;

 l_designation := p_designation;

 FOR i IN (SELECT *
 FROM TABLE (chlp_brake_comma_sep_value_fn (l_output_str))
 ORDER BY sl_no)
 LOOP
 l_designation := i.VALUE;

 BEGIN
 SELECT a.employee_roll
 INTO l_roll_number
 FROM (SELECT a.employee_roll, n.priority_srl
 FROM chlp_t_next_day_priority_dtls n,
 chlp_t_emp_attendance_dtls a
 WHERE n.employee_roll = a.employee_roll
 AND TRUNC (n.roll_call_date) =
 TRUNC (a.attendance_date)
 AND TRUNC (a.attendance_date) = TRUNC (p_date)
 AND n.shift_id = p_shift
 AND n.designation_id = l_designation
 AND a.employee_roll NOT IN (
 SELECT r.employee_roll
 FROM chlp_td_brthwse_gng_alt_rol_st r,
 chlp_th_brth_wise_gng_alt_st g
 WHERE g.berth_gang_allot_id =
 r.berth_gang_allot_id
 AND TRUNC (g.date_of_allotment) =
 TRUNC (p_date)
 /*union
 select b.employee_roll from
 (select distinct indent_code from chlp_th_brth_wise_gng_altmnt where
 date_of_allotment = trunc(p_date))a,chlp_td_brthwse_gng_rel_rol b
 where
 a.indent_code = b.indent_code*/
 )
 ORDER BY n.priority_srl) a
 WHERE ROWNUM = 1;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_roll_number := NULL;
 END;

 EXIT WHEN l_roll_number IS NOT NULL;
 END LOOP;

 IF l_roll_number IS NOT NULL AND l_designation = p_designation
 THEN
 RETURN l_roll_number || ',' || l_designation;
 ELSIF l_roll_number IS NOT NULL AND l_designation <> p_designation
 THEN
 IF p_lock = 'Y'
 THEN
 RETURN 0 || ',' || 0;
 ELSE
 RETURN l_roll_number || ',' || l_designation;
 END IF;
 ELSE
 RETURN l_roll_number;
 END IF;
 END selection_of_roll_fn;

 PROCEDURE reliever_info (
 p_gang_allot_id VARCHAR2,
 p_where_condition VARCHAR2,
 p_shift NUMBER,
 p_date DATE
 )
 IS
 l_sql_test LONG;
 /*l_reliever VARCHAR2 (30);
 l_indent LONG;*/
 BEGIN
 /* IF p_level = 'I'
 THEN
 l_indent := '''' || p_indent || '''';
 ELSE
 l_indent := p_indent;
 END IF;

 EXECUTE IMMEDIATE 'select A.berth_gang_allot_id,B.designation_id from
 (select A.* from
 (select distinct B.berth_gang_allot_id,
 case
 when A.spec_op_id is null then
 (select reliever from chlp_mh_cargo_man_scal_dtls where manning_scale_id = A.manning_scale_id )
 else
 (select
 case
 when reliever is null then
 (select reliever from chlp_mh_cargo_man_scal_dtls where manning_scale_id = A.manning_scale_id )
 else
 reliever
 end
 from chlp_m_special_operation where special_op_id = A.spec_op_id)
 end reliever
 from chlp_td_agent_indent_info_vw A ,chlp_th_brth_wise_gng_altmnt B
 where
 A.indent_code = B.indent_code
 and A.gang_number = B.gang_number
 and A.indent_code in ('
 || l_indent
 || ')
 order by length(reliever) desc)A
 where
 rownum = 1)A,chlp_m_designation B
 where
 instr(A.reliever,B.short_desg,1) > 0'*/
 EXECUTE IMMEDIATE 'SELECT '
 || ''''
 || p_gang_allot_id
 || ''''
 || ', b.designation_id
 FROM (SELECT a.*
 FROM (SELECT DISTINCT 
 CASE
 WHEN c.spec_op_id IS NULL
 THEN (SELECT reliever
 FROM chlp_mh_cargo_man_scal_dtls
 WHERE manning_scale_id =
 a.manning_scale_id)
 ELSE (SELECT CASE
 WHEN reliever IS NULL
 THEN (SELECT reliever
 FROM chlp_mh_cargo_man_scal_dtls
 WHERE manning_scale_id =
 a.manning_scale_id)
 ELSE reliever
 END
 FROM chlp_m_special_operation
 WHERE special_op_id = c.spec_op_id)
 END reliever
 FROM chlp_th_agent_indent_info a,
 chlp_td_agent_indent_info c
 WHERE a.indent_code = c.indent_code
 AND a.is_reliever = ''Y''
 AND TRUNC (a.actual_date_of_work) = '
 || ''''
 || p_date
 || ''''
 || ' AND a.working_shift = '
 || p_shift
 || ' '
 || p_where_condition
 || ' ORDER BY LENGTH (reliever) DESC) a
 WHERE ROWNUM = 1
 and a.reliever is not null) a,
 chlp_m_designation b
 WHERE INSTR (a.reliever, b.short_desg, 1) > 0'
 BULK COLLECT INTO g_rel_desg_list_obj;
 END reliever_info;

 PROCEDURE key_gen_proc (
 p_table VARCHAR2,
 len NUMBER,
 pad CHAR,
 key_gen OUT VARCHAR2
 )
 IS
 l_key_prefix VARCHAR2 (5) := 'GAN/';
 l_max_val NUMBER;
 l_num VARCHAR2 (20);
 l_len NUMBER;
 BEGIN
 EXECUTE IMMEDIATE 'SELECT TO_NUMBER (NVL (MAX (SUBSTR (berth_gang_allot_id, 5)), 0)) + 1 FROM '
 || p_table
 INTO l_max_val;

 IF l_key_prefix IS NULL
 THEN
 SELECT LPAD (l_max_val, len, pad)
 INTO l_num
 FROM DUAL;
 ELSE
 l_len := len - LENGTH (l_key_prefix);

 SELECT LPAD (l_max_val, l_len, pad)
 INTO l_num
 FROM DUAL;
 END IF;

 key_gen := l_key_prefix || TRIM (l_num);
 END key_gen_proc;

 PROCEDURE gang_allocation (p_shift NUMBER, p_date DATE, p_userid VARCHAR2)
 IS
 l_gang_chk NUMBER := 0;
 l_key_gen VARCHAR2 (20);
 l_roll_no VARCHAR2 (50);
 l_rollback CHAR (1) := 'N';
 l_no_of_gang NUMBER;
 l_designation_id chlp_m_designation.designation_id%TYPE;
 l_rel_rollback CHAR (1) := 'N';
 l_output_str1 VARCHAR2 (500);
 l_output_str2 VARCHAR2 (500);
 l_where_condition VARCHAR2 (4000);
 l_where_condition1 VARCHAR2 (4000);
 l_value_rel CHAR (1);
 l_sql VARCHAR2 (4000);
 l_sql_test VARCHAR2 (100);
 l_cnt NUMBER;
 l_obs_designation VARCHAR2 (20);
 l_cutoff_time VARCHAR2 (10);
 l_gang_allot_id VARCHAR2 (20);
 l_vessel_info1 VARCHAR2 (4000) := '0,';
 l_vessel_info2 VARCHAR2 (4000) := '0,';
 l_process NUMBER := 0;
 l_vcn_man_scale_id VARCHAR2 (4000) := NULL;
 l_rowno ROWID;
 l_desig_id_in_operation VARCHAR2 (20);
 l_cnt10 NUMBER := 0;
 BEGIN
 SELECT COUNT (*)
 INTO l_cnt
 FROM chlp_th_brth_wise_gng_altmnt
 WHERE shift_id = p_shift AND TRUNC (date_of_allotment) = TRUNC (p_date);

 IF l_cnt > 0
 THEN
 raise_application_error
 (-20001,
 'Gang Allocation Already Done For The Shift'
 );
 END IF; 

 SELECT VALUE
 INTO l_output_str1
 FROM system_parameters
 WHERE description = 'DESIGNATION ALLOCATED AT VESSEL LEVEL';

 SELECT VALUE
 INTO l_output_str2
 FROM system_parameters
 WHERE description = 'PRIORITY OF GANG PROCESS';

 SELECT a.VALUE
 INTO l_value_rel
 FROM system_parameters a
 WHERE a.description = 'RELIEVER ALLOCATION LEVEL';

 SELECT a.VALUE
 INTO l_cutoff_time
 FROM system_parameters a
 WHERE a.description = 'GANG ALLOCATION CUTOFF TIME'
 AND a.text = TO_CHAR (p_shift);

 /* FOR i IN (SELECT sl_no, VALUE
 FROM TABLE (chlp_brake_comma_sep_value_fn (l_output_str2))
 ORDER BY sl_no)
 LOOP*/
 FOR j IN
 (SELECT *
 FROM (SELECT a.indent_code, a.type_of_indent, a.position_cd,
 NVL (b.priority_srl_no, 99999999) priority_srl_no,
 a.zone_id, a.is_reliever, a.vcn, a.hook_point,
 a.created_on, a.manning_scale_id, a.stevedor_agent,
 NVL (a.barge_vessel_flg, 'N') barge_vessel_flg,
 ROW_NUMBER () OVER (PARTITION BY a.vcn, a.type_of_indent, a.stevedor_agent, a.position_cd, NVL
 (a.barge_vessel_flg,
 'N'
 ) ORDER BY NVL
 (b.priority_srl_no,
 99999999
 ), a.created_on)
 sl
 FROM chlp_th_agent_indent_info a,
 chlp_mh_cargo_man_scal_dtls c,
 (SELECT *
 FROM chlp_m_day_wise_brth_priority
 WHERE day_of_the_week =
 TRIM (TO_CHAR (p_date, 'DAY'))) b
 WHERE a.position_cd = b.position_cd(+)
 AND INSTR (a.shift_asked, p_shift) > 0
 AND a.manning_scale_id = c.manning_scale_id
 AND TRUNC (a.actual_date_of_work) = TRUNC (p_date)
 -- AND a.type_of_indent = i.VALUE
 AND a.created_on <=
 TO_DATE ( TO_CHAR (p_date, 'DD-MON-YYYY')
 || ' '
 || l_cutoff_time,
 'DD-MON-YYYY HH24:MI:SS'
 )) a
 ORDER BY a.priority_srl_no,
 DECODE (a.type_of_indent, 'N', 1, 'S', 2, 3),
 a.stevedor_agent,
 a.sl,
 a.created_on)
 LOOP
 FOR k IN (SELECT *
 FROM chlp_td_agent_indent_info_vw
 WHERE indent_code = j.indent_code
 ORDER BY gang_number)
 LOOP
 IF l_gang_chk <> k.gang_number AND l_rollback = 'Y'
 THEN
 l_rollback := 'N';
 END IF;

 IF l_rollback = 'N'
 THEN
 IF l_gang_chk <> k.gang_number
 THEN
 COMMIT;
 key_gen_proc ('CHLP_TH_BRTH_WISE_GNG_ALT_ST',
 10,
 '0',
 l_key_gen
 );

 INSERT INTO chlp_th_brth_wise_gng_alt_st
 (berth_gang_allot_id, indent_code,
 type_of_indent, mode_of_operation,
 berth_code, date_of_allotment, shift_id,
 act_deact_flag, created_by, created_on,
 zone_id, gang_number, is_dust_allow,
 is_crane_allow, vcn, hook_point,
 manning_scale_id, stevedor_agent,
 barge_vessel_flg
 )
 VALUES (l_key_gen, j.indent_code,
 j.type_of_indent, k.mode_of_operation_id,
 j.position_cd, p_date, p_shift,
 'N', p_userid, p_date,
 j.zone_id, k.gang_number, k.is_dust_allow,
 k.is_crane_allow, j.vcn, j.hook_point,
 j.manning_scale_id, j.stevedor_agent,
 j.barge_vessel_flg
 );

 IF k.gang_number = 1 AND j.sl = 1
 THEN
 l_gang_allot_id := l_key_gen;
 END IF;

 l_gang_chk := k.gang_number;
 END IF;

 IF k.no_of_man > 0
 THEN
 FOR l IN 1 .. k.no_of_man
 LOOP
 /*l_roll_no :=
 selection_of_roll_fn (k.designation,
 p_date,
 p_shift,
 'Y'
 );*/

 -- IF l_roll_no IS NOT NULL
 -- THEN
 INSERT INTO chlp_td_brthwse_gng_alt_rol_st
 (berth_gang_allot_id, employee_roll,
 desig_id_actual, desig_id_in_operation,
 act_deact_flag, created_by, created_on
 )
 VALUES (l_key_gen, 0,
 0, k.designation,
 'N', p_userid, p_date
 );
 /* ELSE
 l_rollback := 'Y';
 GOTO gangnotdone;
 END IF;*/
 END LOOP;
 END IF;
 END IF;
 /* <<gangnotdone>>
 IF l_rollback = 'Y'
 THEN
 ROLLBACK;
 END IF;*/
 END LOOP;

 COMMIT;

 IF l_value_rel = 'I'
 THEN
 SELECT COUNT (*)
 INTO l_no_of_gang
 FROM chlp_th_brth_wise_gng_alt_st
 WHERE indent_code = j.indent_code;

 IF l_no_of_gang > 0 AND j.is_reliever = 'Y'
 THEN
 l_sql :=
 'AND a.indent_code = ' || '''' || j.indent_code || '''';
 reliever_info (l_gang_allot_id, l_sql, p_shift, p_date);

 FOR o IN g_rel_desg_list_obj.FIRST .. g_rel_desg_list_obj.LAST
 LOOP
 /* l_roll_no :=
 selection_of_roll_fn (g_rel_desg_list_obj (o).desg_id,
 p_date,
 p_shift,
 'Y'
 );*/

 -- IF l_roll_no IS NOT NULL
 -- THEN
 INSERT INTO chlp_td_brthwse_gng_alt_rol_st
 (berth_gang_allot_id, employee_roll,
 desig_id_actual, desig_id_in_operation,
 act_deact_flag, created_by, created_on,
 work_level, is_reliever
 )
 VALUES (g_rel_desg_list_obj (o).gang_id, 0,
 0, g_rel_desg_list_obj (o).desg_id,
 'N', p_userid, p_date,
 'I', 'Y'
 );
 /*ELSE
 l_rel_rollback := 'Y';
 GOTO relnotdone;
 END IF;*/
 END LOOP;

 /*<<relnotdone>>
 IF l_rel_rollback = 'Y'
 THEN
 l_rel_rollback := 'N';
 ROLLBACK;
 END IF;*/
 g_rel_desg_list_obj.DELETE;
 COMMIT;
 END IF;
 ELSIF l_value_rel = 'V'
 THEN
 SELECT COUNT (*)
 INTO l_no_of_gang
 FROM chlp_th_brth_wise_gng_alt_st
 WHERE indent_code = j.indent_code;

 IF l_no_of_gang > 0
 AND reliever_flag (j.vcn,
 j.barge_vessel_flg,
 j.stevedor_agent,
 p_shift,
 p_date,
 j.position_cd
 ) = 'Y'
 AND cnt_of_indent_vcn (j.vcn,
 j.barge_vessel_flg,
 j.stevedor_agent,
 p_shift,
 p_date,
 j.position_cd
 ) = j.sl
 -- AND INSTR (l_vessel_info1, j.vcn) = 0
 AND j.type_of_indent = 'N'
 THEN
 l_vessel_info1 := l_vessel_info1 || j.vcn || ',';
 l_sql :=
 'AND a.VCN = '
 || ''''
 || j.vcn
 || ''''
 || ' AND NVL(a.barge_vessel_flg,''N'') = '
 || ''''
 || j.barge_vessel_flg
 || ''''
 || ' AND a.stevedor_agent = '
 || ''''
 || j.stevedor_agent
 || ''''
 || ' AND a.position_cd = '
 || ''''
 || j.position_cd
 || '''';
 reliever_info (l_gang_allot_id, l_sql, p_shift, p_date);

 IF g_rel_desg_list_obj.COUNT = 0
 THEN
 GOTO endloopn;
 END IF;

 FOR o IN g_rel_desg_list_obj.FIRST .. g_rel_desg_list_obj.LAST
 LOOP
 /*l_roll_no :=
 selection_of_roll_fn (g_rel_desg_list_obj (o).desg_id,
 p_date,
 p_shift,
 'Y'
 );*/

 -- IF l_roll_no IS NOT NULL-- THEN
 INSERT INTO chlp_td_brthwse_gng_alt_rol_st
 (berth_gang_allot_id, employee_roll,
 desig_id_actual, desig_id_in_operation,
 act_deact_flag, created_by, created_on,
 work_level, is_reliever
 )
 VALUES (g_rel_desg_list_obj (o).gang_id, 0,
 0, g_rel_desg_list_obj (o).desg_id,
 'N', p_userid, p_date,
 'V', 'Y'
 );
 /* ELSE
 l_rel_rollback := 'Y';
 GOTO vcnrelnotdone;
 END IF;*/
 END LOOP;

 /* <<vcnrelnotdone>>
 IF l_rel_rollback = 'Y'
 THEN
 l_rel_rollback := 'N';
 ROLLBACK;
 END IF;*/
 COMMIT;

 <<endloopn>>
 g_rel_desg_list_obj.DELETE;
 END IF;

 IF l_no_of_gang > 0
 AND cnt_of_indent_vcn (j.vcn,
 j.barge_vessel_flg,
 j.stevedor_agent,
 p_shift,
 p_date,
 j.position_cd
 ) = j.sl
 --AND INSTR (l_vessel_info2, j.vcn) = 0
 AND j.type_of_indent = 'N'
 THEN
 FOR p IN
 (SELECT a.sl_no, a.VALUE, b.designation_id
 FROM TABLE (chlp_brake_comma_sep_value_fn (l_output_str1)) a,
 chlp_m_designation b
 WHERE a.VALUE = b.short_desg)
 LOOP
 SELECT text, text1
 INTO l_where_condition, l_where_condition1
 FROM system_parameters
 WHERE description =
 'FILTER FOR DESIGNATION ALLOCATED AT VESSEL LEVEL'
 AND VALUE = p.VALUE;

 BEGIN
 EXECUTE IMMEDIATE 'select distinct 1 from chlp_th_agent_indent_info a where '
 || l_where_condition
 || ' trunc(a.actual_date_of_work) = '
 || ''''
 || p_date
 || ''''
 || ' '
 || l_where_condition1
 || 'and a.working_shift = '
 || p_shift
 || ' and a.vcn = '
 || ''''
 || j.vcn
 || ''''
 || ' and NVL(a.barge_vessel_flg,''N'') = '
 || ''''
 || j.barge_vessel_flg
 || ''''
 || ' and a.stevedor_agent = '
 || ''''
 || j.stevedor_agent
 || ''''
 || ' and a.position_cd = '
 || ''''
 || j.position_cd
 || ''''
 INTO l_process;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_process := 0;
 END;

 IF l_process = 1
 THEN
 IF INSTR (l_vessel_info2,
 j.vcn || j.barge_vessel_flg || ','
 ) = 0
 AND p.VALUE = 'OBS'
 THEN
 /*l_roll_no :=
 selection_of_roll_fn (p.designation_id,
 p_date,
 p_shift,
 'Y'
 );*/

 -- IF l_roll_no IS NOT NULL-- THEN
 INSERT INTO chlp_td_brthwse_gng_alt_rol_st
 (berth_gang_allot_id, employee_roll,
 desig_id_actual, desig_id_in_operation,
 act_deact_flag, created_by, created_on,
 work_level
 )
 VALUES (l_gang_allot_id, 0,
 0, p.designation_id,
 'N', p_userid, p_date,
 'V'
 );
 /*ELSE
 l_rollback := 'Y';
 GOTO obsnotdone;
 END IF;*/
 END IF;

 IF p.VALUE = 'MAI'
 THEN
 /*l_roll_no :=
 selection_of_roll_fn (p.designation_id,
 p_date,
 p_shift,
 'Y'
 );*/

 -- IF l_roll_no IS NOT NULL-- THEN
 INSERT INTO chlp_td_brthwse_gng_alt_rol_st
 (berth_gang_allot_id, employee_roll,
 desig_id_actual, desig_id_in_operation,
 act_deact_flag, created_by, created_on,
 work_level
 )
 VALUES (l_gang_allot_id, 0,
 0, p.designation_id,
 'N', p_userid, p_date,
 'V'
 );
 /*ELSE
 l_rollback := 'Y';
 GOTO obsnotdone;
 END IF;*/
 END IF;

 COMMIT;
 /* <<obsnotdone>>
 IF l_rollback = 'Y'
 THEN
 l_rollback := 'N';
 ROLLBACK;
 END IF;*/
 END IF;
 END LOOP;

 l_vessel_info2 :=
 l_vessel_info2 || j.vcn || j.barge_vessel_flg || ',';
 END IF;
 END IF;

 l_gang_chk := 0;
 END LOOP;

 FOR m IN (SELECT sl_no, VALUE
 FROM TABLE (chlp_brake_comma_sep_value_fn (l_output_str2))
 ORDER BY sl_no)
 LOOP
 FOR z IN
 (SELECT b.ROWID rowno, b.desig_id_in_operation,
 b.berth_gang_allot_id, a.vcn, c.manning_cargo_type,
 a.berth_code, a.stevedor_agent, a.barge_vessel_flg
 FROM chlp_th_brth_wise_gng_alt_st a,
 chlp_td_brthwse_gng_alt_rol_st b,
 chlp_mh_cargo_man_scal_dtls c
 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
 AND TRUNC (a.date_of_allotment) = p_date
 AND a.shift_id = p_shift
 AND a.manning_scale_id = c.manning_scale_id
 AND b.employee_roll = 0
 AND b.desig_id_in_operation = m.VALUE
 AND b.is_reliever IS NULL
 ORDER BY TO_NUMBER (SUBSTR (a.berth_gang_allot_id, 5))
 - DENSE_RANK () OVER (PARTITION BY a.vcn, a.barge_vessel_flg, a.stevedor_agent, a.berth_code,a.manning_scale_id ORDER BY b.berth_gang_allot_id),
 a.gang_number,
 DECODE (a.type_of_indent, 'N', 1, 2))
 LOOP
 IF l_vcn_man_scale_id <>
 z.vcn
 || z.barge_vessel_flg
 || z.stevedor_agent
 || z.berth_code
 AND l_cnt10 <> 0
 THEN
 BEGIN
 SELECT b.ROWID rowno, b.desig_id_in_operation
 INTO l_rowno, l_desig_id_in_operation
 FROM chlp_th_brth_wise_gng_alt_st a,
 chlp_td_brthwse_gng_alt_rol_st b,
 chlp_mh_cargo_man_scal_dtls c
 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
 AND TRUNC (a.date_of_allotment) = p_date
 AND a.manning_scale_id = c.manning_scale_id
 AND a.shift_id = p_shift
 AND b.employee_roll = 0
 AND b.desig_id_in_operation = m.VALUE
 AND b.is_reliever = 'Y'
 AND a.vcn
 || a.barge_vessel_flg
 || a.stevedor_agent
 || a.berth_code = l_vcn_man_scale_id;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_desig_id_in_operation := 'N';
 END;

 IF l_desig_id_in_operation <> 'N'
 THEN
 l_roll_no :=
 selection_of_roll_fn (l_desig_id_in_operation,
 p_date,
 p_shift,
 'N'
 );

 IF l_roll_no IS NOT NULL
 THEN
 UPDATE chlp_td_brthwse_gng_alt_rol_st
 SET employee_roll =
 SUBSTR (l_roll_no,
 1,
 INSTR (l_roll_no, ',', 1) - 1
 ),
 desig_id_actual =
 SUBSTR (l_roll_no,
 INSTR (l_roll_no, ',', 1) + 1)
 WHERE ROWID = l_rowno;
 ELSE
 NULL;
 END IF;
 END IF;
 END IF;

 l_vcn_man_scale_id :=
 z.vcn || z.barge_vessel_flg || z.stevedor_agent || z.berth_code;
 l_roll_no :=
 selection_of_roll_fn (z.desig_id_in_operation,
 p_date,
 p_shift,
 'N'
 );

 IF l_roll_no IS NOT NULL
 THEN
 UPDATE chlp_td_brthwse_gng_alt_rol_st
 SET employee_roll =
 SUBSTR (l_roll_no, 1, INSTR (l_roll_no, ',', 1) - 1),
 desig_id_actual =
 SUBSTR (l_roll_no, INSTR (l_roll_no, ',', 1) + 1)
 WHERE ROWID = z.rowno;
 ELSE
 DELETE FROM chlp_td_brthwse_gng_alt_rol_st
 WHERE berth_gang_allot_id = z.berth_gang_allot_id;

 DELETE FROM chlp_th_brth_wise_gng_alt_st
 WHERE berth_gang_allot_id = z.berth_gang_allot_id;
 END IF;

 l_cnt10 := l_cnt10 + 1;
 END LOOP;

 BEGIN
 SELECT b.ROWID rowno, b.desig_id_in_operation
 INTO l_rowno, l_desig_id_in_operation
 FROM chlp_th_brth_wise_gng_alt_st a,
 chlp_td_brthwse_gng_alt_rol_st b,
 chlp_mh_cargo_man_scal_dtls c
 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
 AND TRUNC (a.date_of_allotment) = p_date
 AND a.shift_id = p_shift
 AND a.manning_scale_id = c.manning_scale_id
 AND b.employee_roll = 0
 AND b.desig_id_in_operation = m.VALUE
 AND b.is_reliever = 'Y'
 AND a.vcn
 || a.barge_vessel_flg
 || a.stevedor_agent
 || a.berth_code = l_vcn_man_scale_id;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_desig_id_in_operation := 'N';
 END;

 IF l_desig_id_in_operation <> 'N'
 THEN
 l_roll_no :=
 selection_of_roll_fn (l_desig_id_in_operation,
 p_date,
 p_shift,
 'N'
 );

 IF l_roll_no IS NOT NULL
 THEN
 UPDATE chlp_td_brthwse_gng_alt_rol_st
 SET employee_roll =
 SUBSTR (l_roll_no, 1, INSTR (l_roll_no, ',', 1) - 1),
 desig_id_actual =
 SUBSTR (l_roll_no, INSTR (l_roll_no, ',', 1) + 1)
 WHERE ROWID = l_rowno;
 ELSE
 NULL;
 END IF;
 END IF;

 l_cnt10 := 0;
 END LOOP;

 COMMIT;

 FOR l IN (SELECT berth_gang_allot_id
 FROM chlp_th_brth_wise_gng_alt_st
 ORDER BY TO_NUMBER (SUBSTR (berth_gang_allot_id, 5)))
 LOOP
 key_gen_proc ('CHLP_TH_BRTH_WISE_GNG_ALTMNT', 10, '0', l_key_gen);

 INSERT INTO chlp_th_brth_wise_gng_altmnt
 SELECT l_key_gen, indent_code, type_of_indent, mode_of_operation,
 berth_code, date_of_allotment, shift_id, act_deact_flag,
 created_by, created_on, modified_by, modified_on, zone_id,
 gang_number, is_dust_allow, is_crane_allow, vcn,
 hook_point
 FROM chlp_th_brth_wise_gng_alt_st
 WHERE berth_gang_allot_id = l.berth_gang_allot_id;

 INSERT INTO chlp_td_brthwse_gng_altmnt_rol
 SELECT l_key_gen, employee_roll, desig_id_actual,
 desig_id_in_operation, act_deact_flag, created_by,
 created_on, modified_by, modified_on, is_reliever,
 work_level
 FROM chlp_td_brthwse_gng_alt_rol_st
 WHERE berth_gang_allot_id = l.berth_gang_allot_id;
 END LOOP;

 DELETE FROM chlp_td_brthwse_gng_alt_rol_st;

 DELETE FROM chlp_th_brth_wise_gng_alt_st;

 COMMIT;

 -- END LOOP;

 -- END IF;
 UPDATE system_parameters
 SET VALUE = p_shift
 WHERE description = 'LAST SHIFT FOR GANG ALLOCATION';

 COMMIT;
 END gang_allocation;

 PROCEDURE indent_wise_gang (
 p_manning_scale_id VARCHAR2,
 p_board_shore_tag VARCHAR2,
 p_no_of_gang NUMBER
 )
 IS
 l_sql1 VARCHAR2 (5000);
 l_sql2 VARCHAR2 (5000);
 BEGIN
 DELETE FROM chlp_td_agent_indent_info_st;

 FOR i IN 1 .. p_no_of_gang
 LOOP
 FOR j IN (SELECT NVL (c.min_strength, c.max_strength) min_strength,
 c.max_strength, c.formula, c.emp_strength, c.per,
 c.description, d.short_desg
 FROM chlp_mh_cargo_man_scal_dtls b,
 chlp_md_cargo_man_scal_dtls c,
 chlp_m_designation d
 WHERE b.manning_scale_id = c.manning_scale_id
 AND c.designation_id = d.designation_id
 AND b.manning_scale_id = p_manning_scale_id
 AND c.board_shore_tag = p_board_shore_tag)
 LOOP
 l_sql1 := l_sql1 || j.short_desg || ',';

 IF NVL (j.formula, 'N') = 'N'
 THEN
 l_sql2 :=
 l_sql2
 || ''''
 || j.min_strength
 || '-'
 || j.max_strength
 || ''''
 || ',';
 ELSE
 IF j.formula = 'Y' AND MOD (i, j.per) = 1
 AND j.description = 'G'
 THEN
 l_sql2 :=
 l_sql2 || '''' || j.emp_strength || '-R' || '''' || ',';
 ELSIF j.formula = 'Y'
 AND MOD (i, j.per) <> 1
 AND j.description = 'G'
 THEN
 l_sql2 := l_sql2 || '''' || 0 || '-R' || '''' || ',';
 ELSIF j.formula = 'Y' AND i = 1 AND j.description = 'I'
 THEN
 l_sql2 :=
 l_sql2 || '''' || j.emp_strength || '-R' || '''' || ',';
 ELSIF j.formula = 'Y' AND i <> 1 AND j.description = 'I'
 THEN
 l_sql2 := l_sql2 || '''' || 0 || '-R' || '''' || ',';
 END IF;
 END IF;
 END LOOP;

 l_sql1 := '(' || l_sql1 || 'GANG_NUMBER' || ')';
 l_sql2 := '(' || l_sql2 || i || ')';

 EXECUTE IMMEDIATE 'INSERT INTO CHLP_TD_AGENT_INDENT_INFO_ST'
 || l_sql1
 || 'VALUES'
 || l_sql2;

 l_sql1 := NULL;
 l_sql2 := NULL;
 END LOOP;

 COMMIT;
 END indent_wise_gang;

 FUNCTION chlp_indent_wise_gang_zoneb (
 p_mode_of_op IN VARCHAR2,
 p_type_of_op IN VARCHAR2,
 p_qty IN NUMBER
 )
 RETURN NUMBER
 IS
 l_man_power NUMBER;
 BEGIN
 SELECT man_power
 INTO l_man_power
 FROM chlp_manscale_for_zoneb
 WHERE operation_id = p_mode_of_op
 AND TYPE = p_type_of_op
 AND p_qty BETWEEN from_qty AND to_qty;

 RETURN l_man_power;
 END chlp_indent_wise_gang_zoneb;

 FUNCTION chlp_brake_comma_sep_value_fn (p_qry_str VARCHAR2)
 RETURN chlp_return_holder_tab
 AS
 l_chlp_return_holder_tab chlp_return_holder_tab
 := chlp_return_holder_tab
 ();
 l_qry_str VARCHAR2 (500);
 BEGIN
 l_qry_str := p_qry_str;

 WHILE (INSTR (l_qry_str, ',', 1) > 0)
 LOOP
 l_chlp_return_holder_tab.EXTEND ();
 l_chlp_return_holder_tab (l_chlp_return_holder_tab.LAST) :=
 chlp_return_holder (SUBSTR (l_qry_str,
 INSTR (l_qry_str, '(', 1) + 1,
 (INSTR (l_qry_str, ')', 1)
 )
 - (INSTR (l_qry_str, '(', 1) + 1)
 ),
 SUBSTR (l_qry_str,
 1,
 INSTR (l_qry_str, '(', 1) - 1
 )
 );
 l_qry_str := SUBSTR (l_qry_str, INSTR (l_qry_str, ',', 1) + 1);
 END LOOP;

 l_chlp_return_holder_tab.EXTEND ();
 l_chlp_return_holder_tab (l_chlp_return_holder_tab.LAST) :=
 chlp_return_holder (SUBSTR (l_qry_str,
 INSTR (l_qry_str, '(', 1) + 1,
 (INSTR (l_qry_str, ')', 1)
 )
 - (INSTR (l_qry_str, '(', 1) + 1)
 ),
 SUBSTR (l_qry_str,
 1,
 INSTR (l_qry_str, '(', 1) - 1
 )
 );
 RETURN l_chlp_return_holder_tab;
 END;

 FUNCTION reliever_flag (
 p_vcn VARCHAR2,
 p_barge_vessel_flg VARCHAR2,
 p_stevedor_agent VARCHAR2,
 p_shift NUMBER,
 p_date DATE,
 p_position_cd VARCHAR2
 )
 RETURN CHAR
 IS
 l_flag CHAR (1);
 BEGIN
 SELECT a.reliever
 INTO l_flag
 FROM (SELECT NVL (is_reliever, 'N') reliever
 FROM chlp_th_agent_indent_info
 WHERE vcn = p_vcn
 AND stevedor_agent = p_stevedor_agent
 AND working_shift = p_shift
 AND TRUNC (actual_date_of_work) = p_date
 AND NVL (barge_vessel_flg, 'N') = p_barge_vessel_flg
 AND NVL (position_cd, 'XXX/1') =
 NVL (p_position_cd, 'XXX/1')
 ORDER BY NVL (is_reliever, 'N') DESC) a
 WHERE ROWNUM = 1;

 RETURN l_flag;
 END reliever_flag;

 FUNCTION cnt_of_indent_vcn (
 p_vcn VARCHAR2,
 p_barge_vessel_flg VARCHAR2,
 p_stevedor_agent VARCHAR2,
 p_shift NUMBER,
 p_date DATE,
 p_position_cd VARCHAR2
 )
 RETURN NUMBER
 IS
 l_cnt NUMBER;
 BEGIN
 SELECT COUNT (indent_code)
 INTO l_cnt
 FROM chlp_th_agent_indent_info
 WHERE vcn = p_vcn
 AND stevedor_agent = p_stevedor_agent
 AND working_shift = p_shift
 AND TRUNC (actual_date_of_work) = p_date
 AND type_of_indent = 'N'
 AND NVL (barge_vessel_flg, 'N') = p_barge_vessel_flg
 AND NVL (position_cd, 'XXX/1') = NVL (p_position_cd, 'XXX/1');

 RETURN l_cnt;
 END;
END EPISVOC.chlp_gang_creation_incent_pg; 
/

