CREATE OR REPLACE PROCEDURE "RPT_MSC_BILL_CFS_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_bill_no           VARCHAR2
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT ro_pay_clea_file_fn (MISC_CFS_NO) pay_ref_no,
             MISC_CFS_NO cfs_details,REMARKS details, '' unit, '' uom_desc,
             '' rate, NVL (SERVICE_AMT, 0) amt_wt_st,
             (NVL (ST_AMT, 0) + NVL (EDU_CESS, 0) + NVL (H_EDU_CESS, 0)
             ) st_amt,
             NVL (TOT_AMT, 0) amt
        FROM VS_T_MISC_ASS
       WHERE /*MARINE_TRAFIC_FLAG = 'T'
       and*/ MISC_CFS_NO IN (SELECT ref_cfs_no
                            FROM gn_all_ass_endr
                           WHERE ref_endr_no IN (SELECT ref_endorsement_no
                                                   FROM gn_th_invoice
                                                  WHERE BILL_NO = p_bill_no));       
      

END; 
/

