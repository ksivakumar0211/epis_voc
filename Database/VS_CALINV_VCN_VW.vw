CREATE OR REPLACE FORCE VIEW EPISVOC.VS_CALINV_VCN_VW
(CALINV_VCN, VESSEL_NAME, STATUS_FOREIGN_COASTAL, STATUS_FOREIGN_COASTAL_DESC, VESSEL_TYPE_CODE, 
 VESSEL_TYPE, ACTUAL_TIME_IN, ACTUAL_TIME_OUT, CALINF_DOCUMENT_NUMBER, ZONE_ID)
AS 
SELECT   DISTINCT
              a.CALINV_VCN,
              b.VESSEL_NAME,
              a.STATUS_FOREIGN_COASTAL,
              DECODE (a.STATUS_FOREIGN_COASTAL,
                      'F',
                      'Foreign',
                      'C',
                      'Coastal')
                 STATUS_FOREIGN_COASTAL_DESC,
              b.VESSEL_TYPE_CODE,
              (SELECT   VSL_TYPE_NAME
                 FROM   VS_M_VESSELTYPE
                WHERE   VSL_TYPE_CD = b.VESSEL_TYPE_CODE)
                 VESSEL_TYPE,
              (SELECT   MIN (ACTUAL_TIME_IN)
                 FROM   VS_T_VESSEL_NUMBER c, VS_TD_BERTH_ACTUAL d
                WHERE   c.CALINV_VCN = a.CALINV_VCN
                        AND d.VESSEL_NO = c.VESSEL_NO)
                 ACTUAL_TIME_IN,
              (SELECT   MAX (ACTUAL_TIME_OUT)
                 FROM   VS_T_VESSEL_NUMBER c, VS_TD_BERTH_ACTUAL d
                WHERE   c.CALINV_VCN = a.CALINV_VCN
                        AND d.VESSEL_NO = c.VESSEL_NO)
                 ACTUAL_TIME_OUT,--nvl(C.ANCHORAGE_DT,E.BERTHING_DATE) as ANCHORAGE_DT,D.SAILED_DATE,
                 a.CALINF_DOCUMENT_NUMBER,
                 a.ZONE_ID
       FROM   PO_T_CALINV_PCS a, VS_TH_VESPRO_VESSEL_DETAILS b, 
       VS_T_VESSEL_ARRIVAL c --VS_T_SAIL_OUT d, VS_VSINFO_VW e
      WHERE       NVL (a.CALINF_CLOSURE, 'N') != 'Y'
              AND a.IMO_NUMBER = b.IMO_NUMBER
              AND a.STATUS_FLAG = 'S' -- and A.CALINV_VCN=E.CALINV_VCN and 
            --  E.VESSEL_NO=D.VESSEL_NO and E.VESSEL_NO=C.VESSEL_NO 
   ORDER BY   CALINV_VCN DESC
/



