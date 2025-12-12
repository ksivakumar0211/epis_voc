CREATE OR REPLACE FORCE VIEW EPISVOC.PO_REMITTANCE_VW
(REMITTANCE_FOR_DATE, REMITTANCE_RUN_ID, DETAILS, INCOME_CODE, LOCATION, 
 TOT_NUMBER, NO_OF_PERSON, PASS_RATE, AMOUNT, ST_AMOUNT, 
 TOT_AMT)
AS 
SELECT   remittance_for_date, remittance_run_id, details, income_code,
         LOCATION, COUNT(*) tot_number,sum(NVL(no_of_person,0)) no_of_person, pass_rate, SUM (amount) amount,
         SUM (st_amount) st_amount, SUM (tot_amount) tot_amt
    FROM (SELECT a.remittance_for_date, remittance_run_id,no_of_person,
                 CASE
                    WHEN SUBSTR (gatepass_license_id, -3) = 'ELC'
                       THEN (SELECT rate_details
                               FROM eq_m_license_rate c
                              WHERE c.rate_cd = b.passrate_code)
                    ELSE (SELECT pass_description
                            FROM po_m_gate_pass_sor_cr c
                           WHERE b.passrate_code = c.rate_id)
                 END details,
                 gatepass_license_id, b.passrate_code,
                 CASE
                    WHEN SUBSTR (gatepass_license_id, -3) = 'ELC'
                       THEN (SELECT c.gl_code||' -- '||gl_description
                               FROM eq_m_license_rate c,gn_m_gl g 
                              WHERE c.rate_cd = b.passrate_code
                              and c.gl_code=g.gl_code)
                    ELSE (SELECT c.gl_code||' -- '||gl_description
                            FROM po_m_gate_pass_sor_cr c, gn_m_gl g 
                           WHERE b.passrate_code = c.rate_id
                           and c.gl_code=g.gl_code)
                 END income_code,
                 b.LOCATION,
                 rate pass_rate, amount, st_amount, tot_amount
            FROM po_t_remittance_cr a, po_t_gatepass_license_cr_vw b
           WHERE TRUNC (a.remittance_for_date) =
                    CASE
                       WHEN TO_CHAR (b.cfs_date, 'AM') = 'AM'
                       AND b.shift_code = 3
                          THEN TRUNC (b.cfs_date - 1)
                       ELSE TRUNC(b.cfs_date)
                    END
             AND b.LOCATION = a.LOCATION)
             GROUP BY remittance_for_date,
         remittance_run_id,
         details,
         income_code,
         pass_rate,
         LOCATION
/



