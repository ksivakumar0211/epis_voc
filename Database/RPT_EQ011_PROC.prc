CREATE OR REPLACE PROCEDURE EPISVOC.RPT_EQ011_PROC (
   p_recordset    OUT   sys_refcursor,
   p_as_on_date         VARCHAR2
)
IS
   str_sqlstring   VARCHAR2 (4000);
BEGIN
   OPEN p_recordset FOR
      SELECT a.agent_cd, b.agent_nm,
             NVL (d.equip_type_desc, 'OTHERS') equip_type_desc,
             a.equip_id_no license_id, a.period,
             DECODE (a.inside_flag, 'Y', 'I', 'N', 'O') inside_secur_wall,
             remarks, a.ref_doc_no, a.in_date, a.out_date,
             a.license_valid_to,
             CASE
                WHEN SYSDATE > a.license_valid_to
                   THEN 'EXPIRED'
                ELSE 'NON EXPIRED'
             END status
        FROM eq_th_equip_in_out a, po_mh_agent b, eq_mh_equip_type d
       WHERE d.equip_type_cd(+) = a.equip_type_cd
         AND a.agent_cd = b.party_cd(+)
         AND TO_DATE (a.in_date, 'DD/MM/RRRR') <=
                                          TO_DATE (p_as_on_date, 'DD/MM/RRRR')
         AND a.out_date IS NULL;
END; 
/

