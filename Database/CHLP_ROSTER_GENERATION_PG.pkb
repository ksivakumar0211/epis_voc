CREATE OR REPLACE PACKAGE BODY "CHLP_ROSTER_GENERATION_PG"
IS
 PROCEDURE yearly_shift_roster_generation (
 p_curr_year NUMBER,
 p_date DATE,
 p_userid VARCHAR2,
 p_shift CHAR DEFAULT NULL ,
 p_emp_roll VARCHAR2 DEFAULT NULL
 )
 AS
 --PROCEDURE Yearly_Shift_Roster_Generation(p_curr_year number,p_userid varchar2) AS
 -------------------------------------------------------------
 /*
 -- PURPOSE := Yearly Shift Roster Generation for all
 -- employee active in employee master
 -- IN := NULL
 -- OUT := NULL
 -- ACTION := Call from a schedule process and generate chlp_m_yrly_shift_roster_dtls
 -- Table.
 --
 */

 /************************
---------REMARKS ---- CREATED BY AND MODIFIED IS NOT DONE IT IS FIXED VALUE NOW , NEED TO BE CHANGE----------
*************************/
 -------------------------------------------------------------
 nxt_yr_dt DATE;
 cur_sft CHAR (1);
 v_emp_roll VARCHAR2 (10);
 retire_dt DATE;
 no_of_day NUMBER;
 dow_rel_dt VARCHAR2 (15);
 dow_curr_dt VARCHAR2 (15);
 st_emp_roll VARCHAR2 (50);
 mst_emp_roll VARCHAR2 (50);
 l_emp_str VARCHAR2 (4000);
 v_chlp_dept_id VARCHAR2 (50);
 l_date DATE;
 num_of_day DATE;
 v_cnt NUMBER;
 BEGIN
 IF p_emp_roll IS NULL
 THEN
 SELECT COUNT ( * )
 INTO v_cnt
 FROM chlp_m_yrly_shift_roster_dtls
 WHERE TRUNC (current_shift_date) = TRUNC (p_date);
 ELSE
 SELECT COUNT ( * )
 INTO v_cnt
 FROM chlp_m_yrly_shift_roster_dtls
 WHERE TRUNC (current_shift_date) = TRUNC (p_date)
 AND employee_roll = p_emp_roll;
 END IF;

 IF v_cnt > 0
 THEN
 raise_application_error (
 -20001,
 'yearly shift roster data for day is present'
 );
 END IF;


 IF p_date <= TO_DATE ('14-aug-' || p_curr_year, 'dd-mon-rrrr')
 THEN
 SELECT (TO_DATE ('16-aug-' || p_curr_year, 'dd-mon-rrrr') - p_date)
 - 1
 INTO no_of_day
 FROM DUAL;
 ELSE
 SELECT (TO_DATE ('16-aug-' || (p_curr_year + 1), 'dd-mon-rrrr')
 - p_date)
 - 1
 INTO no_of_day
 FROM DUAL;
 END IF;

 FOR j
 IN (SELECT e.employee_roll,
 CASE
 WHEN p_shift IS NULL THEN s.ref_roll_no
 ELSE p_shift
 END
 shift_id,
 f.day_of_the_week
 FROM chlp_off_batch_list s,
 chlp_m_employee e,
 chlp_m_yearly_weekly_off_dtls f
 WHERE e.roll_no = s.roll_no
 AND e.employee_roll = f.employee_roll(+)
 AND chlp_desg_for_process_fn (e.designation_id) = 'Y'
 AND e.employee_roll = NVL (p_emp_roll, e.employee_roll)
 AND e.act_deact_flag NOT IN ('R', 'Y'))
 LOOP
 v_emp_roll := j.employee_roll;
 cur_sft := j.shift_id;
 dow_rel_dt := day_change (j.day_of_the_week);

 IF j.shift_id IS NULL
 THEN
 raise_application_error (-20001,
 'Off Batch List is Not Modified');
 END IF;

 -----------------loop for 1 year rotation--------------------------------------------------------------------------
 FOR i IN 0 .. no_of_day
 LOOP
 nxt_yr_dt := p_date + i;

 dow_curr_dt := TRIM (UPPER (TO_CHAR (nxt_yr_dt, 'DAY')));


 IF i = 0
 THEN
 cur_sft := j.shift_id;
 ELSE
 cur_sft := rotation (dow_curr_dt, dow_rel_dt, cur_sft);
 END IF;



 INSERT INTO chlp_m_yrly_shift_roster_dtls
 VALUES (
 v_emp_roll,
 nxt_yr_dt,
 cur_sft,
 NVL (
 (SELECT DECODE (
 UPPER(TRIM( (TO_CHAR (nxt_yr_dt,
 'DAY')))),
 UPPER (day_of_the_week),
 'Y',
 'N'
 )
 FROM chlp_m_yearly_weekly_off_dtls w
 WHERE w.employee_roll = v_emp_roll),
 'N'
 ),
 'N',
 p_userid,
 SYSDATE,
 NULL,
 NULL
 );
 END LOOP;
 /* <<retirement>>
 NULL;*/
 END LOOP;

 IF p_emp_roll IS NULL
 THEN
 UPDATE chlp_off_batch_list
 SET ref_roll_no = NULL;
 END IF;
 END yearly_shift_roster_generation;

 ---------------
 FUNCTION rotation (dow_curr_dt IN VARCHAR2,
 dow_rel_dt IN VARCHAR2,
 sft IN CHAR)
 RETURN CHAR
 IS
 -------------------------------------------------------------
 -- PURPOSE := Return the next shift for the next week
 -- Here Rotation of shift is II > I > III > II in this manner
 -- IN := 1) 'dow' stands for 'DAY OF THE WEEK'
 -- 2) 'sft' stands for 'SHIFT'
 -- OUT/RETURN := shift id as character data
 -- ACTION := Find next or running shift
 -- MODIFIED VERSION
 -------------------------------------------------------------
 nxt_sft CHAR (1);
 curr_sft NUMBER;
 BEGIN
 -- Setting actual Shift for the first week;
 curr_sft := TO_NUMBER (sft);

 IF dow_curr_dt = dow_rel_dt
 THEN
 CASE
 WHEN curr_sft = 1
 THEN
 nxt_sft := '3';
 WHEN curr_sft = 2
 THEN
 nxt_sft := '1';
 WHEN curr_sft = 3
 THEN
 nxt_sft := '2';
 END CASE;
 ELSE
 nxt_sft := sft;
 END IF;

 RETURN nxt_sft;
 END rotation;

 PROCEDURE nxt_day_priority_roster (
 p_sft_id chlp_m_shift.shift_id%TYPE,
 p_date DATE,
 /*p_designation_id chlp_m_designation.designation_id%type,*/
 p_department_id chlp_m_department.department_id%TYPE,
 p_zone_id tc_sa_m_zone.zone_id%TYPE,
 p_created_by_id VARCHAR2
 )
 AS
 /*
 -- PURPOSE := Next day Priority Roster Generation
 -- Related Function used
 -- 1) Weekly_off
 -- 2) No_Of_day_worked
 -- 3) Get_job_ToDay_or_not
 -- 4) is_on_leave
 -- 5) is_long_leave

 -- IN := p_sft_id
 -- OUT := NULL
 -- ACTION := Call from a schedule process and generate chlp_m_yrly_shift_roster_dtls
 -- Table.
 --
 */
 v_process NUMBER;
 v_att_cnt NUMBER; -- ATTENDANCE COUNTER
 v_w_off_cnt NUMBER; -- WEEKLY OFF COUNTER
 v_no_off_day_cnt NUMBER; -- NO_OFF_DAYS_WORKED
 v_current_day_job_cnt CHAR (1);
 v_is_leave CHAR (1) := 'N';
 v_is_long_leave CHAR (1) := 'N';
 v_cnt NUMBER;
 v_employee_roll VARCHAR2 (50);

 TYPE chlp_next_day_priority_obj
 IS
 TABLE OF chlp_t_next_day_priority_st%ROWTYPE;

 chlp_next_day_priority_tab chlp_next_day_priority_obj;

 CURSOR c_designation (
 a_department_id chlp_m_department.department_id%TYPE
 )
 IS
 SELECT DISTINCT ds.designation_id, ds.designation_name
 FROM chlp_m_employee e,
 chlp_m_department dp,
 chlp_m_designation ds
 WHERE e.designation_id = ds.designation_id
 AND chlp_desg_for_process_fn (ds.designation_id) = 'Y'
 AND e.department_id = dp.department_id
 AND e.department_id = a_department_id;

 CURSOR c_employee (
 a_designation_id chlp_m_designation.designation_id%TYPE,
 a_sft_id chlp_m_shift.shift_id%TYPE
 )
 IS
 SELECT yr.employee_roll,
 ds.designation_id,
 ds.designation_name,
 yr.shift_id,
 e.roll_no,
 no_of_day_worked (yr.employee_roll, p_date - 1)
 no_of_day_worked,
 CASE
 WHEN e.record_status IN ('P')
 AND TRUNC (e.modified_on) < TRUNC (p_date)
 THEN
 'Y'
 ELSE
 'N'
 END
 status
 FROM chlp_m_yrly_shift_roster_dtls yr,
 chlp_m_employee e,
 chlp_m_department d,
 chlp_m_designation ds
 WHERE yr.employee_roll = e.employee_roll
 AND e.act_deact_flag IN ('N', 'S')
 --and yr.is_weekly_off_day='N'
 AND e.designation_id = a_designation_id
 AND e.designation_id = ds.designation_id
 AND e.department_id = d.department_id
 -- and d.department_id=p_department_id------- chlp
 AND TRUNC (yr.current_shift_date) = p_date
 AND yr.shift_id = a_sft_id
 ORDER BY ds.designation_id;
 BEGIN
 SELECT COUNT ( * )
 INTO v_process
 FROM chlp_t_next_day_priority_dtls
 WHERE TRUNC (roll_call_date) = TRUNC (p_date)
 AND shift_id = p_sft_id;

 IF v_process > 0
 THEN
 raise_application_error (
 -20001,
 'Next Day Shift Data For ' || p_sft_id || ' Is Present'
 );
 END IF;

 weekof_priority_gen (p_date);



 BEGIN
 SELECT COUNT ( * )
 INTO v_cnt
 FROM chlp_m_employee a
 WHERE a.record_status IN ('I', 'U')
 AND TRUNC (a.modified_on) = TRUNC (p_date - 1);
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 v_cnt := 0;
 END;

 IF v_cnt > 0
 THEN
 chlp_yrly_roster_up_for_promo (p_date);
 END IF;

 chlp_next_day_priority_tab := chlp_next_day_priority_obj ();

 FOR i IN c_designation (p_department_id)
 LOOP
 FOR j IN c_employee (i.designation_id, p_sft_id)
 LOOP
 chlp_next_day_priority_tab.EXTEND ();

 IF TO_CHAR (p_date, 'DD-MON') = '16-AUG'
 THEN
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).employee_roll :=
 j.employee_roll;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).status :=
 j.status;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).roll_no :=
 j.roll_no;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).no_of_day_worked :=
 0;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).shift_id :=
 j.shift_id;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).priority_type :=
 2;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).designation_id :=
 i.designation_id;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).attn :=
 0;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).priority :=
 priority_sl_no (j.roll_no, 2, p_date - 1);
 ELSE
 IF weekly_off (j.employee_roll, p_date - 1) = 'Y'
 THEN
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).employee_roll :=
 j.employee_roll;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).status :=
 j.status;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).roll_no :=
 j.roll_no;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).no_of_day_worked :=
 CASE
 WHEN j.status = 'N' THEN j.no_of_day_worked
 ELSE 0
 END;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).shift_id :=
 j.shift_id;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).priority_type :=
 3;
 /* priority_after_closing (j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id
 );*/
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).designation_id :=
 i.designation_id;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).attn :=
 CASE
 WHEN j.status = 'N'
 THEN
 no_of_attn (j.employee_roll, p_date - 1)
 ELSE
 0
 END;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).priority :=
 CASE
 WHEN j.status = 'N'
 THEN
 priority_sl_no (
 j.roll_no,
 CASE
 WHEN priority_after_closing (
 j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id
 ) IN
 (1, 4)
 THEN
 1
 ELSE
 2
 END,
 p_date - 1
 )
 ELSE
 0
 END;
 ELSE
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).employee_roll :=
 j.employee_roll;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).status :=
 j.status;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).roll_no :=
 j.roll_no;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).no_of_day_worked :=
 CASE
 WHEN j.status = 'N'
 THEN
 CASE
 WHEN priority_after_closing (j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id) IN
 (1, 4)
 THEN
 j.no_of_day_worked
 ELSE
 j.no_of_day_worked + 1
 END
 ELSE
 0
 END;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).shift_id :=
 j.shift_id;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).priority_type :=
 CASE
 WHEN j.status = 'N'
 THEN
 CASE
 WHEN priority_after_closing (j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id) IN
 (4, 5)
 THEN
 2
 ELSE
 priority_after_closing (j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id)
 END
 ELSE
 0
 END;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).designation_id :=
 i.designation_id;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).attn :=
 CASE
 WHEN j.status = 'N'
 THEN
 CASE
 WHEN priority_after_closing (j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id) =
 1
 THEN
 no_of_attn (j.employee_roll, p_date - 1) + 1
 WHEN priority_after_closing (j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id) =
 4
 THEN
 no_of_attn (j.employee_roll, p_date - 1)
 ELSE
 0
 END
 ELSE
 0
 END;
 chlp_next_day_priority_tab (
 chlp_next_day_priority_tab.LAST
 ).priority :=
 CASE
 WHEN j.status = 'N'
 THEN
 priority_sl_no (
 j.roll_no,
 CASE
 WHEN priority_after_closing (
 j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id
 ) IN
 (4, 5)
 THEN
 2
 ELSE
 priority_after_closing (j.employee_roll,
 p_date - 1,
 j.shift_id,
 i.designation_id)
 END,
 p_date - 1
 )
 ELSE
 0
 END;
 END IF;
 END IF;
 END LOOP;
 END LOOP;

 FORALL i
 IN chlp_next_day_priority_tab.FIRST .. chlp_next_day_priority_tab.LAST
 INSERT INTO chlp_t_next_day_priority_st
 VALUES chlp_next_day_priority_tab (i);



 FOR i
 IN (SELECT b.no_of_day_worked,
 b.priority_type,
 b.attn,
 b.priority,
 a.roll_no,
 COUNT (a.roll_no)
 OVER (PARTITION BY a.ref_roll_no ORDER BY a.roll_no)
 cnt
 FROM chlp_off_batch_list a, chlp_t_next_day_priority_st b
 WHERE a.roll_no IN (SELECT roll_no
 FROM chlp_t_next_day_priority_st
 WHERE status = 'Y')
 AND a.ref_roll_no = b.roll_no)
 LOOP
 UPDATE chlp_t_next_day_priority_st
 SET no_of_day_worked = i.no_of_day_worked,
 priority_type = i.priority_type,
 attn = i.attn,
 priority =
 CASE
 WHEN priority_sl_no (i.roll_no,
 i.priority_type,
 p_date - 1) = 0
 THEN
 TO_NUMBER (i.priority || '.' || i.cnt)
 ELSE
 priority_sl_no (i.roll_no,
 i.priority_type,
 p_date - 1)
 END
 WHERE roll_no = i.roll_no
 RETURNING employee_roll INTO v_employee_roll;

 UPDATE chlp_m_employee
 SET record_status = NULL
 WHERE employee_roll = v_employee_roll;

 UPDATE chlp_off_batch_list
 SET ref_roll_no = NULL
 WHERE roll_no = i.roll_no;
 END LOOP;

 INSERT INTO chlp_t_next_day_priority_dtls
 SELECT a.employee_roll,
 a.designation_id,
 SYSDATE,
 p_date,
 a.shift_id,
 a.no_of_day_worked,
 ROW_NUMBER ()
 OVER (PARTITION BY a.designation_id
 ORDER BY a.no_of_day_worked,
 a.attn DESC,
 a.priority_type,
 a.priority)
 sl,
 a.priority_type,
 p_zone_id,
 'N',
 p_created_by_id,
 SYSDATE,
 NULL,
 NULL,
 a.attn,
 a.roll_no
 FROM chlp_t_next_day_priority_st a
 ORDER BY a.no_of_day_worked,
 a.attn DESC,
 a.priority_type,
 a.priority;

 DELETE FROM chlp_t_next_day_priority_st;

 COMMIT;
 /*exception
 when others then
 rollback;*/
 END nxt_day_priority_roster;

 FUNCTION weekly_off (p_emp_roll VARCHAR2, p_off_date DATE)
 /*
 THIS FUNCTION IS USED TO FIND THE WEEKLY OFF FOR A EMPLOYEE
 */
 RETURN CHAR
 AS
 v_w_off_cnt NUMBER; -- WEEKLY OFF COUNTER
 BEGIN
 SELECT COUNT ( * )
 INTO v_w_off_cnt
 FROM chlp_m_yearly_weekly_off_dtls wf
 WHERE wf.employee_roll = p_emp_roll
 AND UPPER (wf.day_of_the_week) =
 UPPER (TRIM (TO_CHAR (p_off_date, 'DAY')));

 IF v_w_off_cnt > 0
 THEN
 RETURN 'Y';
 ELSE
 RETURN 'N';
 END IF;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 RETURN 'N';
 END weekly_off;


 FUNCTION got_job_today_or_not (p_emp_roll VARCHAR2, adt_dt DATE)
 RETURN CHAR
 AS
 v_current_day_job_cnt CHAR (1) := 'N';
 --l_present NUMBER;
 BEGIN
 /* BEGIN
 SELECT COUNT ( * )
 INTO l_present
 FROM chlp_lastday_get_job_temp
 WHERE employee_roll = p_emp_roll AND day_last = adt_dt;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_present := 0;
 END;*/

 /* IF l_present > 0
 THEN
 v_current_day_job_cnt := 'Y';
 ELSE*/
 BEGIN
 SELECT DECODE (COUNT ( * ), 0, 'N', 'Y')
 INTO v_current_day_job_cnt
 FROM chlp_t_emp_attendance_dtls d,
 chlp_th_brth_wise_gng_altmnt a,
 chlp_td_brthwse_gng_altmnt_rol r
 WHERE d.employee_roll = r.employee_roll
 AND TRUNC (d.attendance_date) = TRUNC (a.date_of_allotment)
 AND a.berth_gang_allot_id = r.berth_gang_allot_id
 AND r.employee_roll = p_emp_roll
 AND TRUNC (d.attendance_date) = TRUNC (adt_dt);
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 NULL;
 END;

 -- END IF;
 RETURN v_current_day_job_cnt;
 END got_job_today_or_not;

 -------------------------Self Described Function-------------------
 FUNCTION is_on_leave (p_emp_roll VARCHAR2, p_date DATE)
 RETURN CHAR
 AS
 v_on_leave CHAR (1) := 'N';
 BEGIN
 SELECT DECODE (COUNT ( * ), 0, 'N', 'Y')
 INTO v_on_leave
 FROM chlp_t_employee_leave_dtls a
 WHERE a.employee_roll = p_emp_roll
 AND TRUNC (p_date) BETWEEN a.leave_from_date
 AND a.leave_to_date;

 RETURN v_on_leave;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 RETURN v_on_leave;
 END is_on_leave;

 --------------------------- Casual_Leave--------------------
 FUNCTION is_on_casual_leave (p_emp_roll VARCHAR2, p_date DATE)
 RETURN CHAR
 AS
 v_on_leave CHAR (1) := 'Y';
 BEGIN
 SELECT DECODE (COUNT ( * ), 0, 'Y', 'N')
 INTO v_on_leave
 FROM chlp_t_emp_attendance_dtls a
 WHERE a.employee_roll = p_emp_roll
 AND TRUNC (a.attendance_date) = TRUNC (p_date);

 RETURN v_on_leave;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 RETURN v_on_leave;
 END is_on_casual_leave;

 -------------------------Self Described Function-------------------
 FUNCTION is_long_leave (p_emp_roll VARCHAR2,
 p_zone_id VARCHAR2,
 p_date DATE)
 RETURN CHAR
 AS
 v_long_leave CHAR (1) := 'N';
 v_long_leave_id VARCHAR2 (20);
 v_no_of_days_leave NUMBER;
 v_leave_frm_dt DATE;
 v_show_cause_id VARCHAR2 (20);
 l_cnt NUMBER;
 l_cnt1 NUMBER;
 BEGIN
 SELECT COUNT ( * )
 INTO l_cnt
 FROM chlp_t_emp_attendance_dtls a
 WHERE a.employee_roll = p_emp_roll;

 IF l_cnt > 0
 THEN
 SELECT TRUNC (p_date - MAX (a.attendance_date))
 INTO v_no_of_days_leave
 FROM chlp_t_emp_attendance_dtls a
 WHERE a.employee_roll = p_emp_roll;

 IF v_no_of_days_leave >= 10
 THEN
 SELECT MAX (a.attendance_date) + 1
 INTO v_leave_frm_dt
 FROM chlp_t_emp_attendance_dtls a
 WHERE a.employee_roll = p_emp_roll;

 SELECT COUNT ( * )
 INTO l_cnt1
 FROM chlp_t_emp_long_absent_dtls
 WHERE employee_roll = p_emp_roll
 AND absent_from_date = v_leave_frm_dt;

 IF l_cnt1 = 0
 THEN
 SELECT 'LSP/'
 || DECODE (
 MAX (SUBSTR (long_absent_id, 7, 4)),
 NULL,
 1,
 LPAD (MAX (SUBSTR (long_absent_id, 10)) + 1,
 7,
 '0')
 )
 INTO v_long_leave_id
 FROM chlp_t_emp_long_absent_dtls;

 INSERT INTO chlp_t_emp_long_absent_dtls (long_absent_id,
 employee_roll,
 absent_from_date,
 absent_to_date,
 is_action_taken,
 act_deact_flag,
 created_by,
 created_on,
 modified_by,
 modified_on)
 VALUES (v_long_leave_id,
 p_emp_roll,
 v_leave_frm_dt,
 NULL,
 'N',
 'N',
 'A0001',
 SYSDATE,
 NULL,
 NULL);

 --- creation of show cause id
 v_show_cause_id := show_cause_id_creation;

 INSERT INTO chlp_t_lng_showcus_n_punish
 VALUES (v_show_cause_id,
 v_long_leave_id,
 NULL,
 NULL,
 NULL,
 'N',
 'A0001',
 SYSDATE,
 NULL,
 NULL,
 p_zone_id);
 END IF;

 v_long_leave := 'Y';
 END IF;
 END IF;

 RETURN v_long_leave;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 RETURN v_long_leave;
 END is_long_leave;

 FUNCTION show_cause_id_creation
 RETURN VARCHAR2
 AS
 v_current_year NUMBER;
 v_cnt NUMBER;
 v_llsp_id VARCHAR2 (20); --internal Show Cause ID;
 BEGIN
 v_current_year := TO_NUMBER (TO_CHAR (SYSDATE, 'yyyy'));

 SELECT COUNT ( * )
 INTO v_cnt
 FROM chlp_t_lng_showcus_n_punish
 WHERE SUBSTR (showcause_id, 5, 4) = TO_CHAR (SYSDATE, 'YYYY');

 IF v_cnt = 0
 THEN
 v_llsp_id := 'LSP/' || v_current_year || '/0000001';
 ELSE
 SELECT 'LSP/'
 || v_current_year
 || '/'
 || LPAD (MAX (SUBSTR (showcause_id, 10)) + 1, 7, '0')
 INTO v_llsp_id
 FROM chlp_t_lng_showcus_n_punish
 WHERE SUBSTR (showcause_id, 5, 4) = TO_CHAR (SYSDATE, 'YYYY');
 END IF;

 RETURN v_llsp_id;
 EXCEPTION
 WHEN OTHERS
 THEN
 RETURN NULL;
 END show_cause_id_creation;

 FUNCTION day_change (p_day VARCHAR2)
 RETURN VARCHAR2
 IS
 BEGIN
 IF p_day = 'MONDAY'
 THEN
 RETURN 'TUESDAY';
 ELSIF p_day = 'TUESDAY'
 THEN
 RETURN 'WEDNESDAY';
 ELSIF p_day = 'WEDNESDAY'
 THEN
 RETURN 'THURSDAY';
 ELSIF p_day = 'THURSDAY'
 THEN
 RETURN 'FRIDAY';
 ELSIF p_day = 'FRIDAY'
 THEN
 RETURN 'SATURDAY';
 ELSIF p_day = 'SATURDAY'
 THEN
 RETURN 'SUNDAY';
 ELSIF p_day = 'SUNDAY'
 THEN
 RETURN 'MONDAY';
 ELSE
 RETURN NULL;
 END IF;
 END day_change;

 ------------------------------Long Leave
 FUNCTION no_of_day_worked (p_employee_roll VARCHAR2, p_date DATE)
 RETURN NUMBER
 IS
 l_no_of_working_days NUMBER;
 BEGIN
 BEGIN
 SELECT no_of_working_days
 INTO l_no_of_working_days
 FROM chlp_t_next_day_priority_dtls
 WHERE TRUNC (roll_call_date) = p_date
 AND employee_roll = p_employee_roll;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_no_of_working_days := 0;
 END;

 RETURN NVL (l_no_of_working_days, 0);
 END;

 FUNCTION priority_sl_no (p_roll_no VARCHAR2,
 p_priority_status NUMBER,
 p_date DATE)
 RETURN NUMBER
 IS
 l_priority NUMBER;
 l_week VARCHAR2 (15);
 BEGIN
 IF p_priority_status = 2
 THEN
 SELECT week, serial_priority
 INTO l_week, l_priority
 FROM chlp_off_batch_list
 WHERE roll_no = p_roll_no;

 l_priority :=
 TO_NUMBER (
 week_vs_number_tab (l_week) || LPAD (l_priority, 3, 0)
 );
 ELSE
 BEGIN
 SELECT priority_srl
 INTO l_priority
 FROM chlp_t_next_day_priority_dtls
 WHERE TRUNC (roll_call_date) = p_date AND roll_no = p_roll_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_priority := 0;
 END;
 END IF;

 RETURN NVL (l_priority, 0);
 END;

 FUNCTION no_of_attn (p_employee_roll VARCHAR2, p_date DATE)
 RETURN NUMBER
 IS
 l_attn NUMBER;
 BEGIN
 BEGIN
 SELECT attn
 INTO l_attn
 FROM chlp_t_next_day_priority_dtls
 WHERE TRUNC (roll_call_date) = p_date
 AND employee_roll = p_employee_roll;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_attn := 0;
 END;

 RETURN NVL (l_attn, 0);
 END;

 FUNCTION priority_after_closing (p_employee_roll VARCHAR2,
 p_date DATE,
 p_shift NUMBER,
 p_designation_id VARCHAR2)
 RETURN NUMBER
 IS
 l_employee_roll VARCHAR2 (50);
 l_return NUMBER;
 l_man_close_flg VARCHAR2 (1) := 'N';
 BEGIN
 BEGIN
 SELECT roll_no, 'Y'
 INTO l_employee_roll, l_man_close_flg
 FROM chlp_man_emp_closing
 WHERE designation_id = p_designation_id
 AND shift = p_shift
 AND TRUNC (colse_date) = TO_DATE (p_date, 'dd/mm/rrrr');
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 FOR i
 IN (SELECT b.desig_id_in_operation designation_id,
 NVL (a.cnt_for_apply, 0) cnt_for_apply,
 b.cnt_for_demand
 FROM ( SELECT b.desig_id_in_operation,
 COUNT (b.employee_roll) cnt_for_apply
 FROM chlp_th_brth_wise_gng_altmnt a,
 chlp_td_brthwse_gng_altmnt_rol b
 WHERE a.berth_gang_allot_id =
 b.berth_gang_allot_id
 AND TO_DATE (a.date_of_allotment,
 'dd/mm/yyyy') =
 TO_DATE (p_date, 'dd/mm/yyyy')
 AND a.shift_id = p_shift
 AND b.desig_id_actual =
 b.desig_id_in_operation
 GROUP BY b.desig_id_in_operation) a,
 ( SELECT b.desig_id_in_operation,
 COUNT (b.employee_roll) cnt_for_demand
 FROM chlp_th_brth_wise_gng_altmnt a,
 chlp_td_brthwse_gng_altmnt_rol b
 WHERE a.berth_gang_allot_id =
 b.berth_gang_allot_id
 AND TO_DATE (a.date_of_allotment,
 'dd/mm/yyyy') =
 TO_DATE (p_date, 'dd/mm/yyyy')
 AND a.shift_id = p_shift
 GROUP BY b.desig_id_in_operation) b
 WHERE a.desig_id_in_operation(+) = b.desig_id_in_operation
 AND b.desig_id_in_operation = p_designation_id)
 LOOP
 IF i.cnt_for_demand > i.cnt_for_apply
 THEN
 SELECT SUBSTR (
 MAX (TO_NUMBER (priority_srl || a.roll_no)),
 LENGTH (MAX (priority_srl)) + 1
 )
 roll
 INTO l_employee_roll
 FROM chlp_t_next_day_priority_dtls a,
 chlp_m_employee b,
 (SELECT *
 FROM chlp_m_yrly_shift_roster_dtls
 WHERE TRUNC (current_shift_date) = p_date
 AND shift_id = p_shift) c,
 chlp_m_designation d
 WHERE b.employee_roll = a.employee_roll
 AND c.employee_roll = a.employee_roll
 AND c.is_weekly_off_day = 'N'
 AND TRUNC (a.roll_call_date) = p_date
 AND a.shift_id = p_shift
 AND b.designation_id = i.designation_id
 AND b.designation_id = d.designation_id
 GROUP BY d.designation_name, d.short_desg;
 ELSE
 SELECT SUBSTR (
 MAX (TO_NUMBER (c.priority_srl || d.roll_no)),
 LENGTH (MAX (c.priority_srl)) + 1
 )
 roll
 INTO l_employee_roll
 FROM chlp_th_brth_wise_gng_altmnt a,
 chlp_td_brthwse_gng_altmnt_rol b,
 chlp_t_next_day_priority_dtls c,
 chlp_m_employee d,
 chlp_m_designation e
 WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
 AND b.employee_roll = d.employee_roll
 AND TRUNC (a.date_of_allotment) =
 TRUNC (c.roll_call_date)
 AND a.shift_id = c.shift_id
 AND b.employee_roll = c.employee_roll
 AND b.desig_id_actual = e.designation_id
 AND b.desig_id_actual = i.designation_id
 AND TRUNC (a.date_of_allotment) = p_date
 AND a.shift_id = p_shift
 GROUP BY e.designation_name, e.short_desg;
 END IF;
 END LOOP;
 END;

 BEGIN
 SELECT 1
 INTO l_return
 FROM chlp_t_next_day_priority_dtls
 WHERE priority_srl >
 (SELECT priority_srl
 FROM chlp_t_next_day_priority_dtls
 WHERE roll_no = l_employee_roll
 AND shift_id = p_shift
 AND TRUNC (roll_call_date) =
 TO_DATE (p_date, 'dd/mm/rrrr'))
 AND TRUNC (roll_call_date) = TO_DATE (p_date, 'dd/mm/rrrr')
 AND shift_id = p_shift
 AND designation_id = p_designation_id
 AND employee_roll = p_employee_roll;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_return := 2;
 END;

 RETURN NVL (
 CASE
 WHEN l_man_close_flg = 'Y' THEN l_return + 3
 ELSE l_return
 END,
 CASE WHEN l_man_close_flg = 'Y' THEN 5 ELSE 2 END
 );
 END;

 PROCEDURE weekof_priority_gen (p_date DATE)
 IS
 BEGIN
 FOR i IN 0 .. 6
 LOOP
 week_vs_number_tab (TRIM (TO_CHAR (p_date + i, 'DAY'))) := i + 1;
 END LOOP;
 END;


 PROCEDURE chlp_yrly_roster_up_for_promo (p_date DATE)
 IS
 l_shift_id NUMBER;
 l_roll_no NUMBER;
 l_ref_roll_no NUMBER;
 BEGIN
 FOR i
 IN (SELECT a.roll_no,
 a.employee_roll,
 a.modified_on,
 a.designation_id
 FROM chlp_m_employee a
 WHERE a.record_status IN ('I', 'U')
 AND TRUNC (a.modified_on) = TRUNC (p_date - 1))
 LOOP
 BEGIN
 SELECT b.roll_no, b.ref_roll_no
 INTO l_roll_no, l_ref_roll_no
 FROM chlp_off_batch_list b
 WHERE b.roll_no = i.roll_no AND b.ref_roll_no IS NOT NULL;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 raise_application_error (
 -20001,
 'Off Batch list not Updated for promoted employee'
 );
 END;

 DELETE FROM chlp_m_yrly_shift_roster_dtls
 WHERE employee_roll = i.employee_roll
 AND TRUNC (current_shift_date) > TRUNC (i.modified_on);

 DELETE FROM chlp_yrly_shift_roster_dtls_st
 WHERE employee_roll = i.employee_roll;


 BEGIN
 SELECT shift_id
 INTO l_shift_id
 FROM chlp_m_yrly_shift_roster_dtls
 WHERE employee_roll =
 (SELECT employee_roll
 FROM chlp_t_next_day_priority_dtls
 WHERE roll_no = l_ref_roll_no
 AND TRUNC (roll_call_date) =
 TRUNC (p_date - 1))
 AND TRUNC (current_shift_date) = TRUNC (p_date);
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 raise_application_error (
 -20001,
 'Ref Roll No '
 || l_ref_roll_no
 || ' Is Inactive Which Is Assign For Roll No '
 || l_roll_no
 );
 END;



 yearly_shift_roster_generation (TO_CHAR (p_date, 'rrrr'),
 TRUNC (p_date),
 'ADMIN',
 l_shift_id,
 i.employee_roll);

 UPDATE chlp_m_employee
 SET record_status = 'P'
 WHERE employee_roll = i.employee_roll;
 END LOOP;
 END;
END EPISVOC.chlp_roster_generation_pg; 
/

