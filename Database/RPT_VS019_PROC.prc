CREATE OR REPLACE PROCEDURE "RPT_VS019_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_certificate_no               varchar2,
p_subreport_id       number)
is
begin
if p_subreport_id = 1 then
 OPEN P_RECORDSET FOR
 select 
   a.CAPTAIN_NAME PILOT_NAME,       
  (select vw.MT_MV||' '||vw.VESSEL_NAME from VS_VSINFO_VW vw where VESSEL_NO = a.VESSEL_NO) MV_MT ,            
  (select loc.LOCATION_NAME from VS_MH_LOCMASTER loc where loc.LOCATION_CD = TO_LOCATION_CD) as OUTWARDS_ROAD_TO,  
  a.LENGTH_OUT_ANCH LENGTH_OA,         
  a.BEAM BEAM,              
  a.GRT GROSS_TONNAGE,     
  a.NRT NETT_TONNAGE,      
  to_char(PILOT_BOARD_DT,'dd-mm-rrrr hh24:mi') BOARDED_AT,        
  to_char(VESSEL_ALONG_BERTH_DT, 'dd-mm-rrrr hh24:mi') BERTH_AT,          
  to_char(PILOT_WORK_COMPL_DT, 'dd-mm-rrrr hh24:mi') WORK_AT,           
  to_char(a.DETEN_FROM_DT, 'dd-mm-rrrr hh24:mi') DET_HR_FROM ,      
  to_char(a.DETEN_UPTO_DT, 'dd-mm-rrrr hh24:mi') DET_HR_TO,         
  a.DRAUGHT_FWD DRAUGHT_FORWARD,   
  a.DRAUGHT_AFT DRAUGHT_AFT,
  to_char(a.ANCH_WEIGH_DT,'dd-mm-rrrr hh24:mi') ANCH_WEIGH_DT,       
  CREATED_ON T_DATE,            
  (select p.PILOT_NM from VS_M_PILOT p where p.PILOT_CD = a.PILOT_CD) PILOT_NAME2,       
  null MASTER_NAME,       
  null M_TS,              
  IW_PILOTAGE_CERTF_NO CERTIFICATE_NO    
  from VS_T_IW_PILOTAGE_CERTF a 
WHERE a.IW_PILOTAGE_CERTF_NO=trim(p_certificate_no);
 
--  select * from RPT_VS019_TEMP where trim(certificate_no) = trim(p_certificate_no);
elsif p_subreport_id = 2 then
  OPEN P_RECORDSET FOR
  select (SELECT tug.TUG_NM  FROM VS_M_TUG tug WHERE tug.TUG_CD = b.TUG_CD) COL1,
  null COL2,
  null COL3,
  CREATED_ON T_DATE,
  IW_PILOTAGE_CERTF_NO CERTIFICATE_NO
from VS_TD_IW_PILOTAGE_CERTF b
WHERE  b.IW_PILOTAGE_CERTF_NO=trim(p_certificate_no);

  --select * from RPT_VS019_TEMP_1 where trim(certificate_no) = trim(p_certificate_no);
end if;
end ; 
/

