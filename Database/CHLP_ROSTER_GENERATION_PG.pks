CREATE OR REPLACE PACKAGE "CHLP_ROSTER_GENERATION_PG"
IS
 -- Author : ARNAB
 -- Created : 6/8/2012 5:43:16 PM
 -- Purpose : Creation of Yearly Shift Roster , Daily Priority Roster etc

 --PROCEDURE Yearly_Shift_Roster_Generation;
 PROCEDURE yearly_shift_roster_generation (
 p_curr_year NUMBER,
 p_date DATE ,
 p_userid VARCHAR2,
 p_shift CHAR DEFAULT NULL ,
 p_emp_roll VARCHAR2 DEFAULT NULL 
 );


 FUNCTION rotation (dow_curr_dt IN VARCHAR2,
 dow_rel_dt IN VARCHAR2,
 sft IN CHAR)
 RETURN CHAR;


 PROCEDURE nxt_day_priority_roster (
 p_sft_id chlp_m_shift.shift_id%TYPE,
 p_date DATE,
 /*p_designation_id chlp_m_designation.designation_id%type,*/
 p_department_id chlp_m_department.department_id%TYPE,
 p_zone_id tc_sa_m_zone.zone_id%TYPE,
 p_created_by_id VARCHAR2
 );

 FUNCTION weekly_off (p_emp_roll VARCHAR2, p_off_date DATE)
 RETURN CHAR;



 FUNCTION no_of_day_worked (p_employee_roll VARCHAR2, p_date DATE)
 RETURN NUMBER;

 FUNCTION priority_sl_no (p_roll_no VARCHAR2,
 p_priority_status NUMBER,
 p_date DATE)
 RETURN NUMBER;

 FUNCTION no_of_attn (p_employee_roll VARCHAR2, p_date DATE)
 RETURN NUMBER;

 FUNCTION priority_after_closing (p_employee_roll VARCHAR2,
 p_date DATE,
 p_shift NUMBER,
 p_designation_id VARCHAR2)
 RETURN NUMBER;

 FUNCTION got_job_today_or_not (p_emp_roll VARCHAR2, adt_dt DATE)
 RETURN CHAR;

 FUNCTION is_on_leave (p_emp_roll VARCHAR2, p_date DATE)
 RETURN CHAR;

 FUNCTION is_long_leave (p_emp_roll VARCHAR2,
 p_zone_id VARCHAR2,
 p_date DATE)
 RETURN CHAR;

 FUNCTION show_cause_id_creation
 RETURN VARCHAR2;

 FUNCTION is_on_casual_leave (p_emp_roll VARCHAR2, p_date DATE)
 RETURN CHAR;

 FUNCTION day_change (p_day VARCHAR2)
 RETURN VARCHAR2;

 TYPE week_vs_number
 IS
 TABLE OF NUMBER
 INDEX BY VARCHAR2 (20);

 week_vs_number_tab week_vs_number;

 PROCEDURE weekof_priority_gen (p_date DATE);

 PROCEDURE chlp_yrly_roster_up_for_promo (p_date DATE);

END EPISVOC.chlp_roster_generation_pg; 
/

