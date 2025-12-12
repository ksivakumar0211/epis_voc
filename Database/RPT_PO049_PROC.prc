CREATE OR REPLACE PROCEDURE "RPT_PO049_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_VESSEL_NAME          varchar2 default null,
P_DATE           varchar2 default null,
P_COMMANDOR_CAPTAIN          varchar2 default null,
P_FLAG         varchar2 default null,
P_NEXT_PORT        varchar2 default null,
P_EGM_NO        varchar2 default null,
P_EGM_DATE        varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_PO049_TEMP
  where upper(VESSEL_NAME) = upper(P_VESSEL_NAME)
  AND TO_DATE(DATE_2,'DD-MM-RRRR') = TO_DATE(P_DATE,'DD-MM-RRRR')
  and upper(COMMANDOR_CAPTAIN) = upper(P_COMMANDOR_CAPTAIN)
  and upper(FLAG) = upper(P_FLAG)
  and upper(NEXT_PORT) = upper(P_NEXT_PORT)
  and EGM_NO = P_EGM_NO
  and TO_DATE(EGM_DATE,'DD-MM-RRRR') = TO_DATE(P_EGM_DATE,'DD-MM-RRRR')
  ORDER BY BL_NO;
 
end ; 
/

