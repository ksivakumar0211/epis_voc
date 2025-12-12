CREATE OR REPLACE PROCEDURE "RPT_VS040_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_certificate_no               varchar2,
p_subreport_id       number)
is
begin
if p_subreport_id = 1 then

 OPEN P_RECORDSET FOR
select 
  a.CAPTAIN_NAME CAPTAIN_NAME,         
  (select vw.MT_MV||' '||vw.VESSEL_NAME from VS_VSINFO_VW vw where VESSEL_NO = a.VESSEL_NO) MV_MT     ,           
  (select lto.LOCATION_NAME from VS_MH_LOCMASTER lto WHERE lto.LOCATION_CD = a.FROM_LOCATION_CD) OUTWARDS_ROAD_TO,     
  to_char(PILOT_BOARD_DT,'dd-mm-rrrr hh24:mi') BOARDED_AT,           
  to_char(BERTH_VACATE_DT,'dd-mm-rrrr hh24:mi') BERTH_VACATED_AT     ,
  to_char(PILOT_DISEM_DT,'dd-mm-rrrr hh24:mi') DISEMBARKED_AT,       
  to_char(a.DETEN_FROM_DT,'dd-mm-rrrr hh24:mi') DET_HR_FROM,          
  to_char(a.DETEN_UPTO_DT,'dd-mm-rrrr hh24:mi') DET_HR_TO,            
  a.DRAUGHT_FWD DRAUGHT_FORWARD,      
  a.DRAUGHT_AFT DRAUGHT_AFT,          
  OW_PILOTAGE_CERTF_DT T_DATE,               
  (select p.PILOT_NM from VS_M_PILOT p where p.PILOT_CD = a.PILOT_CD) PILOT_NAME2,          
  null MASTER_NAME,          
  null PAPERS_VALID,         
  PORT_CLR_DONE_FLAG PORT_CLEARANCE,       
  null CUSTOM_CLEARANCE_NO,  
  OW_PILOTAGE_CERTF_DT CUSTOM_CLEARANCE_DT,  
  OW_PILOTAGE_CERTF_NO CERTIFICATE_NO       
from VS_T_OW_PILOTAGE_CERTF a 
WHERE a.OW_PILOTAGE_CERTF_NO=trim(p_certificate_no);
 
 -- select * from RPT_VS040_TEMP where trim(certificate_no) = trim(p_certificate_no);
elsif p_subreport_id = 2 then
  OPEN P_RECORDSET FOR
  select (SELECT tug.TUG_NM  FROM VS_M_TUG tug WHERE tug.TUG_CD = b.TUG_CD) COL1            ,
  null COL2            ,
  null T_DATE          ,
  OW_PILOTAGE_CERTF_NO CERTIFICATE_NO  
  from VS_TD_OW_PILOTAGE_CERTF b
WHERE  b.OW_PILOTAGE_CERTF_NO=trim(p_certificate_no);

--select * from RPT_VS040_TEMP_1 where trim(certificate_no) = trim(p_certificate_no);
end if;
end ; 
/

