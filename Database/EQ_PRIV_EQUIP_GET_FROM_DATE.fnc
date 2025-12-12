CREATE OR REPLACE FUNCTION EPISVOC.EQ_PRIV_EQUIP_GET_FROM_DATE (p_equip_no varchar2,p_from_date date)
return DATE
is
l_return_date               DATE;
v_cnt                       NUMBER;
begin
 -- Use only for Renewal case  ---  

    select count(*) into v_cnt 
      from eq_t_priv_equip_license
      where EQUIP_NO in (p_equip_no);
      
      
      if v_cnt > 0 then
          select min(LICENSE_VALID_FROM) into l_return_date
          from eq_t_priv_equip_license where EQUIP_NO = p_equip_no;
      else
          l_return_date := p_from_date;
      end if;
  
return l_return_date;
end; 
/

