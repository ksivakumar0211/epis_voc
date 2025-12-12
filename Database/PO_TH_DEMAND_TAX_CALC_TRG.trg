CREATE OR REPLACE TRIGGER EPISVOC.PO_TH_DEMAND_TAX_CALC_TRG BEFORE INSERT OR UPDATE ON EPISVOC.PO_DEMAND_NOTE_DATA FOR EACH ROW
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
     
    if :new.demand_note_type='R' then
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
    else 

      BEGIN
           SELECT pval
             INTO l_tds_pct
             FROM tc_gn_m_systemparams
            WHERE pkey = 'eq.tdsVal';
      EXCEPTION
           WHEN NO_DATA_FOUND
           THEN
              l_higher_edu_cess_st := 0;
      END;
    end if;
      
    l_tot_assess_amt := :new.RENT_AMOUNT;  
      
    l_tot_assess_amt:=ceil(l_tot_assess_amt);
    l_only_service_tax_amt := (l_tot_assess_amt * (l_only_service_tax/100));
    l_only_service_tax_amt :=round(l_only_service_tax_amt);
    l_ref_assess_edu_cess   := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
    l_ref_assess_edu_cess   :=round(l_ref_assess_edu_cess);
    l_ref_assess_h_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
    l_ref_assess_h_edu_cess :=round(l_ref_assess_h_edu_cess); 
    

    if l_only_service_tax_amt < 1 then
     l_only_service_tax_amt:=1;
    end if;
    if l_ref_assess_edu_cess < 1 then
    l_ref_assess_edu_cess:=1;
    end if;
    if l_ref_assess_h_edu_cess < 1 then
    l_ref_assess_h_edu_cess:=1;
    end if;


    
    v_service_tax_amt :=round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)),2);
    v_tds_amount      :=round((((l_tot_assess_amt+v_service_tax_amt) * l_tds_pct)/100),2);
    v_tds_amount:=round(v_tds_amount);
    --v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt)-(v_tds_amount);
    v_total_assess_amount:=(l_tot_assess_amt+v_service_tax_amt);
    
    
    
    if l_tot_assess_amt > 0 then 
    :new.SERVICE_TAX     :=l_only_service_tax_amt;
    :new.EDU_CESS        :=l_ref_assess_edu_cess;
    :new.HIGHER_EDU_CESS :=l_ref_assess_h_edu_cess;
    :new.LESS_TDS        :=v_tds_amount;
    :new.GRAND_TOTAL_AMT :=v_total_assess_amount;
   else
    :new.SERVICE_TAX     :=0;
    :new.EDU_CESS        :=0;
    :new.HIGHER_EDU_CESS :=0;
    :new.LESS_TDS        :=0;
    :new.GRAND_TOTAL_AMT :=0;
   end if;
END;
/




