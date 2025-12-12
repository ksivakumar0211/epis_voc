CREATE OR REPLACE TRIGGER EPISVOC."UP_ACTUAL_ST_TAB" 
   AFTER UPDATE OF bill_endr_no
   ON vs_td_service_actual
   FOR EACH ROW
DECLARE
BEGIN
   UPDATE vs_td_service_actual_st
      SET bill_endr_no = :NEW.bill_endr_no,
          bill_endr_dt = :NEW.bill_endr_dt
    WHERE actual_serv_id = :OLD.ref_serv_id;
END;
/




