CREATE OR REPLACE FORCE VIEW EPISVOC.VS_GRT_DWT_WISE_TRAFFIC_HNDL
(CARGO_CATEGORY, STATUS, VESSEL_NO, GRT_GROUP, GRT_MT, 
 DWT_GROUP, DWT_MT, NRT_GROUP, NRT_MT, QTY_MT, 
 PDE_AMT, PLE_AMT, BHE_AMT, SAILED_DT)
AS 
SELECT   DECODE (b.cargo_category,
                 'B', 'Break Bulk',
                 'D', 'Dry Bulk',
                 'C', 'Container',
                 'L', 'Liquid Bulk'
                ) cargo_category,
         vw.status_foreign_coastal AS status, vw.vessel_no,
         CASE
            WHEN vw.grt_mt <= 10000
               THEN '<= 10000'
            WHEN vw.grt_mt >= 10001 AND vw.grt_mt <= 20000
               THEN '10001-20000'
            WHEN vw.grt_mt >= 20001 AND vw.grt_mt <= 30000
               THEN '20001-30000'
            WHEN vw.grt_mt >= 30001 AND vw.grt_mt <= 40000
               THEN '30001-40000'
            WHEN vw.grt_mt >= 40001
               THEN '<= 40001'
         END grt_group,
         vw.grt_mt,
         CASE
            WHEN vw.dwt_mt <= 10000
               THEN '<= 10000'
            WHEN vw.dwt_mt >= 10001 AND vw.dwt_mt <= 20000
               THEN '10001-20000'
            WHEN vw.dwt_mt >= 20001 AND vw.dwt_mt <= 30000
               THEN '20001-30000'
            WHEN vw.dwt_mt >= 30001 AND vw.dwt_mt <= 40000
               THEN '30001-40000'
            WHEN vw.dwt_mt >= 40001
               THEN '<= 40001'
         END dwt_group,
         vw.dwt_mt,
         CASE
            WHEN vw.nrt_mt <= 10000
               THEN '<= 10000'
            WHEN vw.nrt_mt >= 10001 AND vw.nrt_mt <= 20000
               THEN '10001-20000'
            WHEN vw.nrt_mt >= 20001 AND vw.nrt_mt <= 30000
               THEN '20001-30000'
            WHEN vw.nrt_mt >= 30001 AND vw.nrt_mt <= 40000
               THEN '30001-40000'
            WHEN vw.nrt_mt >= 40001
               THEN '<= 40001'
         END nrt_group,
         vw.nrt_mt, b.qty_mt,
         
--(Select endrt.RATE from vs_th_bill_endr endrh, vs_td_bill_endr endrt
--where endrh.BILL_ENDR_NO = endrt.BILL_ENDR_NO and endrh.VESSEL_NO  = vw.VESSEL_NO and endrh.BILL_ENDR_NO like '%PDE') as PDS_RT,
--(Select endrt.RATE from vs_th_bill_endr endrh, vs_td_bill_endr endrt
--where endrh.BILL_ENDR_NO = endrt.BILL_ENDR_NO and endrh.VESSEL_NO  = vw.VESSEL_NO and endrh.BILL_ENDR_NO like '%PLE') as PLE_RT,
         (SELECT SUM (endrt.GROSS_AMT)
            FROM vs_th_bill_endr endrh, vs_td_bill_endr endrt
           WHERE endrh.bill_endr_no = endrt.bill_endr_no
             AND endrh.vessel_no = vw.vessel_no
             AND endrh.bill_endr_no LIKE '%PDE') AS pde_amt,
         (SELECT SUM (endrt.GROSS_AMT)
            FROM vs_th_bill_endr endrh, vs_td_bill_endr endrt
           WHERE endrh.bill_endr_no = endrt.bill_endr_no
             AND endrh.vessel_no = vw.vessel_no
             AND endrh.bill_endr_no LIKE '%PLE') AS ple_amt,
         (SELECT SUM (endrt.GROSS_AMT)
            FROM vs_th_bill_endr endrh, vs_td_bill_endr endrt
           WHERE endrh.bill_endr_no = endrt.bill_endr_no
             AND endrh.vessel_no = vw.vessel_no
             AND endrh.bill_endr_no LIKE '%BHE') AS bhe_amt,
             vw.sailed_dt
    FROM vs_vsinfo_vw vw, po_vsl_cargo_category_vw b
   WHERE vw.calinv_vcn = b.vcn
ORDER BY cargo_category, vw.status_foreign_coastal
/



