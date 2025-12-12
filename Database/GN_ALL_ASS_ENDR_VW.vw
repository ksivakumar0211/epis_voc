CREATE OR REPLACE FORCE VIEW EPISVOC.GN_ALL_ASS_ENDR_VW
(BILL_NO, PAYMENT_REF, ASS_AMT, ASS_ST, ASS_EDU_CESS, 
 ASS_HEDU_CESS, ASS_TOT_ST, ASS_TDS, ASS_GRAND_AMT)
AS 
SELECT   (select MAX(bill_no)
          from gn_th_invoice
           where  ref_endorsement_no in (select ref_endr_no from gn_all_ass_endr where ref_cfs_no =aa.ref_cfs_no)) bill_no,
                         ro_pay_clea_file_fn (ref_cfs_no) payment_ref,
                         SUM (NVL (ref_assess_amt, 0)) ass_amt,
                         SUM (NVL (ref_assess_st, 0)) ass_st,
                         SUM (NVL (ref_assess_edu_cess, 0)) ass_edu_cess,
                         SUM (NVL (ref_assess_h_edu_cess, 0)) ass_hedu_cess,
                         (  SUM (NVL (ref_assess_st, 0))
                          + SUM (NVL (ref_assess_edu_cess, 0))
                          + SUM (NVL (ref_assess_h_edu_cess, 0))
                         ) ass_tot_st,
                         SUM (NVL (ref_assess_tds, 0)) ass_tds,
                         SUM (NVL (ref_assess_tot_amt, 0)) ass_grand_amt
                    FROM gn_th_invoice aa
                   WHERE ref_cfs_no IN (
                              SELECT ref_cfs_no
                                FROM gn_all_ass_endr 
                               )
                  AND GL_CODE <> 'R748'             
                GROUP BY ref_cfs_no
/



