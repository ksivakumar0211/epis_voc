CREATE OR REPLACE procedure EPISVOC.CHLP_POPU_CURR_EXCH_RATE_PROC (P_CFS_NO VARCHAR2 )
IS
l_addl_cnt                  NUMBER; 
l_curr_excahnge_rate_val    GN_TH_INVOICE.CURRENCY_EXCHANGE_RATE%TYPE;   
BEGIN
    select count(*) into l_addl_cnt from GN_END_ADDITIONAL_CFS_HIST
    where  cfs_no = P_CFS_NO;
        
    if l_addl_cnt = 0 then            
        select sum(nvl(REF_ASSESS_TOT_AMT,0)) into l_curr_excahnge_rate_val
        from GN_TH_INVOICE 
        where ref_cfs_no = P_CFS_NO
        and type_of_transaction = 'A';
    
        update GN_TH_INVOICE set CURRENCY_EXCHANGE_RATE = l_curr_excahnge_rate_val
        where ref_cfs_no = P_CFS_NO
        and type_of_transaction = 'A'; 
    end if;   
END; 
/

