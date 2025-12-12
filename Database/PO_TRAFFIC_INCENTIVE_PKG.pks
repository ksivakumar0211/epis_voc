CREATE OR REPLACE PACKAGE EPISVOC.PO_TRAFFIC_INCENTIVE_PKG as
/****************************************************************************************************************************************************
  file name:         PO_TRAFFIC_INCENTIVE_PKG.pks

  description:       this file contains PO Traffic incentive related procedure and functions
version log 

version  date(mm/dd/yyyy)  developer                cr#/release      description
-------  -----------       --------                 -----------   ---------------------------------
1.0      1-jun-2013       Subhabrata 
/******************************************************************************************************************************************************/
function calculate(p_cal_str varchar2) return number;
FUNCTION incentive_for_gang(p_datum NUMBER,p_cal_gang_datum NUMBER) RETURN NUMBER;
function get_traffic_incentive(f_cargo_cd varchar2,f_operation_type varchar2,f_qty number,f_process_wage number)
return number;
procedure incentive_for_po(f_trans_date date);
function chlp_supv_wise_gang(f_date varchar2,f_shift varchar2,f_empno varchar2,f_operation_type varchar2)
return varchar2;
procedure gen_incentive_for_po(f_monthyear varchar2,f_from_date out varchar2,f_to_date out varchar2);
procedure gen_confirm_incentive_po(f_monthyear varchar2,f_action_flag varchar);
--procedure incentive_for_gang_test(f_trans_date date);
procedure gen_incentive_for_gang(f_monthyear varchar2,f_from_date out varchar2,f_to_date out varchar2);
procedure gen_confirm_incentive_gang(f_monthyear varchar2,f_action_flag varchar);
FUNCTION get_traffic_incentive_slab_amt (
      f_cargo_cd         VARCHAR2,
      f_operation_type   VARCHAR2,
      f_qty              NUMBER
   )                                                              --subhabrata 
      RETURN NUMBER;
            FUNCTION get_traffic_incentive_slab (
      f_cargo_cd         VARCHAR2,
      f_operation_type   VARCHAR2,
      f_qty              NUMBER,
      f_slab_no          NUMBER
   )                                                              --subhabrata 
      RETURN VARCHAR;
function gn_auto_cnt_gen(f_srno number)
return number;      
end; 
/

