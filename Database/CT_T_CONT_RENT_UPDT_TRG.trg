CREATE OR REPLACE TRIGGER EPISVOC."CT_T_CONT_RENT_UPDT_TRG" after insert or update ON EPISVOC.CT_T_CONTAINER_IN_PORT_AREA for each row
DECLARE
l_GGA_SRL_NO     NUMBER(10);
l_sap_paying_party_cd  VARCHAR2(10);
l_sap_line_code        VARCHAR2(10);
begin
if inserting then
     
    if :new.CHIT_NO like '%TI' or :new.CHIT_NO like '%TO'then
    
    select nvl(max(GGA_SRL_NO),0) + 1
    into   l_GGA_SRL_NO
    from   CT_T_GGA_ST;
 
    insert into CT_T_GGA_ST
    values(sysdate,:new.CONTAINER_NO,:new.CONTAINER_SIZE,:new.LOADING_STATUS,:new.GATE_IN_DATE_TIME,:new.SICAL_IN_DATE_TIME,:new.PARTY_CD,:new.SICAL_LINE_CODE,
           :new.SICAL_LINE_NAME,l_GGA_SRL_NO,'SICAL',:new.IMP_EXP_TRNS,:new.FOREIGN_COASTAL_FLAG,'Y');  
    end if;
           
    if :new.IN_PORT_STATUS = 'Y' then 
    
     begin
         select distinct SAP_PAYING_PARTY_CD
         into   l_sap_paying_party_cd
         from   CT_M_LINER_PARTY_MAPPING
         where  SAP_LINE_CD= :new.sical_line_code;
      exception when NO_DATA_FOUND then l_sap_paying_party_cd := 'XXXXXX';  
      end;  

        insert into CT_T_PORT_IN_CONT_STATUS
        values(:new.CHIT_NO,:new.CONTAINER_NO,'Y',nvl(:new.GATE_IN_DATE_TIME,:new.SICAL_OUT_DATE_TIME),nvl(:new.GATE_OUT_DATE_TIME,:new.SICAL_IN_DATE_TIME),
               :new.RENT_ID,'Y',l_sap_paying_party_cd,:new.SICAL_LANDING_DATE_TIME,:new.SICAL_LINE_CODE,:new.SICAL_LINE_NAME);
    end if;
   
    if :new.IN_PORT_STATUS = 'G' then 
        insert into CT_T_PORT_IN_CONT_STATUS
        values(:new.CHIT_NO,:new.CONTAINER_NO,'G',nvl(:new.GATE_IN_DATE_TIME,:new.SICAL_OUT_DATE_TIME),nvl(:new.GATE_OUT_DATE_TIME,:new.SICAL_IN_DATE_TIME),
               :new.RENT_ID,'Y',:new.PARTY_CD,:new.SICAL_LANDING_DATE_TIME,:new.SICAL_LINE_CODE,:new.SICAL_LINE_NAME);
    end if;   

   
elsif updating then  
   update CT_T_GGA_ST
    set    TRAN_DATE = sysdate, --:new.TRAN_DATE,
           CONTAINER_NO = :new.CONTAINER_NO,
           CONTAINER_SIZE = :new.CONTAINER_SIZE,
           LOADING_STATUS = :new.LOADING_STATUS,
           GATE_IN_DATE_TIME = :new.GATE_IN_DATE_TIME,
           SICAL_IN_DATE_TIME = :new.SICAL_IN_DATE_TIME,
           PARTY_CD = :new.PARTY_CD,
           SICAL_LINE_CODE = :new.SICAL_LINE_CODE,
           SICAL_LINE_NAME = :new.SICAL_LINE_NAME,
           --GGA_SRL_NO = :new.GGA_SRL_NO,
           TERMINAL_OPERATOR = :new.TERMINAL_OPERATOR,
           IMP_EXP_TRNS = :new.IMP_EXP_TRNS,
           FOREIGN_COASTAL_FLAG = :new.FOREIGN_COASTAL_FLAG,
           IN_PORT_STATUS = :new.IN_PORT_STATUS
    where  CONTAINER_NO = :old.CONTAINER_NO
    and    trunc(GATE_IN_DATE_TIME) = trunc(:new.GATE_IN_DATE_TIME);   
           
    update CT_T_PORT_IN_CONT_STATUS
    set    CONTAINER_NO   = :new.CONTAINER_NO, 
        --   OUT_DATE = :new.SICAL_IN_DATE_TIME,
        --   PARTY_CD = :new.PARTY_CD,
           SICAL_LINE_CODE = :new.SICAL_LINE_CODE,
           SICAL_LINE_NAME = :new.SICAL_LINE_NAME,
           RENT_ID = :new.RENT_ID
    where  CHIT_NO = :new.CHIT_NO; 
           
    if :new.GATE_OUT_DATE_TIME is not null or :new.SICAL_IN_DATE_TIME is not null then  
        update CT_T_PORT_IN_CONT_STATUS 
        set IN_PORT_STATUS = 'N', 
            OUT_DATE = nvl(:new.GATE_OUT_DATE_TIME,:new.SICAL_IN_DATE_TIME)
        where CHIT_NO = :new.CHIT_NO
        and  CONTAINER_NO   = :new.CONTAINER_NO;  
   end if;
   ---Added below Post go live issue --start
   if :new.GATE_IN_DATE_TIME is not null then  
   
        update CT_T_PORT_IN_CONT_STATUS 
        set IN_DATE = :new.GATE_IN_DATE_TIME
        where CHIT_NO = :new.CHIT_NO
        and  CONTAINER_NO   = :new.CONTAINER_NO;  
   
   end if;
   ---Added below Post go live issue --end 
end if;
--end if;
end CT_T_CONT_RENT_UPDT_TRG;
/




