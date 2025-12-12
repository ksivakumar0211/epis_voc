CREATE OR REPLACE TRIGGER EPISVOC."PO_TH_CALINF_PCS_TGR" 
   AFTER INSERT OR UPDATE
   ON EPISVOC.PO_TH_CALINF_PCS    FOR EACH ROW
DECLARE
   l_max_no                NUMBER;
   l_vcn_no                VARCHAR2 (14);
   l_chk_approved_vessel   NUMBER;
   PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
   --IF :NEW.STATUS_FLAG = 'S' THEN

   SELECT   COUNT ( * )
     INTO   l_chk_approved_vessel
     FROM   VS_TH_VESPRO_VESSEL_DETAILS
    WHERE   status_flag = 'A' AND IMO_NUMBER = :NEW.IMO_NUMBER;

   IF l_chk_approved_vessel > 0
   THEN
      --BEGIN
      --SELECT NVL(MAX(TO_NUMBER(SUBSTR(CALINV_VCN,INSTR(CALINV_VCN,'/',1,1)+1))),0)+1 INTO l_max_no FROM PO_T_CALINV_PCS;

      --l_vcn_no := 'VCN/'||TRIM(TO_CHAR(l_max_no,'0000000000'));
      --select PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_T_CALINV_PCS','TUT')
      IF INSERTING
      THEN
         SELECT   PO_COMMON_UTILITY_PKG.GEN_VCN_NO () INTO l_vcn_no FROM DUAL;

         INSERT INTO PO_T_CALINV_PCS
           VALUES   (:NEW.CALINF_DOCUMENT_NUMBER,
                     :NEW.CALINF_AMENDMENT_NUMBER,
                     :NEW.RECORD_TYPE,
                     l_vcn_no,
                     0,
                     :NEW.VOYAGE_NUMBER,
                     :NEW.IMO_NUMBER,
                     :NEW.VESSEL_TYPE,
                     :NEW.CALL_SIGN,
                     :NEW.AGENT_CODE,
                     :NEW.LINE_MLO_CODE,
                     :NEW.TERMINAL_DOCK_CODE,
                     :NEW.PORT_CODE,
                     :NEW.EXPECTED_ARRIVAL_DATE,
                     :NEW.EXPECTED_DEPARTURE_DATE,
                     :NEW.SERVICE_NAME,
                     :NEW.DEPARTURE_PORT,
                     :NEW.LAST_PORT,
                     :NEW.EXPECTED_DRAFT,
                     :NEW.PURPOSE_OF_VISIT,
                     :NEW.TOT_NUM_20_FT_IMPORT,
                     :NEW.TOT_NUM_40_FT_IMPORT,
                     :NEW.TOT_NUM_20_FT_EXPORT,
                     :NEW.TOT_NUM_40_FT_EXPORT,
                     :NEW.TOT_CONTAINER_TONNAGE,
                     :NEW.CARGO_DESC,
                     :NEW.CARGO_TONNAGE,
                     :NEW.VOYAGE_TYPE,
                     :NEW.SHIP_OPERATION_TYPE,
                     :NEW.DECK_CARGO_TONNAGE,
                     :NEW.STATUS_FOREIGN_COASTAL,
                     :NEW.BALLAST_CARGO_BC,
                     :NEW.TRADE_CHANGE,
                     :NEW.BERTHING,
                     :NEW.BERTH_TYPE,
                     :NEW.CHARTERER_NAME,
                     :NEW.OIL_CESS_PAID,
                     :NEW.OIL_CESS_PAID_DATE,
                     :NEW.OIL_CESS_VALID_DATE,
                     :NEW.PORT_OIL_CESS_PAID,
                     :NEW.DOUBLE_BANKING,
                     :NEW.FENDERS_NUM,
                     :NEW.DUMB_VSL_BARGE_TUG,
                     :NEW.PCS_CLIENT_TIME,
                     :NEW.MSG_TRAILER_DATE,
                     'S',
                     'N',
                     NULL,
                     NULL,
                     NULL,
                     NULL,
                     NULL,
                     NULL,
                     :NEW.ZONE_ID,
                     :NEW.CREATED_BY,
                     SYSDATE,
                     :NEW.MODIFIED_BY,
                     :NEW.MODIFIED_ON,
                     'N');
      ELSIF UPDATING
      THEN
         UPDATE   PO_T_CALINV_PCS
            SET   RECORD_TYPE = :NEW.RECORD_TYPE,
                  VOYAGE_NUMBER = :NEW.VOYAGE_NUMBER,
                  IMO_NUMBER = :NEW.IMO_NUMBER,
                  VESSEL_TYPE = :NEW.VESSEL_TYPE,
                  CALL_SIGN = :NEW.CALL_SIGN,
                  AGENT_CODE = :NEW.AGENT_CODE,
                  LINE_MLO_CODE = :NEW.LINE_MLO_CODE,
                  TERMINAL_DOCK_CODE = :NEW.TERMINAL_DOCK_CODE,
                  PORT_CODE = :NEW.PORT_CODE,
                  EXPECTED_ARRIVAL_DATE = :NEW.EXPECTED_ARRIVAL_DATE,
                  EXPECTED_DEPARTURE_DATE = :NEW.EXPECTED_DEPARTURE_DATE,
                  SERVICE_NAME = :NEW.SERVICE_NAME,
                  DEPARTURE_PORT = :NEW.DEPARTURE_PORT,
                  LAST_PORT = :NEW.LAST_PORT,
                  EXPECTED_DRAFT = :NEW.EXPECTED_DRAFT,
                  PURPOSE_OF_VISIT = :NEW.PURPOSE_OF_VISIT,
                  TOT_NUM_20_FT_IMPORT = :NEW.TOT_NUM_20_FT_IMPORT,
                  TOT_NUM_40_FT_IMPORT = :NEW.TOT_NUM_40_FT_IMPORT,
                  TOT_NUM_20_FT_EXPORT = :NEW.TOT_NUM_20_FT_EXPORT,
                  TOT_NUM_40_FT_EXPORT = :NEW.TOT_NUM_40_FT_EXPORT,
                  TOT_CONTAINER_TONNAGE = :NEW.TOT_CONTAINER_TONNAGE,
                  CARGO_DESC = :NEW.CARGO_DESC,
                  CARGO_TONNAGE = :NEW.CARGO_TONNAGE,
                  VOYAGE_TYPE = :NEW.VOYAGE_TYPE,
                  SHIP_OPERATION_TYPE = :NEW.SHIP_OPERATION_TYPE,
                  DECK_CARGO_TONNAGE = :NEW.DECK_CARGO_TONNAGE,
                  STATUS_FOREIGN_COASTAL = :NEW.STATUS_FOREIGN_COASTAL,
                  BALLAST_CARGO_BC = :NEW.BALLAST_CARGO_BC,
                  TRADE_CHANGE = :NEW.TRADE_CHANGE,
                  BERTHING = :NEW.BERTHING,
                  BERTH_TYPE = :NEW.BERTH_TYPE,
                  CHARTERER_NAME = :NEW.CHARTERER_NAME,
                  OIL_CESS_PAID = :NEW.OIL_CESS_PAID,
                  OIL_CESS_PAID_DATE = :NEW.OIL_CESS_PAID_DATE,
                  OIL_CESS_VALID_DATE = :NEW.OIL_CESS_VALID_DATE,
                  PORT_OIL_CESS_PAID = :NEW.PORT_OIL_CESS_PAID,
                  DOUBLE_BANKING = :NEW.DOUBLE_BANKING,
                  FENDERS_NUM = :NEW.FENDERS_NUM,
                  DUMB_VSL_BARGE_TUG = :NEW.DUMB_VSL_BARGE_TUG,
                  PCS_CLIENT_TIME = :NEW.PCS_CLIENT_TIME,
                  MSG_TRAILER_DATE = :NEW.MSG_TRAILER_DATE,
                  ZONE_ID = :NEW.ZONE_ID
          WHERE   CALINF_DOCUMENT_NUMBER = :NEW.CALINF_DOCUMENT_NUMBER
                  AND CALINF_AMENDMENT_NUMBER = :NEW.CALINF_AMENDMENT_NUMBER;
      END IF;
   END IF;

   /*else
     update PO_TH_CALINF_PCS
     set status_flag='N'
     where
      CALINF_DOCUMENT_NUMBER=:NEW.CALINF_DOCUMENT_NUMBER
      and CALINF_AMENDMENT_NUMBER=:NEW.CALINF_AMENDMENT_NUMBER ;

     -- RAISE_APPLICATION_ERROR(-200001,'XXXX');
      --:NEW.STATUS_FLAG := 'N';

   end if;*/
   COMMIT;
EXCEPTION
   WHEN OTHERS
   THEN
      ROLLBACK;
END;
/




