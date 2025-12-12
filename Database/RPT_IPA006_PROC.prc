CREATE OR REPLACE PROCEDURE "RPT_IPA006_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 --OPEN P_RECORDSET FOR
 -- select * from IPA_IDLE_RS_TEMP
--  where TODATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

OPEN P_RECORDSET FOR
select to_char(a.LOGSHEET_DATE,'dd/mm/rrrr HH:MI') todate, b.SFT_STOP_LOG_SRLNO,6 port_code,substr(c.vessel_no,2,1)||substr(c.vessel_no,-4) SHIP_NO,
PO_GET_IPA_INFO_FN('PO_M_REASON','REASON_CD','IPA_REASON_TYPE_CD',b.reason_code) REAS_CODE,d.reason_type_cd REAS_CODEP,b.dtn_duration duration,'N' deleted
from PO_TH_LOGSHEET_TR a, PO_TD_LOGSHEET_SFTSTOP_TR b, vs_vsinfo_vw c,PO_M_Reason d
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and a.VCN=c.CALINV_VCN
and b.REASON_CODE=d.REASON_CD
and a.LOGSHEET_DATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
end ; 
/

