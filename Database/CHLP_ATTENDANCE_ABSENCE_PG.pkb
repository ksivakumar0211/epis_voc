CREATE OR REPLACE PACKAGE BODY "CHLP_ATTENDANCE_ABSENCE_PG" is

 -- Private type declarations
 PROCEDURE TRANS_EMP_ATTEN_CMS_TO_POS_PR(
 -- This procedure will transfer the attendence data from temporary table (CHLP_EMP_ATTN_LOADING_ST) to POS attendance table
 --P_Attendance_date in CHLP_T_EMP_ATTENDANCE_DTLS.attendance_date%TYPE,
 P_Attendance_date in varchar2,
 P_zone_id in varchar2,
										 user_id in varchar2)
 --p_status out number)
										 as

 v_is_holiday char(1);
 v_is_weekly_off_day char(1);
 v_emp_roll VARCHAR2(50);
 v_shift VARCHAR2(1);
	V_SHIFT_ID VARCHAR2(50);
	v_new_employee NUMBER;
	v_shift_1_st_time NUMBER;
	v_shift_1_nd_time NUMBER;
	v_shift_2_st_time NUMBER;
	v_shift_2_nd_time NUMBER;
	v_shift_3_st_time NUMBER;
	v_shift_3_nd_time NUMBER;
	v_cnt NUMBER;
	v_chlp_dept_id VARCHAR2(50);
 V_on_leave char(1);
 -- l_err varchar2(4000);

 begin
 select value into v_shift_1_st_time from system_parameters where description = 'FIRST SHIFT START TIME';
 select value into v_shift_1_nd_time from system_parameters where description = 'FIRST SHIFT END TIME';
 select value into v_shift_2_st_time from system_parameters where description = 'SECOND SHIFT START TIME';
 select value into v_shift_2_nd_time from system_parameters where description = 'SECOND SHIFT END TIME';
 select value into v_shift_3_st_time from system_parameters where description = 'THIRD SHIFT START TIME';
 select value into v_shift_3_nd_time from system_parameters where description = 'THIRD SHIFT END TIME';
	/*for c1 in (select t.emp_roll_no,y.shift_id,
 t.rdr_no,
 t.date_of_attendance,
 min(t.time_of_attendance) time_of_attendance,
 t.cms_mode
 from CHLP_EMP_ATTN_LOADING_ST t,(select employee_roll from chlp_t_emp_attendance_dtls where
			 trunc(nvl(attendance_date,sysdate)) = to_date(P_Attendance_date,'mm/dd/yyyy'))a
			 ,CHLP_M_EMPLOYEE m,CHLP_M_YRLY_SHIFT_ROSTER_DTLS y
 where trunc(t.date_of_attendance) = to_date(P_Attendance_date,'mm/dd/yyyy')
			 and t.emp_roll_no = m.employee_roll
			 and m.employee_roll = y.employee_roll
			 and trunc(y.current_shift_date) = trunc(sysdate)
			 and chlp_desg_for_process_fn(m.designation_id) = 'Y'
			 and m.act_deact_flag = 'N'
			 and t.emp_roll_no = a.employee_roll(+)
			 and a.employee_roll is null
			 group by emp_roll_no,
 rdr_no,
 cms_mode,
 date_of_attendance,
						 y.shift_id*/
 for c1 in ( select m.employee_roll,y.shift_id,
 t.rdr_no,
 t.date_of_attendance,
 min(t.time_of_attendance) time_of_attendance,
 t.cms_mode
 from CHLP_EMP_ATTN_LOADING_ST t,(select employee_roll from chlp_t_emp_attendance_dtls where
 trunc(nvl(attendance_date,sysdate)) = to_date(P_Attendance_date,'mm/dd/yyyy'))a
 ,CHLP_M_EMPLOYEE m,CHLP_M_YRLY_SHIFT_ROSTER_DTLS y
 where trunc(t.date_of_attendance) = to_date(P_Attendance_date,'mm/dd/yyyy')
 and t.emp_roll_no = m.roll_no
 and m.employee_roll = y.employee_roll
 and trunc(y.current_shift_date) = to_date(P_Attendance_date,'mm/dd/yyyy')
 and chlp_desg_for_process_fn(m.designation_id) = 'Y'
 --and m.designation_id in ('00005000','00005001','00005002','00005003','00005004','00005005')
 and m.act_deact_flag = 'N'
 and m.employee_roll = a.employee_roll(+)
 and a.employee_roll is null
 group by m.employee_roll,
 t.rdr_no,
 t.cms_mode,
 t.date_of_attendance,
 y.shift_id
		)



	LOOP
