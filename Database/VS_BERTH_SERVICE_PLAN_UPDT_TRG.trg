CREATE OR REPLACE TRIGGER EPISVOC."VS_BERTH_SERVICE_PLAN_UPDT_TRG" 
   AFTER INSERT OR UPDATE
   ON EPISVOC.VS_TD_BERTH_MEETING    FOR EACH ROW
DECLARE
   l_WHARF_CRANE_AVL_FLAG   CHAR (1);
BEGIN
   SELECT   WHARF_CRANE_AVL_FLAG
     INTO   l_WHARF_CRANE_AVL_FLAG
     FROM   vs_mh_locmaster
    WHERE   LOCATION_CD = :new.loc_cd_to;


   IF INSERTING
   THEN
      IF :new.MOVEMENT_TYPE = 'I'
      THEN
         INSERT INTO VS_TD_SERVICE_PLAN
            SELECT   B.CALINV_VCN,
                     B.SERV_REQ_ID,
                     B.SERV_REQ_AMENDMENT_NO + 1,
                     B.SERV_REQ_DATE,
                     B.PARTY_CD,
                     B.REQVAC_DOCUMENT_NUMBER,
                     B.REQVAC_AMENDMENT_NUMBER,
                     B.SERVICE_CD,
                     B.STATUS_FOREIGN_COASTAL,
                     B.REF_SERV_REQ_ID,
                     B.TOTAL_QTY,
                     B.UOM_CD,
                     B.STATUS_FLAG,
                     NULL BILL_ASST_NO,
                     NULL BILL_ASST_DT,
                     B.DEL_FLAG,
                     B.RATE_CD,
                     B.NO_OF_TUG_BARGE,
                     B.PORT_CONV_FLAG,
                     B.LOC_CAT_CD1,
                     B.LOC_CAT_CD2,
                     :new.LOC_CD_FROM,
                     :new.LOC_CD_TO,
                     B.REMARKS,
                     DECODE (:new.MOVEMENT_TYPE_FLAG, 'C', 'Y', 'N'),
                     :new.BERTH_TYPE_FLAG,
                     B.PORT_PREMISIS_FLAG,
                     DECODE (:new.MOVEMENT_PURPOSE_FLAG, 'P', 'Y', 'N'),
                     B.BALLAST_RESHIP_UNSHIP_FLAG,
                     B.CARGO_TONNAGE,
                     B.DECK_CARGO_TONNAGE,
                     B.LAST_VISIT_DT,
                     B.TOWAGE_FLAG,
                     l_WHARF_CRANE_AVL_FLAG,
                     B.NW_PERIOD_HDAY_FLAG,
                     :new.REF_VESSEL_NO,
                     B.CREATED_BY,
                     B.CREATED_On,
                     :new.CREATED_BY,
                     :new.CREATED_ON,
                     :new.PLAN_TIME_IN,
                     :new.PLAN_TIME_OUT,
                     B.CANCEL_SERVICE_CD,
                     B.MORE_THAN_10TON_FLAG,
                     B.HARBOUR_TYPE
              FROM   VS_TH_SERVICE_PLAN a, VS_TD_SERVICE_PLAN b
             WHERE   a.CALINV_VCN = b.CALINV_VCN
                     AND a.VESSEL_NO = :new.VESSEL_NO
                     AND (b.SERV_REQ_ID, b.SERV_REQ_AMENDMENT_NO) IN
                              (  SELECT   c.SERV_REQ_ID,
                                          MAX (c.SERV_REQ_AMENDMENT_NO)
                                   FROM   VS_TD_SERVICE_PLAN c
                                  WHERE   c.SERV_REQ_ID LIKE '%BHC'
                                          AND c.SERV_REQ_ID =
                                                (SELECT   MAX (c.SERV_REQ_ID)
                                                   FROM   VS_TD_SERVICE_PLAN c,
                                                          VS_TH_SERVICE_PLAN d
                                                  WHERE   c.CALINV_VCN =
                                                             d.CALINV_VCN
                                                          AND c.SERV_REQ_ID LIKE
                                                                '%BHC'
                                                          AND d.VESSEL_NO =
                                                                :new.VESSEL_NO)
                               GROUP BY   c.SERV_REQ_ID);
                               
          UPDATE   VS_TD_BERTH_PLAN A
            SET   A.PLAN_SL_NO = :new.PLAN_SL_NO,
                  A.MOVEMENT_TYPE = :new.MOVEMENT_TYPE,
                  A.LOC_CD_FROM = :new.LOC_CD_FROM,
                  A.LOC_CD_TO = :new.LOC_CD_TO,
                  A.PLAN_TIME_OUT = :new.PLAN_TIME_OUT,
                  A.PLAN_TIME_IN = :new.PLAN_TIME_IN,
                  A.BOLLARD_FROM = :new.BOLLARD_FROM,
                  A.BOLLARD_TO = :new.BOLLARD_TO,
                  A.MOVEMENT_PURPOSE_FLAG = :new.MOVEMENT_PURPOSE_FLAG,
                  A.BERTH_TYPE_FLAG = :new.BERTH_TYPE_FLAG,
                  A.MODIFIED_BY = :new.CREATED_BY,
                  A.MODIFIED_ON = :new.CREATED_ON,
                  A.PLAN_SL_AMD_NO = :new.PLAN_SL_AMD_NO,
                  A.MOVEMENT_TYPE_FLAG = :new.MOVEMENT_TYPE_FLAG,
                  A.REF_VESSEL_NO = :new.REF_VESSEL_NO
          WHERE   A.VESSEL_NO = :new.VESSEL_NO
                  AND A.PLAN_SL_NO = (SELECT   MAX (PLAN_SL_NO)
                                        FROM   VS_TD_BERTH_PLAN
                                       WHERE   VESSEL_NO = :new.VESSEL_NO)
                  AND A.PLAN_SL_AMD_NO =
                        (SELECT   MAX (PLAN_SL_AMD_NO)
                           FROM   VS_TD_BERTH_PLAN
                          WHERE   VESSEL_NO = :new.VESSEL_NO
                                  AND PLAN_SL_NO = A.PLAN_SL_NO);                     
      ELSE
         UPDATE   VS_TD_BERTH_PLAN A
            SET   A.PLAN_SL_NO = :new.PLAN_SL_NO,
                  A.MOVEMENT_TYPE = :new.MOVEMENT_TYPE,
                  A.LOC_CD_FROM = :new.LOC_CD_FROM,
                  A.LOC_CD_TO = :new.LOC_CD_TO,
                  A.PLAN_TIME_OUT = :new.PLAN_TIME_OUT,
                  A.PLAN_TIME_IN = :new.PLAN_TIME_IN,
                  A.BOLLARD_FROM = :new.BOLLARD_FROM,
                  A.BOLLARD_TO = :new.BOLLARD_TO,
                  A.MOVEMENT_PURPOSE_FLAG = :new.MOVEMENT_PURPOSE_FLAG,
                  A.BERTH_TYPE_FLAG = :new.BERTH_TYPE_FLAG,
                  A.MODIFIED_BY = :new.CREATED_BY,
                  A.MODIFIED_ON = :new.CREATED_ON,
                  A.PLAN_SL_AMD_NO = :new.PLAN_SL_AMD_NO,
                  A.MOVEMENT_TYPE_FLAG = :new.MOVEMENT_TYPE_FLAG,
                  A.REF_VESSEL_NO = :new.REF_VESSEL_NO
          WHERE   A.VESSEL_NO = :new.VESSEL_NO
                  AND A.PLAN_SL_NO = (SELECT   MAX (PLAN_SL_NO)
                                        FROM   VS_TD_BERTH_PLAN
                                       WHERE   VESSEL_NO = :new.VESSEL_NO)
                  AND A.PLAN_SL_AMD_NO =
                        (SELECT   MAX (PLAN_SL_AMD_NO)
                           FROM   VS_TD_BERTH_PLAN
                          WHERE   VESSEL_NO = :new.VESSEL_NO
                                  AND PLAN_SL_NO = A.PLAN_SL_NO);
      END IF;
   END IF;
END;
/




