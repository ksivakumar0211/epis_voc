CREATE OR REPLACE FUNCTION           "FUNC_GET_CONTAINER_RATE" (f_rent_id varchar2,f_day_serial number)
return number
is
 l_rate          number;
 l_length        varchar2(2);
 l_origin        varchar2(1);
 l_movement      varchar2(1);
 l_security_wall varchar2(1);
 l_free_days     number:=0;
 l_rate_per_day  number(12,3):=0;
 
begin

 l_length        :=substr(f_rent_id,3,2);
 l_origin        :=substr(f_rent_id,5,1);
 l_movement      :=substr(f_rent_id,6,1);
 l_security_wall :=substr(f_rent_id,7,1);
 
begin
 
 select NVL(FREE_DAYS,0) 
 into   l_free_days
 from   CT_M_SOR43_RENTAL_CHARGES
 where  CT_LENGTH_IN_FOOT = l_length 
 and    ORIGIN=l_origin
 and    movement = l_movement
 and    security_wall = l_security_wall
 and    f_day_serial between START_DAY and END_DAY;
 
 select NVL(RATE_PER_DAY,0) 
 into   l_rate_per_day
 from   CT_M_SOR43_RENTAL_CHARGES
 where  CT_LENGTH_IN_FOOT=l_length
 and    ORIGIN=l_origin
 and    movement=l_movement
 and    security_wall=l_security_wall
 and    f_day_serial between START_DAY and END_DAY;
 
exception when others then
 l_rate_per_day :=0;
 --raise_application_error(-20000,sqlerrm); 
end; 
 
 if f_day_serial <= l_FREE_DAYS
 then return 0;
 else
 return l_rate_per_day;
 end if;

exception when others then
 l_rate_per_day:=0;
 --return sqlerrm;
end; 
/

