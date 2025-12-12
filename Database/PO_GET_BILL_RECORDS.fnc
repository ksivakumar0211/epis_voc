CREATE OR REPLACE function EPISVOC.PO_GET_BILL_RECORDS(f_agent_no varchar2,f_vessel_no varchar2)
return varchar2
is
  cursor c1 is
  select ref_endorsement_no||'|'||agent_customer_id||'|'||gl_code kstr
  from gn_th_invoice 
  where TYPE_OF_TRANSACTION='E'
  and REF_REFUND_NO is null
  and agent_customer_id =f_agent_no
  and VESSEL_NO=f_vessel_no
  and substr(ref_endorsement_no,-3)='WRE';
  
  tstr varchar2(20000);
begin
  for i in c1
  loop
   
   tstr:= tstr||','||i.kstr;
   
   
  end loop;
  
  return substr(tstr,2,length(tstr));
end; 
/

