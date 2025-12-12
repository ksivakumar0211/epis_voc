CREATE OR REPLACE PACKAGE EPISVOC.VS_ENDR_DATA_GEN_ZONEB_PKG 
AS

   g_from_location_cd    VARCHAR2 (10);
   g_to_location_cd      VARCHAR2 (10);
   g_start_dt            DATE;
   g_end_date            DATE;
   g_berth_type_flag     VARCHAR2 (10);
   g_movement_type       VARCHAR2 (1) := NULL;
   g_counter             NUMBER := 0;
   g_rotation            NUMBER := 1;

PROCEDURE vs_endr_data_gen (p_vessel_no IN VARCHAR2);



 PROCEDURE inward_service_plan (p_calinv_vcn               VARCHAR2,
                                  p_ref_vessel_no            VARCHAR2,
                                  p_movement_purpose_flag    VARCHAR2,
                                  p_cold_move_flag           VARCHAR2,
                                  p_vessel_no                VARCHAR2,
                                  p_from_location_cd         VARCHAR2,
                                  p_to_location_cd           VARCHAR2,
                                  p_start_dt                 DATE,
                                  p_end_dt                   DATE,
                                  p_movement_type            VARCHAR2);
                                  
  PROCEDURE outward_service_plan (p_calinv_vcn               VARCHAR2,
                                   p_ref_vessel_no            VARCHAR2,
                                   p_movement_purpose_flag    VARCHAR2,
                                   p_cold_move_flag           VARCHAR2,
                                   p_vessel_no                VARCHAR2,
                                   p_from_location_cd         VARCHAR2,
                                   p_to_location_cd           VARCHAR2,
                                   p_start_dt                 DATE,
                                   p_end_dt                   DATE,
                                   p_movement_type            VARCHAR2);  
                                   
 FUNCTION vs_serviceplan_key_gen_fn (p_gen_date    IN DATE DEFAULT SYSDATE ,
                                       p_prefix      IN VARCHAR2,
                                       p_table_nm       VARCHAR2,
                                       p_column_nm      VARCHAR2,
                                       p_counter        NUMBER)
      RETURN VARCHAR2;                              


END vs_endr_data_gen_ZONEB_pkg; 
/

