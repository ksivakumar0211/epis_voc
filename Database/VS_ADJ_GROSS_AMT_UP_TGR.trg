CREATE OR REPLACE TRIGGER EPISVOC.vs_adj_gross_amt_up_tgr
   AFTER INSERT
   ON EPISVOC.VS_TD_BILL_ASST_ADJ    FOR EACH ROW
DECLARE
BEGIN
   UPDATE vs_th_bill_asst
      SET total_bill_due_amt = :NEW.gross_amt
    WHERE bill_asst_no = :NEW.bill_asst_no;
END vs_adj_gross_amt_up_tgr;
/




