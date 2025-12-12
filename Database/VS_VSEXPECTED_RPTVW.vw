CREATE OR REPLACE FORCE VIEW EPISVOC.VS_VSEXPECTED_RPTVW
(EXPECTED_ARRIVAL_DATE, VESSEL_NM, GRT_MT, LOA_METER, IMP_EXP, 
 CARGO, AGENT_NM, SV_AGENT, ASST, ASST_DT, 
 REMARKS, ARRIVAL_DRAFT_FWD, ARRIVAL_DRAFT_AFT, SAILING_DRAFT_FWD, SAILING_DRAFT_AFT, 
 VESSEL_NO)
AS 
SELECT   vsi.expected_arrival_date,
            TO_CHAR (   SUBSTR (vsi.vessel_no, 7, 4)
                     || '/'
                     || vsi.mt_mv
                     || ' '
                     || initcap(vsi.vessel_name)
                    ) AS vessel_nm,
            vsi.grt_mt, vsi.loa_meter,
--car.IMP_EXP, to_char(car.CARGO_DESC||'/'||car.TOT_CAR_TONN) as CARGO,
                                      vsi.ship_operation_type,
            TO_CHAR (INITCAP (vsi.cargo_desc) || '/' || vsi.cargo_tonnage
                    ) AS cargo,
            INITCAP (vsi.agent_name) AS agent_name,
            INITCAP (vsi.sv_agent) AS sv_agent,
            DECODE (vsi.assessment_dt, NULL, 'No', 'Yes') AS asst,
            vsi.assessment_dt AS asst_dt, 
            vsi.PRIORITY AS remarks, draft_fwd_meter,
            draft_aft_meter, free_board_fw, free_board_aft, vsi.vessel_no
       --from VS_CALINV_CAR_RPTVW car, VS_VSINFO_RPTVW vsi, VS_TH_BERMAN_VOYAGE_PCS  ber
   FROM     vs_vsinfo_vw vsi, vs_th_berman_voyage_pcs ber
      WHERE ber.berman_vcn = vsi.calinv_vcn
        AND vsi.anc_direct_berth_dt IS NULL
        AND vsi.vessel_no NOT IN (SELECT vn.vessel_no
                                    FROM vs_t_vessel_number vn
                                   WHERE NVL (vn.cancel_flag, 'N') = 'Y')
        AND TO_DATE (vsi.expected_arrival_date, 'dd-mm-rrrr') >=
                                          TO_DATE ('01-06-2013', 'dd-mm-rrrr')
        AND NVL (vsi.zone_id, 'ZONE/1') = 'ZONE/1'
   ORDER BY TO_DATE (vsi.expected_arrival_date, 'dd-mm-rrrr')
/



