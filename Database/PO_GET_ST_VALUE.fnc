CREATE OR REPLACE function EPISVOC.PO_GET_ST_VALUE (f_base_amount number)
return NUMBER is
 v_service_tax_amt  number(14,2):=0;
 v_tds_amount       number(14,2):=0;
 v_service_tax_pct  number(14,2):=0;
 v_tds_pct          number(14,2):=0;
 v_tot_amt          number(14,2):=0;
 l_tds_pct          number(14,2):=0;
 l_only_service_tax_amt                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_edu_cess                                   EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_ref_assess_h_edu_cess                                 EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_only_service_tax                                      TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_edu_cess_st                                           TC_GN_M_SYSTEMPARAMS.PVAL%type;
 l_higher_edu_cess_st                                    TC_GN_M_SYSTEMPARAMS.PVAL%type;
 v_wrate            number(14,2):=0;


begin

    begin
     select pval into l_only_service_tax
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.ass.onlyservicetax';
     exception
     when no_data_found then
     l_only_service_tax := 0;
    end;
    begin
     select pval into l_edu_cess_st
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.ass.edu_cess_on_st';
     exception
     when no_data_found then
     l_edu_cess_st := 0;
    end;
    begin
     select pval into l_higher_edu_cess_st
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.ass.higher_edu_cess_on_st';
     exception
     when no_data_found then
     l_higher_edu_cess_st := 0;
    end;

    begin
     select pval into l_tds_pct
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.tdsVal';
     exception
     when no_data_found then
     l_higher_edu_cess_st := 0;
    end;
    v_wrate:=CEIL(f_base_amount);
    l_only_service_tax_amt := (v_wrate * (l_only_service_tax/100));
--    if l_only_service_tax_amt < 1 then
--      l_only_service_tax_amt:=1;
--    else
      l_only_service_tax_amt:=round(l_only_service_tax_amt);
--    end if;
    l_ref_assess_edu_cess   := (l_only_service_tax_amt * l_edu_cess_st)/100;
--    if l_ref_assess_edu_cess < 1 then
--       l_ref_assess_edu_cess   :=1;
--    else
      l_ref_assess_edu_cess   :=round(l_ref_assess_edu_cess);
--    end if;
    l_ref_assess_h_edu_cess := (l_only_service_tax_amt * l_higher_edu_cess_st)/100;

--    if l_ref_assess_h_edu_cess < 1 then
--     l_ref_assess_h_edu_cess :=1;
--    else
     l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess);
--    end if;
    


    --added by suamn
if v_wrate > 0 then 
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
if l_ref_assess_edu_cess < 1 then
l_ref_assess_edu_cess:=1;
end if;
if l_ref_assess_h_edu_cess < 1 then
l_ref_assess_h_edu_cess:=1;
end if;
end if;

    
v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)));
v_tds_amount      :=round((((v_wrate+v_service_tax_amt) * l_tds_pct)/100));


--v_tot_amt:=(v_wrate+v_service_tax_amt)-v_tds_amount;
v_tot_amt:=(v_wrate+v_service_tax_amt);

  --return  v_tot_amt;
/*  if v_service_tax_amt > 3 then
  return v_service_tax_amt;
  else
   return 0;
  end if;
 */ 
   return v_service_tax_amt;
  exception
  when others then return 0;
end; 
/

