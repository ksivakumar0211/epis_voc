CREATE OR REPLACE FORCE VIEW EPISVOC.VS_VSINFO_VW
(VESSEL_NO, MAX_CALINV_AMD_NUMBER, CALINV_VCN, MT_MV, VESSEL_NAME, 
 VESSEL_TYPE, PARTY_CD, IMO_NUMBER, STATUS_FOREIGN_COASTAL, LAST_PORT, 
 GRT_MT, NRT_MT, DWT_MT, LOA_METER, EXPECTED_ARRIVAL_DATE, 
 EXPECTED_DEPARTURE_DATE, CARGO_DESC, CARGO_TONNAGE, BEAM_METER, CALL_SIGN, 
 VESSEL_TYPENM, REDUCED_GRT_MT, NEXT_PORT_CALL, BALLAST_CARGO_BC, ANCHORAGE_DT, 
 VOYAGE_NUMBER, SV_AGENT, DRAFT_FWD, DRAFT_AFT, BERTHING_DATE, 
 BERTHING_BERTH_CODE, CAPT, ASSESSED, REALISED, IW_PLT_BOARD_DT, 
 IW_PLT_BERTH_DT, ZONE_ID, ASSESSMENT_DT, SAILED_DT, AGENT_NAME, 
 REG_DT, COUNTRY_CODE, COUNTRY_NAME, LINE_CODE, LINE_AGENT_NM, 
 SHIP_OPERATION_TYPE, ANC_DIRECT_BERTH_DT, DIRECT_BERTH, PRELIM_ASST_DT, PRIORITY)
