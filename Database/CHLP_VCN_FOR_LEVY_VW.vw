CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_VCN_FOR_LEVY_VW
(CALINV_VCN, VESSEL_NO, VESSEL_NAME, PARTY_CD, AGENT_NM, 
 CARGO_CD, CARGO_CD_DESC)
AS 
SELECT   m.calinv_vcn,
              p.vessel_no,
              n.vessel_name,
              o.party_cd,
              o.agent_nm,
              q.cargo_cd,
              q.cargo_cd_desc
       FROM   po_t_calinv_pcs m,
              vs_th_vespro_vessel_details n,
              po_mh_agent o,
              vs_t_vessel_number p,
              (SELECT   b.vcn, a.cargo_cd, c.cargo_cd_desc
                 FROM   po_td_ia_ea_conv_cargo a,
                        po_th_ia_ea b,
                        vs_m_cargomst c
                WHERE       a.ia_ea_no = b.ia_ea_no
                        AND a.ia_ea_amend_srl_no = b.ia_ea_amend_srl_no
                        AND a.cargo_cd = c.cargo_cd
               UNION
               SELECT   a.vcn, a.cargo_cd, b.cargo_cd_desc
                 FROM   po_t_load_list a, vs_m_cargomst b
                WHERE   a.cargo_cd = b.cargo_cd
               UNION
               SELECT   a.calinv_vcn vcn, b.cargo_cd, b.cargo_cd_desc
                 FROM   po_t_calinv_pcs a, po_m_spacial_cargo b
                WHERE   a.cargo_desc = b.cargo_cd_desc
                        AND a.calinv_amendment_number =
                              (SELECT   MAX (calinv_amendment_number)
                                 FROM   po_t_calinv_pcs
                                WHERE   calinv_vcn = a.calinv_vcn)) q
      WHERE       m.imo_number = n.imo_number
              AND o.party_cd = m.agent_code
              AND p.calinv_vcn = m.calinv_vcn
              AND q.vcn = m.calinv_vcn
              AND m.calinv_amendment_number =
                    chlp_table_last_amend_no_fn ('PO_T_CALINV_PCS',
                                                 'CALINV_VCN',
                                                 m.calinv_vcn,
                                                 'CALINV_AMENDMENT_NUMBER')
              --AND NVL (p.flg_sail_out, 'N') <> 'Y'
   ORDER BY   m.calinv_vcn
/



