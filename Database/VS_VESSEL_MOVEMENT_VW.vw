CREATE OR REPLACE FORCE VIEW EPISVOC.VS_VESSEL_MOVEMENT_VW
(VESSEL_NO, VESSEL_NAME, PURPOSE, CARG_DESC, CARGO_TONNAGE, 
 PREV_PORT, NEXT_PORT, BERTH, BERTH_DT, VACAT_DT, 
 SAIL_DT, PRE_DET_HOURS, PRE_DET_MINU, ANC_DT, PILOT_BOARD_DT)
AS 
(SELECT a.vessel_no, a.vessel_name,
           (SELECT DECODE (clv.ship_operation_type, 'L', 'I')
              FROM po_t_calinv_pcs clv
             WHERE clv.calinv_vcn = a.calinv_vcn
               AND clv.calinv_amendment_number = 0) AS purpose,
           NVL ((SELECT cag.cargo_cd_desc
                   FROM vs_m_cargomst cag
                  WHERE cag.pcs_cargo_cd = a.cargo_desc),
                a.cargo_desc
               ) AS carg_desc,
           a.cargo_tonnage, (SELECT pt.port_nm
                               FROM vs_m_port pt
                              WHERE pt.port_cd = a.last_port) AS prev_port,
           (SELECT pt.port_nm
              FROM vs_th_berman_voyage_pcs ber, vs_m_port pt
             WHERE ber.next_port_of_call = pt.port_cd
               AND ber.berman_vcn = a.calinv_vcn) AS next_port,
           (SELECT loc.man_loc_cd
              FROM vs_td_berth_actual ba, vs_mh_locmaster loc
             WHERE loc.location_cd = ba.loc_cd_to
               AND ba.vessel_no = a.vessel_no
               AND ba.shifting_sl_no = 1) AS berth,
           
/*(Select decode(NVL(iw.DIRECT_BERTH_FLAG,'N'),'Y','Direct Berthing', 'N', a.ANCHORAGE_DT)
from VS_T_IW_PILOTAGE_CERTF iw where iw.VESSEL_NO = a.VESSEL_NO
and (iw.VESSEL_NO, iw.IW_PILOTAGE_CERTF_DT) in
(Select cf.VESSEL_NO, max(cf.IW_PILOTAGE_CERTF_DT) from VS_T_IW_PILOTAGE_CERTF cf group by cf.VESSEL_NO) )
as ANCHORAGE_DT,*/
--and iw.VESSEL_ALONG_BERTH_DT is not null)  as ANCHORAGE_DT,
           (SELECT ba.actual_time_in
              FROM vs_td_berth_actual ba
             WHERE ba.vessel_no = a.vessel_no
               AND ba.shifting_sl_no = 1) AS berth_dt,
           (SELECT ba.actual_time_out
              FROM vs_td_berth_actual ba
             WHERE ba.vessel_no = a.vessel_no
               AND ba.shifting_sl_no IN (SELECT MAX (b.shifting_sl_no)
                                           FROM vs_td_berth_actual b
                                          WHERE b.vessel_no = a.vessel_no))
                                                                  AS vacat_dt,
           (SELECT sa.sailed_date
              FROM vs_t_sail_out sa
             WHERE sa.vessel_no = a.vessel_no) AS sail_dt,
           ROUND (  (  (SELECT ba.actual_time_in
                          FROM vs_td_berth_actual ba
                         WHERE ba.vessel_no = a.vessel_no
                           AND ba.shifting_sl_no = 1)
                     - a.anchorage_dt
                    )
                  * 24,
                  0
                 ) AS pre_det_hours,
             MOD (  (  (SELECT ba.actual_time_in
                          FROM vs_td_berth_actual ba
                         WHERE ba.vessel_no = a.vessel_no
                           AND ba.shifting_sl_no = 1)
                     - a.anchorage_dt
                    )
                  * 24,
                  1
                 )
           * 60 AS pre_det_minu,
           a.anchorage_dt AS anc_dt,
           (SELECT ba.pilot_board_dt
              FROM vs_t_iw_pilotage_certf ba
             WHERE ba.vessel_no = a.vessel_no
               AND ba.certf_type_flag = 'N'
               AND (ba.vessel_no, ba.iw_pilotage_certf_no) IN (
                      SELECT   cf.vessel_no, MIN (cf.iw_pilotage_certf_no)
                          FROM vs_t_iw_pilotage_certf cf
                         WHERE cf.vessel_no = a.vessel_no
                           AND cf.certf_type_flag = 'N'
                      GROUP BY cf.vessel_no)) AS pilot_board_dt
      FROM vs_vsinfo_rptvw a)
/



