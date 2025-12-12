CREATE OR REPLACE function EPISVOC.GN_AGENT_VALID_CHK_FN(p_agent_cd  varchar2,p_agent_category varchar2,return_type varchar2)
RETURN varchar2 --return_type 'M" for message 'F' for Y/N flag 
IS
l_msg     varchar2 (400);
l_return  varchar2(1000);

BEGIN
  if GN_AGENT_LOCK_CHECK_FN (p_agent_cd,p_agent_category) = 'N' then
    if return_type='M' then
      l_return:= 'Agent A/c Locked';
    else
      l_return:= 'N';  
    end if;  
  else 
      if GN_AGENT_ACC_CHECK_FN(p_agent_cd,p_agent_category) = 'N' then
        if return_type='M' then
          l_return:= 'Bank A/C not Found';
        else
          l_return:= 'N';  
        end if;  
      else 
        if return_type='M' then
          l_return:= null;
        else
          l_return:= 'Y';  
        end if; 
      end if; 
   end if;
 
  
  

return l_return;  
  
END; 
/

