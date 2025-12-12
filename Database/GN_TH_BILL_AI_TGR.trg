CREATE OR REPLACE TRIGGER EPISVOC."GN_TH_BILL_AI_TGR"
   AFTER INSERT OR DELETE
   ON episvoc.gn_th_bill
   FOR EACH ROW
DECLARE
BEGIN
   IF INSERTING
   THEN
      UPDATE gn_th_invoice
         SET bill_no = :NEW.bill_no,
             ref_refund_no = :NEW.refund_no,
             ref_refund_date = SYSDATE,
             payment_mode =
                     CASE
                        WHEN :NEW.refund_no IS NOT NULL
                           THEN 'E'
                        ELSE payment_mode
                     END
       WHERE transaction_no = :NEW.transaction_no;
   ELSIF DELETING
   THEN
      UPDATE gn_th_invoice
         SET bill_no = NULL,
             ref_refund_no = NULL,
             ref_refund_date = NULL
       WHERE transaction_no = :OLD.transaction_no;
   END IF;
--REF_ENDORSEMENT_NO = :NEW.END_NO;
END;
/




