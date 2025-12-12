CREATE OR REPLACE function EPISVOC.valid_certf_fn(f_vessel_no varchar2)
return varchar2
is
cursor c1 is
select ac.shifting_sl_no sl, decode(movement_type,'I','Inward','S','Shifting','O','Outward') mov,  
(select loc.man_loc_cd from vs_mh_locmaster loc where loc.location_cd = ac.loc_cd_from) from_loc,
(select loc.man_loc_cd from vs_mh_locmaster loc where loc.location_cd = ac.loc_cd_to) to_loc
 from vs_td_berth_actual ac 
 where ac.vessel_no = f_vessel_no  
 and ac.vessel_no not like 'ZB%'
 order by sl;

l_str varchar2(1000):=' '; 
l_cnt number;
--l_MOV varchar2(100); 
--l_from_loc varchar2(100);
--l_to_loc varchar2(100);

begin
 ---'13-14/0036'
 
 for i in c1 
 loop
 
   select count(*) into l_cnt 
   from
   VS_MOVEMENT_CERTF_VW
   where SL=i.sl
   and VESSEL_NO=f_vessel_no;
   
   if  l_cnt =0 then
    if length(l_str) > 1 then
     l_str:= l_str ||','|| i.MOV ||' ('|| i.from_loc ||' - '||i.to_loc||') '||'</br>' ;
    else
     l_str:= i.MOV ||' ('|| i.from_loc ||' - '||i.to_loc||') '||'</br>' ;
    end if;      
   end if;
   
 end loop;

if length(l_str) = 1 then
return 'T';
else
return l_str||' Certificate(s) are missing for Vessel No:'||f_vessel_no;
end if; 
 
 
end; 
/

