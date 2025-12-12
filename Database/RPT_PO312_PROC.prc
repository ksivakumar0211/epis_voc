CREATE OR REPLACE PROCEDURE "RPT_PO312_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_from_date         VARCHAR2 DEFAULT NULL,
   p_to_date           VARCHAR2 DEFAULT NULL
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT   vessel_no, initcap(vessel_name) vessel_name, sail_dt, agent_category,
               ref_endorsement_no, endr_dt, initcap(agent_name) agent_name, tot_endr_amt,
               bill_no, bill_dt, tot_bill_amt, ref_refund_no, refund_dt,
               tot_ref_amt, ref_cfs_no, cfs_dt, cfs_delay, endr_delay,
               bill_delay, refund_delay
          FROM rpt_po312_temp
         WHERE TO_DATE (bill_dt, 'dd/mm/rrrr') BETWEEN TO_DATE
                                                                (p_from_date,
                                                                 'dd/mm/rrrr'
                                                                )
                                                     AND TO_DATE (p_to_date,
                                                                  'dd/mm/rrrr'
                                                                 )
      ORDER BY vessel_no;
END; 
/

