CREATE OR REPLACE PROCEDURE "RPT_CH041_PROC" (
   p_recordset       OUT   sys_refcursor,
   p_ref_refund_no         VARCHAR2
)
IS
BEGIN
   DELETE FROM chd_refund_order_temp;

   FOR i IN (SELECT ref_endorsement_no, gl_code, ref_actual_amt,
                    ref_actual_st, ref_actual_edu_cess,
                    ref_actual_h_edu_cess, ref_refund_amt, ref_refund_st,
                    ref_refund_edu_cess, ref_refund_h_edu_cess,
                    ref_refund_tot_amt
               FROM gn_th_invoice
              WHERE ref_refund_no = p_ref_refund_no)
   LOOP
      INSERT INTO chd_refund_order_temp
         SELECT NVL(c.agent_nm,''), NVL(c.street_no,''), NVL(c.place,''), NVL(c.district,''), NVL(c.city,''),
                NVL(c.postal_code,''), NVL(c.country_cd,''), NVL(d.anchorage_dt,''), e.vessel_name,
                DECODE (b.TYPE,
                        'LA', 'Lavy Charges',
                        'PFLA', 'Pension Fund Charges',
                        'PI', 'Piece Rate Charges',
                        'TRLA','Time Rate charges'
                       ) chd_hire_assm_id,
                b.amt, b.s_tax, b.edu_cess, b.h_edu_cess, i.ref_actual_amt,
                i.ref_actual_st, i.ref_actual_edu_cess,
                i.ref_actual_h_edu_cess, i.ref_refund_amt, i.ref_refund_st,
                i.ref_refund_edu_cess, i.ref_refund_h_edu_cess,
                i.ref_refund_tot_amt, p_ref_refund_no, d.vessel_no
           FROM chlp_th_adv_levy_chg a,
                chlp_td_adv_levy_chg b,
                po_mh_agent c,
                vs_t_vessel_arrival d,
                po_calinv_vcn_vw e
          WHERE a.tran_no = b.tran_no
            AND a.stevedore_agent = c.party_cd
            AND a.vcn = d.calinv_vcn(+)
            AND a.vcn = e.calinv_vcn
            AND b.gl_code = i.gl_code
            AND a.tran_no IN (SELECT levy_cd
                                FROM chlp_th_actual_levy
                               WHERE tran_no = i.ref_endorsement_no);
   END LOOP;

   OPEN p_recordset FOR
      SELECT *
        FROM chd_refund_order_temp
       WHERE ref_refund_no = p_ref_refund_no;
END; 
/

