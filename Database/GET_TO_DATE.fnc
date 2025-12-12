CREATE OR REPLACE FUNCTION           "GET_TO_DATE" (f_from_date DATE,f_lic_ass_id varchar2,f_period_mode  varchar2)
return DATE
is
--l_return_date varchar2(30);
l_return_date DATE;
f_num_period number;
begin
    SELECT A.NO_OF_PERIOD INTO f_num_period
    FROM EQ_T_PRIV_EQUIP_LIC_ASS A
    WHERE A.PRIV_EQ_LICE_ASSM_ID = f_lic_ass_id;

    if f_period_mode = 'M' then  
     select add_months(f_from_date,f_num_period)
     into l_return_date 
     from dual ;
    elsif f_period_mode = 'A' then
     select add_months(f_from_date,f_num_period*12)
     into l_return_date 
     from dual ; 
    elsif f_period_mode = 'D' then
     select f_from_date+ f_num_period
     into l_return_date 
     from dual ; 
    end if;
return l_return_date;    
end; 
/

