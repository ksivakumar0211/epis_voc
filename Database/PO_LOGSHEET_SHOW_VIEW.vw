CREATE OR REPLACE FORCE VIEW EPISVOC.PO_LOGSHEET_SHOW_VIEW
(VESSEL_NO, VESSEL_NAME, STEAMER_AGENT, FINALIZE_FLAG, VCN, 
 ANCHORAGE_DATE, SAILED_DATE)
AS 
select b.VESSEL_NO,b.VESSEL_NAME,(select agent_nm from po_mh_agent where PARTY_CD=b.PARTY_CD) steamer_agent,
decode(MIN(a.LOG_SHEET_ACTIVITY),'Y','Finalized','N','Not Finalized') FINALIZE_FLAG,
a.VCN, ANCHORAGE_DATE,
(select SAILED_DATE from VS_T_SAIL_OUT where VESSEL_NO=b.VESSEL_NO) SAILED_DATE
from
PO_TH_LOGSHEET_TR a,
VS_VSINFO_ENDR_VW b
where a.vcn=b.CALINV_VCN
and (select SAILED_DATE from VS_T_SAIL_OUT where VESSEL_NO=b.VESSEL_NO) is not null
--AND DECODE (SUBSTR (b.vessel_no, 1, 2), 'ZB', 'ZONE/2', 'ZONE/1') =
--             NVL ((SELECT zone_id
--                     FROM gn_active_session),
 --                 DECODE (SUBSTR (b.vessel_no, 1, 2),'ZB', 'ZONE/2','ZONE/1'))
group by b.VESSEL_NO,b.VESSEL_NAME,a.VCN,b.PARTY_CD,ANCHORAGE_DATE
order by ANCHORAGE_DATE DESC,b.VESSEL_NO
/



