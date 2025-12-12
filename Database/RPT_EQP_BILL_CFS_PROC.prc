CREATE OR REPLACE PROCEDURE "RPT_EQP_BILL_CFS_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_bill_no           VARCHAR2
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT ro_pay_clea_file_fn (x.cfs_no) pay_ref_no, x.cfs_no cfs_details,
             INITCAP (y.rate_details) details, INITCAP (x.unit) unit,
             INITCAP (z.uom_desc) uom_desc,
             INITCAP (TO_CHAR (x.rate_value, '99999.99')) rate,
             (x.total_amt /*- nvl(x.PENALTY_AMT,0) */- x.service_tax_amt) amt_wt_st,
             x.service_tax_amt st_amt, 
             (x.total_amt /*- nvl(x.PENALTY_AMT,0)*/) amt,
             (nvl(x.act_amount,0) + nvl(x.PENALTY_AMT,0)) act_amount,
             nvl(x.act_st,0)	act_st,
             (nvl(x.act_amount,0) + nvl(x.PENALTY_AMT,0)+ nvl(x.act_st,0)) act_incl_st,
             nvl(x.act_unit,0)	act_unit ,
             (SELECT DISTINCT CASH_BOOK_REF_NO FROM GN_TH_INVOICE WHERE ref_endorsement_no 
             in (SELECT ref_endr_no
                            FROM gn_all_ass_endr
                           WHERE ref_cfs_no = x.CFS_NO)
            AND CASH_BOOK_REF_NO IS NOT NULL)  CASH_BOOK_REF_NO 
        FROM eq_ass_end_usage_vw x, eq_m_rate y, vs_m_uom z
       WHERE x.rate_code = y.rate_cd
         AND y.unit_uom = z.uom_cd
         AND x.cfs_no IN (SELECT ref_cfs_no
                            FROM gn_all_ass_endr
                           WHERE ref_endr_no IN (SELECT ref_endorsement_no
                                                   FROM gn_th_invoice
                                                  WHERE bill_no = p_bill_no));
END; 
/

