CREATE OR REPLACE FORCE VIEW EPISVOC.VS_VSWAITING_VW
(VESSEL_NO, VESSEL_NM, GRT_MT, LOA_METER, ANCHORAGE_DT, 
 IMP_EXP, EXPECTED_DRAFT, CARGO, AGENT_NM, SV_AGENT, 
 ASST, ASST_DT, REMARKS)
AS 
SELECT   vsi.vessel_no,
            TO_CHAR (vsi.mt_mv || ' ' || vsi.vessel_name) AS vessel_nm,
            vsi.grt_mt,
            vsi.loa_meter,
            vsi.anchorage_dt,
            vsi.ship_operation_type AS imp_exp,
            CASE
               WHEN draft_fwd >= draft_aft THEN draft_fwd
               ELSE draft_aft
            END
               expected_draft,
            TO_CHAR(NVL ( (SELECT   cag.cargo_cd_desc
                             FROM   vs_m_cargomst cag
                            WHERE   cag.pcs_cargo_cd = vsi.cargo_desc),
                         vsi.cargo_desc)
                    || '/'
                    || vsi.cargo_tonnage)
               AS cargo,
            vsi.agent_name AS agent_nm,
            vsi.sv_agent AS sv_agent,
            DECODE (vsi.assessment_dt, NULL, 'No', 'Yes') AS asst,
            vsi.assessment_dt AS asst_dt,
            '' AS remarks
     FROM   vs_vsinfo_vw vsi, vs_t_vessel_number nu
     where vsi.vessel_no = nu.vessel_no
     and   nvl(nu.CANCEL_FLAG,'N') != 'Y'                             
    and   vsi.anchorage_dt IS NOT NULL
            AND vsi.vessel_no NOT IN (SELECT   ba.vessel_no
                                        FROM   vs_th_berth_actual ba)
            AND vsi.anchorage_dt >= TO_DATE ('31-05-2013', 'dd-mm-rrrr')
            AND NVL (vsi.zone_id, 'ZONE/1') = 'ZONE/1'
   UNION
   SELECT   vsi.vessel_no,
            TO_CHAR (vsi.mt_mv || ' ' || vsi.vessel_name) AS vessel_nm,
            vsi.grt_mt,
            vsi.loa_meter,
            vsi.anchorage_dt,
            vsi.ship_operation_type AS imp_exp,
            CASE
               WHEN draft_fwd >= draft_aft THEN draft_fwd
               ELSE draft_aft
            END
               expected_draft,
            TO_CHAR(NVL ( (SELECT   cag.cargo_cd_desc
                             FROM   vs_m_cargomst cag
                            WHERE   cag.pcs_cargo_cd = vsi.cargo_desc),
                         vsi.cargo_desc)
                    || '/'
                    || vsi.cargo_tonnage)
               AS cargo,
            vsi.agent_name AS agent_nm,
            vsi.sv_agent AS sv_agent,
            DECODE (vsi.assessment_dt, NULL, 'No', 'Yes') AS asst,
            vsi.assessment_dt AS asst_dt,
            '' AS remarks
     FROM   vs_vsinfo_vw vsi, vs_t_vessel_number nu
     where vsi.vessel_no = nu.vessel_no
    and   nvl(nu.CANCEL_FLAG,'N') != 'Y'     
     and   vsi.anchorage_dt IS NOT NULL
            and vs_vessel_at_anch_fn (vsi.vessel_no) = 'Y'
            AND vsi.anchorage_dt >= TO_DATE ('31-05-2013', 'dd-mm-rrrr')
            AND NVL (vsi.zone_id, 'ZONE/1') = 'ZONE/1'
   ORDER BY   anchorage_dt
/



