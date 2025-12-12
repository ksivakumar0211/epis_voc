CREATE OR REPLACE TRIGGER EPISVOC."CHLP_TH_ACTUAL_LEVY_TGR" 
   AFTER INSERT
   ON EPISVOC.CHLP_TH_ACTUAL_LEVY    FOR EACH ROW
DECLARE
   PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
   DELETE FROM chlp_th_actual_levy_st;

   INSERT INTO chlp_th_actual_levy_st
        VALUES (:NEW.tran_no, :NEW.tran_dt, :NEW.levy_cd, :NEW.act_qty,
                :NEW.amt, :NEW.created_by, :NEW.created_on, :NEW.modified_by,
                :NEW.modified_on, :NEW.payment_mode);

   COMMIT;
END chlp_th_actual_levy_tgr;
/




