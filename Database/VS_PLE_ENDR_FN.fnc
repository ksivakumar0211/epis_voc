CREATE OR REPLACE FUNCTION EPISVOC.vs_ple_endr_fn (p_vessel_no        VARCHAR2,
                                        p_vessel_name      VARCHAR2,
                                        p_calinv_vcn       VARCHAR2,
                                        p_vsl_type_name    VARCHAR2,
                                        p_imo_number       VARCHAR2)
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
      IN (SELECT   vs.vcn_no, ag.agent_nm, ag.party_cd
            FROM   po_t_calinv_pcs CV,
                   (SELECT   DISTINCT
                             (SELECT   calinv_vcn
                                FROM   vs_vsinfo_endr_vw
                               WHERE   vessel_no = a.vessel_no)
                                vcn_no,
                             (SELECT   calinv_vcn
                                FROM   vs_vsinfo_endr_vw
                               WHERE   vessel_no =
                                          NVL (a.ref_vessel_no, a.vessel_no))
                                ref_vcn_no
                      FROM   vs_td_berth_actual a
                     WHERE   vessel_no = (SELECT   vessel_no
                                            FROM   vs_vsinfo_endr_vw
                                           WHERE   calinv_vcn = i.calinv_vcn))
                   vs,
                   po_mh_agent ag
           WHERE       CV.conv_type = 'AGT'
                   AND vs.ref_vcn_no = CV.calinv_vcn
                   AND CV.agent_code = ag.party_cd
          UNION
          SELECT   vs.vcn_no, ag.agent_nm, ag.party_cd
            FROM   po_t_calinv_pcs cv1,
                   (SELECT   DISTINCT
                             (SELECT   calinv_vcn
                                FROM   vs_vsinfo_endr_vw
                               WHERE   vessel_no = a.vessel_no)
                                vcn_no,
                             (SELECT   calinv_vcn
                                FROM   vs_vsinfo_endr_vw
                               WHERE   vessel_no =
                                          NVL (a.ref_vessel_no, a.vessel_no))
                                ref_vcn_no
                      FROM   vs_td_berth_actual a
                     WHERE   vessel_no = (SELECT   vessel_no
                                            FROM   vs_vsinfo_endr_vw
                                           WHERE   calinv_vcn = i.calinv_vcn))
                   vs,
                   po_mh_agent ag
           WHERE       cv1.conv_date IS NULL
                   AND vs.ref_vcn_no = cv1.calinv_vcn
                   AND cv1.agent_code = ag.party_cd
                   AND cv1.approved_reject_by IS NOT NULL
           UNION
           SELECT   a.calinv_vcn, ag.agent_nm, ag.party_cd
            FROM   VS_TH_BILL_ASST a,
                   VS_Td_BILL_ASST c,
                   VS_TD_SERVICE_PLAN b,
                   po_mh_agent ag
           WHERE       a.CALINV_VCN = b.CALINV_VCN
                   AND a.BILL_ASST_NO = c.BILL_ASST_NO
                   AND c.SERV_REQ_ID = b.SERV_REQ_ID
                   --AND b.PRIORITY_VESSEL_NO IS NOT NULL
                   AND a.PARTY_CD = ag.party_cd
                   AND b.SERV_REQ_AMENDMENT_NO =
                         (SELECT   MAX (SERV_REQ_AMENDMENT_NO)
                            FROM   VS_TD_SERVICE_PLAN
                           WHERE   SERV_REQ_ID = b.SERV_REQ_ID)
                   AND a.CALINV_VCN = i.calinv_vcn)
      LOOP
         SELECT   COUNT ( * )
           INTO   l_cnt
           FROM   vs_th_bill_endr endr
          WHERE       endr.bill_endr_no LIKE '%PLE%'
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

