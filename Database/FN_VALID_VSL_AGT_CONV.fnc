CREATE OR REPLACE function EPISVOC.FN_VALID_VSL_AGT_CONV(f_vessel_no varchar2)
return varchar2
is
l_return varchar2(10);

begin

select distinct decode(endr.vessel_no, endr.vessel_no, 'T','F')  
into l_return
from vs_th_bill_endr endr
where endr.VESSEL_NO = f_vessel_no;

return l_return;

exception when others then
 return 'F';
 
end; 
/

