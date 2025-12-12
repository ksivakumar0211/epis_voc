CREATE OR REPLACE TRIGGER EPISVOC."PO_T_TOLL_TR_VALID" before insert or update ON EPISVOC.PO_T_TOLL_TR for each row
DECLARE
l_ban          number(1):=0;
EX_ERROR       EXCEPTION;

PRAGMA AUTONOMOUS_TRANSACTION;
begin    
   begin
     select count(*)
     into l_ban
     from PO_T_BANDING
     where BANDING_TYPE='V'
     and BANNED_VECH_NO=:new.VEHICLE_NO
     and :new.TOLL_DATE between BANNED_FROM_DT and BANNED_TO_DT;
     exception when no_data_found then
     l_ban:=0;
     end;
     if  l_ban > 0
     then raise EX_ERROR;
     end if;
     
EXCEPTION 
WHEN EX_ERROR THEN
raise_application_error(-20000,'Vehicle Is Banned By Port');
end;
/