-- finding the current attendance date as holiday or not
 select decode(count(*), 1, 'Y', 'N')
 into v_is_holiday
 from CHLP_M_YEARLY_HOLIDAY_LIST h
 where h.holiday_date = c1.date_of_attendance;

 -- finding the current attendance date as is the employees weekly off day or not
 select decode(count(*), 1, 'Y', 'N')
 into v_is_weekly_off_day
 from CHLP_M_YEARLY_WEEKLY_OFF_DTLS w
 where w.employee_roll = c1.employee_roll --emp_roll_no
 and w.day_of_the_week = TRIM(to_char(c1.date_of_attendance, 'DAY'));
 
 select decode(count(*),0,'N','Y') into v_on_leave
 from chlp_t_employee_leave_dtls a
 where a.employee_roll = c1.employee_roll --emp_roll_no
 and trunc(c1.date_of_attendance) between a.leave_from_date and a.leave_to_date;


 /* Need Clarify*/ /* v_shift := (case
 when (to_char(c1.time_of_attendance, 'hh24:mi:ss am') >
 '04:00:00 am' and
 to_char(c1.time_of_attendance, 'hh24:mi:ss am') <
 '06:00:00 am') then
 '1'
 when (to_char(c1.time_of_attendance, 'hh24:mi:ss am') >
 '12:00:01 pm' and
 to_char(c1.time_of_attendance, 'hh24:mi:ss am') <
 '14:00:00 pm') then
 '2'
 else
 '3'
 end);*/


	if TO_NUMBER(TO_CHAR(c1.time_of_attendance,'HH24MISS')) between v_shift_1_st_time and v_shift_1_nd_time then
	 v_shift := 1;
	elsif TO_NUMBER(TO_CHAR(c1.time_of_attendance,'HH24MISS')) between v_shift_2_st_time and v_shift_2_nd_time then
 v_shift := 2;
	elsif TO_NUMBER(TO_CHAR(c1.time_of_attendance,'HH24MISS')) between v_shift_3_st_time and v_shift_3_nd_time then
	 v_shift := 3;
	end if;

 if v_is_weekly_off_day = 'N' and v_on_leave = 'N' and c1.shift_id = v_shift then
 insert into CHLP_T_EMP_ATTENDANCE_DTLS
 (employee_roll,
 attendance_date,
 shift_id,
 reporting_time,
 is_holiday,
 is_weekly_off_day,
 is_ot, --If any employee work for extra hours should be updated later
 act_deact_flag,
 created_by,
 created_on,
 modified_by,
 modified_on,
 --logical_del_flag
 zone_id
 )
 values
 (c1.employee_roll, --emp_roll_no,
 c1.date_of_attendance,
 v_shift,
 --to_date(to_char(sysdate,'dd/mm/yyyy') ||' ' || to_char(c1.time_of_attendance, 'hh:mi:ss am'),'dd/mm/yyyy hh:mi:ss am'),
 c1.time_of_attendance,
 v_is_holiday,
 v_is_weekly_off_day,
 NULL,
 'N',
 user_id,
 sysdate,
 null,
 null,
 --'N'
 P_zone_id
 );
end if;
select count(*) into v_new_employee from chlp_yrly_shift_roster_dtls_st where employee_roll=c1.employee_roll; --emp_roll_no;
/*if 	v_new_employee = 0 then
chlp_roster_generation_pg.yearly_shift_roster_generation(to_number(to_char(sysdate,'rrrr')),v_shift,c1.emp_roll_no);
NULL;
end if;*/
v_shift := NULL;
end loop;

delete from chlp_emp_attn_loading_st;
commit;
exception when others then
--l_err := sqlerrm;
rollback;
raise_application_error(-20001,'Error in Attendance Process: Package:EPISVOC.CHLP_Attendance_Absence_PG: Procedure:TRANS_EMP_ATTEN_CMS_TO_POS_PR : ');
end TRANS_EMP_ATTEN_CMS_TO_POS_PR;


end CHLP_Attendance_Absence_PG; 
/

