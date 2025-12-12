CREATE OR REPLACE FUNCTION           "FUNC_GET_GL_CODE" ( f_param_list varchar2)
return varchar2
is
l_param_cnt  number:=0;
l_temp_cnt number:=1;
l_param_val varchar2(100);
l_param_next_list varchar2(10000);
l_start_point  number:=1;
l_string      varchar2(32000);
l_gl_no       varchar2(10);
/*******************************************************************************
  file name:         func_get_gl_code.fnc

  description:       this file contains GL ACCOUNT CODE CAPTURE FUNCTION

  version log

version  date(mm/dd/yyyy)  developer               cr#/release      description
-------  ---------------   --------                 -----------     -------------
1.0      25-sep-2012       Subhabrata              Development    Initial Creation

*******************************************************************************/


--Example ----  select EPISVOC.func_get_gl_code('PRIVATE,WITH LOCO') from dual


begin
    l_param_cnt:=length(f_param_list)-length(replace(f_param_list,','));
    if l_param_cnt=0 then
    l_param_val:=f_param_list;
    else
    l_param_val:=substr(f_param_list,l_start_point,instr(f_param_list,',')-1);
    end if;
    l_param_next_list:=substr(f_param_list,instr(f_param_list,',')+1,length(f_param_list))||',';

    l_string:=l_string||' select distinct gl_code from gn_t_gl_param_map where param_value='''||l_param_val||''' ';
    if l_param_cnt<>0 then
    l_string:=l_string||' and gl_code in ( ';
    end if;
    while l_temp_cnt <= l_param_cnt
    loop

     l_param_val:=substr(l_param_next_list,l_start_point,instr(l_param_next_list,',')-1);
     l_string:=l_string||' select gl_code from gn_t_gl_param_map where param_value='''||l_param_val||''' ';

     l_param_next_list:=substr(l_param_next_list,instr(l_param_next_list,',')+1,length(l_param_next_list));
     if l_param_next_list is not null then
     l_string:=l_string||' and gl_code in ( ';
     end if;
     l_temp_cnt :=l_temp_cnt +1;

    end loop;

    l_temp_cnt:=0;

    while l_temp_cnt < l_param_cnt
    loop
    l_string:=l_string||')' ;
    l_temp_cnt :=l_temp_cnt +1;
    end loop;

execute immediate l_string into l_gl_no;
 return l_gl_no;
 --return l_string;
exception when others then
 return l_string;
end; 
/

