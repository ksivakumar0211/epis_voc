CREATE OR REPLACE PACKAGE "VS_SERVICE_CALC_AMT_PKG" 
AS
 /******************************************************************************
 NAME: EPISVOC.VS_SERVICE_CALC_AMT_PKG
 PURPOSE:

 REVISIONS:
 Ver Date Author Description
 --------- ---------- --------------- ------------------------------------
 1.0 08-10-2012 1. Created this package.
 ******************************************************************************/
 PROCEDURE vs_service_asst_calc_proc (
 p_vessel_no VARCHAR2,
 p_cal_type CHAR,
 p_party_cd VARCHAR2,
 p_trn_cd OUT VARCHAR2,
 p_service_cat VARCHAR2 DEFAULT NULL
 );

 PROCEDURE vs_service_endr_calc_proc (
 p_vessel_no VARCHAR2,
 p_cal_type CHAR,
 p_party_cd VARCHAR2,
 p_trn_cd OUT VARCHAR2,
 p_service_cat VARCHAR2 DEFAULT NULL
 );

 PROCEDURE vs_tug_hire_calc_proc (
 p_vessel_no VARCHAR2,
 p_zone_id VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_no_of_tug_barge NUMBER,
 p_start_date DATE,
 p_end_date DATE,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_cancel_service_cd VARCHAR2,
 p_created_on DATE,
 p_not_utilized_flag CHAR,
 p_serv_req_id VARCHAR2,
 p_vessel_cancel CHAR,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE vs_shifting_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_owned_by_port_flag CHAR,
 p_movement_type_flag CHAR,
 p_loc_cd_from VARCHAR2,
 p_loc_cd_to VARCHAR2,
 p_grt_mt NUMBER,
 p_start_date DATE,
 p_end_date DATE,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 FUNCTION vs_day_night_val_fn (p_from_date DATE,
 p_to_date DATE,
 p_night_start_time VARCHAR2,
 p_night_end_time VARCHAR2,
 p_type_flag VARCHAR2)
 RETURN NUMBER;

 PROCEDURE vs_water_supply_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_uom_cd VARCHAR2,
 p_start_date DATE,
 p_total_qty NUMBER,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_cancel_service_cd VARCHAR2,
 p_no_of_tug_barge NUMBER,
 p_created_on DATE,
 p_end_date DATE,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE vs_lighterage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_start_date DATE,
 p_end_date DATE,
 p_grt_mt NUMBER,
 p_berth_type_flag CHAR,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE vs_anchorage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_start_date DATE,
 p_end_date DATE,
 p_grt_mt NUMBER,
 p_berth_type_flag CHAR,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_harbour_type VARCHAR2,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_anch_flg CHAR,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE vs_misc_anchorage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_start_date DATE,
 p_end_date DATE,
 p_grt_mt NUMBER,
 p_berth_type_flag CHAR,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_harbour_type VARCHAR2,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE vs_port_dues_calc_proc (
 p_start_date DATE,
 p_service_cd VARCHAR2,
 p_imo_number VARCHAR2,
 p_vessel_no VARCHAR2,
 p_vessel_type VARCHAR2,
 p_ballast_reship_unship_flag CHAR,
 p_grt_mt NUMBER,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_reduced_grt_mt NUMBER,
 p_status_foreign_coastal CHAR,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_curr_foreign_coastal_status VARCHAR2,
 p_cal_type CHAR,
 p_mt_mv VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE vs_pilotage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_zone_id VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_owned_by_port_flag CHAR,
 p_cold_move_flag CHAR,
 p_grt_mt NUMBER,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_start_date DATE,
 p_cancel_service_cd VARCHAR2,
 p_created_on DATE,
 p_not_utilized_flag CHAR,
 p_serv_req_id VARCHAR2,
 p_vessel_cancel CHAR,
 p_pay_or_not CHAR DEFAULT 'Y',
 p_default NUMBER DEFAULT 1 
 
 );

 PROCEDURE vs_misc_pilotage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_zone_id VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_owned_by_port_flag CHAR,
 p_cold_move_flag CHAR,
 p_grt_mt NUMBER,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_start_date DATE,
 p_cancel_service_cd VARCHAR2,
 p_created_on DATE,
 p_not_utilized_flag CHAR,
 p_serv_req_id VARCHAR2,
 p_vessel_cancel CHAR,
 p_total_qty NUMBER,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE vs_berthhire_calc_proc (
 p_service_cd VARCHAR2,
 p_zone_id VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_grt_mt NUMBER,
 p_vessel_type VARCHAR2,
 p_berth_type_flag VARCHAR2,
 p_bt VARCHAR2,
 p_wharf_crane_avl VARCHAR2,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_start_date DATE,
 p_end_date DATE,
 p_cancel_service_cd VARCHAR2,
 p_vessel_no VARCHAR2,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_location_cd2 VARCHAR2,
 p_mt_mv VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE vs_misc_berthhire_calc_proc (
 p_service_cd VARCHAR2,
 p_zone_id VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_grt_mt NUMBER,
 p_vessel_type VARCHAR2,
 p_berth_type_flag VARCHAR2,
 p_bt VARCHAR2,
 p_wharf_crane_avl VARCHAR2,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_start_date DATE,
 p_end_date DATE,
 p_cancel_service_cd VARCHAR2,
 p_vessel_no VARCHAR2,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_location_cd2 VARCHAR2,
 p_mt_mv VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 );

 PROCEDURE holiday_nonholiday_div_proc (p_start_dt DATE,
 p_end_dt DATE,
 p_zone_id VARCHAR2,
 p_start_time VARCHAR2,
 p_end_time VARCHAR2);

 g_holiday_hour NUMBER;
 g_night_hour NUMBER;
 g_normal_hour NUMBER;
 g_port_dues_trip NUMBER;
 g_ser_wise_ex_rate NUMBER;
 g_holiday_list VARCHAR2(250) := NULL;
 g_berthhire_amt NUMBER (12, 3);

 FUNCTION key_gen_proc (p_gen_date IN DATE DEFAULT SYSDATE ,
 p_prefix IN VARCHAR2,
 p_table_nm VARCHAR2,
 p_column_nm VARCHAR2)
 RETURN VARCHAR2;

 FUNCTION vs_exchance_rate (p_vessel_no VARCHAR2)
 RETURN NUMBER;

 PROCEDURE detention_time_calc_proc (p_total_time NUMBER,
 p_first_int_time NUMBER,
 p_next_int_time NUMBER,
 p_d_no OUT NUMBER,
 p_r_d_no OUT NUMBER);


 PROCEDURE vs_port_dues_trip_proc (p_vessel_no VARCHAR2,
 p_imo_number VARCHAR2,
 p_anchorage_dt DATE,
 p_trip_cnt OUT NUMBER,
 p_ballast_re_unship_flg OUT VARCHAR2,
 p_priv_vessel_no OUT VARCHAR2,
 p_priv_anchorage_dt OUT DATE);
 
 
 FUNCTION vs_process_or_not (p_party_cd VARCHAR2,
 p_calinv_vcn VARCHAR2,
 p_vessel_no VARCHAR2,
 p_service_cat VARCHAR2,
 p_vessel_rotation NUMBER)
 RETURN VARCHAR2;
END EPISVOC.vs_service_calc_amt_pkg; 
/

