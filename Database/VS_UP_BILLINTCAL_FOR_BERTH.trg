CREATE OR REPLACE TRIGGER EPISVOC."VS_UP_BILLINTCAL_FOR_BERTH" 
   AFTER INSERT OR UPDATE
   ON vs_t_iw_pilotage_certf
   FOR EACH ROW
DECLARE
BEGIN
   IF INSERTING AND :new.direct_berth_flag = 'Y'
   THEN
      INSERT INTO vs_t_bill_internal_calc
         SELECT   imo_number,
                  'ST/3',
                  NULL,
                  calinv_vcn,
                  vessel_no,
                  :new.vessel_along_berth_dt,
                  vessel_type,
                  status_foreign_coastal,
                  DECODE (ballast_cargo_bc, 'C', 'G', ballast_cargo_bc),
                  NULL,
                  NULL,
                  NULL,
                  NULL
           FROM   vs_vsinfo_endr_vw
          WHERE   vessel_no = :new.vessel_no;
   ELSIF UPDATING AND :new.direct_berth_flag = 'Y'
   THEN
      UPDATE   vs_t_bill_internal_calc
         SET   anchorage_dt = :new.vessel_along_berth_dt
       WHERE   vessel_no = :new.vessel_no;
   END IF;
END;
/




