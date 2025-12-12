CREATE OR REPLACE PACKAGE EPISVOC.vs_anchorage_calc_pkg
AS
   g_end_date   DATE;

   FUNCTION anchorage_gen_main_fn (p_vessel_no IN VARCHAR2)
      RETURN NUMBER;


   FUNCTION anchorage_gen_fn (p_calinv_vcn           VARCHAR2,
                              p_pilotage_certf_no    VARCHAR2,
                              p_start_dt             DATE,
                              p_end_dt               DATE,
                              p_movement_type        VARCHAR2,
                              p_vessel_no            VARCHAR2)
      RETURN NUMBER;


   FUNCTION vs_fetch_certf_data_fn (p_sql sys_refcursor)
      RETURN vs_certf_data_tab
      PIPELINED
      PARALLEL_ENABLE(PARTITION p_sql BY ANY);
END vs_anchorage_calc_pkg; 
/

