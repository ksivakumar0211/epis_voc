CREATE OR REPLACE function EPISVOC.get_fin_year_YY( f_date varchar2)
return varchar2
is
l_start_year varchar2(40);
l_end_year   varchar2(40);
begin

select to_char(to_date(GN_GET_FIN_YEAR_START(f_date),'dd/mm/rrrr'),'rrrr') into l_start_year from dual;

select to_char(to_date(GN_GET_FIN_YEAR_END(f_date),'dd/mm/rrrr'),'rrrr') into l_end_year from dual;

return l_start_year||'-'||substr(l_end_year,3,2);
end; 
/

