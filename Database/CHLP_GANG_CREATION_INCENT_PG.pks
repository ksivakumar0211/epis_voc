CREATE OR REPLACE PACKAGE "CHLP_GANG_CREATION_INCENT_PG"
IS
 -- Author : ARNAB
 -- Created : 6/17/2012 6:20:20 PM
 -- Purpose : This Package will deals with CHLP Gang Creation and Incentive calculation
 v_berth_gng_alot_cd VARCHAR2 (20); -- Global berth gang allotment ID;

 TYPE g_rel_desg_list IS RECORD (
 gang_id chlp_th_brth_wise_gng_altmnt.berth_gang_allot_id%TYPE,
 desg_id chlp_m_designation.designation_id%TYPE
 );

 TYPE g_rel_desg_list_tab IS TABLE OF g_rel_desg_list;

 g_rel_desg_list_obj g_rel_desg_list_tab;

 FUNCTION selection_of_roll_fn (
 p_designation VARCHAR2,
 p_date DATE,
 p_shift NUMBER,
 p_lock CHAR
 )
 RETURN VARCHAR2;

 PROCEDURE reliever_info (
 p_gang_allot_id VARCHAR2,
 p_where_condition VARCHAR2,
 p_shift NUMBER,
 p_date DATE
 );

 PROCEDURE key_gen_proc (
 p_table VARCHAR2,
 len NUMBER,
 pad CHAR,
 key_gen OUT VARCHAR2
 );

 PROCEDURE indent_wise_gang (
 p_manning_scale_id VARCHAR2,
 p_board_shore_tag VARCHAR2,
 p_no_of_gang NUMBER
 );

 PROCEDURE gang_allocation (p_shift NUMBER, p_date DATE, p_userid VARCHAR2);

 FUNCTION chlp_indent_wise_gang_zoneb (
 p_mode_of_op VARCHAR2,
 p_type_of_op VARCHAR2,
 p_qty IN NUMBER
 )
 RETURN NUMBER;

 FUNCTION reliever_flag (
 p_vcn VARCHAR2,
 p_barge_vessel_flg VARCHAR2,
 p_stevedor_agent VARCHAR2,
 p_shift NUMBER,
 p_date DATE,
 p_position_cd VARCHAR2
 )
 RETURN CHAR;

 FUNCTION cnt_of_indent_vcn (
 p_vcn VARCHAR2,
 p_barge_vessel_flg VARCHAR2,
 p_stevedor_agent VARCHAR2,
 p_shift NUMBER,
 p_date DATE,
 p_position_cd VARCHAR2
 )
 RETURN NUMBER;

 FUNCTION chlp_brake_comma_sep_value_fn (p_qry_str VARCHAR2)
 RETURN chlp_return_holder_tab;
END EPISVOC.CHLP_GANG_CREATION_INCENT_PG; 
/

