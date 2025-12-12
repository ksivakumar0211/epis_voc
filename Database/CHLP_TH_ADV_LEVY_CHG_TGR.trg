CREATE OR REPLACE TRIGGER EPISVOC.CHLP_TH_ADV_LEVY_CHG_TGR
AFTER INSERT
ON EPISVOC.CHLP_TH_ADV_LEVY_CHG 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
DECLARE
   PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
   DELETE FROM chlp_th_adv_levy_chg_st;

   INSERT INTO chlp_th_adv_levy_chg_st
        VALUES (:NEW.tran_no, :NEW.tran_dt, :NEW.stevedore_agent, :NEW.vcn,
                :NEW.cargo_cd, :NEW.op_area_code, :NEW.qty_of_cargo,
                :NEW.amt, :NEW.created_by, :NEW.created_on, :NEW.modified_by,
                :NEW.modified_on, :NEW.shipping_agent,
                :NEW.type_of_operation, :NEW.sp_operation,
                :NEW.neture_of_cargo, :NEW.payment_mode,:NEW.cfs_no,:NEW.agent_category);
                commit;
                END CHLP_TH_ADV_LEVY_CHG_TGR;
/




