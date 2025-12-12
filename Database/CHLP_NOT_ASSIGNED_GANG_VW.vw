CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_NOT_ASSIGNED_GANG_VW
(INDENT_CODE, TYPE_OF_INDENT, MODE_OF_OPERATION, POSITION_CODE, POSITION_NAME, 
 DATE_OF_ALLOTMENT, ZONE_ID, GANG_NUMBER, IS_DUST_ALLOW, IS_CRANE_ALLOW, 
 VCN, VALUE)
AS 
select B.indent_code INDENT_CODE,B.type_of_indent TYPE_OF_INDENT,C.mode_of_operation_id MODE_OF_OPERATION, 
B.position_cd POSITION_CODE,NVL(a.POSITION_NAME,'ZONE-B') POSITION_NAME,sysdate DATE_OF_ALLOTMENT,B.zone_id ZONE_ID,C.gang_number GANG_NUMBER,C.is_dust_allow IS_DUST_ALLOW,  
C.is_crane_allow IS_CRANE_ALLOW,B.vcn VCN ,D.value  
from chlp_th_agent_indent_info B,chlp_td_agent_indent_info C , vs_md_loc_position A ,
(select value from system_parameters where description = 'LAST SHIFT FOR GANG ALLOCATION') D  
where  
B.indent_code = C.indent_code  
and b.POSITION_CD = a.POSITION_CD(+)
and trunc(B.actual_date_of_work) = trunc(sysdate)  
and instr(B.working_shift,D.value,1) > 0  
and B.indent_code||C.gang_number not in (select indent_code||gang_number  
from chlp_th_brth_wise_gng_altmnt where trunc(date_of_allotment) = trunc(sysdate) and shift_id = D.value)
/



