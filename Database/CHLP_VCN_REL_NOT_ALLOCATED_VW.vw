CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_VCN_REL_NOT_ALLOCATED_VW
(VCN)
AS 
select distinct vcn from chlp_th_agent_indent_info A,  
(select value from system_parameters where description = 'LAST SHIFT FOR GANG ALLOCATION') B  
where  
trunc(actual_date_of_work) = trunc(sysdate)  
and is_reliever = 'Y'  
and instr(A.working_shift,B.value,1)> 0  
minus  
select distinct A.vcn from chlp_th_brth_wise_gng_altmnt A,chlp_td_brthwse_gng_altmnt_rol B,  
(select value from system_parameters where description = 'LAST SHIFT FOR GANG ALLOCATION') C  
where  
A.BERTH_GANG_ALLOT_ID = B.BERTH_GANG_ALLOT_ID  
and trunc(A.date_of_allotment) = trunc(sysdate)  
and B.is_reliever ='Y'  
and A.shift_id = C.value
/



