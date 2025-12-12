CREATE OR REPLACE TRIGGER EPISVOC."VS_ASSTDTL_ENDR_INST_TGR" AFTER INSERT ON EPISVOC.VS_TH_BILL_ENDR FOR EACH ROW
DECLARE  

BEGIN



IF INSERTING THEN

 
      INSERT INTO VS_TD_BILL_ENDR_ASSTDTL
                       (BILL_ENDR_NO ,  
                        BILL_ASST_NO ,       
                        BILL_ASST_DT ,
                        PARTY_CD     ,
                        INVOICE_NO   ,
                        INVOICE_DT   ,
                        BILLING_MODE_FLAG ,
                        TOTAL_BILL_DUE_AMT,
                        EXCHANGE_SL_NO ,
                        CREATED_BY ,
                        CREATED_ON ,
                        MODIFIED_BY ,
                        MODIFIED_ON   ) 
                        SELECT 
                            :new.BILL_ENDR_NO,
                            BILL_ASST_NO,
                            BILL_ASST_DT,
                            PARTY_CD,
                            INVOICE_NO,
                            INVOICE_DT,
                            BILLING_MODE_FLAG,
                            TOTAL_BILL_DUE_AMT,
                            EXCHANGE_SL_NO,
                            CREATED_BY ,
                            CREATED_ON ,
                            MODIFIED_BY ,
                            MODIFIED_ON 
                            FROM VS_TH_BILL_ASST
                            WHERE VESSEL_NO = :new.VESSEL_NO;
                    
END IF; 
end;
/

ALTER TRIGGER EPISVOC.VS_ASSTDTL_ENDR_INST_TGR DISABLE
/




