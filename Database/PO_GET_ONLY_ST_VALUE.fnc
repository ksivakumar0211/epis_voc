CREATE OR REPLACE function EPISVOC.PO_GET_ONLY_ST_VALUE (f_base_amount number)
return NUMBER is
 v_service_tax_amt  number(14,2):=0;
 v_service_tax_pct  number(14,2):=0;
 v_tot_amt          number(14,2):=0;
 l_tds_pct          number(14,2):=0;
 l_only_service_tax_amt                                  EQ_TD_EQUIP_HIRE_ASS.SERVICE_TAX_AMT%type;
 l_only_service_tax                                      TC_GN_M_SYSTEMPARAMS.PVAL%type;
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
    
    v_wrate:=CEIL(f_base_amount);
    l_only_service_tax_amt := (v_wrate * (l_only_service_tax/100));

      l_only_service_tax_amt:=round(l_only_service_tax_amt);

if v_wrate > 0 then 
if l_only_service_tax_amt < 1 then
 l_only_service_tax_amt:=1;
end if;
end if;

    
v_service_tax_amt :=round((l_only_service_tax_amt));

v_tot_amt:=(v_wrate+v_service_tax_amt);

   return v_service_tax_amt;
  exception
  when others then return 0;
end; 
/

