CREATE OR REPLACE PACKAGE "CHLP_ATTENDANCE_ABSENCE_PG" is

 -- Author : ARNAB
 -- Created : 6/28/2012 12:50:17 PM
 -- Purpose : Attendance and Absent Related Procedure

 PROCEDURE TRANS_EMP_ATTEN_CMS_TO_POS_PR(
 -- This procedure will transfer the attendence data from temporary table (CHLP_temp_emp_attn_loading) to POS attendance table
 --P_Attendance_date in CHLP_T_EMP_ATTENDANCE_DTLS.attendance_date%TYPE,
 P_Attendance_date in varchar2,
 P_zone_id in varchar2,
										 user_id in varchar2);
 --p_status out number);

end EPISVOC.CHLP_Attendance_Absence_PG; 
/

