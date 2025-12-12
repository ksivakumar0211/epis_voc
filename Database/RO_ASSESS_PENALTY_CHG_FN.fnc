CREATE OR REPLACE FUNCTION EPISVOC.RO_ASSESS_PENALTY_CHG_FN(
p_grand_amt NUMBER,
p_service_date date,
p_cfs_date date
)
return number IS
l_val number;
l_pval TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_no_of_days number;
BEGIN
if p_service_date < p_cfs_date then
select pval into l_pval from TC_GN_M_SYSTEMPARAMS
where pkey ='ro.penalty.percentage';
--select ceil(p_cfs_date - p_service_date) INTO l_no_of_days from dual;
--l_val := round((((p_grand_amt * l_no_of_days)/365)* (l_pval/100)),2);
select abs(TRUNC(p_cfs_date) - trunc(p_service_date)) INTO l_no_of_days from dual;
l_val :=ROUND(l_no_of_days*((p_grand_amt*(l_pval/100))/365)) ;
--select round(l_val) into l_val from dual;
else
l_val := 0;
end if;
return (l_val);
END RO_ASSESS_PENALTY_CHG_FN; 
/

