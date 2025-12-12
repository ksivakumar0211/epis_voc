CREATE OR REPLACE PROCEDURE "RPT_PROFORMA_INVOICE_PROC" (
   p_recordset      OUT      sys_refcursor,
   p_bill_asst_no   IN       VARCHAR2 DEFAULT NULL
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT   serv_req_id, serv_type, sor, hrs,
                 amt
               - (cr_amt+ d_levy +t_chrgs + priority)
                                                                         amt,
               cr_amt,d_levy,
               t_chrgs,priority,
               s_tax,g_amt
          FROM (SELECT serv_req_id,
                       serv_type, sor,
                       CASE
                          WHEN service_type_cd IN ('ST/4','ST/3')
                             THEN 0
                          ELSE hrs
                       END hrs, amt,
                       DECODE (service_type_cd, 'ST/5', cr_amt, 0) cr_amt,
                       d_levy,
                       DECODE (service_type_cd, 'ST/5', t_chrgs, 0) t_chrgs,
                       priority, s_tax, g_amt
                  FROM (SELECT serv_req_id,
                               (SELECT service_type_desc
                                  FROM vs_m_servicetype
                                 WHERE service_type_cd =
                                          (SELECT service_type_cd
                                             FROM vs_m_services s
                                            WHERE s.service_cd =
                                                       b.service_cd))
                                                                    serv_type,
                               (SELECT service_type_cd
                                  FROM vs_m_services s
                                 WHERE s.service_cd =
                                                 b.service_cd)
                                                              service_type_cd,
                               rate sor, berth_hire_hour hrs, bill_amt amt,
                               exmp_amt cr_amt, dredging_levy d_levy,
                               levy_amt t_chrgs, ousting_prio_chrg priority,
                               (service_tax + edu_cess + h_edu_cess) s_tax,
                               gross_amt g_amt
                          FROM vs_td_bill_asst b
                         WHERE bill_asst_no = p_bill_asst_no))
      ORDER BY DECODE (SUBSTR (serv_req_id, -3),
                               'PDS', 1,
                               'PLT', 2,
                               'BHC', 3,
                               'ANC', 4,
                               'LGT', 5,
                               'PLO', 6,
                               'TUG', 7,
                               'WTS', 8
                              );
END; 
/

