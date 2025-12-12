CREATE OR REPLACE TRIGGER EPISVOC.PO_MD_AGENT_BANK_AU_TGR AFTER UPDATE ON EPISVOC.PO_MD_AGENT_BANK FOR EACH ROW
DECLARE
begin
    if :old.ACCOUNT_LOCK = 'L' and :new.ACCOUNT_LOCK ='U' then
       update PO_T_AGENT_LOCK_HISTORY set UNLOCK_TIME = sysdate, UNLOCK_BY = :new.MODIFIED_BY
       where PARTY_CD = :new.PARTY_CD
       and AGENT_CATEGORY = :new.AGENT_CATEGORY
       and UNLOCK_TIME is null;
    else
       null;
    end if;

end;
/




