CREATE OR REPLACE PROCEDURE EPISVOC.vs_t_final_bill_populate_proc (
   p_vessel_no    VARCHAR2
)
IS
   l_ass_st_amt    NUMBER;
   l_ref_cfs_no    VARCHAR2 (20);
   l_ass_tot_amt   NUMBER;
   l_ref_tot_amt   NUMBER;

   CURSOR c_assess (
      l_vessel_no                 VARCHAR2
   )
   IS
      SELECT   ROW_NUMBER () OVER (PARTITION BY tran_type,agent_customer_id ORDER BY tran_type) sl_no,
               vessel_no,
               vessel_name,
               agent_customer_id,
               agent_customer_name,
               tran_type,
               ref_cfs_no,
               ref_assessment_date,
               msg_file_name,
               ass_tot_amt,
               ass_st_amt
        FROM   (  SELECT   vessel_no,
                           vessel_name,
                           agent_customer_id,
                           agent_customer_name,
                           SUBSTR (ref_cfs_no, -3) tran_type,
                           ref_cfs_no,
                           ref_assessment_date,
                           msg_file_name,
                           SUM (ref_assess_tot_amt) ass_tot_amt,
                           SUM(  ref_assess_st
                               + ref_assess_edu_cess
                               + ref_assess_h_edu_cess)
                              ass_st_amt
                    FROM   gn_th_invoice
                   WHERE   SUBSTR (ref_cfs_no, -3) IN
                                 ('PDS',
                                  'PLT',
                                  'BHC',
                                  'ANC',
                                  'LGT',
                                  'PLO',
                                  'TUG',
                                  'WTS')
                           AND type_of_transaction = 'A'
                           -- Start * Added by Nirmalendu dated 27-Aug-2013
                           AND ref_cfs_no NOT IN
                                    (SELECT   DISTINCT cfs_no
                                       FROM   gn_end_additional_cfs_hist
                                      WHERE   endorsement_no IN
                                                    (SELECT   end_no
                                                       FROM   vs_t_adjustment_cfs_end
                                                      WHERE   vessel_no =
                                                                 l_vessel_no))
                           -- End* Added by Nirmalendu dated 27-Aug-2013
                           AND vessel_no = l_vessel_no
                GROUP BY   vessel_no,
                           vessel_name,
                           agent_customer_id,
                           agent_customer_name,
                           SUBSTR (ref_cfs_no, -3),
                           ref_cfs_no,
                           ref_assessment_date,
                           msg_file_name
                -- Start * Added by Nirmalendu dated 27-Aug-2013
                UNION
                SELECT   DISTINCT
                         a.vessel_no,
                         c.vessel_name,
                         a.agent_customer_id,
                         c.agent_nm,
                         SUBSTR (b.cfs_no, -3) tran_type,
                         b.cfs_no,
                         (SELECT   DISTINCT ref_assessment_date
                            FROM   gn_th_invoice
                           WHERE   ref_cfs_no = b.cfs_no)
                            cfs_date,
                         (SELECT   DISTINCT msg_file_name
                            FROM   gn_th_invoice
                           WHERE   ref_cfs_no = b.cfs_no
                                   AND msg_file_name IS NOT NULL)
                            msg_file_name,
                         a.adjust_cfs_refund_amt ass_tot_amt,
                           a.adj_cfs_refund_st_amt
                         + a.adj_cfs_refund_edu_amt
                         + a.adj_cfs_refund_hedu_amt
                            ass_st_amt
                  FROM   vs_t_adjustment_cfs_end a,
                         gn_end_additional_cfs_hist b,
                         gn_vcn_vessel_agent_vw c
                 WHERE       a.vessel_no = l_vessel_no
                         AND a.end_no = b.endorsement_no
                         AND a.vessel_no = c.vessel_no
                         AND a.dbn_crn_flag = 'D'
                -- Start * Added by Nirmalendu dated 27-Aug-2013
                UNION
                  SELECT   vessel_no,
                           vessel_name,
                           agent_customer_id,
                           agent_customer_name,
                           SUBSTR (ref_cfs_no, -3) tran_type,
                           ref_cfs_no,
                           ref_assessment_date,
                           msg_file_name,
                           SUM (ref_assess_tot_amt) ass_tot_amt,
                           SUM(  ref_assess_st
                               + ref_assess_edu_cess
                               + ref_assess_h_edu_cess)
                              ass_st_amt
                    FROM   gn_th_invoice
                   WHERE   SUBSTR (ref_cfs_no, -3) IN ('MSC')
                           AND ref_cfs_no IN
                                    (SELECT   misc_cfs_no
                                       FROM   vs_t_misc_ass
                                      WHERE   marine_trafic_flag = 'M')
                           AND type_of_transaction = 'A'
                           AND vessel_no = l_vessel_no
                GROUP BY   vessel_no,
                           vessel_name,
                           agent_customer_id,
                           agent_customer_name,
                           SUBSTR (ref_cfs_no, -3),
                           ref_cfs_no,
                           ref_assessment_date,
                           msg_file_name);


   CURSOR c_actual (
      l_vessel_no                 VARCHAR2
   )
   IS
        /*select AGENT_CUSTOMER_ID,DECODE(substr(ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') tran_type,
        sum(REF_ACTUAL_TOT_AMT) ACTUAL_TOT_AMT from GN_TH_INVOICE
        where substr(ref_endorsement_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE')
        and vessel_no = l_vessel_no
        group by AGENT_CUSTOMER_ID,DECODE(substr(ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS')
        UNION
        select AGENT_CUSTOMER_ID,DECODE(substr(ref_endorsement_no,-3),'MSE','MSC') tran_type,
        sum(REF_ACTUAL_TOT_AMT) ACTUAL_TOT_AMT from GN_TH_INVOICE
        where substr(ref_endorsement_no,-3) in ('MSE')
        AND ref_endorsement_no IN (SELECT ENDR_NO FROM VS_TH_MISC_END WHERE MARINE_TRAFIC_FLAG ='M')
        and vessel_no = l_vessel_no
        group by AGENT_CUSTOMER_ID,DECODE(substr(ref_endorsement_no,-3),'MSE','MSC');*/
        SELECT   agent_customer_id,
                 DECODE (SUBSTR (ref_endorsement_no, -3),
                         'PDE',
                         'PDS',
                         'PLE',
                         'PLT',
                         'BHE',
                         'BHC',
                         'ANE',
                         'ANC',
                         'LGE',
                         'LGT',
                         'POE',
                         'PLO',
                         'TGE',
                         'TUG',
                         'WTE',
                         'WTS')
                    tran_type,
                 SUM (ref_actual_amt) actual_tot_amt
          FROM   gn_th_invoice
         WHERE   SUBSTR (ref_endorsement_no, -3) IN
                       ('PDE', 'PLE', 'BHE', 'ANE', 'LGE', 'POE', 'TGE', 'WTE')
                 AND vessel_no = l_vessel_no
      GROUP BY   agent_customer_id,
                 DECODE (SUBSTR (ref_endorsement_no, -3),
                         'PDE',
                         'PDS',
                         'PLE',
                         'PLT',
                         'BHE',
                         'BHC',
                         'ANE',
                         'ANC',
                         'LGE',
                         'LGT',
                         'POE',
                         'PLO',
                         'TGE',
                         'TUG',
                         'WTE',
                         'WTS'),
                 SUBSTR (ref_endorsement_no, -3)
      UNION
        SELECT   agent_customer_id,
                 DECODE (SUBSTR (ref_endorsement_no, -3), 'MSE', 'MSC')
                    tran_type,
                 SUM (ref_actual_amt) actual_tot_amt
          FROM   gn_th_invoice
         WHERE       SUBSTR (ref_endorsement_no, -3) IN ('MSE')
                 AND ref_endorsement_no IN (SELECT   endr_no
                                              FROM   vs_th_misc_end
                                             WHERE   marine_trafic_flag = 'M')
                 AND vessel_no = l_vessel_no
      GROUP BY   agent_customer_id,
                 DECODE (SUBSTR (ref_endorsement_no, -3), 'MSE', 'MSC');



   CURSOR c_refund (
      l_vessel_no                 VARCHAR2
   )
   IS
        SELECT   agent_customer_id,
                 MAX (ref_refund_no) ref_refund_no,
                 MAX (ref_refund_date) ref_refund_date,
                 MAX (msg_file_name) msg_file_name,
                 DECODE (SUBSTR (ref_endorsement_no, -3),
                         'PDE',
                         'PDS',
                         'PLE',
                         'PLT',
                         'BHE',
                         'BHC',
                         'ANE',
                         'ANC',
                         'LGE',
                         'LGT',
                         'POE',
                         'PLO',
                         'TGE',
                         'TUG',
                         'WTE',
                         'WTS')
                    tran_type,
                 SUM (ref_refund_tot_amt) refund_tot_amt
          FROM   gn_th_invoice
         WHERE   SUBSTR (ref_endorsement_no, -3) IN
                       ('PDE', 'PLE', 'BHE', 'ANE', 'LGE', 'POE', 'TGE', 'WTE')
                 AND vessel_no = l_vessel_no
                 AND type_of_transaction = 'E'
                 -- Start * Added by Nirmalendu dated 27-Aug-2013
                 AND ref_endorsement_no NOT IN
                          (SELECT   end_no
                             FROM   vs_t_adjustment_cfs_end
                            WHERE   vessel_no = l_vessel_no
                                    AND dbn_crn_flag = 'C')
      -- End * Added by Nirmalendu dated 27-Aug-2013
      --AND ref_refund_no IS NOT NULL
      --AND msg_file_name IS NOT NULL
      GROUP BY   agent_customer_id,                           --ref_refund_no,
                                    --ref_refund_date,
                                    -- msg_file_name,
                                    DECODE (SUBSTR (ref_endorsement_no, -3),
                                            'PDE',
                                            'PDS',
                                            'PLE',
                                            'PLT',
                                            'BHE',
                                            'BHC',
                                            'ANE',
                                            'ANC',
                                            'LGE',
                                            'LGT',
                                            'POE',
                                            'PLO',
                                            'TGE',
                                            'TUG',
                                            'WTE',
                                            'WTS')
      -- Start * Added by Nirmalendu dated 27-Aug-2013
      UNION
        SELECT   a.agent_customer_id,
                 MAX (a.ref_refund_no) ref_refund_no,
                 MAX (a.ref_refund_date) ref_refund_date,
                 MAX (a.msg_file_name) msg_file_name,
                 DECODE (SUBSTR (a.ref_endorsement_no, -3),
                         'PDE',
                         'PDS',
                         'PLE',
                         'PLT',
                         'BHE',
                         'BHC',
                         'ANE',
                         'ANC',
                         'LGE',
                         'LGT',
                         'POE',
                         'PLO',
                         'TGE',
                         'TUG',
                         'WTE',
                         'WTS')
                    tran_type,
                 b.adjust_cfs_refund_amt refund_tot_amt
          FROM   gn_th_invoice a, vs_t_adjustment_cfs_end b
         WHERE   a.ref_endorsement_no = b.end_no AND b.dbn_crn_flag = 'C'
                 AND SUBSTR (a.ref_endorsement_no, -3) IN
                          ('PDE',
                           'PLE',
                           'BHE',
                           'ANE',
                           'LGE',
                           'POE',
                           'TGE',
                           'WTE')
                 AND a.vessel_no = l_vessel_no
                 AND a.type_of_transaction = 'E'
      --AND ref_refund_no IS NOT NULL
      --AND msg_file_name IS NOT NULL
      GROUP BY   a.agent_customer_id,                         --ref_refund_no,
                 --ref_refund_date,
                 -- msg_file_name,
                 DECODE (SUBSTR (a.ref_endorsement_no, -3),
                         'PDE',
                         'PDS',
                         'PLE',
                         'PLT',
                         'BHE',
                         'BHC',
                         'ANE',
                         'ANC',
                         'LGE',
                         'LGT',
                         'POE',
                         'PLO',
                         'TGE',
                         'TUG',
                         'WTE',
                         'WTS'),
                 b.adjust_cfs_refund_amt
      -- End * Added by Nirmalendu dated 27-Aug-2013
      UNION
        SELECT   agent_customer_id,
                 ref_refund_no,
                 ref_refund_date,
                 msg_file_name,
                 DECODE (SUBSTR (ref_endorsement_no, -3), 'MSE', 'MSC')
                    tran_type,
                 SUM (ref_refund_tot_amt) refund_tot_amt
          FROM   gn_th_invoice
         WHERE       SUBSTR (ref_endorsement_no, -3) IN ('MSE')
                 AND ref_endorsement_no IN (SELECT   endr_no
                                              FROM   vs_th_misc_end
                                             WHERE   marine_trafic_flag = 'M')
                 AND vessel_no = l_vessel_no
                 AND type_of_transaction = 'E'
                 AND ref_refund_no IS NOT NULL
                 AND msg_file_name IS NOT NULL
      GROUP BY   agent_customer_id,
                 ref_refund_no,
                 ref_refund_date,
                 msg_file_name, 
                 DECODE (SUBSTR (ref_endorsement_no, -3), 'MSE', 'MSC');
