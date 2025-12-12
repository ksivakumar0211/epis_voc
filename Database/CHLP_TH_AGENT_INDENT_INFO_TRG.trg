CREATE OR REPLACE TRIGGER EPISVOC."CHLP_TH_AGENT_INDENT_INFO_TRG" after update of act_deact_flag on chlp_th_agent_indent_info
for each row
declare
begin
if updating and :new.act_deact_flag = 'Y' then
update chlp_td_agent_indent_info set act_deact_flag = 'Y' where indent_code = :new.indent_code;
end if;
end chlp_th_agent_indent_info_trg;
/




