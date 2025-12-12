CREATE OR REPLACE TRIGGER EPISVOC.CT_T_CONT_EIR_UPDT_TRG after insert or update ON EPISVOC.CT_T_CONT_IN_PORT_AREA_EIR for each row
begin

if inserting and :new.CHIT_NO is not null then   
   insert into CT_T_CONTAINER_IN_PORT_AREA
   values(:new.CHIT_NO,:new.VEHICLE_NO,:new.FROM_LOC_ID,:new.TO_LOC_ID,nvl(:new.VESSEL_NO,''),:new.PARTY_CD,nvl(:new.ORIGIN_PORT,''),nvl(:new.TRN_SHP_PORT,''),
           null,'N',null,null,:new.IMP_EXP_TRNS,:new.EIR,null,:new.GATE_IN_DATE_TIME,:new.GATE_OUT_DATE_TIME,null,null,null,null,null,null,null,null,
          :new.CONTAINER_NO,:new.CONTAINER_SIZE,:new.LOADING_STATUS,nvl(:new.CARGO_CODE,''),nvl(:new.BAGS,0),:new.FOREIGN_COASTAL_FLAG,:new.QUANTITY,
          :new.ICD_CFS_FSC_NONE,:new.HAZARDOUS,:new.CUSTOMS_EXAMINATIONS,:new.REFFER_CONT_FLG,null,:new.SICAL_VOYAGE_NO,:new.SICAL_VESSEL_NAME,
          :new.SAP_LINE_CD,:new.SICAL_LINE_NAME,null,:new.SICAL_AGENT_CODE,:new.SECURITY_WALL,:new.IN_PORT_STATUS,'EIRDATA',sysdate,null,null,:new.RENT_ID,
           null,null,:new.DEL_FLAG,:new.TERMINAL_OPERATOR,:new.SHUT_OUT,:new.CONTAINER_ID,:new.EIR_PROCESSED_DATE_TIME,null,null,null,:new.VESSEL_CODE,
          :new.SAP_LINE_CD);  
    end if;  
     
if updating then  
 if :old.CHIT_NO is null and :new.CHIT_NO like '%GI' or :new.CHIT_NO like '%GO' then
   insert into CT_T_CONTAINER_IN_PORT_AREA
   values(:new.CHIT_NO,:new.VEHICLE_NO,:new.FROM_LOC_ID,:new.TO_LOC_ID,nvl(:new.VESSEL_NO,''),:new.PARTY_CD,nvl(:new.ORIGIN_PORT,''),nvl(:new.TRN_SHP_PORT,''),
           null,'N',null,null,:new.IMP_EXP_TRNS,:new.EIR,null,:new.GATE_IN_DATE_TIME,:new.GATE_OUT_DATE_TIME,null,null,null,null,null,null,null,null,
          :new.CONTAINER_NO,:new.CONTAINER_SIZE,:new.LOADING_STATUS,nvl(:new.CARGO_CODE,''),nvl(:new.BAGS,0),:new.FOREIGN_COASTAL_FLAG,:new.QUANTITY,
          :new.ICD_CFS_FSC_NONE,:new.HAZARDOUS,:new.CUSTOMS_EXAMINATIONS,:new.REFFER_CONT_FLG,null,:new.SICAL_VOYAGE_NO,:new.SICAL_VESSEL_NAME,
          :new.SAP_LINE_CD,:new.SICAL_LINE_NAME,null,:new.SICAL_AGENT_CODE,:new.SECURITY_WALL,:new.IN_PORT_STATUS,'EIRDATA',sysdate,null,null,:new.RENT_ID,
           null,null,:new.DEL_FLAG,:new.TERMINAL_OPERATOR,:new.SHUT_OUT,:new.CONTAINER_ID,:new.EIR_PROCESSED_DATE_TIME,null,null,null,:new.VESSEL_CODE,
          :new.SAP_LINE_CD);  
    end if; 
    
    update CT_T_CONTAINER_IN_PORT_AREA
    set    VEHICLE_NO      = :new.VEHICLE_NO,
           FROM_LOC_ID     = :new.FROM_LOC_ID,
           TO_LOC_ID       = :new.TO_LOC_ID,
           PARTY_CD        = :new.PARTY_CD,
           CONTAINER_NO    = :new.CONTAINER_NO,
           CONTAINER_SIZE  = :new.CONTAINER_SIZE,
           LOADING_STATUS  = :new.LOADING_STATUS,
           SICAL_LINE_CODE = :new.SICAL_LINE_CODE,
           SICAL_LINE_NAME = :new.SICAL_LINE_NAME,
           RENT_ID         = :new.RENT_ID
    where  CONTAINER_NO    = :new.CONTAINER_NO
    and    EIR             = :new.EIR;   
end if;         
end CT_T_CONT_RENT_UPDT_TRG;
/




