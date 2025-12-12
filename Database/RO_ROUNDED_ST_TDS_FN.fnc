CREATE OR REPLACE FUNCTION "RO_ROUNDED_ST_TDS_FN" (
p_total_amount      number,
p_type              varchar2
)
return number IS
l_val                                 RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%type;

l_only_service_tax                    TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_edu_cess_st                         TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_higher_edu_cess_st                  TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_tds_per                             TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_only_service_tax_amt                RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%type;
l_edu_cess                            RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%type;
l_h_edu_cess                          RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%type;
l_less_tds                            RO_T_RAIL_CHARGE_ASS.SERVICE_TAX_AMT%type;

/*  For Service Tax use 'ST' in p_type parameter and for TDS use 'TDS'  in p_type parameter */

BEGIN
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
     select pval into l_tds_per
     from TC_GN_M_SYSTEMPARAMS
     where pkey = 'eq.tdsVal';
     exception
     when no_data_found then
     l_higher_edu_cess_st := 0;
    end;

    l_only_service_tax_amt  := round((CEIL(p_total_amount) * (l_only_service_tax/100)));
    l_edu_cess              := round((l_only_service_tax_amt * (l_edu_cess_st/100)));
    l_h_edu_cess            := round((l_only_service_tax_amt * (l_higher_edu_cess_st/100)));
    l_less_tds              := round((CEIL(p_total_amount) + l_only_service_tax_amt + l_edu_cess + l_h_edu_cess ) * (l_tds_per/100));
   
   if  p_type = 'ST' then
    l_val := l_only_service_tax_amt + l_edu_cess + l_h_edu_cess ;
   elsif p_type = 'TDS' then
    l_val := l_less_tds;
   else
     l_val := 0;
   end if;
  return (l_val);
END; 
/

