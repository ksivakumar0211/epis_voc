CREATE OR REPLACE TRIGGER EPISVOC."VS_TD_BILL_ENDR_ST_TGR"
   BEFORE INSERT
   ON episvoc.vs_td_bill_endr_st
   FOR EACH ROW
DECLARE
   l_service_tax   tc_gn_m_systemparams.pval%TYPE;
   l_tds           tc_gn_m_systemparams.pval%TYPE;
   l_edu_cess      tc_gn_m_systemparams.pval%TYPE;
   l_h_edu_cess    tc_gn_m_systemparams.pval%TYPE;
   l_bill_st_amt   NUMBER;
   l_dl_st_amt     NUMBER;
   l_cr_st_amt     NUMBER;
BEGIN
   BEGIN
      SELECT   pval
        INTO   l_service_tax
        FROM   tc_gn_m_systemparams
       WHERE   pkey = 'eq.ass.onlyservicetax';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         l_service_tax := 0;
   END;

   BEGIN
      SELECT   pval
        INTO   l_tds
        FROM   tc_gn_m_systemparams
       WHERE   pkey = 'eq.tdsVal';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         l_tds := 0;
   END;

   BEGIN
      SELECT   pval
        INTO   l_edu_cess
        FROM   tc_gn_m_systemparams
       WHERE   pkey = 'eq.ass.edu_cess_on_st';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         l_edu_cess := 0;
   END;

   BEGIN
      SELECT   pval
        INTO   l_h_edu_cess
        FROM   tc_gn_m_systemparams
       WHERE   pkey = 'eq.ass.higher_edu_cess_on_st';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         l_h_edu_cess := 0;
   END;

   :new.bill_amt := CEIL (:new.bill_amt);

   IF :new.cancel_flag = 'Y'
   THEN
      :new.service_tax := 0;
      :new.edu_cess := 0;
      :new.h_edu_cess := 0;
   ELSE
      l_bill_st_amt :=
         ROUND (
            CEIL(:new.basic_amt
                 - CASE
                      WHEN :new.service_cd = 'S/9' THEN 0
                      ELSE :new.exmp_amt
                   END
                 + :new.levy_amt
                 + :new.detention_amt
                 + :new.not_util_amt
                 + :new.cancel_amt
                 + :new.ousting_prio_chrg)
            * (l_service_tax / 100),
            0
         );
      l_dl_st_amt := ROUND (:new.dredging_levy * (l_service_tax / 100), 0);
      l_cr_st_amt :=
         ROUND (
            (CASE WHEN :new.service_cd = 'S/9' THEN :new.exmp_amt ELSE 0 END)
            * (l_service_tax / 100),
            0
         );
      :new.service_tax := l_bill_st_amt + l_dl_st_amt + l_cr_st_amt;

      :new.edu_cess :=
           ROUND ( (l_bill_st_amt * (l_edu_cess / 100)), 0)
         + ROUND ( (l_dl_st_amt * (l_edu_cess / 100)), 0)
         + ROUND ( (l_cr_st_amt * (l_edu_cess / 100)), 0);

      :new.h_edu_cess :=
           ROUND ( (l_bill_st_amt * (l_h_edu_cess / 100)), 0)
         + ROUND ( (l_dl_st_amt * (l_h_edu_cess / 100)), 0)
         + ROUND ( (l_cr_st_amt * (l_h_edu_cess / 100)), 0);
   END IF;

   :new.tds :=
      ROUND (
         ( (  :new.bill_amt
            + :new.service_tax
            + :new.edu_cess
            + :new.h_edu_cess)
          * (l_tds / 100)),
         0
      );
   :new.gross_amt :=
      :new.bill_amt + :new.service_tax + :new.edu_cess + :new.h_edu_cess /*- :NEW.TDS */
                                                                        ;
   :new.bill_due_amt := :new.gross_amt - :new.bill_paid_amt;
END vs_td_bill_endr_st_tgr;
/




