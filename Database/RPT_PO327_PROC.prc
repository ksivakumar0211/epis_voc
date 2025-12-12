CREATE OR REPLACE PROCEDURE EPISVOC.rpt_po327_proc (
   p_recordset   OUT   sys_refcursor,
   p_from_date         VARCHAR2 DEFAULT NULL,
   p_to_date           VARCHAR2 DEFAULT NULL
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT berth,decode(ia_flag,'I','Import','E','Export') ia_flag,
             decode(foreign_coastal,'F','Foreign','C','Coastal') foreign_coastal,tonnage, rate, qty, fob, wharf_amt, initcap(cargo_name) cargo_name,
             prev_yr_qty, prev_yr_wharf
        FROM rpt_po327_temp;
END; 
/

