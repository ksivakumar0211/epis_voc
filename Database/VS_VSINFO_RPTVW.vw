CREATE OR REPLACE FORCE VIEW EPISVOC.VS_VSINFO_RPTVW
(VESSEL_NO, CALINV_VCN, MT_MV, VESSEL_NAME, VESSEL_TYPE, 
 PARTY_CD, AGENT_NM, IMO_NUMBER, STATUS_FOREIGN_COASTAL, LAST_PORT, 
 GRT_MT, NRT_MT, DWT_MT, LOA_METER, BEAM_METER, 
 EXPECTED_ARRIVAL_DATE, EXPECTED_DEPARTURE_DATE, CARGO_DESC, CARGO_TONNAGE, ANCHORAGE_DT, 
 EXPECTED_DRAFT, BERTH_DT, ZONE_ID, ASST_DT, SAILED_DT)
AS 
SELECT vessel_no, calinv_vcn, mt_mv, vessel_name, vessel_type, party_cd,
          agent_nm, imo_number, status_foreign_coastal, last_port, grt_mt,
          nrt_mt, dwt_mt, loa_meter, beam_meter, expected_arrival_date,
          expected_departure_date, cargo_desc, cargo_tonnage, anchorage_date,
          expected_draft, berth_dt, zone_id, asst_dt,
          CASE
             WHEN cancel_dt IS NOT NULL
                THEN cancel_dt
             ELSE sailed_dt
          END sailed_dt
     FROM (SELECT DISTINCT a.vessel_no, a.calinv_vcn, a.mt_mv, a.vessel_name,
                           a.vessel_type, a.party_cd,
                           (SELECT c.agent_nm
                              FROM po_mh_agent c
                             WHERE c.party_cd = a.party_cd) AS agent_nm,
                           a.imo_number, a.status_foreign_coastal,
                           a.last_port, a.grt_mt, a.nrt_mt, a.dwt_mt,
                           a.loa_meter, a.beam_meter, a.expected_arrival_date,
                           a.expected_departure_date, a.cargo_desc,
                           a.cargo_tonnage, a.anchorage_date,
                           a.expected_draft,
                           (SELECT ba.actual_time_in
                              FROM vs_td_berth_actual ba
                             WHERE ba.vessel_no = a.vessel_no
                               AND ba.shifting_sl_no = 1) AS berth_dt,
                           a.zone_id,
                           (SELECT MIN
                                      (TO_DATE (asst.bill_asst_dt,
                                                'dd-mm-rrrr'
                                               )
                                      )
                              FROM vs_th_bill_asst asst
                             WHERE asst.vessel_no = a.vessel_no) AS asst_dt,
                           (SELECT sout.sailed_date
                              FROM vs_t_sail_out sout
                             WHERE sout.vessel_no = a.vessel_no) AS sailed_dt,
                           (SELECT cncl.cancel_dt
                              FROM vs_t_vessel_number cncl
                             WHERE cncl.vessel_no = a.vessel_no) AS cancel_dt
                      FROM vs_vsinfo_endr_vw a)
/



