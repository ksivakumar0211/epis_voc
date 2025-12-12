CREATE OR REPLACE function EPISVOC.GN_MISC_PENALTY_AMT(p_endorsement_no varchar2)
return number is
l_penalty_amt number;
begin
  begin
   select sum(nvl(ref_assess_tot_amt,0)) into l_penalty_amt from gn_th_invoice 
   where ref_cfs_no in (select REF_CFS_NO from GN_ALL_ASS_ENDR where REF_ENDR_NO = p_endorsement_no)
   and gl_code ='R748';
  exception when no_data_found then
     l_penalty_amt := 0;
  end;
return(l_penalty_amt);
end GN_MISC_PENALTY_AMT; 
/

