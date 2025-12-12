CREATE OR REPLACE FORCE VIEW EPISVOC.VS_VOYAGE_CANCEL_VW
(VESSEL_NO, CALINV_VCN, VESSEL_NAME, PARTY_CD, AGENT_NAME, 
 VOYAGE_NUMBER, IMO_NUMBER, VESSEL_TYPE, VSL_TYPE_NM, STATUS_FOREIGN_COASTAL, 
 DEPARTURE_PORT, DEPT_PORT_NM, LAST_PORT, LAST_PORT_NM, EXPECTED_DRAFT, 
 PURPOSE_OF_VISIT, EXPECTED_ARRIVAL_DATE, EXPECTED_DEPARTURE_DATE, CALL_SIGN, TOT_NUM_20_FT_IMPORT, 
 TOT_NUM_20_FT_EXPORT, TOT_NUM_40_FT_IMPORT, TOT_NUM_40_FT_EXPORT, TOT_CONTAINER_TONNAGE, CARGO_DESC, 
 CARGO_TONNAGE, SHIP_OPERATION_TYPE, BERTHING, BERTH_TYPE, VOYAGE_TYPE, 
 DECK_CARGO_TONNAGE, BALLAST_CARGO_BC, ETA, CANCEL_DT, ZONE_ID)
AS 
SELECT   a.vessel_no,
              b.calinv_vcn,
              a.vessel_name,
              a.party_cd,
              (SELECT   ag.agent_nm
                 FROM   po_mh_agent ag
                WHERE   ag.party_cd = a.party_cd)
                 AS agent_name,
              b.voyage_number,
              a.imo_number,
              a.vessel_type,
              (SELECT   vt.vsl_type_name
                 FROM   vs_m_vesseltype vt
                WHERE   vt.vsl_type_cd = a.vessel_type)
                 AS vsl_type_nm,
              a.status_foreign_coastal,
              b.departure_port,
              (SELECT   pt.port_nm
                 FROM   vs_m_port pt
                WHERE   pt.port_cd = b.departure_port)
                 AS dept_port_nm,
              b.last_port,
              (SELECT   po.port_nm
                 FROM   vs_m_port po
                WHERE   po.port_cd = b.last_port)
                 AS last_port_nm,
              b.expected_draft,
              b.purpose_of_visit,
              b.expected_arrival_date,
              b.expected_departure_date,
              b.call_sign,
              b.tot_num_20_ft_import,
              b.tot_num_20_ft_export,
              b.tot_num_40_ft_import,
              b.tot_num_40_ft_export,
              b.tot_container_tonnage,
              b.cargo_desc,
              b.cargo_tonnage,
              b.ship_operation_type,
              b.berthing,
              b.berth_type,
              b.voyage_type,
              b.deck_cargo_tonnage,
              b.ballast_cargo_bc,
              a.expected_arrival_date,
              (SELECT   TO_CHAR (vn.cancel_dt, 'dd-mm-rrrr')
                 FROM   vs_t_vessel_number vn
                WHERE   vn.vessel_no = a.vessel_no)
                 AS cancel_dt,
                 b.zone_id
       FROM   vs_vsinfo_vw a, po_t_calinv_pcs b
      WHERE   a.calinv_vcn = b.calinv_vcn
              AND (b.calinv_vcn, b.calinv_amendment_number) IN
                       (  SELECT   d.calinv_vcn, MAX (d.calinv_amendment_number)
                            FROM   po_t_calinv_pcs d
                        GROUP BY   d.calinv_vcn)
              AND a.vessel_no NOT IN (SELECT   e.vessel_no
                                        FROM   vs_th_berth_actual e)
              AND a.vessel_no NOT IN (SELECT   f.vessel_no
                                        FROM   vs_t_vessel_arrival f)
   ORDER BY   a.vessel_no DESC
/



