CREATE OR REPLACE function EPISVOC.get_prev_fin_year( f_year varchar2)
return varchar2
is
l_start_year varchar2(40);
l_end_year   varchar2(40);
begin

if length(f_year)=7 then 
 l_start_year:=substr(f_year,1,4);
 l_end_year:=substr(f_year,6,2);
else
 l_start_year:=substr(f_year,1,4);
 l_end_year:=substr(f_year,6,4); 
end if; 


return to_char(to_number(l_start_year)-1)||'-'||to_char(to_number(l_end_year)-1); 
end; 
/

