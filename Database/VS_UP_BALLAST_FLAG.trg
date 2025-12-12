CREATE OR REPLACE TRIGGER EPISVOC.vs_up_ballast_flag
   AFTER INSERT
   ON EPISVOC.VS_TD_SERVICE_PLAN    FOR EACH ROW
DECLARE
BEGIN
   IF :NEW.service_cd = 'S/6'
   THEN
      UPDATE po_t_calinv_pcs a
         SET a.ballast_cargo_bc =
                CASE
                   WHEN :NEW.ballast_reship_unship_flag = 'G'
                      THEN 'C'
                   ELSE :NEW.ballast_reship_unship_flag
                END
       WHERE a.calinv_vcn = :NEW.calinv_vcn
         AND a.calinv_amendment_number =
                                       (SELECT MAX (calinv_amendment_number)
                                          FROM po_t_calinv_pcs
                                         WHERE calinv_vcn = a.calinv_vcn);

      UPDATE vs_t_bill_internal_calc
         SET ballast_re_unship_flag = :NEW.ballast_reship_unship_flag
       WHERE calinv_vcn = :NEW.calinv_vcn;
   END IF;
END;
/




