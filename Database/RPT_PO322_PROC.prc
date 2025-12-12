CREATE OR REPLACE PROCEDURE EPISVOC.rpt_po322_proc (
   p_recordset   OUT   sys_refcursor,
   p_from_date         VARCHAR2 DEFAULT NULL,
   p_to_date           VARCHAR2 DEFAULT NULL
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT vessel_no, initcap(vessel_nm) vessel_nm, cfs_no, cfs_date, decode(ia_flag,'I','Import','E','Export') ia_flag,
             decode(foreign_coastal,'F','Foreign','C','Coastal') foreign_coastal, rate, qty, fob, amount, st, total, initcap(cargo_name) cargo_name,
             shipstores, prev_yr_qty, prev_yr_rate, prev_yr_fob, prev_yr_amt
        FROM rpt_po322_temp;
END; 
/

