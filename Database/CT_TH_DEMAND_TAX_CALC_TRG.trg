CREATE OR REPLACE TRIGGER EPISVOC."CT_TH_DEMAND_TAX_CALC_TRG" BEFORE INSERT ON EPISVOC.CT_TH_RENT_DEMAND_NOTE FOR EACH ROW
DECLARE
l_tot_assess_amt        number(14,5):=0;
l_only_service_tax      number(14,5):=0;
l_edu_cess_st           number(14,5):=0;
l_higher_edu_cess_st    number(14,5):=0;
l_only_service_tax_amt  number(14,5):=0;
l_ref_assess_edu_cess   number(14,5):=0;
l_ref_assess_h_edu_cess number(14,5):=0;
l_tds_pct               number(14,2):=0;
v_service_tax_amt       number(14,2):=0;
v_tds_amount            number(14,2):=0;
v_total_assess_amount   number(14,2):=0;
Begin
      BEGIN
         SELECT pval
           INTO l_only_service_tax
           FROM tc_gn_m_systemparams
          WHERE pkey = 'eq.ass.onlyservicetax';
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_only_service_tax := 0;
      END;

      BEGIN
         SELECT pval
           INTO l_edu_cess_st
           FROM tc_gn_m_systemparams
          WHERE pkey = 'eq.ass.edu_cess_on_st';
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_edu_cess_st := 0;
      END;

      BEGIN
         SELECT pval
           INTO l_higher_edu_cess_st
           FROM tc_gn_m_systemparams
          WHERE pkey = 'eq.ass.higher_edu_cess_on_st';
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_higher_edu_cess_st := 0;
      END;

      BEGIN
         SELECT pval
           INTO l_tds_pct
           FROM tc_gn_m_systemparams
          WHERE pkey = 'po.tdsVal.rental';
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_tds_pct := 0;
      END;
      
    l_tot_assess_amt := :new.TOTAL_RENT_CHARGE;  
      
    l_tot_assess_amt        := ceil(l_tot_assess_amt);
    l_only_service_tax_amt  := (l_tot_assess_amt * (l_only_service_tax/100));
    l_only_service_tax_amt  :=round(l_only_service_tax_amt);
    l_ref_assess_edu_cess   := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
    l_ref_assess_edu_cess   :=round(l_ref_assess_edu_cess);
    l_ref_assess_h_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
    l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess); 
    
    v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)),2);
    v_tds_amount      :=round((((l_tot_assess_amt+v_service_tax_amt) * l_tds_pct)/100),2);
    v_tds_amount      :=round(v_tds_amount);
    --v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt)-(v_tds_amount);
    v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt);
    
    :new.SERVICE_TAX     :=l_only_service_tax_amt;
    :new.EDU_CESS        :=l_ref_assess_edu_cess;
    :new.HIGHER_EDU_CESS :=l_ref_assess_h_edu_cess;
    :new.LESS_TDS        :=v_tds_amount;
    :new.GRAND_TOTAL_AMT :=v_total_assess_amount;

END;
/




