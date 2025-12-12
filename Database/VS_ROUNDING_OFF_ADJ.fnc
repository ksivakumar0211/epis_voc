CREATE OR REPLACE FUNCTION EPISVOC.vs_rounding_off_adj (
   p_vessel_no    VARCHAR2,
   p_party_cd     VARCHAR2,
   p_service      VARCHAR2
)
   RETURN NUMBER
IS
   l_service_tax_endr   NUMBER;
   l_service_tax_asst   NUMBER;
   l_service_tax_ref    NUMBER;
BEGIN

   SELECT   SUM (a.service_tax + a.edu_cess + a.h_edu_cess)
     INTO   l_service_tax_endr
     FROM   vs_td_bill_endr a, vs_th_bill_endr b
    WHERE       a.bill_endr_no = b.bill_endr_no
            AND b.vessel_no = p_vessel_no
            AND b.party_cd = p_party_cd
            AND SUBSTR (a.bill_endr_no, -3) = p_service;

   SELECT   SUM (ass_st_amt)
     INTO   l_service_tax_asst
     FROM   (
     SELECT   SUM(  ref_assess_st
                          + ref_assess_edu_cess
                          + ref_assess_h_edu_cess)
                         ass_st_amt
               FROM   gn_th_invoice
              WHERE   SUBSTR (ref_cfs_no, -3) in DECODE (p_service,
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
                      AND type_of_transaction = 'A'        
                      AND ref_cfs_no NOT IN
                               (SELECT   DISTINCT cfs_no
                                  FROM   gn_end_additional_cfs_hist
                                 WHERE   endorsement_no IN
                                               (SELECT   end_no
                                                  FROM   vs_t_adjustment_cfs_end
                                                 WHERE   vessel_no =
                                                            p_vessel_no))
                      AND vessel_no = p_vessel_no
                      AND agent_customer_id = p_party_cd       
             UNION
             SELECT   DISTINCT
                        a.adj_cfs_refund_st_amt
                      + a.adj_cfs_refund_edu_amt
                      + a.adj_cfs_refund_hedu_amt
                         ass_st_amt
               FROM   vs_t_adjustment_cfs_end a,
                      gn_end_additional_cfs_hist b,
                      gn_vcn_vessel_agent_vw c
              WHERE       a.vessel_no = p_vessel_no
                      AND a.agent_customer_id = p_party_cd
                      AND SUBSTR (a.end_no, -3) = p_service
                      AND a.end_no = b.endorsement_no
                      AND a.vessel_no = c.vessel_no
                      AND a.dbn_crn_flag = 'D'
                      
                      );

   SELECT   SUM (refund_st_amt)
     INTO   l_service_tax_ref
     FROM   (SELECT   SUM(  ref_refund_st
                          + ref_refund_edu_cess
                          + ref_refund_h_edu_cess)
                         refund_st_amt
               FROM   gn_th_invoice
              WHERE       SUBSTR (ref_endorsement_no, -3) = p_service
                      AND vessel_no = p_vessel_no
                      AND agent_customer_id = p_party_cd
                      AND type_of_transaction = 'E'
                      AND ref_endorsement_no NOT IN
                               (SELECT   end_no
                                  FROM   vs_t_adjustment_cfs_end
                                 WHERE   vessel_no = p_vessel_no
                                         AND dbn_crn_flag = 'C')
             UNION
             SELECT   SUM(  b.adj_cfs_refund_st_amt
                          + b.adj_cfs_refund_edu_amt
                          + b.adj_cfs_refund_hedu_amt)
                         refund_st_amt
               FROM   vs_t_adjustment_cfs_end b
              WHERE       b.dbn_crn_flag = 'C'
                      AND SUBSTR (b.end_no, -3) = p_service
                      AND b.vessel_no = p_vessel_no
                      AND b.agent_customer_id = p_party_cd);



   RETURN (NVL (l_service_tax_asst, 0) - l_service_tax_endr)
          - NVL (l_service_tax_ref, 0);
END; 
/

