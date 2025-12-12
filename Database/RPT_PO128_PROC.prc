CREATE OR REPLACE PROCEDURE EPISVOC.RPT_PO128_PROC (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_FROM_DATE IN VARCHAR2,
           P_TO_DATE IN VARCHAR2,
           P_SUBREPORT VARCHAR2 DEFAULT null
                           )
IS
BEGIN
 
if p_subreport = 2 then  --- Report Abstruct 
  
  OPEN P_RECORDSET FOR
  select VESSEL_NO,VESSEL_NAME,PRE_POST_DURING,sum(IDLE_HOURS) IDLE_HOURS
  from
  (select 
  (select LOCATION_NAME from VS_MH_LOCMASTER where LOCATION_CD=LOCATION) BERTH, 
  LOGSHEET_DATE LOG_DATE ,
  SHIFT    ,
  VESSEL_NO ,
  VESSEL_NAME,
  (select MAX((select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_DESC)) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=l.LOG_SHEET_NO ) CARGO , 
  (select MAX((select QTY_MT from vs_m_cargomst where CARGO_CD=CARGO_DESC)) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=l.LOG_SHEET_NO )  QTY_MT,
  f.REASON_DESC IDLE_REASON ,
  FROM_TIME IDLE_FROM   ,
  UPTO_TIME IDLE_TO     ,
  sum(DTN_DURATION) IDLE_HOURS  ,
  s.REMARKS     ,
  decode(f.AUTHORISED_BY,'PR','Pre-Commencement','DU','During','PO','Post Completion') PRE_POST_DURING  ,
   SAILED_DT   
  from PO_TD_LOGSHEET_SFTSTOP_TR s,
  PO_TH_LOGSHEET_TR  l,po_m_reason f ,VS_VSINFO_VW V 
  where s.LOG_SHEET_NO=l.LOG_SHEET_NO   
  AND V.CALINV_VCN=L.VCN
  and f.REASON_CD=s.REASON_CODE 
  group by  
  l.LOG_SHEET_NO ,
  LOCATION,
  LOGSHEET_DATE ,
  SHIFT,
  VESSEL_NO ,
  VESSEL_NAME,
  CARGO_DESC, 
  CARGO_TONNAGE,
  f.REASON_DESC,
  FROM_TIME,
  UPTO_TIME,
  s.REMARKS,
  AUTHORISED_BY,
  SAILED_DT
  )
  where TO_DATE(LOG_DATE,'dd-mm-rrrr') between TO_DATE(p_from_date,'dd-mm-rrrr') and TO_DATE(p_to_date,'dd-mm-rrrr')
  group by VESSEL_NO,VESSEL_NAME,PRE_POST_DURING;
  
else  --Main Report Body 
    OPEN P_RECORDSET FOR
  select * from
  (select 
  (select LOCATION_NAME from VS_MH_LOCMASTER where LOCATION_CD=LOCATION) BERTH, 
  LOGSHEET_DATE LOG_DATE ,
  SHIFT    ,
  VESSEL_NO ,
  VESSEL_NAME,
  (select MAX((select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_DESC)) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=l.LOG_SHEET_NO ) CARGO , 
  (select MAX((select QTY_MT from vs_m_cargomst where CARGO_CD=CARGO_DESC)) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=l.LOG_SHEET_NO )  QTY_MT,
  f.REASON_DESC IDLE_REASON ,
  FROM_TIME IDLE_FROM   ,
  UPTO_TIME IDLE_TO     ,
  sum(DTN_DURATION) IDLE_HOURS  ,
  s.REMARKS     ,
  decode(f.AUTHORISED_BY,'PR','Pre-Commencement','DU','During','PO','Post Completion') PRE_POST_DURING  ,
   SAILED_DT   
  from PO_TD_LOGSHEET_SFTSTOP_TR s,
  PO_TH_LOGSHEET_TR  l,po_m_reason f ,VS_VSINFO_VW V 
  where s.LOG_SHEET_NO=l.LOG_SHEET_NO   
  AND V.CALINV_VCN=L.VCN
  and f.REASON_CD=s.REASON_CODE 
  AND TO_DATE(LOGSHEET_DATE,'dd-mm-rrrr') between TO_DATE(p_from_date,'dd-mm-rrrr') and TO_DATE(p_to_date,'dd-mm-rrrr')
  group by  
  l.LOG_SHEET_NO ,
  LOCATION,
  LOGSHEET_DATE ,
  SHIFT,
  VESSEL_NO ,
  VESSEL_NAME,
  CARGO_DESC, 
  CARGO_TONNAGE,
  f.REASON_DESC,
  FROM_TIME,
  UPTO_TIME,
  s.REMARKS,
  AUTHORISED_BY,
  SAILED_DT
  )
  where TO_DATE(LOG_DATE,'dd-mm-rrrr') between TO_DATE(p_from_date,'dd-mm-rrrr') and TO_DATE(p_to_date,'dd-mm-rrrr');
END IF;

END; 
/

