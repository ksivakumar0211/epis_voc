CREATE OR REPLACE FORCE VIEW EPISVOC.VS_INCOME_ANALYSIS_BHC_C_VW
(BILL_DT, SAILED_DT, ZONE_ID, GRT_ORDER, GRT_GROUP, 
 GRT_MT, GL_CODE, VESSEL_NO, VSL_NAME, AMT, 
 DR_AMT, WHARF_CR_AMT, ST_AMT, TDS_AMT, REFUND_AMT, 
 REFUND_DR_AMT, REFUND_WHARF_CR_AMT, REFUND_ST_AMT, REFUND_TDS_AMT, TOT_REFUND_AMT)
AS 
SELECT DISTINCT TRUNC (bill.bill_dt) AS bill_dt, vw.sailed_dt, vw.zone_id,
                   CASE
                      WHEN vw.grt_mt <= 10000
                         THEN 1
                      WHEN vw.grt_mt >= 10001
                           AND vw.grt_mt <= 15000
                         THEN 2
                      WHEN vw.grt_mt >= 15001
                           AND vw.grt_mt <= 20000
                         THEN 3
                      WHEN vw.grt_mt >= 20001
                           AND vw.grt_mt <= 25000
                         THEN 4
                      WHEN vw.grt_mt >= 25001
                           AND vw.grt_mt <= 30000
                         THEN 5
                      WHEN vw.grt_mt >= 30001
                         THEN 6
                   END grt_order,
                   CASE
                      WHEN vw.grt_mt <= 10000
                         THEN '<= 10000'
                      WHEN vw.grt_mt >= 10001
                           AND vw.grt_mt <= 15000
                         THEN '10001-15000'
                      WHEN vw.grt_mt >= 15001
                           AND vw.grt_mt <= 20000
                         THEN '15001-20000'
                      WHEN vw.grt_mt >= 20001
                           AND vw.grt_mt <= 25000
                         THEN '20001-25000'
                      WHEN vw.grt_mt >= 25001
                           AND vw.grt_mt <= 30000
                         THEN '25001-30000'
                      WHEN vw.grt_mt >= 30001
                         THEN '<= 30001'
                   END grt_group,
                   vw.grt_mt, inv.gl_code, vw.vessel_no,
                   (vw.mt_mv || ' ' || vw.vessel_name) AS vsl_name,
                   (SELECT nvl(SUM (nvl(a.ref_assess_amt,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code in ('R442','R446')) AS amt,
                   (SELECT nvl(SUM (nvl(a.ref_assess_amt,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code in ('R444','R448')) AS dr_amt,
                   (SELECT nvl(SUM (nvl(a.ref_assess_amt,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code IN ('R253')) AS wharf_cr_amt,
                   (SELECT nvl(SUM (  nvl(a.ref_assess_st,0)
                                + nvl(a.ref_assess_edu_cess,0)
                                + nvl(a.ref_assess_h_edu_cess,0)
                               ),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code IN ('R442','R446', 'R444','R448', 'R253')) AS st_amt,
                   (SELECT nvl(SUM (nvl(a.ref_assess_tds,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code IN ('R442','R446', 'R444','R448', 'R253')) AS tds_amt,
                   (SELECT nvl(SUM (nvl(a.ref_refund_amt,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code in ('R442','R446')) AS refund_amt,
                   (SELECT nvl(SUM (nvl(a.ref_refund_amt,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code in ('R444','R448')) AS refund_dr_amt,
                   (SELECT nvl(SUM (nvl(a.ref_refund_amt,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code in ('R253')) AS refund_wharf_cr_amt,
                   (SELECT nvl(SUM (  nvl(a.ref_refund_st,0)
                                + nvl(a.ref_refund_edu_cess,0)
                                + nvl(a.ref_refund_h_edu_cess,0)
                               ),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code IN ('R442','R446', 'R444','R448', 'R253')) AS refund_st_amt,
                   (SELECT nvl(SUM (nvl(a.ref_refund_tds,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code IN ('R442','R446', 'R444','R448', 'R253')) AS refund_tds_amt,
                   (SELECT nvl(SUM (nvl(a.ref_refund_tot_amt,0)),0)
                      FROM gn_th_invoice a
                     WHERE a.vessel_no = vw.vessel_no
                       AND a.gl_code IN ('R442','R446', 'R444','R448', 'R253')) AS tot_refund_amt
              FROM gn_th_invoice inv, vs_vsinfo_vw vw, gn_th_bill bill
             WHERE inv.vessel_no = vw.vessel_no
               AND inv.transaction_no = bill.transaction_no
               AND inv.vessel_no = bill.vessel_no
               AND vw.vessel_no = bill.vessel_no
               AND inv.agent_category = 'ST'
               AND inv.gl_code IN ('R442','R446')
          ORDER BY vw.zone_id, grt_order
/



