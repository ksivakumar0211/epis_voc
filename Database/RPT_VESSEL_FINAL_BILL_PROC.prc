CREATE OR REPLACE PROCEDURE         "RPT_VESSEL_FINAL_BILL_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_vessel_no         VARCHAR2,
   p_agent_cd          VARCHAR2
)
IS
BEGIN
   BEGIN
      vs_t_final_bill_populate_proc (p_vessel_no);
   EXCEPTION
      WHEN OTHERS
      THEN
         NULL;
   END;

   OPEN p_recordset FOR
      SELECT DECODE (tran_type,
                     'PDS', 'Port Dues',
                     'PLT', 'Pilotage',
                     'BHC', 'Berth Hire',
                     'ANC', 'Anchorage',
                     'LGT', 'Lightening',
                     'TUG', 'Tug Hire',
                     'WTS', 'Water Supply',
                     'PLO', 'Miscellaneous Pilotage',
                     'MSC', 'Miscellaneous',
                     NULL
                    ) tran_type,
             DECODE (DECODE (tran_type,
                             'PDS', 'Port Dues',
                             'PLT', 'Pilotage',
                             'BHC', 'Berth Hire',
                             'ANC', 'Anchorage',
                             'LGT', 'Lightening',
                             'PLO', 'Miscellaneous Pilotage',
                             'TUG', 'Tug Hire',
                             'WTS', 'Water Supply',
                             'MSC', 'Miscellaneous',
                             NULL
                            ),
                     'Port Dues', '1',
                     'Pilotage', '2',
                     'Berth Hire', '3',
                     'Anchorage', '4',
                     'Lightening', '5',
                     'Miscellaneous Pilotage', '6',
                     'Tug Hire', '7',
                     'Water Supply', '8',
                     'Miscellaneous','9'
                    ) tran_type_1,
             ass_tot_amt,
              act_tot_amt,
             refund_tot_amt, ref_cfs_no, ref_assessment_date, ass_pay_ref,
             ref_refund_no, ref_refund_date,
             SUBSTR (refund_pay_ref, 1, 8) refund_pay_ref
        FROM vs_t_final_bill
       WHERE vessel_no = p_vessel_no AND agent_customer_id = p_agent_cd;
END; 
/

