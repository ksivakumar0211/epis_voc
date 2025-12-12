CREATE OR REPLACE FORCE VIEW EPISVOC.VS_VSINFO_ENDR_VW
(VESSEL_NO, MAX_CALINV_AMD_NUMBER, CALINV_VCN, MT_MV, VESSEL_NAME, 
 VESSEL_TYPE, PARTY_CD, IMO_NUMBER, STATUS_FOREIGN_COASTAL, LAST_PORT, 
 GRT_MT, NRT_MT, DWT_MT, LOA_METER, EXPECTED_ARRIVAL_DATE, 
 EXPECTED_DEPARTURE_DATE, CARGO_DESC, CARGO_TONNAGE, BEAM_METER, VESSEL_TYPENM, 
 EXPECTED_DRAFT, REDUCED_GRT_MT, ANCHORAGE_DATE, EXCHANGE_RT, CANCEL_FLAG, 
 BALLAST_CARGO_BC, DRAFT_FWD, DRAFT_AFT, ZONE_ID)
AS 
SELECT   a."VESSEL_NO",
            a."CALINV_AMENDMENT_NUMBER",
            a."CALINV_VCN",
            a."MT_MV",
            a."VESSEL_NAME",
            a."VESSEL_TYPE",
            a."AGENT_CODE",
            a."IMO_NUMBER",
            a."STATUS_FOREIGN_COASTAL",
            a."LAST_PORT",
            a."GRT_MT",
            a."NRT_MT",
            a."DWT_MT",
            a."LOA_METER",
            a."EXPECTED_ARRIVAL_DATE",
            a."EXPECTED_DEPARTURE_DATE",
            a."CARGO_DESC",
            a."CARGO_TONNAGE",
            a."BEAM_METER",
            a."VESSEL_TYPENM",
            a."EXPECTED_DRAFT",
            a."REDUCED_GRT_MT",
            a."ANCHORAGE_DATE",
            (SELECT   exc.exchange_rate
               FROM   vs_t_usd_exchange_rate exc
              WHERE   TO_DATE (exc.exchange_date, 'DD-MM-YYYY') =
                         TO_DATE (a.anchorage_date, 'DD-MM-YYYY'))
               AS exchange_rt,
            a."CANCEL_FLAG",
            a."BALLAST_CARGO_BC",
            a."DRAFT_FWD",
            a."DRAFT_AFT",
            a.ZONE_ID
     FROM   (SELECT   c.vessel_no,
                      e.calinv_amendment_number,
                      e.calinv_vcn,
                      a.mt_mv,
                      a.vessel_name,
                      e.vessel_type,
                      e.agent_code,
                      a.imo_number,
                      e.status_foreign_coastal,
                      e.last_port,
                      a.grt_mt,
                      a.nrt_mt,
                      a.dwt_mt,
                      a.loa_meter,
                      e.expected_arrival_date,
                      e.expected_departure_date,
                      e.cargo_desc,
                      e.cargo_tonnage,
                      a.beam_meter,
                      e.ballast_cargo_bc,
                      (SELECT   vsl_type_name
                         FROM   vs_m_vesseltype
                        WHERE   vsl_type_cd = vessel_type)
                         AS vessel_typenm,
                      e.expected_draft,
                      a.reduced_grt_mt,
                      (SELECT   anc.anchorage_dt
                         FROM   vs_t_vessel_arrival anc
                        WHERE   anc.vessel_no = c.vessel_no)
                         AS anchorage_date,
                      NVL (c.cancel_flag, 'N') cancel_flag,
                      (SELECT   g.draft_fwd_meter
                         FROM   vs_th_berman_voyage_pcs g
                        WHERE   g.berman_vcn = e.calinv_vcn)
                         AS draft_fwd,
                      (SELECT   h.draft_aft_meter
                         FROM   vs_th_berman_voyage_pcs h
                        WHERE   h.berman_vcn = e.calinv_vcn)
                         AS draft_aft,
                         e.zone_id
               FROM   vs_th_vespro_vessel_details a,
                      vs_t_vessel_number c,
                      po_t_calinv_pcs e
              WHERE   e.calinv_vcn = c.calinv_vcn
                      AND e.imo_number = a.imo_number
                      AND (e.calinv_vcn, e.calinv_amendment_number) IN
                               (  SELECT   g.calinv_vcn,
                                           MAX (g.calinv_amendment_number)
                                    FROM   po_t_calinv_pcs g
                                GROUP BY   g.calinv_vcn)) a
/