AS 
SELECT vessel_no, max_calinv_amd_number, calinv_vcn, mt_mv, vessel_name,
          vessel_type, party_cd, imo_number, status_foreign_coastal,
          last_port, grt_mt, nrt_mt, dwt_mt, loa_meter, expected_arrival_date,
          expected_departure_date, cargo_desc, cargo_tonnage, beam_meter,
          call_sign, vessel_typenm, reduced_grt_mt, next_port_call,
          ballast_cargo_bc, anchorage_dt,
          voyage_number, sv_agent, draft_fwd, draft_aft, berthing_date, berthing_berth_code, capt,
          assessed, realised, iw_plt_board_dt, iw_plt_berth_dt, zone_id,
          assessment_dt, sailed_dt, agent_name, reg_dt, country_code,
          country_name, line_code, line_agent_nm, ship_operation_type,
          CASE
             WHEN anchorage_dt IS NULL
                THEN berthing_date
             ELSE anchorage_dt
          END anc_direct_berth_dt, DIRECT_BERTH, prelim_asst_dt,Priority
     FROM (SELECT c.vessel_no,
                  e.calinv_amendment_number AS max_calinv_amd_number,
                  e.calinv_vcn, a.mt_mv, a.vessel_name, e.vessel_type,
                  e.agent_code AS party_cd, a.imo_number,
                  e.status_foreign_coastal, e.last_port, a.grt_mt, a.nrt_mt,
                  a.dwt_mt, a.loa_meter, e.expected_arrival_date,
                  e.expected_departure_date,                  
                  --e.cargo_desc,
                  DECODE ((SELECT car.cargo_cd_desc
                             FROM vs_m_cargomst car
                            WHERE car.pcs_cargo_cd = e.cargo_desc),
                          NULL, e.cargo_desc,
                          (SELECT car.cargo_cd_desc
                             FROM vs_m_cargomst car
                            WHERE car.pcs_cargo_cd = e.cargo_desc)
                         ) AS cargo_desc,
                  e.cargo_tonnage, a.beam_meter, e.call_sign,
                  (SELECT vsl_type_name
                     FROM vs_m_vesseltype
                    WHERE vsl_type_cd = vessel_type) AS vessel_typenm,
                  a.reduced_grt_mt,
                  (SELECT h.next_port_of_call
                     FROM vs_th_berman_voyage_pcs h
                    WHERE h.berman_vcn = e.calinv_vcn
                      AND status_flag = 'A') AS next_port_call,
                  e.ballast_cargo_bc,
                  (SELECT ar.anchorage_dt
                     FROM vs_t_vessel_arrival ar
                    WHERE ar.vessel_no = c.vessel_no) AS anchorage_dt,
                  c.voyage_number,
                  (SELECT ag.agent_nm
                     FROM po_mh_agent ag
                    WHERE ag.party_cd = a.agency_code) AS sv_agent,
                  (SELECT g.draft_fwd_meter
                     FROM vs_th_berman_voyage_pcs g
                    WHERE g.berman_vcn = e.calinv_vcn) AS draft_fwd,
                  (SELECT h.draft_aft_meter
                     FROM vs_th_berman_voyage_pcs h
                    WHERE h.berman_vcn = e.calinv_vcn) AS draft_aft,
                  (SELECT ba.actual_time_in
                     FROM vs_td_berth_actual ba
                    WHERE ba.vessel_no = c.vessel_no
                      AND ba.movement_type = 'I') AS berthing_date,
                  (Select loc.MAN_LOC_CD 
                     FROM vs_td_berth_actual ba, VS_MH_LOCMASTER loc
                     where ba.LOC_CD_TO = loc.LOCATION_CD
                     and  ba.vessel_no = c.vessel_no
                      AND ba.movement_type = 'I') AS berthing_berth_code,
                      
                  (SELECT ber.name_of_master
                     FROM vs_th_berman_voyage_pcs ber
                    WHERE ber.berman_vcn = e.calinv_vcn) AS capt,
                  (SELECT DECODE (MIN (basst.bill_asst_no),
                                  NULL, 'No',
                                  'Yes'
                                 )
                     FROM vs_th_bill_asst basst
                    WHERE basst.vessel_no = c.vessel_no) AS assessed,
                  (SELECT DECODE (inv.payment_realised_flag, 
                                  NULL, 'No',
                                  'Yes'
                                 )
                     FROM gn_th_invoice inv
                    WHERE inv.transaction_no =
                                   (SELECT MIN (ainv.transaction_no)
                                      FROM gn_th_invoice ainv
                                     WHERE ainv.ref_assessment_no LIKE '%VSL'
                      AND ainv.vessel_no = c.vessel_no
                      and ainv.payment_realised_flag = 'Y')) AS realised,
                  (SELECT pcf.pilot_board_dt
                     FROM vs_t_iw_pilotage_certf pcf
                    WHERE pcf.vessel_no = c.vessel_no
                      AND (pcf.vessel_no, pcf.iw_pilotage_certf_no) IN (
                             SELECT   iw.vessel_no,
                                      MAX (iw.iw_pilotage_certf_no)
                                 FROM vs_t_iw_pilotage_certf iw
                             GROUP BY iw.vessel_no)) AS iw_plt_board_dt,
                  (SELECT pcf.vessel_along_berth_dt
                     FROM vs_t_iw_pilotage_certf pcf
                    WHERE pcf.vessel_no = c.vessel_no
                      AND (pcf.vessel_no, pcf.iw_pilotage_certf_no) IN (
                             SELECT   iw.vessel_no,
                                      MAX (iw.iw_pilotage_certf_no)
                                 FROM vs_t_iw_pilotage_certf iw
                             GROUP BY iw.vessel_no)) AS iw_plt_berth_dt,
                  e.zone_id,
                  (SELECT TO_CHAR (MIN (basst.bill_asst_dt),
                                   'dd-mm-rrrr'
                                  )
                     FROM vs_th_bill_asst basst
                    WHERE basst.vessel_no = c.vessel_no) AS assessment_dt,
                  (SELECT sout.sailed_date
                     FROM vs_t_sail_out sout
                    WHERE sout.vessel_no = c.vessel_no) AS sailed_dt,
                  (SELECT ag.agent_nm
                     FROM po_mh_agent ag
                    WHERE ag.party_cd = e.agent_code) AS agent_name,
                  e.created_on AS reg_dt,
                  a.nationality_of_the_vessel AS country_code,
                  (SELECT con.country_name
                     FROM vs_m_country con
                    WHERE con.country_cd =
                                  a.nationality_of_the_vessel)
                                                              AS country_name,
                  e.line_mlo_code AS line_code,
                  (SELECT ag.agent_nm
                     FROM po_mh_agent ag
                    WHERE ag.party_cd = e.line_mlo_code) AS line_agent_nm,
                  DECODE (e.ship_operation_type,
                          'L', 'Export',
                          'U', 'Import',
                          'LU', 'Both'
                         ) AS ship_operation_type,
                  (Select decode(iw.DIRECT_BERTH_FLAG,'Y','Yes',' ') from VS_T_IW_PILOTAGE_CERTF iw where iw.calinv_vcn = c.calinv_vcn and iw.DIRECT_BERTH_FLAG='Y') as DIRECT_BERTH,
                  (SELECT MIN (basst.bill_asst_dt) 
                     FROM vs_th_bill_asst basst
                    WHERE basst.vessel_no = c.vessel_no) AS prelim_asst_dt,
                    decode(nvl(e.BERTHING,'N'),'N',' ','Priority Berthing') Priority      
             FROM vs_th_vespro_vessel_details a,
                  vs_t_vessel_number c,
                  po_t_calinv_pcs e
            WHERE e.calinv_vcn = c.calinv_vcn
              AND e.imo_number = a.imo_number
              AND (e.calinv_vcn, e.calinv_amendment_number) IN (
                          SELECT   g.calinv_vcn,
                                   MAX (g.calinv_amendment_number)
                              FROM po_t_calinv_pcs g
                          GROUP BY g.calinv_vcn)
--        AND NVL (C.FLG_SAIL_OUT, 'N') != 'Y'
          )
/



