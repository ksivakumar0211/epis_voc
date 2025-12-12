CREATE OR REPLACE FORCE VIEW EPISVOC.PO_VESSEL_INFO_VW
(CALINV_VCN, VESSEL_NAME, STATUS_FOREIGN_COASTAL, STATUS_FOREIGN_COASTAL_DESC, VESSEL_TYPE_CODE, 
 VESSEL_TYPE, VESSEL_NO)
AS 
select "CALINV_VCN","VESSEL_NAME","STATUS_FOREIGN_COASTAL","STATUS_FOREIGN_COASTAL_DESC","VESSEL_TYPE_CODE","VESSEL_TYPE","VESSEL_NO" from (
SELECT   DISTINCT a.CALINV_VCN,
                     b.VESSEL_NAME,
                     STATUS_FOREIGN_COASTAL,
                     DECODE (STATUS_FOREIGN_COASTAL,
                             'F',
                             'Foreign',
                             'C',
                             'Costal')
                        STATUS_FOREIGN_COASTAL_DESC,
                     b.VESSEL_TYPE_CODE,
                     (SELECT   VSL_TYPE_NAME
                        FROM   VS_M_VESSELTYPE
                       WHERE   VSL_TYPE_CD = b.VESSEL_TYPE_CODE)
                        VESSEL_TYPE,
                        (select VESSEL_NO from VS_T_VESSEL_NUMBER c where CALINV_VCN=a.CALINV_VCN
                        --AND decode(substr(c.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')=nvl((select ZONE_ID from GN_ACTIVE_SESSION),decode(substr(c.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1'))
                        ) VESSEL_NO
     FROM   PO_T_CALINV_PCS a, VS_TH_VESPRO_VESSEL_DETAILS b
    WHERE   a.IMO_NUMBER = b.IMO_NUMBER
         AND CALINV_AMENDMENT_NUMBER =
                  (SELECT   MAX (CALINV_AMENDMENT_NUMBER)
                     FROM   PO_T_CALINV_PCS
                    WHERE   CALINV_VCN = a.CALINV_VCN) order by CALINV_VCN desc
)
where VESSEL_NO is not null
--and decode(substr(VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')=nvl((select ZONE_ID from GN_ACTIVE_SESSION),decode(substr(VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1'))
/



