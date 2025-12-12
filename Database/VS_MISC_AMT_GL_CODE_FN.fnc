CREATE OR REPLACE FUNCTION           "VS_MISC_AMT_GL_CODE_FN" (p_FC_type varchar2,p_service_cd varchar2)
return varchar2
is
l_gl_code varchar2(1000);
l_param_list varchar2(500);
begin
l_param_list:=p_service_cd||','||p_FC_type;
l_gl_code:=FUNC_GET_GL_CODE(l_param_list); 

return l_gl_code ;
end; 
/

