
CREATE OR REPLACE TYPE EPISVOC.vs_day_wise_berth_info_obj IS OBJECT (
                                                        vessel_no VARCHAR2 (20),
                                                        to_location_cd VARCHAR2 (10 BYTE),
                                                        vessel_name VARCHAR2 (100 BYTE),
                                                        party_cd VARCHAR2 (10 BYTE),
                                                        start_dt DATE,
                                                        end_date DATE
                                                     );
/



