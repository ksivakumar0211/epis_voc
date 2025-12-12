CREATE OR REPLACE procedure EPISVOC.GN_ADDL_PAY_REFUND_ADJUST_PR(
p_endorse_no        in varchar2,
p_vessel_no         in varchar2,
p_agent_cd          in varchar2,
p_zone_id           in varchar2,
p_created_by        in varchar2,
p_created_on        in date

) is
l_adj_count                     number;
l_adjust_cfs_tot_amt            number(14,2);
l_adjust_refund_tot_amt         number(14,2);
l_dbn_crn_flag                  varchar2(1);
l_adjust_cfs_refund_amt         number(14,2);
l_ref_assessment_no             varchar2(20);
l_ref_assessment_date           date;
l_adj_gl_code                   varchar2(10);
l_ref_endorsement_date          date;
l_adjust_srl_no                 number(8);

l_adjust_cfs_amt                number(14,2);
l_adjust_cfs_st_amt             number(14,2);
l_adjust_cfs_edu_amt            number(14,2);
l_adjust_cfs_hedu_amt           number(14,2);
l_adjust_cfs_tds_amt            number(14,2);

l_adjust_refund_amt             number(14,2);
l_adjust_refund_st_amt          number(14,2);
l_adjust_refund_edu_amt         number(14,2);
l_adjust_refund_hedu_amt        number(14,2);
l_adjust_refund_tds_amt         number(14,2);

