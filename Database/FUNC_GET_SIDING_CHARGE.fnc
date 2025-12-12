CREATE OR REPLACE FUNCTION EPISVOC.FUNC_GET_SIDING_CHARGE
( f_loco_flag varchar2,
  f_private_flag varchar2,
  f_CARGO_CONT_FLAG varchar2,
  f_agent_cd varchar2
)
return number is
--Purpose:-Railway siding bill report 
l_RATE_AMT          number(12,2);
l_pval              TC_GN_M_SYSTEMPARAMS.PVAL%type;
begin

    begin
     select pval into l_pval 
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'ro.ass.agentCd';
     exception
     when no_data_found then
      raise_application_error(-20001,'Agent Code is not present in the System Parameters...');
    end;
    
    
    if f_agent_cd = l_pval then
        
        
        select RATE_AMT into l_RATE_AMT 
        from RO_M_SIDING_CHARGE
        where PRIVATE_FLAG  = f_private_flag
        and LOCO_FLAG       = f_loco_flag
        and CARGO_CONT_FLAG = 'C'
        AND AGENT_CD = l_pval 
        -- added on 11-nov-2013   
        and rownum =1;

    else
      if f_CARGO_CONT_FLAG ='C' then
        select RATE_AMT into l_RATE_AMT from RO_M_SIDING_CHARGE
        where PRIVATE_FLAG  = f_private_flag
        and LOCO_FLAG       = f_loco_flag
        and CARGO_CONT_FLAG = 'C'
        AND AGENT_CD IS NULL 
        -- added on 11-nov-2013  
        and rownum =1;
      else
       l_RATE_AMT := 1;   
      end if;
    end if;

return (l_RATE_AMT);

---exception when others then
--l_RATE_AMT:=0;
end; 
/

