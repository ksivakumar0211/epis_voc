CREATE OR REPLACE function EPISVOC.get_tug(f_IW_PILOTAGE_CERTF_NO varchar2,f_tug_rowno number)
return varchar2
is
l_tug_cd varchar2(100);
begin
   
select tug_cd into l_tug_cd
from(
   select IW_PILOTAGE_CERTF_NO,tug_cd,rownum x   
   from
   vs_td_iw_pilotage_certf
   where IW_PILOTAGE_CERTF_NO=f_IW_PILOTAGE_CERTF_NO)
   where x=f_tug_rowno;

return l_tug_cd;
exception when others then
return null;

end; 
/