l_adj_cfs_refund_amt            number(14,2);
l_adj_cfs_refund_st_amt         number(14,2);
l_adj_cfs_refund_edu_amt        number(14,2);
l_adj_cfs_refund_hedu_amt       number(14,2); 
l_adj_cfs_refund_tds_amt        number(14,2);
begin
 
    select count(*) into l_adj_count 
    from gn_th_invoice where REF_REFUND_TOT_AMT > 0 and ref_refund_no is null
    and ref_endorsement_no in (select endorsement_no from GN_END_ADDITIONAL_CFS_HIST)
    and ref_endorsement_no = p_endorse_no;

    if l_adj_count > 0 then

        select sum(nvl(ref_assess_amt,0)),sum(nvl(ref_assess_st,0)),sum(nvl(ref_assess_edu_cess,0)),
        sum(nvl(ref_assess_h_edu_cess,0)),sum(nvl(ref_assess_tds,0)),sum(nvl(ref_assess_tot_amt,0)) 
        into l_adjust_cfs_amt,l_adjust_cfs_st_amt,l_adjust_cfs_edu_amt,
        l_adjust_cfs_hedu_amt,l_adjust_cfs_tds_amt,l_adjust_cfs_tot_amt 
        from GN_TH_INVOICE
        where ref_cfs_no in (select distinct CFS_NO
        from GN_END_ADDITIONAL_CFS_HIST
        where ENDORSEMENT_NO in (select ref_endorsement_no from gn_th_invoice where REF_REFUND_TOT_AMT > 0 and ref_refund_no is null)
        and endorsement_no = p_endorse_no) and gl_code <> 'R748';

        select sum(nvl(ref_refund_amt,0)),sum(nvl(ref_refund_st,0)),sum(nvl(ref_refund_edu_cess,0)),
        sum(nvl(ref_refund_h_edu_cess,0)),sum(nvl(ref_refund_tds,0)),sum(nvl(ref_refund_tot_amt,0)) 
        into l_adjust_refund_amt,l_adjust_refund_st_amt,l_adjust_refund_edu_amt,
        l_adjust_refund_hedu_amt,l_adjust_refund_tds_amt,l_adjust_refund_tot_amt 
        from gn_th_invoice
        where ref_endorsement_no = p_endorse_no;

        if l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt = 0 then
           null;
        else
    
            if l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt > 0 then
               l_dbn_crn_flag               := 'D';
               l_adjust_cfs_refund_amt      := (l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt);
           
               l_adj_cfs_refund_amt         :=  l_adjust_cfs_amt  - l_adjust_refund_amt;
               l_adj_cfs_refund_st_amt      :=  l_adjust_cfs_st_amt  - l_adjust_refund_st_amt;
               l_adj_cfs_refund_edu_amt     :=  l_adjust_cfs_edu_amt  - l_adjust_refund_edu_amt;
               l_adj_cfs_refund_hedu_amt    :=  l_adjust_cfs_hedu_amt  - l_adjust_refund_hedu_amt;
               l_adj_cfs_refund_tds_amt     :=  l_adjust_cfs_tds_amt  - l_adjust_refund_tds_amt;
           
               for q in (select distinct CFS_NO
                        from GN_END_ADDITIONAL_CFS_HIST
                        where ENDORSEMENT_NO = p_endorse_no)
               loop
                    select ref_assessment_no,ref_assessment_date,gl_code 
                    into l_ref_assessment_no,l_ref_assessment_date,l_adj_gl_code 
                    from gn_th_invoice 
                    where ref_cfs_no = q.CFS_NO;
                
                    update gn_th_invoice set 
                    ref_assessment_no = l_ref_assessment_no,
                    ref_assessment_date = l_ref_assessment_date,
                    ref_cfs_no = q.CFS_NO,
                    currency_exchange_rate = l_adjust_cfs_refund_amt,
                    payment_mode = 'P'                                             
                    where ref_endorsement_no    = p_endorse_no;
                   -- and gl_code                 = l_adj_gl_code
                   -- and ref_refund_tot_amt      > 0;
               
                    update gn_th_invoice set                               
                    currency_exchange_rate = l_adjust_cfs_refund_amt
                    where ref_cfs_no = q.CFS_NO;
 
               end loop;
           
                    update gn_th_invoice set
                    -- After discussion with Suvashis , commented below 2 lines  
                    --ref_endorsement_no = null,
                    --ref_endorsement_date = null,
                    type_of_transaction ='A'                                       
                    where ref_endorsement_no    = p_endorse_no
                    and REF_REFUND_TOT_AMT > 0;
           
                SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_adjust_srl_no FROM VS_T_ADJUSTMENT_CFS_END;

                INSERT INTO VS_T_ADJUSTMENT_CFS_END VALUES (l_adjust_srl_no,p_vessel_no,p_agent_cd,p_zone_id,
                p_endorse_no,l_dbn_crn_flag,l_adjust_cfs_refund_amt,p_created_by, p_created_on,l_adj_cfs_refund_amt,
                l_adj_cfs_refund_st_amt,l_adj_cfs_refund_edu_amt,l_adj_cfs_refund_hedu_amt,l_adj_cfs_refund_tds_amt);
            

            elsif l_adjust_cfs_tot_amt - l_adjust_refund_tot_amt < 0 then
               l_dbn_crn_flag           := 'C';
               l_adjust_cfs_refund_amt  := (l_adjust_refund_tot_amt - l_adjust_cfs_tot_amt);
           
               l_adj_cfs_refund_amt         :=  l_adjust_refund_amt - l_adjust_cfs_amt;
               l_adj_cfs_refund_st_amt      :=  l_adjust_refund_st_amt - l_adjust_cfs_st_amt;
               l_adj_cfs_refund_edu_amt     :=  l_adjust_refund_edu_amt - l_adjust_cfs_edu_amt;
               l_adj_cfs_refund_hedu_amt    :=  l_adjust_refund_hedu_amt - l_adjust_cfs_hedu_amt;
               l_adj_cfs_refund_tds_amt     :=  l_adjust_refund_tds_amt - l_adjust_cfs_tds_amt;
                      
               for r in (select distinct CFS_NO
                        from GN_END_ADDITIONAL_CFS_HIST
                        where ENDORSEMENT_NO = p_endorse_no)
               loop
                    select distinct ref_endorsement_date
                    into l_ref_endorsement_date
                    from gn_th_invoice 
                    where ref_endorsement_no = p_endorse_no;
                
                    /*select gl_code 
                    into l_adj_gl_code 
                    from gn_th_invoice 
                    where ref_cfs_no = r.CFS_NO;*/
                
                    update gn_th_invoice set 
                    ref_endorsement_no = p_endorse_no,
                    ref_endorsement_date = l_ref_endorsement_date                 
                    where ref_cfs_no            = r.CFS_NO;
                    --and gl_code                 = l_adj_gl_code
                    --and ref_assess_tot_amt      > 0;
                
                    update gn_th_invoice set 
                    currency_exchange_rate = l_adjust_cfs_refund_amt,
                    payment_mode = 'E',
                    type_of_transaction = 'E'                                             
                    where ref_endorsement_no = p_endorse_no;
               end loop;
           
                    update gn_th_invoice set 
                    ref_assessment_no = null,
                    ref_assessment_date = null,
                    ref_cfs_no =null                                      
                    where ref_endorsement_no    = p_endorse_no;
           
                SELECT NVL(MAX(SRL_NO),0) + 1 INTO l_adjust_srl_no FROM VS_T_ADJUSTMENT_CFS_END;

                INSERT INTO VS_T_ADJUSTMENT_CFS_END VALUES (l_adjust_srl_no,p_vessel_no,p_agent_cd,p_zone_id,
                p_endorse_no,l_dbn_crn_flag,l_adjust_cfs_refund_amt,p_created_by, p_created_on,l_adj_cfs_refund_amt,
                l_adj_cfs_refund_st_amt,l_adj_cfs_refund_edu_amt,l_adj_cfs_refund_hedu_amt,l_adj_cfs_refund_tds_amt);

            end if;  
         end if;
    else
        null;
    end if;
end GN_ADDL_PAY_REFUND_ADJUST_PR; 
/

