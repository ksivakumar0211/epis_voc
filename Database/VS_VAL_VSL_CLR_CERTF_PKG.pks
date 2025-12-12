CREATE OR REPLACE PACKAGE EPISVOC.vs_val_vsl_clr_certf_pkg
AS
   g_anch_hr_endr         NUMBER := 0;
   g_shift_cnt_endr       NUMBER := 0;
   g_cold_move_cnt_endr   NUMBER := 0;
   g_berth_hire_hr_endr   NUMBER := 0;
   g_priority_cnt_endr    NUMBER := 0;

   FUNCTION vs_val_vsl_clr_certf_fn (p_vessel_no VARCHAR2 )
      RETURN VARCHAR2;

   FUNCTION vs_fetch_certf_data_fn (p_sql sys_refcursor)
      RETURN vs_certf_data_tab
      PIPELINED
      PARALLEL_ENABLE(PARTITION p_sql BY ANY);

   PROCEDURE vs_endr_data_gen (p_vessel_no IN VARCHAR2);
END vs_val_vsl_clr_certf_pkg; 
/

