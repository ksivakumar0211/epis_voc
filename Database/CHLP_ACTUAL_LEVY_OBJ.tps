
CREATE OR REPLACE TYPE EPISVOC.chlp_actual_levy_obj IS OBJECT (
                                                          calinv_vcn VARCHAR2 (14 BYTE),
                                                          vessel_no VARCHAR2 (10 BYTE),
                                                          vessel_name VARCHAR2 (50 BYTE),
                                                          shipping_agent VARCHAR2 (10 BYTE),
                                                          shipping_agent_nm VARCHAR2 (50 BYTE),
                                                          cargo_cd VARCHAR2 (10 BYTE),
                                                          cargo_cd_desc VARCHAR2 (50 BYTE),
                                                          tran_no VARCHAR2 (20 BYTE),
                                                          tran_dt DATE,
                                                          stevedore_agent VARCHAR2 (10 BYTE),
                                                          stevedore_agent_nm VARCHAR2 (50 BYTE),
                                                          type_of_indent VARCHAR2 (10 BYTE),
                                                          sp_operation CHAR (1 BYTE),
                                                          activity_zone_desc VARCHAR2 (100 BYTE),
                                                          neture_of_cargo VARCHAR2 (10 BYTE),
                                                          op_area_code VARCHAR2 (10 BYTE),
                                                          qty NUMBER
                                                       );
/



