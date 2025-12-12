CREATE OR REPLACE PROCEDURE "RPT_VS037_PROC" (
P_RECORDSET                 OUT         SYS_REFCURSOR,
from_date                   varchar2    default  null,
to_date                     varchar2    default  null
)
is
begin

 OPEN P_RECORDSET FOR 
   select (Select cgm.CARGO_CD_DESC from VS_M_CARGOMST cgm where cgm.CARGO_CD 
 = b.CARGO_DESC) as COMMODITY,
 c.VESSEL_NO, c.VESSEL_NAME, (Select loc.MAN_LOC_CD from VS_MH_LOCMASTER 
 loc where loc.LOCATION_CD = a.LOCATION) as BERTH_NO ,
 sum(QTY) QTY, c.NRT_MT NRT, c.GRT_MT GRT, c.DWT_MT DWT, c.LOA_METER LOA, c.BEAM_METER BEAM
 from PO_TH_LOGSHEET_TR a, PO_TD_LOGSHEET_CAR_TR b,
 VS_VSINFO_ENDR_VW c
 where a.LOG_SHEET_NO = b.LOG_SHEET_NO
 and a.VCN = c.CALINV_VCN
 and LOGSHEET_DATE between to_date(from_date,'dd-mm-rrrr') and 
 to_date(to_date,'dd-mm-rrrr')
 group by b.CARGO_DESC,c.VESSEL_NO, c.VESSEL_NAME,a.LOCATION,c.NRT_MT, 
 c.GRT_MT, c.DWT_MT, c.LOA_METER, c.BEAM_METER
 order by COMMODITY;
end; 
/

