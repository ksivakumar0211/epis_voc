CREATE OR REPLACE function EPISVOC.GN_GET_fin_year_end(f_date varchar2)
return date
is
l_end_dt varchar2(20);
begin
  if to_number(to_char(to_date(f_date,'dd/mm/rrrr'),'mm')) in (1,2,3) then
     l_end_dt := '31-mar-'||to_char(to_number(to_char(to_date(f_date,'dd/mm/rrrr'),'rrrr')));
  else
     l_end_dt := '31-mar-'||to_char(to_number(to_char(to_date(f_date,'dd/mm/rrrr'),'rrrr'))+1); 
  end if;   
 return l_end_dt;
end; 
/

