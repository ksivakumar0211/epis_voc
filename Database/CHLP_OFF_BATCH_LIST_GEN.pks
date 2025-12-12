CREATE OR REPLACE PACKAGE EPISVOC.chlp_off_batch_list_gen
IS
   PROCEDURE off_bat_list_get (p_designation_id VARCHAR2);

   PROCEDURE off_bat_list_set (p_designation_id VARCHAR2);


   FUNCTION roll_list_gen_fn (p_qry_str VARCHAR2)
      RETURN VARCHAR2;

   FUNCTION chlp_brake_comma_sep_value_fn (p_qry_str VARCHAR2)
      RETURN chlp_return_holder_tab;
END chlp_off_batch_list_gen; 
/

