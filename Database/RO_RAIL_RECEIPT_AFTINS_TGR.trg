CREATE OR REPLACE TRIGGER EPISVOC.RO_RAIL_RECEIPT_AFTINS_TGR
   AFTER INSERT
   ON EPISVOC.RO_TH_IN_RAIL_RECEIPT    FOR EACH ROW
DECLARE

BEGIN

   INSERT INTO RO_T_RR_WAGON_RECV
            (
                RAKE_NO, 
                RR_NO,
                RR_DT,
                ARRVIAL_DT,
                AGENT_CD,
                CREATED_BY,
                CREATED_ON,
                MODIFIED_BY,
                MODIFIED_ON,
                AGENT_CATEGORY
            )
  VALUES
            (
                :NEW.RAKE_NO, 
                :NEW.RR_NO,
                :NEW.RR_DT,
                :NEW.RR_RECV_DT,
                :NEW.AGENT_CD,
                :NEW.CREATED_BY,
                :NEW.CREATED_ON,
                :NEW.MODIFIED_BY,
                :NEW.MODIFIED_ON,
                :NEW.AGENT_CATEGORY
            );
END RO_RAIL_RECEIPT_AFTINS_TGR;
/




