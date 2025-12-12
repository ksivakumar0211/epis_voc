CREATE OR REPLACE function EPISVOC.GN_GET_fin_year_start(f_date varchar2)
return date
is
l_start_dt varchar2(20);
begin
  if to_number(to_char(to_date(f_date,'dd/mm/rrrr'),'mm')) in (1,2,3) then
     l_start_dt := '1-apr-'||to_char(to_number(to_char(to_date(f_date,'dd/mm/rrrr'),'rrrr'))-1);
  else
     l_start_dt := '1-apr-'||to_char(to_number(to_char(to_date(f_date,'dd/mm/rrrr'),'rrrr'))); 
  end if;   
 return l_start_dt;
end; 
/

