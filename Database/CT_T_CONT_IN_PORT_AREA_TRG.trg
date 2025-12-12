CREATE OR REPLACE TRIGGER EPISVOC."CT_T_CONT_IN_PORT_AREA_TRG" after insert ON EPISVOC.CT_T_CTI_ST for each row
declare
l_CHIT_NO          varchar2(25);
l_party_cd         varchar2(10);
l_chit_no_max      varchar2(25);
begin
 if :new.IN_PORT_STATUS = 'G' then
    
  begin
    --select EPISVOC.GN_CHIT_CODE_GEN_FN('GI','CT_T_CONTAINER_IN_PORT_AREA','CHIT_NO',6,sysdate) into l_CHIT_NO from dual;
    select CT_PROCESS_PKG.GN_CHIT_CODE_GEN_VW_FN('GI','CT_CHIT_NO_VW','CHIT_NO',6,sysdate) into l_CHIT_NO from dual;
    exception when others then
    l_CHIT_NO:='12/XXXXXX/GI';
  end;
    
  begin
      select B.PARTY_CD
      into   l_party_cd
      from   CT_M_SICAL_PORT_AGENT_MAPPING B
      where  B.SICAL_LINE_CODE = :new.SICAL_LINE_CODE;
     exception when others then l_party_cd := null;  
  end; 
    
  insert into CT_T_CONTAINER_IN_PORT_AREA 
           values  (l_CHIT_NO,null,null,null,null,l_party_cd,null,null,null,null,'R',null,'E',null,null,null,null,null,:new.SICAL_IN_DATE_TIME,null,
                    null,null,null,null,null,:new.CONTAINER_NO,:new.CONTAINER_SIZE,:new.LOADING_STATUS,null,null,'F',null,'I','N','Y','N',null,null,
                     null,:new.SICAL_LINE_CODE,:new.SICAL_LINE_NAME,null,null,'I','G','A0001',
                     sysdate,null,null,'RC'||:new.CONTAINER_SIZE||:new.LOADING_STATUS|| 'EI',null,null,null,:new.TERMINAL_OPERATOR,'N',null,null,null,null,null,null,null);   
 else
    select max(chit_no)
    into  l_chit_no_max
    from  CT_T_CONTAINER_IN_PORT_AREA 
    where chit_no like '%GI'
    and   CONTAINER_NO = :new.CONTAINER_NO;
       
        update CT_T_CONTAINER_IN_PORT_AREA 
        set    SICAL_IN_DATE_TIME = :new.SICAL_IN_DATE_TIME, IN_PORT_STATUS = 'N'
        where  CHIT_NO = l_chit_no_max
        and    CONTAINER_NO = :new.CONTAINER_NO;
 end if;
        
end;
/




