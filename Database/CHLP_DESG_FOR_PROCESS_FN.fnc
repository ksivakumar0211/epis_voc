CREATE OR REPLACE FUNCTION "CHLP_DESG_FOR_PROCESS_FN" (p_designation VARCHAR2) return char
IS
l_desg_list varchar2(4000);
l_return char(1);
BEGIN
select value into l_desg_list from system_parameters where description = 'DESIGNATION FOR PROCESSES';
select 'Y' into l_return from chlp_m_designation where designation_id = p_designation
and instr(l_desg_list,short_desg,1) > 0;
return l_return;
exception
when no_data_found then
return 'N';
END EPISVOC.CHLP_DESG_FOR_PROCESS_FN;
/

