CREATE OR REPLACE TRIGGER EPISVOC."PO_MD_AGENT_BANK_TG" BEFORE INSERT ON EPISVOC.PO_MD_AGENT_BANK for each row
DECLARE
l_num number;
BEGIN

select max_agent_bank_code.nextval
into l_num from dual; 


:NEW.AGENT_BANK_CODE := l_num;

END PO_MD_AGENT_BANK_TG;
/




