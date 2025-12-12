CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_NON_ALLOCATED_REL_ST_VW
(BERTH_GANG_ALLOT_ID, VCN, DESIGNATION_ID, DESIGNATION_NAME)
AS 
select A.berth_gang_allot_id,A.vcn,B.designation_id,B.designation_name from  
(select row_number() over(partition by A.vcn order by length(A.reliever) desc) sl,berth_gang_allot_id,vcn,reliever  from  
(select distinct B.berth_gang_allot_id,B.vcn,  
case  
when A.spec_op_id  is null then  
(select reliever from chlp_mh_cargo_man_scal_dtls where manning_scale_id = A.manning_scale_id )  
else  
(select  
case  
when reliever is null then  
(select reliever from chlp_mh_cargo_man_scal_dtls where manning_scale_id = A.manning_scale_id )  
else  
reliever  
end  
from chlp_m_special_operation where special_op_id = A.spec_op_id)  
end reliever  
from chlp_td_agent_indent_info_vw A ,chlp_th_brth_wise_gng_altmnt B,  
(select value from system_parameters where description = 'LAST SHIFT FOR GANG ALLOCATION') C,chlp_th_agent_indent_info D  
where  
A.indent_code  = B.indent_code  
and d.indent_code = b.indent_code  
and A.gang_number = B.gang_number  
and d.is_reliever = 'Y'  
and trunc(b.date_of_allotment) = trunc(sysdate)  
and b.shift_id = c.value)A)A,chlp_m_designation B  
where  
instr(A.reliever,B.short_desg,1) > 0  
and A.sl = 1
/



