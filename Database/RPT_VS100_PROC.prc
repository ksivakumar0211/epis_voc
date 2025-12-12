CREATE OR REPLACE PROCEDURE "RPT_VS100_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_from_date         VARCHAR2 DEFAULT NULL,
   p_to_date           VARCHAR2 DEFAULT NULL,
   p_zone              VARCHAR2 DEFAULT 'ZONE/1'
)
IS
BEGIN
   OPEN p_recordset FOR
     SELECT 'Berth Hire' service_type, 'C' vessel_type, vw.grt_order, vw.grt_group, vw.VESSEL_NO, vw.grt_mt, vw.amt,
       vw.wharf_cr_amt, vw.dr_amt,
       (vw.amt + vw.dr_amt + vw.wharf_cr_amt) AS service_total, vw.st_amt,
       vw.tds_amt,
       (vw.refund_amt + vw.refund_dr_amt + vw.refund_wharf_cr_amt) AS refund_service_total,
       vw.refund_st_amt, vw.refund_tds_amt,
       (  vw.refund_amt
        + vw.refund_dr_amt
        + vw.refund_wharf_cr_amt
        + vw.refund_st_amt
        + vw.refund_tds_amt
       ) AS total_refund
  FROM vs_income_analysis_bhc_c_vw vw
  where vw.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
  and vw.ZONE_ID = p_zone
  UNION  
 SELECT 'Berth Hire' service_type, 'F' vessel_type, vw.grt_order, vw.grt_group, vw.VESSEL_NO, vw.grt_mt, vw.amt,
       vw.wharf_cr_amt, vw.dr_amt,
       (vw.amt + vw.dr_amt + vw.wharf_cr_amt) AS service_total, vw.st_amt,
       vw.tds_amt,
       (vw.refund_amt + vw.refund_dr_amt + vw.refund_wharf_cr_amt) AS refund_service_total,
       vw.refund_st_amt, vw.refund_tds_amt,
       (  vw.refund_amt
        + vw.refund_dr_amt
        + vw.refund_wharf_cr_amt
        + vw.refund_st_amt
        + vw.refund_tds_amt
       ) AS total_refund
  FROM vs_income_analysis_bhc_f_vw vw
  where vw.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
  and vw.ZONE_ID = p_zone
  UNION
  SELECT 'Port dues' service_type, 'C' vessel_type, vw.grt_order, vw.grt_group, vw.vessel_no AS vsl, vw.grt_mt, vw.amt,
       0 as cr_amt, vw.dr_amt,
       (vw.amt + vw.dr_amt) AS service_total, vw.st_amt,
       vw.tds_amt,
       (vw.refund_amt + vw.refund_dr_amt
       ) AS refund_service_total,
       vw.refund_st_amt, vw.refund_tds_amt,
       (  vw.refund_amt
        + vw.refund_dr_amt
        + vw.refund_st_amt
        + vw.refund_tds_amt
       ) AS total_refund
  FROM vs_income_analysis_pds_c_vw vw
  where vw.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
  and vw.ZONE_ID = p_zone
  UNION
  SELECT 'Port dues' service_type, 'F' vessel_type, vw.grt_order, vw.grt_group, vw.vessel_no AS vsl, vw.grt_mt, vw.amt,
       0 as cr_amt, vw.dr_amt,
       (vw.amt + vw.dr_amt) AS service_total, vw.st_amt,
       vw.tds_amt,
       (vw.refund_amt + vw.refund_dr_amt
       ) AS refund_service_total,
       vw.refund_st_amt, vw.refund_tds_amt,
       (  vw.refund_amt
        + vw.refund_dr_amt
        + vw.refund_st_amt
        + vw.refund_tds_amt
       ) AS total_refund
  FROM vs_income_analysis_pds_f_vw vw
  where vw.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
  and vw.ZONE_ID = p_zone
  UNION
  SELECT 'Pilotage' service_type, 'C' vessel_type,vw.grt_order, vw.grt_group, vw.vessel_no AS vsl, vw.grt_mt, vw.amt,
       0 as cr_amt, vw.dr_amt,
       (vw.amt + vw.dr_amt) AS service_total, vw.st_amt,
       vw.tds_amt,
       (vw.refund_amt + vw.refund_dr_amt
       ) AS refund_service_total,
       vw.refund_st_amt, vw.refund_tds_amt,
       (  vw.refund_amt
        + vw.refund_dr_amt
        + vw.refund_st_amt
        + vw.refund_tds_amt
       ) AS total_refund
  FROM vs_income_analysis_plt_c_vw vw
  where vw.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
  and vw.ZONE_ID = p_zone
  UNION
  SELECT 'Pilotage' service_type, 'F' vessel_type, vw.grt_order, vw.grt_group, vw.vessel_no AS vsl, vw.grt_mt, vw.amt,
       0 as cr_amt, vw.dr_amt,
       (vw.amt + vw.dr_amt) AS service_total, vw.st_amt,
       vw.tds_amt,
       (vw.refund_amt + vw.refund_dr_amt
       ) AS refund_service_total,
       vw.refund_st_amt, vw.refund_tds_amt,
       (  vw.refund_amt
        + vw.refund_dr_amt
        + vw.refund_st_amt
        + vw.refund_tds_amt
       ) AS total_refund
  FROM vs_income_analysis_plt_c_vw vw
  where vw.BILL_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
  and vw.ZONE_ID = p_zone;
END; 
/

