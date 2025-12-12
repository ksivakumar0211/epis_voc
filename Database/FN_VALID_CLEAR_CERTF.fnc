CREATE OR REPLACE function EPISVOC.FN_valid_clear_certf(f_vessel_no varchar2)
return varchar2
is
l_vt varchar2(50);
l_return varchar2(10);
begin

select v.vessel_type 
into l_vt
 from vs_vsinfo_vw v where v.VESSEL_NO = f_vessel_no;

if l_vt not in ('VT/2','VT/65','VT/66','VT/67','VT/68')
then
select decode(vw.vessel_no, vw.vessel_no, 'T','F') 
into l_return
from
vs_t_clearance_certf c, vs_vsinfo_vw vw
where c.vessel_no = vw.vessel_no
and vw.vessel_no = f_vessel_no;

return l_return;

else 
return 'T';
end if;

exception when others then
 return 'F';
end; 
/

