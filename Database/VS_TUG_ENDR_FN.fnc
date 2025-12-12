CREATE OR REPLACE FUNCTION EPISVOC.vs_tug_endr_fn (
   p_vessel_no        VARCHAR2,
   p_vessel_name      VARCHAR2,
   p_calinv_vcn       VARCHAR2,
   p_vsl_type_name    VARCHAR2,
   p_imo_number       VARCHAR2
)
   RETURN vs_ple_endr_tab
   PIPELINED
AS
   l_cnt   NUMBER;
BEGIN
   FOR i
   IN (SELECT   vw.vessel_no,
                vw.vessel_name,
                vw.calinv_vcn,
                vw.imo_number,
                v.vsl_type_name,
                vw.expected_arrival_date,
                vw.vessel_type
         FROM   vs_vsinfo_endr_vw vw, vs_m_vesseltype v
        WHERE   vw.vessel_type = v.vsl_type_cd
                AND vw.vessel_no IN
                         (SELECT   vnum.vessel_no
                            FROM   vs_t_vessel_number vnum
                           WHERE   flg_sail_out = 'Y' OR cancel_flag = 'Y')
                AND UPPER (vw.vessel_no) LIKE '%' || p_vessel_no || '%'
                AND UPPER (vw.vessel_name) LIKE '%' || p_vessel_name || '%'
                AND UPPER (vw.calinv_vcn) LIKE '%' || p_calinv_vcn || '%'
                AND UPPER (v.vsl_type_name) LIKE
                      '%' || p_vsl_type_name || '%'
                AND UPPER (vw.imo_number) LIKE '%' || p_imo_number || '%'
                AND NVL (vw.zone_id, 'ZONE/1') = 'ZONE/1')
   LOOP
      FOR j
      IN (SELECT   ag.agent_nm, ag.party_cd
            FROM   vs_t_tug_utilization CV, po_mh_agent ag
           WHERE   CV.vessel_no = i.vessel_no AND CV.party_cd = ag.party_cd
          UNION
          SELECT   DISTINCT ag.agent_nm, ag.party_cd
            FROM   vs_th_bill_asst a, vs_td_bill_asst b, po_mh_agent ag
           WHERE       a.bill_asst_no = b.bill_asst_no
                   AND a.vessel_no = i.vessel_no
                   AND a.party_cd = ag.party_cd
                   AND SUBSTR (b.serv_req_id, -3) = 'TUG')
      LOOP
         SELECT   COUNT ( * )
           INTO   l_cnt
           FROM   vs_th_bill_endr endr
          WHERE       endr.bill_endr_no LIKE '%TGE%'
                  AND endr.vessel_no = i.vessel_no
                  AND endr.party_cd = j.party_cd;


         IF l_cnt = 0
         THEN
            PIPE ROW (vs_ple_endr_rows (i.vessel_no,
                                        i.vessel_name,
                                        i.calinv_vcn,
                                        i.imo_number,
                                        i.vsl_type_name,
                                        j.agent_nm,
                                        j.party_cd,
                                        i.expected_arrival_date,
                                        i.vessel_type));
         END IF;
      END LOOP;
   END LOOP;

   RETURN;
END; 
/

