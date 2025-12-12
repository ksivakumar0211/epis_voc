CREATE OR REPLACE TRIGGER EPISVOC."CHLP_TD_ACTUAL_LEVY_BEF_TGR" 
   BEFORE INSERT
   ON EPISVOC.CHLP_TD_ACTUAL_LEVY    FOR EACH ROW
DECLARE
   l_service_tax   tc_gn_m_systemparams.pval%TYPE;
   l_tds           tc_gn_m_systemparams.pval%TYPE;
   l_edu_cess      tc_gn_m_systemparams.pval%TYPE;
   l_h_edu_cess    tc_gn_m_systemparams.pval%TYPE;
BEGIN
   BEGIN
      SELECT pval
        INTO l_service_tax
        FROM tc_gn_m_systemparams
       WHERE pkey = 'eq.ass.onlyservicetax';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         l_service_tax := 0;
   END;

   BEGIN
      SELECT pval
        INTO l_tds
        FROM tc_gn_m_systemparams
       WHERE pkey = 'eq.tdsVal';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         l_tds := 0;
   END;
   
   BEGIN
      SELECT pval
        INTO l_edu_cess
        FROM tc_gn_m_systemparams
       WHERE pkey = 'eq.ass.edu_cess_on_st';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         l_edu_cess := 0;
   END;
   
   BEGIN
      SELECT pval
        INTO l_h_edu_cess
        FROM tc_gn_m_systemparams
       WHERE pkey = 'eq.ass.higher_edu_cess_on_st';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         l_h_edu_cess := 0;
   END;
 

   :NEW.AMT := CEIL(:NEW.AMT);
   :NEW.S_TAX := ROUND((:NEW.AMT * (l_service_tax / 100)),0);
   :new.EDU_CESS := ROUND((:NEW.S_TAX * (l_edu_cess / 100)),0);
   :new.H_EDU_CESS := ROUND((:NEW.S_TAX * (l_h_edu_cess / 100)),0);
   :NEW.TDS := ROUND(((:NEW.AMT + :NEW.S_TAX + :new.EDU_CESS + :new.H_EDU_CESS) * (l_tds / 100)),0); 
   
END chlp_td_actual_levy_bef_tgr;
/




