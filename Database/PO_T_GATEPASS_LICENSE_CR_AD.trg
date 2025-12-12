CREATE OR REPLACE TRIGGER EPISVOC.PO_T_GATEPASS_LICENSE_CR_AD before delete
ON EPISVOC.PO_T_GATEPASS_LICENSE_CR  
for each row
declare
begin
  insert into 
  PO_T_GATEPASS_LICENSE_CR_AUDIT
  values(
  :old.GATEPASS_LICENSE_ID  ,
  :old.CFS_NO               ,
  :old.CFS_DATE             ,
  :old.GATEPASS_NO          ,
  :old.PASSRATE_CODE        ,
  :old.SHIFT_CODE           ,
  :old.LOCATION             ,
  :old.CANCEL               ,
  :old.CHARGABLE            ,
  :old.PERIOD               ,
  :old.RATE                 ,
  :old.PERSON_NAME          ,
  :old.NO_OF_PERSON         ,
  :old.AGENT_CD             ,
  :old.VEHICLE_PVT_EQUIP    ,
  :old.DESCRIPTION          ,
  :old.VALID_FROM           ,
  :old.VALID_TO             ,
  :old.AMOUNT               ,
  :old.PURPOSE              ,
  :old.PLACE_OF_OPERATION   ,
  :old.CREATED_BY           ,
  :old.CREATED_ON           ,
  :old.MODIFIED_BY          ,
  :old.MODIFIED_ON          ,
  :old.ZONE_ID              ,
  :old.CATEGORY             ,
  :old.ST_AMOUNT            ,
  :old.TOT_AMOUNT           ,
  :old.REM_CLOSE_DAY_FLG    ,
  :old.IN_OUT               
  );

end;
/




