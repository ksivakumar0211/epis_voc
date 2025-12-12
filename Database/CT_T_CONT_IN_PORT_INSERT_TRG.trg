CREATE OR REPLACE TRIGGER EPISVOC."CT_T_CONT_IN_PORT_INSERT_TRG" after insert ON EPISVOC.CT_T_CTO_ST for each row
declare
 l_in_port_status              varchar2(1);  
 l_CHIT_NO                     varchar2(25);
 l_sap_paying_party_cd         varchar2(10);
begin

    begin
     select CT_PROCESS_PKG.GN_CHIT_CODE_GEN_FN('TO','CT_T_CONTAINER_IN_PORT_AREA','CHIT_NO',6,sysdate) into l_CHIT_NO from dual;
    exception when others then
    l_CHIT_NO:='12/XXXXXX/TO';
    end;
    
  begin
         select distinct SAP_PAYING_PARTY_CD
         into   l_sap_paying_party_cd
         from   CT_M_LINER_PARTY_MAPPING
         where  SICAL_LINE_CODE = :new.sical_line_code;
      exception when NO_DATA_FOUND then l_sap_paying_party_cd := 'XXXXXX'; 
  end;  

 -- begin
        select max(IN_PORT_STATUS)
        into   l_in_port_status
        from   CT_T_CONTAINER_IN_PORT_AREA
        where  CONTAINER_NO = :new.CONTAINER_NO
        and    chit_no like '%GO';  
     
   if l_in_port_status is null  then   
     
   /* exception when no_data_found then */
      begin
           insert into CT_T_CONTAINER_IN_PORT_AREA 
           values  (l_CHIT_NO,null,null,null,null,l_sap_paying_party_cd,null,null,null,null,'S',null,'I',null,null,null,null,null,:new.SICAL_OUT_DATE_TIME,:new.SICAL_LANDING_DATE_TIME,
                    null,null,null,null,null,:new.CONTAINER_NO,:new.CONTAINER_SIZE,:new.LOADING_STATUS,null,null,'F',null,'I','N','Y','N',:new.SICAL_VESSEL_NO,:new.SICAL_VOYAGE_NO,
                   :new.SICAL_VESSEL_NAME,:new.SICAL_LINE_CODE,:new.SICAL_LINE_NAME,null,null,'I','Y','A0001',sysdate,null,null,
                   'RC'||:new.CONTAINER_SIZE||'FII',null,null,null,:new.TERMINAL_OPERATOR,'N',null,null,null,null,null,null,null);   
                     
          --exception when others then null;  
       end;
   end if;
      
 --  end;   

   if l_in_port_status <> 'Y'  then 
          begin
          
          update CT_T_CONTAINER_IN_PORT_AREA
          set    SICAL_LANDING_DATE_TIME = :new.SICAL_LANDING_DATE_TIME,
                 SICAL_OUT_DATE_TIME = :new.SICAL_OUT_DATE_TIME
          where  CONTAINER_NO = :new.CONTAINER_NO
          and    CHIT_NO like '%GO'
          and    SICAL_LANDING_DATE_TIME is null
          and    SICAL_OUT_DATE_TIME is null; 
          
           /* insert into CT_T_CONTAINER_IN_PORT_AREA 
            values  (l_CHIT_NO,null,null,null,null,l_sap_paying_party_cd,null,null,null,null,'S',null,'I',null,null,:new.SICAL_OUT_DATE_TIME,null,null,:new.SICAL_OUT_DATE_TIME,:new.SICAL_LANDING_DATE_TIME,null,null,null,null,null,
             :new.CONTAINER_NO,:new.CONTAINER_SIZE,:new.LOADING_STATUS,null,null,'F',null,'I','N','Y','N',:new.SICAL_VESSEL_NO,:new.SICAL_VOYAGE_NO,
             :new.SICAL_VESSEL_NAME,:new.SICAL_LINE_CODE,:new.SICAL_LINE_NAME,null,null,'I','Y','A0001',
             sysdate,null,null,'RC'||:new.CONTAINER_SIZE||'FII',null,null,null,:new.TERMINAL_OPERATOR,'N');      */    
         
          --exception  when others then null;
          end;  
    
    end if;
--exception when others then 
--rollback;
end;
/




