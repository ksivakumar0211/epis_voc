CREATE OR REPLACE FUNCTION "RO_RAIL_ENDORSEMENT_CHG_FN" (
p_asst_bill_no varchar2
)
return number IS
cursor C_load_empty_container is
select b.CONT_NO1, b.CONT_NO2, b.CONT_SIZE1, b.CONT_SIZE2, b.LOAD_EMPTY_FLAG,
b.CONT1_LOAD_EMPTY_FLAG, b.CONT2_LOAD_EMPTY_FLAG
from RO_TH_IN_RAIL_RECEIPT a,RO_TD_IN_RR_WAGONS b,RO_T_RR_WAGON_RECV c,
RO_TH_RAKE_GENERATION d,RO_T_RAIL_CHARGE_ASS e
where a.RR_NO = b.RR_NO
and a.SRL_NO = b.SRL_NO
and a.RR_NO = c.RR_NO
--and a.RR_DT = c.RR_DT
and c.RAKE_NO = d.RAKE_NO
and d.ASST_BILL_NO = e.ASST_BILL_NO
and d.ASST_BILL_NO = p_asst_bill_no;

cursor C_RAIL_FOR_ENDORSE is
select e.CFS_NO,d.ASST_BILL_NO,a.RR_NO,a.SRL_NO,B.WAGON_NO,a.RR_DT,b.CARGO_CONT_FLAG,e.CARGO_CD,
b.CONT_NO1, b.CONT_NO2, b.CONT_SIZE1, b.CONT_SIZE2, b.LOAD_EMPTY_FLAG,
b.CONT1_LOAD_EMPTY_FLAG, b.CONT2_LOAD_EMPTY_FLAG,d.LOCO_FLAG,d.RAKE_NO,D.PRIVATE_FLAG,
b.CHARGEABLE_WT,e.AGENT_CD
from RO_TH_IN_RAIL_RECEIPT a,RO_TD_IN_RR_WAGONS b,RO_T_RR_WAGON_RECV c,
RO_TH_RAKE_GENERATION d,RO_T_RAIL_CHARGE_ASS e
where a.RR_NO = b.RR_NO
and a.SRL_NO = b.SRL_NO
and a.RR_NO = c.RR_NO
---and a.RR_DT = c.RR_DT
and c.RAKE_NO = d.RAKE_NO
and d.ASST_BILL_NO = e.ASST_BILL_NO
and d.ASST_BILL_NO = p_asst_bill_no;

