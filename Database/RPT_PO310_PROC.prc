CREATE OR REPLACE PROCEDURE "RPT_PO310_PROC" (
   p_recordset   OUT   sys_refcursor,
   p_from_date         VARCHAR2 DEFAULT NULL,
   p_to_date           VARCHAR2 DEFAULT NULL
)
IS
BEGIN
   OPEN p_recordset FOR
      SELECT   cargo_code, INITCAP (cargo_desc) cargo_desc, agent_code,
               INITCAP (agent_name) agent_name,
               INITCAP (vessel_name) vessel_name, vessel_no, service,
               from_time, to_time, draft_fwd, draft_aft, hours, shift, grt,
               ex_rate, pilotage_rs, pilotage_$, port_dues_rs, port_dues_$,
               berth_hire_rs, berth_hire_$, month_year, berth
          FROM rpt_po310_temp
         WHERE TO_DATE (from_time, 'dd/mm/rrrr') BETWEEN TO_DATE
                                                                (p_from_date,
                                                                 'dd/mm/rrrr'
                                                                )
                                                     AND TO_DATE (p_to_date,
                                                                  'dd/mm/rrrr'
                                                                 )
      ORDER BY cargo_code, agent_code, vessel_no;
END; 
/

