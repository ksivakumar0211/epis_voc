CREATE OR REPLACE function EPISVOC.transit_free_period_x (F_TRANDATE VARCHAR2,f_cargo_cd VARCHAR2,f_I_E_T_FLAG VARCHAR2,F_ZONE_ID VARCHAR2)
return varchar2
is
v_free_period_days number;
l_port_free_days number;
l_holidays NUMBER; 
l_sunday_cnt NUMBER:=0;
l_temp_dt date;
cnt_free_day number:=0;
free_day number:=0;
begin

 v_free_period_days:=5; --func_get_free_period(f_cargo_cd,f_I_E_T_FLAG,NULL,f_zone_id);

 cnt_free_day:=0;
 l_temp_dt:=TO_DATE(F_TRANDATE,'DD/MM/RRRR')+1; 
 while cnt_free_day < v_free_period_days  
 loop
     
  begin
  select count(*) into l_port_free_days from
  PO_T_FREE_DAYS_TR
  where to_date(FREE_FRM_DT,'dd/mm/rrrr') = to_date(l_temp_dt,'dd/mm/rrrr');
  exception when others then
  l_port_free_days :=0;
  end;

  begin
  select count(*) into l_holidays from
  CHLP_M_YEARLY_HOLIDAY_LIST
  where  to_date(HOLIDAY_DATE,'dd/mm/rrrr') = to_date(l_temp_dt,'dd/mm/rrrr');

  exception when others then
  l_holidays := 0;
  end;
 
  if trim(to_char(l_temp_dt,'DAY')) = 'SUNDAY' then 
   free_day:=free_day+1; 
  else 
   if l_port_free_days > 0 then
      free_day:=free_day+1;
   else
     if l_holidays > 0 then
       free_day:=free_day+1;
     else
      cnt_free_day:=cnt_free_day+1;
     end if;    
   end if; 
  end if;
 
 l_temp_dt:= l_temp_dt+1;  
 end loop;
 
 if TRIM(UPPER(to_char(l_temp_dt-2,'day'))) = 'SUNDAY' then
  free_day:=free_day-1;
 end if;
 
 v_free_period_days:=v_free_period_days+free_day;
 
RETURN --l_temp_dt;
--UPPER(to_char(l_temp_dt-2,'day'));
v_free_period_days;
end; 
/