l_loaded_20 number:=0;
l_loaded_above_20 number:=0;
l_empty_20 number:=0;
l_empty_above_20 number:=0;
l_rate_value number;
l_loaded_20_rate_value number;
l_loaded_above_20_rate_value number;
l_empty_20_rate_value number;
l_empty_above_20_rate_value number;
l_val number:=0;
l_pval TC_GN_M_SYSTEMPARAMS.PVAL%type;
BEGIN

 begin
 select pval into l_pval from TC_GN_M_SYSTEMPARAMS
 where pkey = 'ro.ass.agentCd';
 exception
 when no_data_found then
 raise_application_error(-20001,'Agent Code is not present in the System Parameters...');
 end;



 for i in C_load_empty_container
 loop
 if i.CONT_NO1 is not null and i.CONT_SIZE1 = 'T' and i.CONT1_LOAD_EMPTY_FLAG is not null and i.CONT1_LOAD_EMPTY_FLAG = 'L' then
 l_loaded_20 := l_loaded_20 + 1;
 end if; 
 
 if i.CONT_NO2 is not null and i.CONT_SIZE2 = 'T' and i.CONT2_LOAD_EMPTY_FLAG is not null and i.CONT2_LOAD_EMPTY_FLAG = 'L'then
 l_loaded_20 := l_loaded_20 + 1;
 end if;
 
 
 if i.CONT_NO1 is not null and i.CONT_SIZE1 in ('F','G') and i.CONT1_LOAD_EMPTY_FLAG is not null and i.CONT1_LOAD_EMPTY_FLAG = 'L' then
 l_loaded_above_20 := l_loaded_above_20 + 1;
 end if; 
 
 if i.CONT_NO2 is not null and i.CONT_SIZE2 in ('F','G') and i.CONT2_LOAD_EMPTY_FLAG is not null and i.CONT2_LOAD_EMPTY_FLAG = 'L'then
 l_loaded_above_20 := l_loaded_above_20 + 1;
 end if; 
 
 
 if i.CONT_NO1 is not null and i.CONT_SIZE1 = 'T' and i.CONT1_LOAD_EMPTY_FLAG is not null and i.CONT1_LOAD_EMPTY_FLAG = 'E' then
 l_empty_20 := l_empty_20 + 1;
 end if;
 
 if i.CONT_NO2 is not null and i.CONT_SIZE2 = 'T' and i.CONT2_LOAD_EMPTY_FLAG is not null and i.CONT2_LOAD_EMPTY_FLAG = 'E' then
 l_empty_20 := l_empty_20 + 1;
 end if;
 
 
 if i.CONT_NO1 is not null and i.CONT_SIZE1 in ('F','G') and i.CONT1_LOAD_EMPTY_FLAG is not null and i.CONT1_LOAD_EMPTY_FLAG = 'E' then
 l_empty_above_20 := l_empty_above_20 + 1;
 end if; 
 
 if i.CONT_NO2 is not null and i.CONT_SIZE2 in ('F','G') and i.CONT2_LOAD_EMPTY_FLAG is not null and i.CONT2_LOAD_EMPTY_FLAG = 'E'then
 l_empty_above_20 := l_empty_above_20 + 1;
 end if;
 
 

 end loop;

 for j in C_RAIL_FOR_ENDORSE
 loop
 if j.agent_cd = l_pval then
 begin
 select DISTINCT RATE_AMT/nvl(CARGO_UNIT,1) into l_rate_value
 from RO_M_SIDING_CHARGE e
 where e.CARGO_CONT_FLAG = j.cargo_cont_flag
 --and e.LOCO_FLAG = j.loco_flag
 and e.PRIVATE_FLAG = j.private_flag
 and e.AGENT_CD is not null
 and e.DEL_FLAG = 'N'
 and e.EFF_TO_DT is null;
 exception
 when no_data_found then
 raise_application_error(-20001,'Rate is not present in the Rate Master...');
 when too_many_rows then
 raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
 end;
 l_val := l_val + (j.chargeable_wt * l_rate_value);


 else
 if j.private_flag = 'Y' then
 begin
 select DISTINCT RATE_AMT/nvl(CARGO_UNIT,1) into l_rate_value
 from RO_M_SIDING_CHARGE e
 where e.PRIVATE_FLAG = j.private_flag
 and e.AGENT_CD is null
 and e.DEL_FLAG = 'N'
 and e.EFF_TO_DT is null;
 exception
 when no_data_found then
 raise_application_error(-20001,'Rate is not present in the Rate Master...');
 when too_many_rows then
 raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
 end;
 l_val := l_val + (j.chargeable_wt * l_rate_value);

 elsif j.private_flag = 'N' then
 if j.cargo_cont_flag = 'C' then
 begin
 select RATE_AMT/nvl(CARGO_UNIT,1) into l_rate_value
 from RO_M_SIDING_CHARGE e
 where e.CARGO_CONT_FLAG = j.cargo_cont_flag
 and e.LOCO_FLAG = j.loco_flag
 and e.PRIVATE_FLAG = j.private_flag
 and e.AGENT_CD is null
 and e.DEL_FLAG = 'N'
 and e.EFF_TO_DT is null;
 exception
 when no_data_found then
 raise_application_error(-20001,'Rate is not present in the Rate Master...');
 when too_many_rows then
 raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
 end;
 l_val := l_val + (j.chargeable_wt * l_rate_value);
 elsif j.cargo_cont_flag = 'T' then

 if l_loaded_20 > 0 then

 begin
 select RATE_AMT/nvl(CARGO_UNIT,1) into l_loaded_20_rate_value
 from RO_M_SIDING_CHARGE e
 where e.CARGO_CONT_FLAG = j.cargo_cont_flag
 and e.LOCO_FLAG = j.loco_flag
 and e.PRIVATE_FLAG = j.private_flag
 and e.LOAD_EMPTY_FLAG = 'L'
 and e.CONT_SIZE_FLAG = 'T'
 and e.DEL_FLAG = 'N'
 and e.EFF_TO_DT is null;
 exception
 when no_data_found then
 raise_application_error(-20001,'Rate is not present in the Rate Master...');
 when too_many_rows then
 raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
 end;
 else
 l_loaded_20_rate_value := 0;
 end if;
 if l_loaded_above_20 > 0 then

 begin
 select RATE_AMT/nvl(CARGO_UNIT,1) into l_loaded_above_20_rate_value
 from RO_M_SIDING_CHARGE e
 where e.CARGO_CONT_FLAG = j.cargo_cont_flag
 and e.LOCO_FLAG = j.loco_flag
 and e.PRIVATE_FLAG = j.private_flag
 and e.LOAD_EMPTY_FLAG = 'L'
 and e.CONT_SIZE_FLAG = 'F'
 and e.DEL_FLAG = 'N'
 and e.EFF_TO_DT is null;
 exception
 when no_data_found then
 raise_application_error(-20001,'Rate is not present in the Rate Master...');
 when too_many_rows then
 raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
 end;
 else
 l_loaded_above_20_rate_value := 0;
 end if;
 if l_empty_20 > 0 then
 begin
 select RATE_AMT/nvl(CARGO_UNIT,1) into l_empty_20_rate_value
 from RO_M_SIDING_CHARGE e
 where e.CARGO_CONT_FLAG = j.cargo_cont_flag
 and e.LOCO_FLAG = j.loco_flag
 and e.PRIVATE_FLAG = j.private_flag
 and e.LOAD_EMPTY_FLAG = 'E'
 and e.CONT_SIZE_FLAG = 'T'
 and e.DEL_FLAG = 'N'
 and e.EFF_TO_DT is null;
 exception
 when no_data_found then
 raise_application_error(-20001,'Rate is not present in the Rate Master...');
 when too_many_rows then
 raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
 end;
 else
 l_empty_20_rate_value := 0;
 end if;
 if l_empty_above_20 > 0 then
 begin
 select RATE_AMT/nvl(CARGO_UNIT,1) into l_empty_above_20_rate_value
 from RO_M_SIDING_CHARGE e
 where e.CARGO_CONT_FLAG = j.cargo_cont_flag
 and e.LOCO_FLAG = j.loco_flag
 and e.PRIVATE_FLAG = j.private_flag
 and e.LOAD_EMPTY_FLAG = 'E'
 and e.CONT_SIZE_FLAG = 'F'
 and e.DEL_FLAG = 'N'
 and e.EFF_TO_DT is null;
 exception
 when no_data_found then
 raise_application_error(-20001,'Rate is not present in the Rate Master...');
 when too_many_rows then
 raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
 end;
 else
 l_empty_above_20_rate_value := 0;
 end if;

 l_val := (nvl(l_loaded_20,0) * l_loaded_20_rate_value) +
 (nvl(l_loaded_above_20,0) * l_loaded_above_20_rate_value) +
 (nvl(l_empty_20,0) * l_empty_20_rate_value) +
 (nvl(l_empty_above_20,0) * l_empty_above_20_rate_value) ;



 end if;
 end if;
 end if;
 end loop;
return (l_val);
END EPISVOC.RO_RAIL_ENDORSEMENT_CHG_FN; 
/

