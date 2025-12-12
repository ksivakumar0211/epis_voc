CREATE OR REPLACE PROCEDURE "RPT_GN018_PROC" (
   p_recordset        OUT   sys_refcursor,
   p_zone                   VARCHAR2,
   p_from_date              VARCHAR2 DEFAULT NULL,
   p_to_date                VARCHAR2 DEFAULT NULL,
   p_marine_traffic         VARCHAR2
)
IS
BEGIN
   IF p_marine_traffic = 'Marine'
   THEN
      DELETE FROM gn_cfs_rpt_gn018_tab;

      FOR i IN (SELECT DISTINCT inv.ref_endorsement_no
                           FROM gn_th_invoice inv, gn_th_bill bill
                          WHERE inv.bill_no = bill.bill_no
                            AND SUBSTR (inv.ref_endorsement_no, -3) IN
                                   ('PDE',
                                    'PLE',
                                    'BHE',
                                    'ANE',
                                    'LGE',
                                    'POE',
                                    'TGE',
                                    'WTE'
                                   )
                            AND NVL (inv.zone_id, 'ZONE/1') =
                                                         p_zone
                                                               -------'ZONE/1'
                            AND inv.type_of_transaction = 'E'
                            --AND inv.agent_category = 'ST'
                            AND bill.bill_dt BETWEEN TO_DATE (p_from_date,
                                                              'dd-mm-rrrr'
                                                             )
                                                 AND TO_DATE (p_to_date,
                                                              'dd-mm-rrrr'
                                                             )
                            AND inv.bill_no IS NOT NULL
                UNION
                SELECT DISTINCT inv.ref_endorsement_no
                           FROM gn_th_invoice inv,
                                gn_th_bill bill,
                                vs_th_misc_end en
                          WHERE inv.bill_no = bill.bill_no
                            AND inv.ref_endorsement_no = en.endr_no
                            AND en.endr_no = bill.end_no
                            AND en.marine_trafic_flag = 'M'
                            AND SUBSTR (inv.ref_endorsement_no, -3) IN
                                                                      ('MSE')
                            AND NVL (inv.zone_id, 'ZONE/1') =
                                                         p_zone
                                                               -------'ZONE/1'
                            --AND inv.agent_category = 'ST'
                            AND inv.type_of_transaction = 'E'
                            AND bill.bill_dt BETWEEN TO_DATE (p_from_date,
                                                              'dd-mm-rrrr'
                                                             )
                                                 AND TO_DATE (p_to_date,
                                                              'dd-mm-rrrr'
                                                             )
                            AND inv.bill_no IS NOT NULL)
      LOOP
         INSERT INTO gn_cfs_rpt_gn018_tab
            SELECT DISTINCT a.ref_cfs_no,
                            TO_DATE (a.transaction_dt, 'dd-mm-rrrr'),
                            CASE
                               WHEN FLOOR (  a.payment_realised_on
                                           - a.transaction_dt
                                          ) <= 0
                                  THEN 0
                               ELSE FLOOR (  a.payment_realised_on
                                           - a.transaction_dt
                                          )
                            END DELAY,
                            
                            /*FLOOR (a.payment_realised_on - a.transaction_dt
                                  ) DELAY,*/
                            b.bill_endr_no,
                            SUM (  NVL (a.ref_assess_tot_amt, 0)
                                 - NVL (a.ref_refund_tot_amt, 0)
                                ),
                            a.agent_customer_id, a.vessel_no
                       FROM gn_th_invoice a,
                            (SELECT bill_endr_no, serv_req_id
                               FROM vs_t_bill_endr_asst_hist
                             UNION
                             SELECT endorsement_no bill_endr_no,
                                    cfs_no serv_req_id
                               FROM gn_end_additional_cfs_hist
                             UNION
                             SELECT endr_no bill_endr_no,
                                    misc_cfs_no serv_req_id
                               FROM vs_td_misc_end) b
                      WHERE a.ref_cfs_no = b.serv_req_id
                        AND b.bill_endr_no = i.ref_endorsement_no
                        AND a.type_of_transaction = 'A'
                   GROUP BY a.ref_cfs_no,
                            TO_DATE (a.transaction_dt, 'dd-mm-rrrr'),
                            FLOOR (a.payment_realised_on - a.transaction_dt),
                            b.bill_endr_no,
                            a.agent_customer_id,
                            a.vessel_no
                   ORDER BY a.ref_cfs_no;
      END LOOP;

      COMMIT;

      OPEN p_recordset FOR
         SELECT   vessel_no, vessel_name, sail_dt, agent_category,
                  ref_endorsement_no, endr_dt, agent_name,
                    tot_endr_amt
                  + NVL(vs_rounding_off_adj (vessel_no,
                                         SUBSTR (agent_name,
                                                 INSTR (agent_name, '-') + 1
                                                ),
                                         SUBSTR (ref_endorsement_no, -3)
                                        ),0) tot_endr_amt,
                  bill_no, bill_dt,
                    tot_bill_amt
                  + NVL(vs_rounding_off_adj (vessel_no,
                                         SUBSTR (agent_name,
                                                 INSTR (agent_name, '-') + 1
                                                ),
                                         SUBSTR (ref_endorsement_no, -3)
                                        ),0) tot_bill_amt,
                  ref_refund_no, refund_dt,
                  CASE
                     WHEN SUM (tot_ref_amt) >= 0
                        THEN SUM (tot_ref_amt)
                     ELSE 0
                  END tot_ref_amt,
                  ref_cfs_no, cfs_dt, cfs_delay, endr_delay, bill_delay,
                  refund_delay
             FROM (SELECT   vessel_no, vessel_name, sail_dt, agent_category,
                            ref_endorsement_no,
                            TO_CHAR (ref_endorsement_date,
                                     'dd-mm-rrrr'
                                    ) AS endr_dt,
                            (agent_customer_name || '-' || agent_customer_id
                            ) AS agent_name,
                            (SELECT SUM
                                       (NVL (iv.ref_actual_tot_amt, 0)
                                       )
                               FROM gn_th_invoice iv
                              WHERE iv.ref_endorsement_no =
                                                          x.ref_endorsement_no)
                                                                 tot_endr_amt,
                            
                            /*SUM (endr_amt) AS tot_endr_amt,*/
                            bill_no,
                            TO_CHAR (TRUNC (bill_dt),
                                     'dd-mm-rrrr') AS bill_dt,
                            (SELECT SUM (iv.ref_actual_tot_amt)
                               FROM gn_th_invoice iv
                              WHERE iv.ref_endorsement_no =
                                            x.ref_endorsement_no)
                                                                 tot_bill_amt,
                            
                            /*SUM (bill_amt) AS tot_bill_amt, ref_refund_no,*/
                            (SELECT MAX (iv.ref_refund_no)
                               FROM gn_th_invoice iv
                              WHERE iv.ref_endorsement_no =
                                           x.ref_endorsement_no)
                                                                ref_refund_no,
                            CASE
                               WHEN SUM (NVL (refund_tot_amt, 0)) !=
                                                               0
                                  THEN
                                     /*TO_CHAR (ref_refund_date,
                                              'dd-mm-rrrr'
                                             )*/
                                      (SELECT TO_CHAR
                                                 (MAX (iv.ref_refund_date),
                                                  'dd-mm-rrrr'
                                                 )
                                         FROM gn_th_invoice iv
                                        WHERE iv.ref_endorsement_no =
                                                          x.ref_endorsement_no)
                               ELSE NULL
                            END AS refund_dt,
                            SUM (NVL (refund_tot_amt, 0)) AS tot_ref_amt,
                            0 ref_cfs_no, /*TO_CHAR (TRUNC (cfs_dt),
                                                 'dd-mm-rrrr') AS*/ '01-04-2013'
                                                                       cfs_dt,
                            0 cfs_delay,
                            CEIL (ref_endorsement_date - sail_dt
                                 ) AS endr_delay,
                            CEIL (TRUNC (bill_dt) - ref_endorsement_date
                                 ) AS bill_delay,
                            
                            --CEIL (ref_refund_date - TRUNC (bill_dt)) AS refund_delay
                            CEIL
                               (  (SELECT TRUNC (MAX (iv.ref_refund_date))
                                     FROM gn_th_invoice iv
                                    WHERE iv.ref_endorsement_no =
                                                          x.ref_endorsement_no)
                                - TRUNC (bill_dt)
                               ) AS refund_delay
                       FROM (SELECT DISTINCT inv.vessel_no vessel_no,
                                             INITCAP
                                                (inv.vessel_name
                                                ) AS vessel_name,
                                             inv.agent_category,
                                             (SELECT sail.sailed_date
                                                FROM vs_t_sail_out sail
                                               WHERE sail.vessel_no =
                                                                 inv.vessel_no)
                                                                   AS sail_dt,
                                             inv.ref_endorsement_no,
                                             to_date(inv.ref_endorsement_date,'dd-mm-rrrr') ref_endorsement_date,
                                             inv.agent_customer_id,
                                             INITCAP
                                                (inv.agent_customer_name
                                                ) AS agent_customer_name,
                                             
                                             /* inv.ref_actual_tot_amt AS endr_amt,*/
                                             inv.bill_no bill_no,
                                             to_date(bill.bill_dt,'dd-mm-rrrr') bill_dt,
                                       /*inv.ref_actual_tot_amt AS bill_amt,*/
                         /*inv.ref_refund_no, inv.ref_refund_date,*/
                                             (  NVL (inv.ref_refund_tot_amt,
                                                     0)
                                              - NVL (inv.ref_assess_tot_amt,
                                                     0)
                                             ) refund_tot_amt,
                                             inv.ref_cfs_no ref_cfs_no,
                                             inv.transaction_dt AS cfs_dt,
                                             '0' AS cfs_delay,
                                             '0' AS endr_delay,
                                             '0' AS bill_delay,
                                             '' AS refund_delay
                                        FROM gn_th_invoice inv,
                                             gn_th_bill bill
                                       WHERE inv.bill_no = bill.bill_no
                                         AND SUBSTR (inv.ref_endorsement_no,
                                                     -3
                                                    ) IN
                                                ('PDE',
                                                 'PLE',
                                                 'BHE',
                                                 'ANE',
                                                 'LGE',
                                                 'POE',
                                                 'TGE',
                                                 'WTE'
                                                )
                                         AND NVL (inv.zone_id, 'ZONE/1') =
                                                         p_zone
                                                               -------'ZONE/1'
                                         --and inv.ref_endorsement_no  = '13-14/0074/MSE'
                                         AND inv.type_of_transaction = 'E'
                                         AND inv.gl_code != 'E301'
                                         --AND inv.agent_category = 'ST'
                                         AND bill.bill_dt
                                                BETWEEN TO_DATE (p_from_date,
                                                                 'dd-mm-rrrr'
                                                                )
                                                    AND TO_DATE (p_to_date,
                                                                 'dd-mm-rrrr'
                                                                )
                                         AND inv.bill_no IS NOT NULL
                             UNION
                             SELECT DISTINCT inv.vessel_no vessel_no,
                                             INITCAP
                                                (inv.vessel_name
                                                ) AS vessel_name,
                                             inv.agent_category,
                                             (SELECT sail.sailed_date
                                                FROM vs_t_sail_out sail
                                               WHERE sail.vessel_no =
                                                                 inv.vessel_no)
                                                                   AS sail_dt,
                                             inv.ref_endorsement_no,
                                             to_date(inv.ref_endorsement_date,'dd-mm-rrrr') ref_endorsement_date,
                                             inv.agent_customer_id,
                                             INITCAP
                                                (inv.agent_customer_name
                                                ) AS agent_customer_name,
                                             
                                             /*inv.ref_actual_tot_amt AS endr_amt,*/
                                             inv.bill_no bill_no,
                                             to_date(bill.bill_dt,'dd-mm-rrrr') bill_dt,
                                       /*inv.ref_actual_tot_amt AS bill_amt,*/
                         /*inv.ref_refund_no, inv.ref_refund_date,*/
                                             (  NVL (inv.ref_refund_tot_amt,
                                                     0)
                                              - NVL (inv.ref_assess_tot_amt,
                                                     0)
                                             ) refund_tot_amt,
                                             inv.ref_cfs_no ref_cfs_no,
                                             inv.transaction_dt AS cfs_dt,
                                             '0' AS cfs_delay,
                                             '0' AS endr_delay,
                                             '0' AS bill_delay,
                                             '' AS refund_delay
                                        FROM gn_th_invoice inv,
                                             gn_th_bill bill,
                                             vs_th_misc_end en
                                       WHERE inv.bill_no = bill.bill_no
                                         AND inv.ref_endorsement_no =
                                                                    en.endr_no
                                         AND en.endr_no = bill.end_no
                                         AND en.marine_trafic_flag = 'M'
                                         AND SUBSTR (inv.ref_endorsement_no,
                                                     -3
                                                    ) IN ('MSE')
                                         AND NVL (inv.zone_id, 'ZONE/1') =
                                                         p_zone
                                                               -------'ZONE/1'
                                         -- and inv.ref_endorsement_no  = '13-14/0074/MSE'
                                          --AND inv.agent_category = 'ST'
                                         AND inv.type_of_transaction = 'E'
                                         AND inv.gl_code != 'E301'
                                         AND bill.bill_dt
                                                BETWEEN TO_DATE (p_from_date,
                                                                 'dd-mm-rrrr'
                                                                )
                                                    AND TO_DATE (p_to_date,
                                                                 'dd-mm-rrrr'
                                                                )
                                         AND inv.bill_no IS NOT NULL
                                    ORDER BY vessel_no,
                                             agent_customer_name,
                                             bill_no,
                                             cfs_dt,
                                             ref_cfs_no) x
                   GROUP BY vessel_no,
                            vessel_name,
                            sail_dt,
                            agent_category,
                            ref_endorsement_no,
                            ref_endorsement_date,
                            agent_customer_id,
                            agent_customer_name,
                            bill_no,
                            TRUNC (bill_dt),
                            --ref_refund_no,
                            --ref_refund_date,
                            ref_cfs_no,
                            TRUNC (cfs_dt),
                            cfs_delay,
                            endr_delay,
                            bill_delay,
                            refund_delay)
         GROUP BY vessel_no,
                  vessel_name,
                  sail_dt,
                  agent_category,
                  ref_endorsement_no,
                  endr_dt,
                  agent_name,
                  tot_endr_amt,
                  bill_no,
                  bill_dt,
                  tot_bill_amt,
                  ref_refund_no,
                  refund_dt,
                  ref_cfs_no,
                  cfs_dt,
                  cfs_delay,
                  endr_delay,
                  bill_delay,
                  refund_delay
         ORDER BY vessel_no, sail_dt, agent_name, bill_no;
   ELSIF p_marine_traffic = 'Traffic'
   THEN
      OPEN p_recordset FOR
         SELECT   vessel_no, vessel_name, sail_dt, agent_category,
                  ref_endorsement_no,
                  TO_CHAR (ref_endorsement_date, 'dd-mm-rrrr') AS endr_dt,
                  (agent_customer_name || '-' || agent_customer_id
                  ) AS agent_name,
                  SUM (endr_amt) AS tot_endr_amt, bill_no,
                  TO_CHAR (TRUNC (bill_dt), 'dd-mm-rrrr') AS bill_dt,
                  SUM (bill_amt) AS tot_bill_amt, ref_refund_no,
                  TO_CHAR (ref_refund_date, 'dd-mm-rrrr') AS refund_dt,
                  SUM (ref_refund_tot_amt) AS tot_ref_amt, ref_cfs_no,
                  TO_CHAR (TRUNC (cfs_dt), 'dd-mm-rrrr') AS cfs_dt,
                  cfs_delay,
                  CEIL (ref_endorsement_date - sail_dt) AS endr_delay,
                  CEIL (TRUNC (bill_dt) - ref_endorsement_date)
                                                               AS bill_delay,
                  CEIL (ref_refund_date - TRUNC (bill_dt)) AS refund_delay
             FROM (SELECT inv.vessel_no,
                          INITCAP (inv.vessel_name) AS vessel_name,
                          inv.agent_category,
                          (SELECT sail.sailed_date
                             FROM vs_t_sail_out sail
                            WHERE sail.vessel_no = inv.vessel_no) AS sail_dt,
                          inv.ref_endorsement_no, inv.ref_endorsement_date,
                          inv.agent_customer_id,
                          INITCAP
                              (inv.agent_customer_name)
                                                       AS agent_customer_name,
                          inv.ref_actual_tot_amt AS endr_amt, inv.bill_no,
                          bill.bill_dt, bill.tot_service_amt AS bill_amt,
                          inv.ref_refund_no, inv.ref_refund_date,
                          inv.ref_refund_tot_amt, inv.ref_cfs_no,
                          inv.transaction_dt AS cfs_dt, '0' AS cfs_delay,
                          '0' AS endr_delay, '0' AS bill_delay,
                          '' AS refund_delay
                     FROM gn_th_invoice inv, gn_th_bill bill
                    WHERE inv.bill_no = bill.bill_no
                      AND NVL (inv.zone_id, 'ZONE/1') = p_zone -------'ZONE/1'
                      AND inv.agent_category != 'ST'
                      AND inv.transaction_dt BETWEEN TO_DATE (p_from_date,
                                                              'dd-mm-rrrr'
                                                             )
                                                 AND TO_DATE (p_to_date,
                                                              'dd-mm-rrrr'
                                                             )
                      AND inv.bill_no IS NOT NULL)
         GROUP BY vessel_no,
                  vessel_name,
                  sail_dt,
                  agent_category,
                  ref_endorsement_no,
                  ref_endorsement_date,
                  agent_customer_id,
                  agent_customer_name,
                  bill_no,
                  TRUNC (bill_dt),
                  ref_refund_no,
                  ref_refund_date,
                  ref_cfs_no,
                  TRUNC (cfs_dt),
                  cfs_delay,
                  endr_delay,
                  bill_delay,
                  refund_delay
         ORDER BY vessel_no, agent_customer_name, sail_dt, bill_no;
   END IF;
END; 
/

