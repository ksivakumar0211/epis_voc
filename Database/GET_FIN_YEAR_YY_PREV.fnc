CREATE OR REPLACE function EPISVOC.get_fin_year_YY_PREV( p_year varchar2)
return varchar2
is
l_start_year varchar2(40);
l_end_year   varchar2(40);
begin

select substr(p_year,1,4) into l_start_year from dual;

select substr(p_year,6,2) into l_end_year from dual;

return to_char(to_number(l_start_year)-1)||'-'||to_char(to_number(l_end_year)-1);
end; 
/

