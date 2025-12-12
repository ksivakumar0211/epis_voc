CREATE OR REPLACE PROCEDURE "RPT_CH038_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_sl_no             NUMBER,
   p_bill_no           VARCHAR2
)
IS
BEGIN
   IF p_sl_no = 1
   THEN
      DELETE FROM chd_th_levy_bill_temp;

      INSERT INTO chd_th_levy_bill_temp
         SELECT d.vessel_no, e.vessel_name, NVL (c.street_no, ''),
                NVL (c.place, ''), NVL (c.city, ''), NVL (c.district, ''),
                NVL (c.postal_code, ''), NVL (c.agent_nm, ''),
                NVL (d.anchorage_dt, ''), p_bill_no
           FROM chlp_th_actual_levy a,
                po_mh_agent c,
                vs_t_vessel_arrival d,
                po_calinv_vcn_vw e,
                chlp_th_adv_levy_chg f
          WHERE f.tran_no = a.levy_cd
            AND f.stevedore_agent = c.party_cd
            AND f.vcn = d.calinv_vcn(+)
            AND f.vcn = e.calinv_vcn
            AND a.tran_no IN (SELECT DISTINCT ref_endorsement_no
                                         FROM gn_th_invoice
                                        WHERE bill_no = p_bill_no);

      OPEN p_recordset FOR
         SELECT *
           FROM chd_th_levy_bill_temp
          WHERE bill_no = p_bill_no;
   ELSIF p_sl_no = 2
   THEN
      DELETE FROM chd_td_levy_bill_temp;

      FOR i IN (SELECT ref_endorsement_no, gl_code, ref_actual_amt,
                       ref_actual_st, ref_actual_edu_cess,
                       ref_actual_h_edu_cess
                  FROM gn_th_invoice
                 WHERE bill_no = p_bill_no)
      LOOP
         INSERT INTO chd_td_levy_bill_temp
            SELECT DECODE (b.TYPE,
                           'LA', 'Lavy Wages',
                           'PFLA', 'Pension Fund Wages',
                           'PI', 'Piece Rate Wages',
                           'TRLA', 'Time Rate Wages'
                          ) chd_hire_assm_id,
                   i.ref_actual_amt, i.ref_actual_edu_cess,
                   i.ref_actual_h_edu_cess, p_bill_no, i.ref_actual_st
              FROM chlp_td_actual_levy b
             WHERE b.gl_code = i.gl_code AND b.tran_no = i.ref_endorsement_no;
      END LOOP;

      OPEN p_recordset FOR
         SELECT *
           FROM chd_td_levy_bill_temp
          WHERE bill_no = p_bill_no;
   END IF;
END; 
/

