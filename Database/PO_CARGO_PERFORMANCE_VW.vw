CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CARGO_PERFORMANCE_VW
(VESSEL_NO, O_D, U_D, LOGSHEET_DATE, LOC, 
 DRAFT, VESSEL_NAME, LOA_METER, CARGO_DESC, NORMS, 
 QTY, L_D, STAGT, BER_QTY, HOOK_I, 
 HOOK_II, HOOK_III, CAS)
AS 
(select a.vessel_no,A.QTY as O_D,sum(a.QTY) over (PARTITION BY a.vessel_no order by a.vessel_no) as u_d,
LOGSHEET_DATE,(select MAN_LOC_CD from vs_mh_locmaster where LOCATION_NAME=a.LOCATION) as loc,
(select MIN_DRAFT_REQ from vs_mh_locmaster where LOCATION_NAME=LOCATION) as draft,b.VESSEL_NAME,
b.LOA_METER,a.CARGO_DESC,(select NORMS from vs_m_cargomst where CARGO_CD_DESC= a.CARGO_DESC) as norms,
QTY,IMPORT_EXPORT as L_D,(select agent_nm from po_mh_agent where party_cd=b.party_cd) as StAgt,
c.TOT_CAR_TONN as ber_qty,
(select max(hook_num) from po_logsheet_hd_vw where vessel_no=a.vessel_no and LOGSHEET_DATE=a.LOGSHEET_DATE and shift=1) as hook_I,
(select max(hook_num) from po_logsheet_hd_vw where vessel_no=a.vessel_no and LOGSHEET_DATE=a.LOGSHEET_DATE and shift=2) as hook_II,
(select max(hook_num) from po_logsheet_hd_vw where vessel_no=a.vessel_no and LOGSHEET_DATE=a.LOGSHEET_DATE and shift=3) as hook_III,
(select actual_time_in from VS_TD_BERTH_ACTUAL d where d.vessel_no=a.vessel_no and 
(select LOCATION_NAME from vs_mh_locmaster where LOCATION_CD=d.LOC_CD_TO)=a.LOCATION and to_date(ACTUAL_TIME_IN,'dd-mm-yyyy')=LOGSHEET_DATE) as CAS
from po_logsheet_hd_vw a, vs_vsinfo_vw b,VS_TD_BERMAN_CAR_PCS c
where a.vessel_no=b.vessel_no and B.CALINV_VCN=c.vcn) --group by a.vessel_no)
/



