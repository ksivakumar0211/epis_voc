CREATE OR REPLACE PACKAGE "CHLP_GANG_WISE_INCENTIVE" 
AS
 FUNCTION calculate (p_cal_str VARCHAR2)
 RETURN NUMBER;

 FUNCTION incentive_for_gang (p_datum NUMBER, p_cal_gang_datum NUMBER)
 RETURN NUMBER;

 FUNCTION get_traffic_incentive (f_cargo_cd VARCHAR2,
 f_operation_type VARCHAR2,
 f_qty NUMBER,
 f_process_wage NUMBER)
 RETURN NUMBER;

 PROCEDURE incentive_for_po (f_trans_date DATE);

 FUNCTION chlp_supv_wise_gang (f_date VARCHAR2,
 f_shift VARCHAR2,
 f_empno VARCHAR2,
 f_operation_type VARCHAR2)
 RETURN VARCHAR2;

 PROCEDURE gen_incentive_for_po (f_monthyear VARCHAR2,
 f_from_date OUT VARCHAR2,
 f_to_date OUT VARCHAR2);

 PROCEDURE gen_confirm_incentive_po (
 f_monthyear VARCHAR2,
 f_action_flag VARCHAR
 );
 --procedure incentive_for_gang_test(f_trans_date date);
 PROCEDURE gen_incentive_for_gang (--f_monthyear VARCHAR2,
 f_from_date /* OUT */VARCHAR2,
 f_to_date /*OUT */VARCHAR2);

 PROCEDURE gen_confirm_incentive_gang (
 p_from_date VARCHAR2,
 p_to_date VARCHAR2,
 p_action_flag VARCHAR
 );

 FUNCTION get_traffic_incentive_slab_amt (f_cargo_cd VARCHAR2,
 f_operation_type VARCHAR2,
 f_qty NUMBER) --subhabrata
 RETURN NUMBER;

 FUNCTION get_traffic_incentive_slab (f_cargo_cd VARCHAR2,
 f_operation_type VARCHAR2,
 f_qty NUMBER,
 f_slab_no NUMBER) --subhabrata
 RETURN VARCHAR;

 FUNCTION chlp_gang_wise_qty_handle (p_handle_dt DATE,
 p_shift NUMBER,
 p_vcn VARCHAR2,
 p_gang_id VARCHAR2,
 p_berth_code VARCHAR2)
 RETURN NUMBER;
 
 PROCEDURE chlp_err_log (err_code VARCHAR2, err_str VARCHAR2);
END EPISVOC.chlp_gang_wise_incentive; 
/

