CREATE OR REPLACE FUNCTION "RO_RAIL_END_LOADED_A_20_CHG_FN" (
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


l_loaded_above_20 number:=0;

BEGIN

for i in C_load_empty_container
loop

 if i.CONT_NO1 is not null and i.CONT_SIZE1 in ('F','G') and i.CONT1_LOAD_EMPTY_FLAG is not null and i.CONT1_LOAD_EMPTY_FLAG = 'L' then
 l_loaded_above_20 := l_loaded_above_20 + 1;
 end if; 
 
 if i.CONT_NO2 is not null and i.CONT_SIZE2 in ('F','G') and i.CONT2_LOAD_EMPTY_FLAG is not null and i.CONT2_LOAD_EMPTY_FLAG = 'L'then
 l_loaded_above_20 := l_loaded_above_20 + 1;
 end if; 


end loop;


return (l_loaded_above_20);

END EPISVOC.RO_RAIL_END_LOADED_A_20_CHG_FN; 
/

