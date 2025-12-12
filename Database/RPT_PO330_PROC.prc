CREATE OR REPLACE PROCEDURE EPISVOC.RPT_PO330_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_date              varchar2 default null,
p_shift             varchar2 default null
)
is
begin

OPEN P_RECORDSET FOR
select LOGSHEET_DATE,SHIFT,VESSEL_NO,VESSEL_NAME,GANG_NO,(select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=b.CARGO_DESC ) CARGO_DESC,QTY_MT
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_CAR_TR b,
vs_vsinfo_vw v
where  a.LOG_SHEET_NO=b.LOG_SHEET_NO
and to_date(LOGSHEET_DATE,'dd/mm/rrrr') = to_date(P_DATE,'dd/mm/rrrr') 
and SHIFT = P_shift
order by VESSEL_NO, CARGO_DESC,GANG_NO;
    
 
end; 
/

