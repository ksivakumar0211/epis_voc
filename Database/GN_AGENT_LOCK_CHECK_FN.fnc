CREATE OR REPLACE FUNCTION EPISVOC.GN_AGENT_LOCK_CHECK_FN (p_agent_cd  varchar2,p_agent_category varchar2)
RETURN varchar2
IS
l_msg                                     varchar2 (400);
l_check_cnt                               number;
l_account_lock                            VARCHAR2(1);
BEGIN

   select count(*) into l_check_cnt
   from PO_MD_AGENT_BANK
   where PARTY_CD                       = p_agent_cd
   and AGENT_CATEGORY                   = p_agent_category;

   if l_check_cnt = 0 then
       --RAISE_APPLICATION_ERROR(-20001,'Agent Account No is not present for input parameters....');
       l_msg := 'N';
   else
       select ACCOUNT_LOCK  into l_account_lock
       from PO_MD_AGENT_BANK
       where PARTY_CD          = p_agent_cd
       and AGENT_CATEGORY  = p_agent_category;
   end if;
       if NVL(l_account_lock,'U') = 'U' then
       l_msg := 'Y';
    else
       l_msg := 'N';
    end if;

return (l_msg);
END GN_AGENT_LOCK_CHECK_FN; 
/

