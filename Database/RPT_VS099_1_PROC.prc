CREATE OR REPLACE PROCEDURE "RPT_VS099_1_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_from_date         VARCHAR2 DEFAULT NULL,
   p_to_date           VARCHAR2 DEFAULT NULL,
   p_zone              VARCHAR2 DEFAULT 'ZONE/1'
)
IS
BEGIN
   OPEN p_recordset FOR
      select * from (SELECT   'Berth Hire' service_type, 'C' vessel_type, vw.grt_order,
               vw.grt_group, COUNT (*) AS vsl, SUM (vw.grt_mt), SUM (vw.amt),
               SUM (vw.wharf_cr_amt), SUM (vw.dr_amt),
               SUM (vw.amt + vw.dr_amt + vw.wharf_cr_amt) AS service_total,
               SUM (vw.st_amt), SUM (vw.tds_amt),
               SUM (vw.refund_amt + vw.refund_dr_amt + vw.refund_wharf_cr_amt
                   ) AS refund_service_total,
               SUM (vw.refund_st_amt), SUM (vw.refund_tds_amt),
               SUM (  vw.refund_amt
                    + vw.refund_dr_amt
                    + vw.refund_wharf_cr_amt
                    + vw.refund_st_amt
                    + vw.refund_tds_amt
                   ) AS total_refund
          FROM vs_income_analysis_bhc_c_vw vw
         WHERE vw.bill_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
                              AND TO_DATE (p_to_date, 'dd-mm-rrrr')
           AND vw.zone_id = p_zone
      GROUP BY vw.grt_order, vw.grt_group
      UNION
      SELECT   'Berth Hire' service_type, 'F' vessel_type, vw.grt_order,
               vw.grt_group, COUNT (*) AS vsl, SUM (vw.grt_mt), SUM (vw.amt),
               SUM (vw.wharf_cr_amt), SUM (vw.dr_amt),
               SUM (vw.amt + vw.dr_amt + vw.wharf_cr_amt) AS service_total,
               SUM (vw.st_amt), SUM (vw.tds_amt),
               SUM (vw.refund_amt + vw.refund_dr_amt + vw.refund_wharf_cr_amt
                   ) AS refund_service_total,
               SUM (vw.refund_st_amt), SUM (vw.refund_tds_amt),
               SUM (  vw.refund_amt
                    + vw.refund_dr_amt
                    + vw.refund_wharf_cr_amt
                    + vw.refund_st_amt
                    + vw.refund_tds_amt
                   ) AS total_refund
          FROM vs_income_analysis_bhc_f_vw vw
         WHERE vw.bill_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
                              AND TO_DATE (p_to_date, 'dd-mm-rrrr')
           AND vw.zone_id = p_zone
      GROUP BY vw.grt_order, vw.grt_group
      UNION
      SELECT   'Pilotage' service_type, 'C' vessel_type, vw.grt_order,
               vw.grt_group, COUNT (*) AS vsl, SUM (vw.grt_mt), SUM (vw.amt),
               SUM (0) AS cr_amt, SUM (vw.dr_amt),
               SUM (vw.amt + vw.dr_amt) AS service_total, SUM (vw.st_amt),
               SUM (vw.tds_amt),
               SUM (vw.refund_amt + vw.refund_dr_amt) AS refund_service_total,
               SUM (vw.refund_st_amt), SUM (vw.refund_tds_amt),
               SUM (  vw.refund_amt
                    + vw.refund_dr_amt
                    + vw.refund_st_amt
                    + vw.refund_tds_amt
                   ) AS total_refund
          FROM vs_income_analysis_plt_c_vw vw
         WHERE vw.bill_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
                              AND TO_DATE (p_to_date, 'dd-mm-rrrr')
           AND vw.zone_id = p_zone
      GROUP BY vw.grt_order, vw.grt_group
      UNION
      SELECT   'Pilotage' service_type, 'F' vessel_type, vw.grt_order,
               vw.grt_group, COUNT (*) AS vsl, SUM (vw.grt_mt), SUM (vw.amt),
               SUM (0) AS cr_amt, SUM (vw.dr_amt),
               SUM (vw.amt + vw.dr_amt) AS service_total, SUM (vw.st_amt),
               SUM (vw.tds_amt),
               SUM (vw.refund_amt + vw.refund_dr_amt) AS refund_service_total,
               SUM (vw.refund_st_amt), SUM (vw.refund_tds_amt),
               SUM (  vw.refund_amt
                    + vw.refund_dr_amt
                    + vw.refund_st_amt
                    + vw.refund_tds_amt
                   ) AS total_refund
          FROM vs_income_analysis_plt_f_vw vw
         WHERE vw.bill_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
                              AND TO_DATE (p_to_date, 'dd-mm-rrrr')
           AND vw.zone_id = p_zone
      GROUP BY vw.grt_order, vw.grt_group
      UNION
      SELECT   'Port dues' service_type, 'C' vessel_type, vw.grt_order,
               vw.grt_group, COUNT (*) AS vsl, SUM (vw.grt_mt), SUM (vw.amt),
               SUM (0) AS cr_amt, SUM (vw.dr_amt),
               SUM (vw.amt + vw.dr_amt) AS service_total, SUM (vw.st_amt),
               SUM (vw.tds_amt),
               SUM (vw.refund_amt + vw.refund_dr_amt) AS refund_service_total,
               SUM (vw.refund_st_amt), SUM (vw.refund_tds_amt),
               SUM (  vw.refund_amt
                    + vw.refund_dr_amt
                    + vw.refund_st_amt
                    + vw.refund_tds_amt
                   ) AS total_refund
          FROM vs_income_analysis_pds_c_vw vw
         WHERE vw.bill_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
                              AND TO_DATE (p_to_date, 'dd-mm-rrrr')
           AND vw.zone_id = p_zone
      GROUP BY vw.grt_order, vw.grt_group
      UNION
      SELECT   'Port dues' service_type, 'F' vessel_type, vw.grt_order,
               vw.grt_group, COUNT (*) AS vsl, SUM (vw.grt_mt), SUM (vw.amt),
               SUM (0) AS cr_amt, SUM (vw.dr_amt),
               SUM (vw.amt + vw.dr_amt) AS service_total, SUM (vw.st_amt),
               SUM (vw.tds_amt),
               SUM (vw.refund_amt + vw.refund_dr_amt) AS refund_service_total,
               SUM (vw.refund_st_amt), SUM (vw.refund_tds_amt),
               SUM (  vw.refund_amt
                    + vw.refund_dr_amt
                    + vw.refund_st_amt
                    + vw.refund_tds_amt
                   ) AS total_refund
          FROM vs_income_analysis_pds_f_vw vw
         WHERE vw.bill_dt BETWEEN TO_DATE (p_from_date, 'dd-mm-rrrr')
                              AND TO_DATE (p_to_date, 'dd-mm-rrrr')
           AND vw.zone_id = p_zone
      GROUP BY vw.grt_order, vw.grt_group)
      order by  service_type, DECODE(vessel_type,
                                 'F', 1,
                                 'C', 2);
END; 
/

