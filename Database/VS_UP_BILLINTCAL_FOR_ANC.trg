CREATE OR REPLACE TRIGGER EPISVOC."VS_UP_BILLINTCAL_FOR_ANC"
   AFTER INSERT OR UPDATE
   ON vs_t_vessel_arrival
   FOR EACH ROW
DECLARE
   l_imo_number               vs_vsinfo_endr_vw.imo_number%TYPE;
   l_calinv_vcn               vs_vsinfo_endr_vw.calinv_vcn%TYPE;
   l_vessel_no                vs_vsinfo_endr_vw.vessel_no%TYPE;
   l_vessel_type              vs_vsinfo_endr_vw.vessel_type%TYPE;
   l_status_foreign_coastal   vs_vsinfo_endr_vw.status_foreign_coastal%TYPE;
   l_ballast_cargo_bc         vs_vsinfo_endr_vw.ballast_cargo_bc%TYPE;
BEGIN
   IF INSERTING
   THEN
      SELECT c.vessel_no, e.calinv_vcn, e.vessel_type, a.imo_number,
             e.status_foreign_coastal,
             DECODE (e.ballast_cargo_bc, 'C', 'G', e.ballast_cargo_bc)
        INTO l_vessel_no, l_calinv_vcn, l_vessel_type, l_imo_number,
             l_status_foreign_coastal,
             l_ballast_cargo_bc
        FROM vs_th_vespro_vessel_details a,
             vs_t_vessel_number c,
             po_t_calinv_pcs e
       WHERE e.calinv_vcn = c.calinv_vcn
         AND e.imo_number = a.imo_number
         AND (e.calinv_vcn, e.calinv_amendment_number) IN (
                          SELECT   g.calinv_vcn,
                                   MAX (g.calinv_amendment_number)
                              FROM po_t_calinv_pcs g
                          GROUP BY g.calinv_vcn)
         AND c.vessel_no = :NEW.vessel_no;

      INSERT INTO vs_t_bill_internal_calc
           VALUES (l_imo_number, 'ST/3', NULL, l_calinv_vcn, l_vessel_no,
                   :NEW.anchorage_dt, l_vessel_type, l_status_foreign_coastal,
                   l_ballast_cargo_bc,NULL,NULL,NULL,NULL);
   ELSIF UPDATING
   THEN
      UPDATE vs_t_bill_internal_calc
         SET anchorage_dt = :NEW.anchorage_dt
       WHERE vessel_no = :NEW.vessel_no;
   END IF;
END;
/




