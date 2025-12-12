CREATE OR REPLACE PACKAGE "VS_ENDR_DATA_GEN_PKG" 
AS
 /******************************************************************************
 NAME: EPISVOC.VS_ENDR_DATA_GEN_PKG
 PURPOSE:

 REVISIONS:
 Ver Date Author Description
 --------- ---------- --------------- ------------------------------------
 1.0 3/2/2013 1. Created this package.
 ******************************************************************************/

 g_from_location_cd VARCHAR2 (10);
 g_to_location_cd VARCHAR2 (10);
 g_start_dt DATE;
 g_end_date DATE;
 g_berth_type_flag VARCHAR2 (10);
 g_movement_type VARCHAR2 (1) := NULL;
 g_counter NUMBER := 0;
 g_rotation NUMBER := 1;

TYPE vs_service_wise_cnt IS TABLE OF NUMBER(2) INDEX BY VARCHAR2(5);

vs_service_wise_cnt_tab vs_service_wise_cnt ;

 PROCEDURE vs_endr_data_gen (p_vessel_no IN VARCHAR2);

 PROCEDURE inward_service_plan (p_calinv_vcn VARCHAR2,
 p_ref_vessel_no VARCHAR2,
 p_pilotage_certf_no VARCHAR2,
 p_movement_purpose_flag VARCHAR2,
 p_cold_move_flag VARCHAR2,
 p_vessel_no VARCHAR2,
 p_from_location_cd VARCHAR2,
 p_to_location_cd VARCHAR2,
 p_deten_from_dt DATE,
 p_deten_upto_dt DATE,
 p_start_dt DATE,
 p_end_dt DATE,
 p_movement_type VARCHAR2);



 PROCEDURE outward_service_plan (p_calinv_vcn VARCHAR2,
 p_ref_vessel_no VARCHAR2,
 p_pilotage_certf_no VARCHAR2,
 p_movement_purpose_flag VARCHAR2,
 p_cold_move_flag VARCHAR2,
 p_vessel_no VARCHAR2,
 p_from_location_cd VARCHAR2,
 p_to_location_cd VARCHAR2,
 p_deten_from_dt DATE,
 p_deten_upto_dt DATE,
 p_start_dt DATE,
 p_end_dt DATE,
 p_movement_type VARCHAR2);

 PROCEDURE shifting_service_plan (p_calinv_vcn VARCHAR2,
 p_ref_vessel_no VARCHAR2,
 p_pilotage_certf_no VARCHAR2,
 p_movement_purpose_flag VARCHAR2,
 p_cold_move_flag VARCHAR2,
 p_vessel_no VARCHAR2,
 p_from_location_cd VARCHAR2,
 p_to_location_cd VARCHAR2,
 p_deten_from_dt DATE,
 p_deten_upto_dt DATE,
 p_start_dt DATE,
 p_end_dt DATE,
 p_movement_type VARCHAR2);

 FUNCTION vs_fetch_certf_data_fn (p_sql sys_refcursor)
 RETURN vs_certf_data_tab
 PIPELINED
 PARALLEL_ENABLE(PARTITION p_sql BY ANY);

 FUNCTION vs_serviceplan_key_gen_fn (p_gen_date IN DATE DEFAULT SYSDATE ,
 p_prefix IN VARCHAR2,
 p_table_nm VARCHAR2,
 p_column_nm VARCHAR2,
 p_counter NUMBER)
 RETURN VARCHAR2;

 PROCEDURE pilotage_service_gen (p_calinv_vcn VARCHAR2,
 p_pilotage_certf_no VARCHAR2,
 p_start_dt DATE,
 p_end_dt DATE,
 p_movement_type VARCHAR2,
 p_vessel_no VARCHAR2);
 
 PROCEDURE vs_tug_data_process (p_vessel_no VARCHAR2) ; 
 
END EPISVOC.vs_endr_data_gen_pkg; 
/

