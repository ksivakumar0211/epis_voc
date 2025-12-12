CREATE OR REPLACE PROCEDURE "RPT_IPA003_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 --OPEN P_RECORDSET FOR
  --select * from IPA_ARR_REAS_TEMP
  --where TODATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

     OPEN P_RECORDSET FOR
    select to_char(a.CREATED_ON,'dd/mm/yyyy') TODATE,6 PORT_CODE,substr(b.vessel_no,2,1)||substr(b.vessel_no,-4) SHIP_NO,c.SL_NO SR_NO,PO_GET_IPA_INFO_FN('VS_M_DETENTION','DTN_CD','IPA_DETENTION_CD',c.DTN_CD)  REAS_CODE,
round((c.end_time-c.start_time),2) DURATION,'N' DELETEDD
from VS_TH_DETENTION a,vs_vsinfo_vw b,VS_TD_DETENTION c
where a.vessel_no = b.vessel_no
and a.DTN_ID = c.DTN_ID
 and a.created_on between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');


end ; 
/

