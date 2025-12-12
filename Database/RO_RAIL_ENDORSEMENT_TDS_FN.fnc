CREATE OR REPLACE FUNCTION "RO_RAIL_ENDORSEMENT_TDS_FN" (
p_asst_bill_no varchar2
)
return number IS

 l_actual_service_amt number :=0;
 l_tds_amount number :=0;
 l_service_tax_rate number :=0;
 l_service_tax_amount number :=0;
 l_only_edu_cess_rate number :=0;
 l_only_edu_cess number :=0;
 l_only_h_edu_cess_rate number :=0;
 l_only_h_edu_cess number :=0;
 


BEGIN

 select RO_RAIL_ENDORSEMENT_CHG_FN(p_asst_bill_no) into l_actual_service_amt from dual; 
 
 select ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.onlyservicetax')/100) into l_service_tax_rate from dual;

 l_service_tax_amount := ceil(l_actual_service_amt * l_service_tax_rate);
 
 select ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.edu_cess_on_st')/100) into l_only_edu_cess_rate from dual;
 
 l_only_edu_cess := ceil(l_service_tax_amount * l_only_edu_cess_rate );
 
 
 select ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.higher_edu_cess_on_st')/100) into l_only_h_edu_cess_rate from dual;
 
 l_only_h_edu_cess := ceil(l_service_tax_amount * l_only_h_edu_cess_rate);
 
 l_tds_amount := (l_service_tax_amount+l_only_edu_cess+l_only_h_edu_cess);
 

return (l_tds_amount);

END EPISVOC.RO_RAIL_ENDORSEMENT_TDS_FN; 
/

