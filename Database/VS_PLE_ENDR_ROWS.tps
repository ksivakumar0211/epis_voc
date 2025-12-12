
CREATE OR REPLACE TYPE EPISVOC.vs_ple_endr_rows
AS
   OBJECT (vessel_no VARCHAR2 (20),
           vessel_name VARCHAR2 (50),
           calinv_vcn VARCHAR2 (20),
           imo_number VARCHAR2 (20),
           vsl_type_name VARCHAR2 (100),
           agent_nm VARCHAR2 (50),
           party_cd VARCHAR2 (20),
           expected_arrival_date DATE,
           vessel_type VARCHAR2 (8));
/



