CREATE OR REPLACE TRIGGER EPISVOC."PO_T_GATE_IN_OUT_TR_VALID" before insert or update ON EPISVOC.PO_T_GATE_IN_OUT_TR for each row
DECLARE
l_ban1          number(3):=0;
l_ban2          number(3):=0;
l_ban3          number(3):=0;
EX_ERROR1       EXCEPTION;
EX_ERROR2       EXCEPTION;
EX_ERROR3       EXCEPTION;

PRAGMA AUTONOMOUS_TRANSACTION;
begin  
    /*begin
       select count(*) into l_ban3 from 
        (
        SELECT PERMIT_DOCUMENT_NUMBER,'PERMIT' ,APPLICANT_NAME PERSON_VEHICLE  ,VALID_FROM,VALID_TILL
        FROM PO_TH_PERMIT_TR A WHERE NVL(PERMIT_APPL_CLOSURE,'N')<>'Y'
        union
        SELECT LICENSE_DOCUMENT_NUMBER,'LICENSE' ,APPLICANT_NAME  PERSON_VEHICLE,VALID_FROM,VALID_TILL
        FROM PO_TH_LICENSE_TR A WHERE NVL(LICENSE_CLOSURE,'N')<>'Y'
        union
        SELECT TOLL_DOCUMENT_NUMBER,'TOLL' ,VEHICLE_NO PERSON_VEHICLE,TOLL_DATE VALID_FROM,TOLL_DATE VALID_TILL
        FROM PO_T_TOLL_TR A
        )
       where to_date(:new.GATE_INOUT_TIME,'dd-mm-rrrr') between to_date(VALID_FROM,'dd-mm-rrrr') and to_date(VALID_TILL,'dd-mm-rrrr');
    exception when no_data_found then
     l_ban3:=0;
    end;
    if l_ban3 > 0
    then raise EX_ERROR3;
    end if;
      
    begin
     select count(*)
     into l_ban1
     from PO_T_BANDING
     where BANDING_TYPE='V'
     and BANNED_VECH_NO=:new.VEHICLE_NO
     and :new.GATE_INOUT_TIME between BANNED_FROM_DT and BANNED_TO_DT;
     exception when no_data_found then
     l_ban1:=0;
     end;
     if  l_ban1 > 0
     then raise EX_ERROR1;
     end if;*/
     
   begin
     select count(*)
     into l_ban2
     from PO_T_BANDING
     where BANDING_TYPE='P'
     and BANNED_PERSON_NM=:new.GATE_IN_PERSON
     and :new.GATE_INOUT_TIME between BANNED_FROM_DT and BANNED_TO_DT;
     exception when no_data_found then
     l_ban2:=0;
     end;
     if  l_ban2 > 0
     then raise EX_ERROR2;
     end if;
     
EXCEPTION 
WHEN EX_ERROR1 THEN
raise_application_error(-20000,'Vehicle Is Banned By Port');
WHEN EX_ERROR2 THEN
raise_application_error(-20000,'Person Is Banned By Port');
WHEN EX_ERROR3 THEN
raise_application_error(-20000,'Gate In/Out Not Allowed For This Date');
end;
/




