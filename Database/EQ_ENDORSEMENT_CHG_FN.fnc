CREATE OR REPLACE FUNCTION "EQ_ENDORSEMENT_CHG_FN" (
p_cfs_no varchar2
)
return number IS
cursor C_EQUIP_FOR_ENDORSE is
select b.RESOURCE_INDENT_ID,b.EQUIP_SRL_NO,a.EQUIP_TYPE_CD,
a.TONS_HANDLED,a.NO_OF_HOIST,a.NO_OF_PACK,a.NO_OF_SHIFTS,a.NO_OF_HRS,a.TONNES_PER_HOIST 
from EQ_T_EQUIP_USAGE a,EQ_TD_EQUIP_HIRE_ASS b
where a.EQ_HIRE_ASSM_ID = b.EQ_HIRE_ASSM_ID
and a.HIRE_ASSM_SRL_NO = b.HIRE_ASSM_SRL_NO
and b.CFS_NO = p_cfs_no
and a.IDLE_FLAG = 'N'
and a.TO_TIME is not null;


-- commented on 04-March-2013 
/*select RESOURCE_INDENT_ID, EQUIP_SRL_NO, EQUIP_TYPE_CD,
TONS_HANDLED, NO_OF_HOIST, NO_OF_PACK, NO_OF_SHIFTS,NO_OF_HRS, TONNES_PER_HOIST
from PO_TD_LOGSHEET_EQUIP_TR
where RESOURCE_INDENT_ID in (select RESOURCE_INDENT_ID from EQ_TD_EQUIP_HIRE_ASS where CFS_NO = p_cfs_no)
and IDLE_FLAG = 'N'
and LOG_SHEET_NO in (select LOG_SHEET_NO from PO_TH_LOGSHEET_TR where LOG_SHEET_ACTIVITY = 'Y')
union all
select RESOURCE_INDENT_ID, EQUIP_SRL_NO, EQUIP_TYPE_CD,
QTY,NO_OF_HOIST,NO_OF_PACK,NO_OF_SHIFTS,NO_OF_HRS,TONNES_PER_HOIST
from PO_TD_STORE_MOVE_OCCU_EQ
where RESOURCE_INDENT_ID in (select RESOURCE_INDENT_ID from EQ_TD_EQUIP_HIRE_ASS where CFS_NO = p_cfs_no)
and IDLE_FLAG = 'N';*/




v_val number :=0;
l_rate_value number;
l_pval TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_foreign_costal EQ_TH_EQUIP_HIRE_ASS.FOREIGN_COSTAL%type;
l_outside_port_flag EQ_TH_EQUIP_HIRE_ASS.OUTSIDE_PORT_FLAG%type;
l_pval_for_outside_port_flag TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_remainder number (3,2);
l_no_of_shift number (12,1);
l_no_of_hrs number (12,1);
v_cnt number;
l_time_in_min number := 0;

BEGIN

 begin
 select RATE_VALUE/nvl(UNIT_VALUE,1) into l_rate_value
 from EQ_M_RATE e
 where e.RATE_CD in (select rate_code from EQ_TD_EQUIP_HIRE_ASS where CFS_NO = p_cfs_no)
 and e.DEL_FLAG = 'N'
 and e.VALID_UPTO is null;
 exception
 when no_data_found then
 raise_application_error(-20001,'Rate is not present in the Rate Master...');
 end;

 select count(*) into v_cnt from EQ_TH_RESOURCE_INDENT
 where RESOURCE_INDENT_ID in (select RESOURCE_INDENT_ID from EQ_TD_EQUIP_HIRE_ASS where CFS_NO = p_cfs_no)
 and CANCEL_APPROVED_BY is not null;

if v_cnt > 0 then

 select (b.START_TIME - a.CANCEL_DATE_BY_AGENT)*24*60 into l_time_in_min
 from EQ_TH_RESOURCE_INDENT a, EQ_TD_RES_INDENT_EQUIP b
 where a.RESOURCE_INDENT_ID = b.RESOURCE_INDENT_ID
 and a.CANCEL_DATE_BY_AGENT is not null
 and a.RESOURCE_INDENT_ID in (select RESOURCE_INDENT_ID from EQ_TD_EQUIP_HIRE_ASS where CFS_NO = p_cfs_no);

 /*if l_time_in_min < 121 then
 l_no_of_shift := 1;
 v_val := l_no_of_shift * l_rate_value;
 else
 v_val := 0;
 end if;*/

 --Changed according to business dated - 28/1/2013


 SELECT SUM(NVL(NO_OF_HOURS,0)) INTO l_no_of_hrs FROM EQ_TD_EQUIP_HIRE_ASS
 WHERE RESOURCE_INDENT_ID IN (SELECT RESOURCE_INDENT_ID FROM EQ_TH_RESOURCE_INDENT WHERE CANCEL_APPROVED_BY IS NOT NULL);


 if l_time_in_min < 121 then
 if l_no_of_hrs > 0 then
 v_val := 8 * l_rate_value; --- only 8 Hrs
 else
 v_val := 0;
 end if;
 else
 v_val := 0;
 end if;

else

 for i in C_EQUIP_FOR_ENDORSE
 loop

 if i.TONNES_PER_HOIST is not null and i.NO_OF_HOIST is not null
 and i.NO_OF_HRS is null
 and i.NO_OF_SHIFTS is null then

 v_val := v_val + (i.TONNES_PER_HOIST * i.NO_OF_HOIST * l_rate_value);

 elsif i.NO_OF_SHIFTS is not null
 and i.TONNES_PER_HOIST is null and i.NO_OF_HOIST is null
 and i.NO_OF_HRS is null then

 select mod(i.NO_OF_SHIFTS,1) into l_remainder from dual;

 if l_remainder > 0.5 then
 l_no_of_shift := ceil(i.NO_OF_SHIFTS);
 elsif l_remainder = 0 then
 l_no_of_shift := i.NO_OF_SHIFTS;
 else
 l_no_of_shift := floor(i.NO_OF_SHIFTS) + 0.5 ;
 end if;

 v_val := v_val + (l_no_of_shift * l_rate_value);


 elsif i.NO_OF_HRS is not null
 and i.TONNES_PER_HOIST is null and i.NO_OF_HOIST is null
 and i.NO_OF_SHIFTS is null then

 select OUTSIDE_PORT_FLAG into l_outside_port_flag from EQ_TH_EQUIP_HIRE_ASS
 where EQ_HIRE_ASSM_ID in (select EQ_HIRE_ASSM_ID from EQ_TD_EQUIP_HIRE_ASS where CFS_NO = p_cfs_no);

 if l_outside_port_flag = 'Y' then
 select pval into l_pval_for_outside_port_flag from TC_GN_M_SYSTEMPARAMS
 where pkey ='eq.ass.outsidePort';
 else
 l_pval_for_outside_port_flag:= 0;
 end if;

 v_val := v_val + ((i.NO_OF_HRS * l_RATE_VALUE)*((100+l_pval_for_outside_port_flag)/100));

 else
 raise_application_error(-20001,'Value can not be generated due to improper parameters...');
 end if;
 end loop;
end if;
return (v_val);
END EPISVOC.EQ_ENDORSEMENT_CHG_FN; 
/

