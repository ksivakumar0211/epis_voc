CREATE OR REPLACE PROCEDURE "RPT_RLY_BILL_CFS_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_bill_no           VARCHAR2
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT e.cfs_no cfs_details, TO_CHAR (e.cargo_qty, '999999.000') qty,
             INITCAP ((SELECT cargo_cd_desc
                         FROM vs_m_cargomst
                        WHERE cargo_cd = d.cargo_cd)) cargo_desc,
             TO_CHAR (func_get_siding_charge (e.loco_flag,
                                              e.private_flag,
                                              e.cargo_cont_flag,
                                              e.agent_cd
                                             ),
                      '9999990.99'
                     ) rate,
             TO_CHAR ((e.tot_amt + nvl(PENALTY_AMT,0)), '9999990') amt_wt_st,
             TO_CHAR (e.service_tax_amt, '9999990') st,
             TO_CHAR ((e.grand_amt+ nvl(PENALTY_AMT,0)), '9999990') amount,
             ro_pay_clea_file_fn (e.cfs_no) pay_ref_no,             
             TO_CHAR (d.ACT_CARGO_QTY, '999999.000') act_cargo_qty,
             TO_CHAR ((d.ACT_AMT+ nvl(PENALTY_AMT,0)), '9999990') act_amt_wt_st,
             TO_CHAR (d.ACT_ST_AMT, '9999990') act_st_amt,
             TO_CHAR ((d.TOT_ACT_AMT+ nvl(PENALTY_AMT,0)), '9999990') act_amount,
             a.CASH_BOOK_REF_NO
        FROM gn_th_invoice a,
             po_mh_agent b,
             ro_th_endorse_rail c,
             ro_td_endorse_rail d,
             ro_t_rail_charge_ass e
       WHERE a.agent_customer_id = NVL (b.sap_party_code, b.party_cd)
         AND a.ref_endorsement_no = c.endr_bill_no
         AND c.endr_bill_no = d.endr_bill_no
         AND d.asst_bill_no = e.asst_bill_no
         AND a.bill_no = p_bill_no
         AND d.act_cargo_qty IS NOT NULL
         AND e.cargo_cont_flag = 'C'
         AND a.type_of_transaction = 'E'
      UNION
      SELECT e.cfs_no cfs_details,
             TO_CHAR (ro_bill_end_chg_show_fn (e.asst_bill_no, 'qty'),
                      '999999.000'
                     ) qty,
             NULL cargo_desc,
             TO_CHAR (ro_bill_end_chg_show_fn (e.asst_bill_no, 'rate'),
                      '9999990.99'
                     ) rate,
            TO_CHAR ((  ro_bill_end_chg_show_fn (e.asst_bill_no, 'amount')
                       -   ro_bill_end_chg_show_fn (e.asst_bill_no, 'amount')
                         * 0.1236
                      ),
                      '9999990'
                     ) amt_wt_st,
             TO_CHAR ((  ro_bill_end_chg_show_fn (e.asst_bill_no, 'amount')
                       * 0.1236
                      ),
                      '9999990'
                     ) st, 
             TO_CHAR (ro_bill_end_chg_show_fn (e.asst_bill_no, 'amount'),
                      '9999990'
                     ) amount,
             ro_pay_clea_file_fn (e.cfs_no) pay_ref_no,             
             TO_CHAR (d.ACT_CARGO_QTY, '999999.000') act_cargo_qty,
             TO_CHAR ((d.ACT_AMT+ nvl(PENALTY_AMT,0)), '9999990') act_amt_wt_st,
             TO_CHAR (d.ACT_ST_AMT, '9999990') act_st_amt,
             TO_CHAR ((d.TOT_ACT_AMT+ nvl(PENALTY_AMT,0)), '9999990') act_amount,
             a.CASH_BOOK_REF_NO
        FROM gn_th_invoice a,
             po_mh_agent b,
             ro_th_endorse_rail c,
             ro_td_endorse_rail d,
             ro_t_rail_charge_ass e
       WHERE a.agent_customer_id = NVL (b.sap_party_code, b.party_cd)
         AND a.ref_endorsement_no = c.endr_bill_no
         AND c.endr_bill_no = d.endr_bill_no
         AND d.asst_bill_no = e.asst_bill_no
         AND a.bill_no = p_bill_no
         AND d.act_cargo_qty IS NOT NULL
         AND e.cargo_cont_flag = 'T'
         AND a.type_of_transaction = 'E';
END; 
/

