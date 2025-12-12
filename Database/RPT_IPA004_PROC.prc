CREATE OR REPLACE PROCEDURE "RPT_IPA004_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

-- OPEN P_RECORDSET FOR
 -- select * from IPA_CARGO_P_TEMP
 -- where TODATE between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');

OPEN P_RECORDSET FOR
select to_char(a.logsheet_date,'dd/mm/yyyy') todate,6 PORT_CODE ,(substr(b.vessel_no,2,1) || substr(b.vessel_no,-4)) SHIP_NO, c.CARGO_LOG_SRLNO SNO,
b.STATUS_FOREIGN_COASTAL CARGO_CLAS,PO_GET_IPA_INFO_FN('VS_M_CARGOMST','CARGO_CD','IPA_CARGO_CD',d.cargo_cd) CARGO_CODE,decode(b.SHIP_OPERATION_TYPE,'Import','UL','L') OPERATION,
decode(e.CARGO_CATEGORY,'Dry Bulk','BDB','Break Bulk','BMD','Liquid Bulk','LBC','BBC') PACKAGING,sum(c.QTY_MT) QUANTITY,
c.QTY_MT O_D_CARGO,1 BERTH_AT,1 PUBLIC_PVT,1 NUMBERS,'N' DELETEDD,d.CARGO_CD_DESC CARGO_DESC
from PO_TH_LOGSHEET_TR a,vs_vsinfo_vw b,PO_TD_LOGSHEET_CAR_TR c,vs_m_cargomst d,vs_m_cargotype e
where a.vcn=b.CALINV_VCN
and a.log_sheet_no=c.LOG_SHEET_NO
and c.CARGO_DESC=d.CARGO_CD
and d.CARGO_TYPE_CD=e.CARGO_TYPE_CD
and a.logsheet_date between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
group by a.logsheet_date,b.vessel_no, c.CARGO_LOG_SRLNO,b.STATUS_FOREIGN_COASTAL,d.cargo_cd,b.SHIP_OPERATION_TYPE,e.CARGO_CATEGORY,d.CARGO_CD_DESC,c.QTY_MT;

end ; 
/

