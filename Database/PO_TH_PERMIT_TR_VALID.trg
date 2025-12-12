CREATE OR REPLACE TRIGGER EPISVOC."PO_TH_PERMIT_TR_VALID" before insert or update ON EPISVOC.PO_TH_PERMIT_TR for each row
DECLARE
l_ban1          number(1):=0;
l_ban2          number(1):=0;
EX_ERROR1       EXCEPTION;
EX_ERROR2       EXCEPTION;

PRAGMA AUTONOMOUS_TRANSACTION;
begin
    begin
     select count(*)
     into l_ban1
     from PO_T_BANDING
     where BANDING_TYPE='V'
     and BANNED_VECH_NO=:new.VEHICLE_NO
     and :new.APPLICATION_DATE between BANNED_FROM_DT and BANNED_TO_DT;
     exception when no_data_found then
     l_ban1:=0;
     end;
     if  l_ban1 > 0
     then raise EX_ERROR1;
     end if;
     
   begin
     select count(*)
     into l_ban2
     from PO_T_BANDING
     where BANDING_TYPE='P'
     and BANNED_PERSON_NM=:new.APPLICANT_NAME
     and :new.APPLICATION_DATE between BANNED_FROM_DT and BANNED_TO_DT;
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
end;
/