BEGIN
   DELETE FROM   vs_t_final_bill;

   COMMIT;

   FOR i IN c_assess (p_vessel_no)
   LOOP
      INSERT INTO vs_t_final_bill (sl_no,
                                   vessel_no,
                                   agent_customer_id,
                                   tran_type,
                                   ref_cfs_no,
                                   ref_assessment_date,
                                   ass_tot_amt,
                                   ass_st_amt,
                                   ass_pay_ref)
        VALUES   (i.sl_no,
                  i.vessel_no,
                  i.agent_customer_id,
                  i.tran_type,
                  i.ref_cfs_no,
                  i.ref_assessment_date,
                  i.ass_tot_amt,
                  i.ass_st_amt,
                  i.msg_file_name);
   END LOOP;

   FOR k IN c_refund (p_vessel_no)
   LOOP
      UPDATE   vs_t_final_bill
         SET   refund_tot_amt = k.refund_tot_amt,
               ref_refund_no =
                  CASE
                     WHEN k.refund_tot_amt > 0 AND k.ref_refund_no IS NULL
                     THEN
                        'Bill Not Generated'
                     ELSE
                        k.ref_refund_no
                  END,
               ref_refund_date = k.ref_refund_date,
               refund_pay_ref = k.msg_file_name
       WHERE       agent_customer_id = k.agent_customer_id
               AND tran_type = k.tran_type
               AND sl_no = 1/*(SELECT   MAX (ass_tot_amt)
                               FROM   vs_t_final_bill
                              WHERE   agent_customer_id = k.agent_customer_id
                                      AND tran_type = k.tran_type)*/
                            ;
   END LOOP;

   FOR j IN c_actual (p_vessel_no)
   LOOP
      SELECT   SUM (ass_st_amt),
               SUM (ass_tot_amt),
               SUM (NVL (refund_tot_amt, 0))
        INTO   l_ass_st_amt, l_ass_tot_amt, l_ref_tot_amt
        FROM   vs_t_final_bill
       WHERE       agent_customer_id = j.agent_customer_id
               AND tran_type = j.tran_type
               AND NVL (ass_pay_ref, 'X') <> 'CANCELLED';


      UPDATE   vs_t_final_bill
         SET   act_tot_amt =
                  CASE
                     WHEN l_ref_tot_amt > 0
                     THEN
                        l_ass_tot_amt - l_ref_tot_amt
                     ELSE
                        j.actual_tot_amt + l_ass_st_amt
                  END
       WHERE       agent_customer_id = j.agent_customer_id
               AND tran_type = j.tran_type
               AND sl_no = 1/*(SELECT   MAX (ass_tot_amt)
                               FROM   vs_t_final_bill
                              WHERE   agent_customer_id = j.agent_customer_id
                                      AND tran_type = j.tran_type)*/
                            ;
   END LOOP;

   -- Start * Added by Nirmalendu dated 26-Aug-2013


  /* FOR m IN (  SELECT   ass_tot_amt, COUNT ( * )
                 FROM   vs_t_final_bill
             GROUP BY   ass_tot_amt
               HAVING   COUNT ( * ) > 1)
   LOOP
      SELECT   MAX (ref_cfs_no)
        INTO   l_ref_cfs_no
        FROM   vs_t_final_bill
       WHERE   ass_tot_amt = m.ass_tot_amt;

      UPDATE   vs_t_final_bill
         SET   act_tot_amt = 0
       WHERE   ref_cfs_no = l_ref_cfs_no;
   END LOOP;*/


   UPDATE   vs_t_final_bill
      SET   ref_refund_date = NULL
    WHERE   ref_refund_no IS NULL;

   -- End * Added by Nirmalendu dated 26-Aug-2013


   COMMIT;
END vs_t_final_bill_populate_proc; 
/

