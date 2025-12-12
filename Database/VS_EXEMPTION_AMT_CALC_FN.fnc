CREATE OR REPLACE FUNCTION "VS_EXEMPTION_AMT_CALC_FN" (p_bill_amt NUMBER,p_exepmt_per_amt NUMBER, p_type VARCHAR2,p_service_tax_flag VARCHAR2)
RETURN NUMBER
IS
l_only_service_tax 			TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_edu_cess_st				TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_higher_edu_cess_st 		TC_GN_M_SYSTEMPARAMS.PVAL%type;
--l_actual_bill_amt           NUMBER;
l_tds_per					TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_service_amt				NUMBER;
l_edu_tax					NUMBER;
l_higher_edu_tax			NUMBER;
l_tds_amt					NUMBER;
l_total_amt					NUMBER;
l_exemption_amt				NUMBER;
BEGIN

   --l_actual_bill_amt := p_bill_amt * ((100 - p_exepmt_per_amt)/100);

   BEGIN
     SELECT pval INTO l_only_service_tax
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'eq.ass.onlyservicetax';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_only_service_tax := 0;
    END;

    BEGIN
     SELECT pval INTO l_edu_cess_st
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'eq.ass.edu_cess_on_st';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_edu_cess_st := 0;
    END;

    BEGIN
     SELECT pval INTO l_higher_edu_cess_st
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'eq.ass.higher_edu_cess_on_st';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_higher_edu_cess_st := 0;
    END;

    BEGIN
     SELECT pval INTO l_tds_per
     FROM TC_GN_M_SYSTEMPARAMS
     WHERE pkey = 'eq.tdsVal';
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
     l_tds_per := 0;
    END;

	IF p_service_tax_flag = 'Y' THEN
      l_exemption_amt  := CEIL(p_bill_amt * (p_exepmt_per_amt/100));
	  l_service_amt    := ROUND((p_bill_amt - l_exemption_amt) * (l_only_service_tax/100));
	  l_edu_tax        := ROUND(l_service_amt * (l_edu_cess_st/100));
	  l_higher_edu_tax := ROUND(l_service_amt * (l_higher_edu_cess_st/100));
      l_tds_amt        := ROUND(((p_bill_amt - l_exemption_amt) + l_service_amt + l_edu_tax + l_higher_edu_tax) * (l_tds_per/100));
	  l_total_amt      := (p_bill_amt - l_exemption_amt) + l_service_amt + l_edu_tax + l_higher_edu_tax;-- - l_tds_amt;
	ELSIF p_service_tax_flag = 'N' THEN
      l_exemption_amt  := CEIL(p_bill_amt * (p_exepmt_per_amt/100));
	  l_service_amt    := 0;
	  l_edu_tax        := 0;
	  l_higher_edu_tax := 0;
      l_tds_amt        := ROUND(((p_bill_amt - l_exemption_amt) + l_service_amt + l_edu_tax + l_higher_edu_tax) * (l_tds_per/100));
	  l_total_amt      := (p_bill_amt - l_exemption_amt) + l_service_amt + l_edu_tax + l_higher_edu_tax;-- - l_tds_amt;
	ELSE
	   RAISE_APPLICATION_ERROR(-20001,'Wrong Parameter...');
	END IF;

    IF p_type = 'S' THEN   --- for service tax
	   RETURN l_service_amt;
	ELSIF p_type = 'E' THEN  -- for educational cess
	   RETURN l_edu_tax;
    ELSIF p_type = 'H' THEN  -- for higher educational cess
	   RETURN l_higher_edu_tax;
    ELSIF p_type = 'D' THEN  -- for TDS amt
       RETURN l_tds_amt;
    ELSIF p_type = 'X' THEN  -- for Exemption amt
       RETURN l_exemption_amt;
	ELSIF p_type = 'T' THEN  -- for Total amt
	   RETURN CEIL(l_total_amt);
    END IF;
END; 
/

