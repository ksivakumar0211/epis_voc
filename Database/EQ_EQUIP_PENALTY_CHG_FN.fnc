CREATE OR REPLACE FUNCTION EPISVOC.EQ_EQUIP_PENALTY_CHG_FN(
--p_res_indent_id            varchar2
p_service_date            date
)
return number IS
l_val                                    number;

BEGIN

-- select CEIL(SYSDATE - p_service_date) INTO  l_val from dual;    //Change on 04-june-2013
select FLOOR(SYSDATE - p_service_date) INTO  l_val from dual; 


-- COMMENTED ACCORDING  TO SUBHAJIT DATED 06-NOV-2012

    /*select count(*) into v_cnt from
    (
    select RESOURCE_INDENT_ID
    from PO_TD_LOGSHEET_EQUIP_TR
    where RESOURCE_INDENT_ID = p_res_indent_id
    and IDLE_FLAG = 'N'
    union
    select RESOURCE_INDENT_ID
    from PO_TD_STORE_MOVE_OCCU_EQ
    where RESOURCE_INDENT_ID = p_res_indent_id
    and IDLE_FLAG = 'N'
    );

    if v_cnt > 0 then
          select pval into l_pval from TC_GN_M_SYSTEMPARAMS
          where pkey ='eq.penalty.percentage';
     else
       l_pval := 0;
     end if;*/
     


--commented on 04-March-2013 

/*select CEIL(SYSDATE - NVL(MIN(FROM_TIME),SYSDATE)) INTO  l_val from
    (
    select FROM_TIME
    from PO_TD_LOGSHEET_EQUIP_TR
    where RESOURCE_INDENT_ID = p_res_indent_id
    and IDLE_FLAG = 'N'
    union
    select FROM_TIME
    from PO_TD_STORE_MOVE_OCCU_EQ
    where RESOURCE_INDENT_ID = p_res_indent_id
    and IDLE_FLAG = 'N'
    );*/

--commented on 10-March-2013 
/*
select CEIL(SYSDATE - NVL(MIN(FROM_TIME),SYSDATE)) INTO  l_val 
from EQ_T_EQUIP_USAGE
where (EQ_HIRE_ASSM_ID,HIRE_ASSM_SRL_NO) in 
(select EQ_HIRE_ASSM_ID,HIRE_ASSM_SRL_NO from EQ_TD_EQUIP_HIRE_ASS where RESOURCE_INDENT_ID = p_res_indent_id)
and IDLE_FLAG = 'N';*/


return (l_val);
END EQ_EQUIP_PENALTY_CHG_FN; 
/

