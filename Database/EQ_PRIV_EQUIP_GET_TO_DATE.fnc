CREATE OR REPLACE FUNCTION "EQ_PRIV_EQUIP_GET_TO_DATE" (p_lic_ass_id varchar2)
return DATE
is
l_return_date               DATE;
l_num_period                EQ_T_PRIV_EQUIP_LIC_ASS.NO_OF_PERIOD%type;
l_period                    EQ_T_PRIV_EQUIP_LIC_ASS.PERIOD%type;
l_created_on                DATE;
l_date                      DATE;
l_temp_date                 DATE;
l_fresh_renewal_flag        EQ_T_PRIV_EQUIP_LIC_ASS.FRESH_RENEWAL_FLAG%type;
l_equip_no                  EQ_T_PRIV_EQUIP_OPR_APPLI.EQUIP_NO%type;                  
l_max_license_valid_to      DATE;
v_cnt                       NUMBER;
begin
    SELECT A.CREATED_ON,A.NO_OF_PERIOD,A.PERIOD,A.FRESH_RENEWAL_FLAG INTO l_created_on,l_num_period,l_period,l_fresh_renewal_flag
    FROM EQ_T_PRIV_EQUIP_LIC_ASS A
    WHERE A.PRIV_EQ_LICE_ASSM_ID = p_lic_ass_id;
    
    --Updated on 25-July-2013   for Renewal Case .......
   
    if l_fresh_renewal_flag = 'R' then
    

    
      select count(*) into v_cnt 
      from EQ_PRIV_APPL_ASS_LIC_VW 
      where EQUIP_NO in 
      (select EQUIP_NO  from EQ_T_PRIV_EQUIP_OPR_APPLI where APPL_ID in (select APPL_ID from EQ_T_PRIV_EQUIP_LIC_ASS
      WHERE PRIV_EQ_LICE_ASSM_ID = p_lic_ass_id));
      
      
      if v_cnt > 0 then
          
          select max(LICENSE_VALID_TO) + 1 into l_max_license_valid_to 
          from EQ_PRIV_APPL_ASS_LIC_VW where EQUIP_NO in 
            (select EQUIP_NO  from EQ_T_PRIV_EQUIP_OPR_APPLI where APPL_ID in (select APPL_ID from EQ_T_PRIV_EQUIP_LIC_ASS
            WHERE PRIV_EQ_LICE_ASSM_ID = p_lic_ass_id));
            
          l_created_on := l_max_license_valid_to;
      else
          l_created_on := l_created_on;
      end if;
    end if;
       
     
/* Updated on 19-Nov-2012 , Remove one day deduction*/

 --updated on 10-March-2013 

    if l_period = 'D' then
     select l_created_on + l_num_period - 1
     into l_temp_date
     from dual ; 
    elsif l_period = 'M' then
     select add_months(l_created_on,l_num_period) - 1
     into l_temp_date
     from dual ;
    elsif l_period = 'H' then
     select add_months(l_created_on,(l_num_period*6)) - 1
     into l_temp_date
     from dual ;
    elsif l_period = 'Y' then
     select add_months(l_created_on,(l_num_period*12)) - 1
     into l_temp_date
     from dual ;
    end if;
    
    
    if l_temp_date between to_date(trunc(l_temp_date)||' 06:00:00','dd/mm/rrrr hh24:mi:ss') and to_date(trunc(l_temp_date)||' 23:59:59','dd/mm/rrrr hh24:mi:ss')  then
      l_date := trunc(l_temp_date) + 1;
      l_return_date := to_date(l_date||' 05:59','dd/mm/rrrr hh24:mi');
    else 
      l_date := trunc(l_temp_date) ;
      l_return_date := to_date(l_date||' 05:59','dd/mm/rrrr hh24:mi');
    end if;
    
return l_return_date;
end; 
/

