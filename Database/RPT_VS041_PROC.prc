CREATE OR REPLACE PROCEDURE "RPT_VS041_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_certificate_no               varchar2,
p_subreport_id       number)
is
begin
if p_subreport_id = 1 then
 OPEN P_RECORDSET FOR


  select
  a.CAPTAIN_NAME CAPTAIN_NAME,
  (select vw.MT_MV||' '||vw.VESSEL_NAME from VS_VSINFO_VW vw where VESSEL_NO = a.VESSEL_NO) MV_MV_SS,
  (select lfrom.LOCATION_NAME from VS_MH_LOCMASTER lfrom WHERE lfrom.LOCATION_CD = a.FROM_LOCATION_CD) PILOTED_FROM,
  (select lto.LOCATION_NAME from VS_MH_LOCMASTER lto WHERE lto.LOCATION_CD = a.TO_LOCATION_CD) PILOTED_TO,
  to_char(PILOT_BOARD_DT,'dd-mm-rrrr hh24:mi') BOARDED_AT,
  to_char(VESSEL_VACATE_DT,'dd-mm-rrrr hh24:mi') BERTH_AT,
  to_char(PILOT_WORK_COMPL_DT,'dd-mm-rrrr hh24:mi') WORK_AT,
  to_char(a.DETEN_FROM_DT,'dd-mm-rrrr hh24:mi') DET_HOUR_FROM,
  to_char(a.DETEN_UPTO_DT,'dd-mm-rrrr hh24:mi') DET_HOUR_TO,
  to_char(VESSEL_SECURED_DT,'dd-mm-rrrr hh24:mi') VESSEL_SECURED_DT,
  a.DRAUGHT_FWD DRAUGHT_FORWARD,
  a.DRAUGHT_AFT DRAUGHT_AFT,
  (select p.PILOT_NM from VS_M_PILOT p where p.PILOT_CD = a.PILOT_CD) PILOT_NAME,
  null MASTER_NAME,
  to_char(a.SHIFT_PILOTAGE_CERTF_DT,'dd-mm-rrrr') T_DATE ,
  a.SHIFT_PILOTAGE_CERTF_NO CERTIFICATE_NO
  from VS_T_SHIFT_PILOTAGE_CERTF a
WHERE a.SHIFT_PILOTAGE_CERTF_NO=trim(P_CERTIFICATE_NO);

--select * from RPT_VS041_TEMP where trim(certificate_no) = trim(P_CERTIFICATE_NO);

elsif p_subreport_id = 2 then
  OPEN P_RECORDSET FOR
  select (SELECT tug.TUG_NM  FROM VS_M_TUG tug WHERE tug.TUG_CD = b.TUG_CD) COL1,
  null COL2,
  null COL3,
  null T_DATE,
  SHIFT_PILOTAGE_CERTF_NO CERTIFICATE_NO
  from VS_TD_SHIFT_PILOTAGE_CERTF b
  WHERE b.SHIFT_PILOTAGE_CERTF_NO=trim(P_CERTIFICATE_NO);

  --select * from RPT_VS041_TEMP_1 where trim(certificate_no) = trim(P_CERTIFICATE_NO);
end if;

end ; 
/

