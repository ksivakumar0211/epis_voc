CREATE OR REPLACE PROCEDURE "RPT_PO213_PROC" (
   p_recordset    OUT sys_refcursor,
   p_as_on_date       VARCHAR2 DEFAULT NULL
)
IS
BEGIN
   -- OPEN P_RECORDSET FOR
   --  select * from RPT_PO213_TEMP
   --  where to_Date(LOGSHEET_DATE,'dd-mm-rrrr') = to_Date(p_as_on_date,'dd-mm-rrrr') ;
   OPEN p_recordset FOR
        SELECT   sl,
                 logsheet_date,
                 berth,
                 dft,
                 vessel_no,
                 vessel_name,
                 grt_mt,
                 loa,
                 cas,
                 etd_sailed_dt,
                 vessel_status,
                 cargo,
                 norms,
                 qty,
                 ld,
                 hooks_i,
                 hooks_ii,
                 hooks_iii,
                 qty_handled_od,
                 qty_handled_ud,
                 qty-qty_handled_ud balance,
                 st_agent
          FROM   (SELECT   berth_order,
                           CASE
                              WHEN vessel_status = 'Vessels At Berth' THEN 1
                              ELSE 3
                           END
                              sl,
                           logsheet_date,
                           berth,
                           dft,
                           vessel_no,
                           vessel_name,
                           grt_mt,
                           loa,
                           cas,
                           etd_sailed_dt,
                           vessel_status,
                           cargo,
                           norms,
                           qty,
                           ld,
                           hooks_i,
                           hooks_ii,
                           hooks_iii,
                           qty_handled_od,
                           qty_handled_ud,
                           balance,
                           st_agent
                    FROM   (  SELECT   a.berth_order,
                                       b.actual_time_in logsheet_date,
                                       a.man_loc_cd berth,
                                       (SELECT   short_name
                                          FROM   po_m_tabdet_pcs
                                         WHERE   tabtype = 'BD'
                                                 AND remarks = a.man_loc_cd)
                                          AS dft,
                                       NVL (b.vessel_no, '') AS vessel_no,
                                       LAG (
                                          b.vessel_no,
                                          1
                                       )
                                          OVER (
                                             ORDER BY
                                                b.vessel_no, actual_time_in DESC
                                          )
                                          priv_vessel,
                                       LAG (
                                          b.actual_time_in,
                                          1
                                       )
                                          OVER (
                                             ORDER BY
                                                b.vessel_no, actual_time_in DESC
                                          )
                                          priv_vessel_dt,
                                       INITCAP(DECODE (b.vessel_name,
                                                       NULL, ' ',
                                                       b.vessel_name))
                                          vessel_name,
                                       b.grt_mt,
                                       NVL (TO_CHAR (CEIL (b.loa_meter)), ' ')
                                          loa,
                                       (SELECT   TO_CHAR (ac.actual_time_in,
                                                          'dd-mm-rrrr hh24:mi')
                                          FROM   vs_td_berth_actual ac
                                         WHERE   ac.vessel_no = b.vessel_no
                                                 AND ac.movement_type = 'I')
                                          AS cas,
                                       (SELECT   CASE
                                                    WHEN vw.sailed_dt BETWEEN TO_DATE (
                                                                                 p_as_on_date
                                                                                 || '06:00',
                                                                                 'dd/mm/rrrr hh24:mi'
                                                                              )
                                                                          AND  TO_DATE (
                                                                                  p_as_on_date
                                                                                  || '05:59',
                                                                                  'dd/mm/rrrr hh24:mi'
                                                                               )
                                                                               + 1
                                                    THEN
                                                       TO_CHAR (
                                                          vw.sailed_dt,
                                                          'dd-mm-rrrr hh24:mi'
                                                       )
                                                    ELSE
                                                       NULL
                                                 END
                                          FROM   vs_vsinfo_vw vw
                                         WHERE   vw.vessel_no = b.vessel_no)
                                          AS etd_sailed_dt,
                                       --'Vessels At Berth'  VESSEL_STATUS,
                                       CASE
                                          WHEN (SELECT   vw.sailed_dt
                                                  FROM   vs_vsinfo_vw vw
                                                 WHERE   vw.vessel_no =
                                                            b.vessel_no
                                                         AND sailed_dt BETWEEN TO_DATE (
                                                                                  p_as_on_date
                                                                                  || '06:00',
                                                                                  'dd/mm/rrrr hh24:mi'
                                                                               )
                                                                           AND  TO_DATE (
                                                                                   p_as_on_date
                                                                                   || '05:59',
                                                                                   'dd/mm/rrrr hh24:mi'
                                                                                )
                                                                                + 1) IS NULL
                                          THEN
                                             'Vessels At Berth'
                                          ELSE
                                             'Vessels Sailed'
                                       END
                                          vessel_status,
                                       INITCAP (b.cargo_desc) cargo,
                                       (SELECT   norms
                                          FROM   vs_m_cargomst
                                         WHERE   cargo_cd_desc = b.cargo_desc
                                                 AND del_flag = 'N')
                                          AS norms,
                                       b.qty qty,
                                       (SELECT   DECODE (ship_operation_type,
                                                         'Both',
                                                         'B',
                                                         'Export',
                                                         'L',
                                                         'Import',
                                                         'D')
                                          FROM   vs_vsinfo_vw
                                         WHERE   vessel_no = b.vessel_no)
                                          AS ld,
                                       (SELECT   COUNT (zz.hook_num)
                                          FROM   po_td_logsheet_car_tr zz
                                         WHERE   zz.log_sheet_no IN
                                                       (SELECT   mm.log_sheet_no
                                                          FROM   po_th_logsheet_tr mm
                                                         WHERE   mm.vcn =
                                                                    (SELECT   yy.calinv_vcn
                                                                       FROM   vs_vsinfo_vw yy
                                                                      WHERE   yy.vessel_no =
                                                                                 b.vessel_no)
                                                                 AND TO_DATE (
                                                                       mm.logsheet_date,
                                                                       'dd-mm-rrrr'
                                                                    ) =
                                                                       TO_DATE (
                                                                          p_as_on_date,
                                                                          'dd-mm-rrrr'
                                                                       )
                                                                 AND mm.shift =
                                                                       '1'))
                                          AS hooks_i,
                                       (SELECT   COUNT (zz.hook_num)
                                          FROM   po_td_logsheet_car_tr zz
                                         WHERE   zz.log_sheet_no IN
                                                       (SELECT   mm.log_sheet_no
                                                          FROM   po_th_logsheet_tr mm
                                                         WHERE   mm.vcn =
                                                                    (SELECT   yy.calinv_vcn
                                                                       FROM   vs_vsinfo_vw yy
                                                                      WHERE   yy.vessel_no =
                                                                                 b.vessel_no)
                                                                 AND TO_DATE (
                                                                       mm.logsheet_date,
                                                                       'dd-mm-rrrr'
                                                                    ) =
                                                                       TO_DATE (
                                                                          p_as_on_date,
                                                                          'dd-mm-rrrr'
                                                                       )
                                                                 AND mm.shift =
                                                                       '2'))
                                          AS hooks_ii,
                                       (SELECT   COUNT (zz.hook_num)
                                          FROM   po_td_logsheet_car_tr zz
                                         WHERE   zz.log_sheet_no IN
                                                       (SELECT   mm.log_sheet_no
                                                          FROM   po_th_logsheet_tr mm
                                                         WHERE   mm.vcn =
                                                                    (SELECT   yy.calinv_vcn
                                                                       FROM   vs_vsinfo_vw yy
                                                                      WHERE   yy.vessel_no =
                                                                                 b.vessel_no)
                                                                 AND TO_DATE (
                                                                       mm.logsheet_date,
                                                                       'dd-mm-rrrr'
                                                                    ) =
                                                                       TO_DATE (
                                                                          p_as_on_date,
                                                                          'dd-mm-rrrr'
                                                                       )
                                                                 AND mm.shift =
                                                                       '3'))
                                          AS hooks_iii,
                                       ROUND(NVL (
                                                (SELECT   SUM (zz.qty_mt)
                                                   FROM   vs_logsheet_cargo_vw zz,
                                                          vs_vsinfo_vw vw
                                                  WHERE   zz.vcn = vw.calinv_vcn
                                                         /* AND zz.location =
                                                                b.loc_cd_to*/
                                                          AND vw.vessel_no =
                                                                b.vessel_no
                                                          AND TO_DATE (
                                                                zz.logsheet_date,
                                                                'dd-mm-rrrr'
                                                             ) =
                                                                TO_DATE (
                                                                   p_as_on_date,
                                                                   'dd-mm-rrrr'
                                                                )),
                                                0
                                             ))
                                          AS qty_handled_od,
                                       /*  round(NVL (
                                            (SELECT   SUM (zz.qty_mt)
                                               FROM   po_td_logsheet_car_tr zz
                                              WHERE   zz.log_sheet_no IN
                                                            (SELECT   mm.log_sheet_no
                                                               FROM   po_th_logsheet_tr mm
                                                              WHERE   mm.vcn =
                                                                         (SELECT   yy.calinv_vcn
                                                                            FROM   vs_vsinfo_vw yy
                                                                           WHERE   yy.vessel_no =
                                                                                      b.vessel_no)
                                                                      AND TO_DATE (
                                                                            mm.logsheet_date,
                                                                            'dd-mm-rrrr'
                                                                         ) =
                                                                            TO_DATE (
                                                                               p_as_on_date,
                                                                               'dd-mm-rrrr'
                                                                            ))),
                                            0
                                         ))
                                            AS qty_handled_od, */
                                       ROUND(NVL (
                                                (SELECT   SUM (zz.qty_mt)
                                                   FROM   vs_logsheet_cargo_vw zz,
                                                          vs_vsinfo_vw vw
                                                  WHERE   zz.vcn = vw.calinv_vcn
                                                          /*AND zz.location =
                                                                b.loc_cd_to*/
                                                          AND vw.vessel_no =
                                                                b.vessel_no
                                                          AND TO_DATE (
                                                                zz.logsheet_date,
                                                                'dd-mm-rrrr'
                                                             ) <=
                                                                TO_DATE (
                                                                   p_as_on_date,
                                                                   'dd-mm-rrrr'
                                                                )),
                                                0
                                             ))
                                             +nvl((select SUM (cargo_tonnage) from vs_td_service_lighterage
where  to_date(OPERATION_DATE,'dd/mm/rrrr') <=
                                                                TO_DATE (
                                                                   p_as_on_date,
                                                                   'dd-mm-rrrr'
                                                                )
                                                                and VESSEL_NO=b.vessel_no
                                                                ),0)
                                          AS qty_handled_ud,
                                       /*
                                       round(NVL (
                                          (SELECT   SUM (zz.qty_mt)
                                             FROM   po_td_logsheet_car_tr zz
                                            WHERE   zz.log_sheet_no IN
                                                          (SELECT   mm.log_sheet_no
                                                             FROM   po_th_logsheet_tr mm
                                                            WHERE   mm.vcn =
                                                                       (SELECT   yy.calinv_vcn
                                                                          FROM   vs_vsinfo_vw yy
                                                                         WHERE   yy.vessel_no =
                                                                                    b.vessel_no)
                                                                    AND TO_DATE (
                                                                          mm.logsheet_date,
                                                                          'dd-mm-rrrr'
                                                                       ) <=
                                                                          TO_DATE (
                                                                             p_as_on_date,
                                                                             'dd-mm-rrrr'
                                                                          ))),
                                          0
                                       ))
                                          AS qty_handled_ud, */
--                                       ROUND(NVL (
--                                                b.qty
--                                                - (SELECT   SUM (zz.qty_mt)
--                                                     FROM   vs_logsheet_cargo_vw zz,
--                                                            vs_vsinfo_vw vw
--                                                    WHERE   zz.vcn =
--                                                               vw.calinv_vcn
--                                                            /*AND zz.location =
--                                                                  b.loc_cd_to*/
--                                                            AND vw.vessel_no =
--                                                                  b.vessel_no
--                                                            AND TO_DATE (
--                                                                  zz.logsheet_date,
--                                                                  'dd-mm-rrrr'
--                                                               ) <=
--                                                                  TO_DATE (
--                                                                     p_as_on_date,
--                                                                     'dd-mm-rrrr'
--                                                                  )),
--                                                0
--                                             ))
--                                          AS balance,
                                        0 balance,
                                       /*
                                       (SELECT   SUM (zz.qty_mt)
                                            FROM   po_td_logsheet_car_tr zz
                                           WHERE   zz.log_sheet_no IN
                                                         (SELECT   mm.log_sheet_no
                                                            FROM   po_th_logsheet_tr mm
                                                           WHERE   mm.vcn =
                                                                      (SELECT   yy.calinv_vcn
                                                                         FROM   vs_vsinfo_vw yy
                                                                        WHERE   yy.vessel_no =
                                                                                   b.vessel_no)
                                                                   AND TO_DATE (
                                                                         mm.logsheet_date,
                                                                         'dd-mm-rrrr'
                                                                      ) <=
                                                                         TO_DATE (
                                                                            p_as_on_date,
                                                                            'dd-mm-rrrr'
                                                                         ))),
                                       0
                                    )
                                       AS balance,*/
                                       (SELECT   INITCAP (poa.agent_nm) agent_nm
                                          FROM   po_mh_agent poa
                                         WHERE   poa.party_cd = b.party_cd)
                                          AS st_agent
                                FROM   (SELECT   *
                                          FROM   (  SELECT   a.vessel_no,
                                                             a.loc_cd_to,
                                                             b.vessel_name,
                                                             b.grt_mt,
                                                             b.loa_meter,
                                                             b.cargo_desc,
                                                             b.cargo_tonnage AS qty,
                                                             b.party_cd,
                                                             NVL (actual_time_in,
                                                                  actual_time_out)
                                                                actual_time_in,
                                                             LEAD(a.actual_time_out)
                                                                OVER (
                                                                   PARTITION BY a.vessel_no
                                                                   ORDER BY
                                                                      a.shifting_sl_no
                                                                )
                                                                actual_time_out,
                                                             b.sailed_dt
                                                      FROM   vs_td_berth_actual a,
                                                             vs_vsinfo_vw b
                                                     WHERE   a.vessel_no =
                                                                b.vessel_no
                                                             AND (b.anc_direct_berth_dt >=
                                                                     TO_DATE (
                                                                        '01-06-2013',
                                                                        'dd-mm-rrrr'
                                                                     )
                                                                  OR b.vessel_no IN
                                                                          ('13-14/0000',
                                                                           'ZB-13/0000'))
                                                  ORDER BY   a.shifting_sl_no) b
                                         WHERE   COALESCE (
                                                    b.actual_time_out,
                                                    TO_DATE (
                                                       p_as_on_date || '06:00',
                                                       'dd/mm/rrrr hh24:mi'
                                                    )
                                                 ) >=
                                                    TO_DATE (
                                                       p_as_on_date || '06:00',
                                                       'dd/mm/rrrr hh24:mi'
                                                    )
                                                 AND actual_time_in <
                                                       TO_DATE (
                                                          p_as_on_date || '05:59',
                                                          'dd/mm/rrrr hh24:mi'
                                                       )
                                                       + 1
                                                 AND NOT EXISTS
                                                       (SELECT   *
                                                          FROM   vs_vsinfo_vw
                                                         WHERE   vessel_no =
                                                                    b.vessel_no
                                                                 AND sailed_dt BETWEEN TO_DATE (
                                                                                          p_as_on_date
                                                                                          || '06:00',
                                                                                          'dd/mm/rrrr hh24:mi'
                                                                                       )
                                                                                   AND  TO_DATE (
                                                                                           p_as_on_date
                                                                                           || '05:59',
                                                                                           'dd/mm/rrrr hh24:mi'
                                                                                        )
                                                                                        + 1)
                                        UNION
                                        SELECT   b.vessel_no,
                                                 b.loc_cd_to,
                                                 b.vessel_name,
                                                 b.grt_mt,
                                                 b.loa_meter,
                                                 b.cargo_desc,
                                                 b.qty,
                                                 b.party_cd,
                                                 b.actual_time_in,
                                                 b.actual_time_out,
                                                 b.sailed_dt
                                          FROM   (  SELECT   RANK ()
                                                                OVER (
                                                                   PARTITION BY a.vessel_no
                                                                   ORDER BY
                                                                      a.shifting_sl_no
                                                                )
                                                                req_order,
                                                             a.vessel_no,
                                                             a.loc_cd_to,
                                                             b.vessel_name,
                                                             b.grt_mt,
                                                             b.loa_meter,
                                                             b.cargo_desc,
                                                             b.cargo_tonnage AS qty,
                                                             b.party_cd,
                                                             NVL (actual_time_in,
                                                                  actual_time_out)
                                                                actual_time_in,
                                                             LEAD(a.actual_time_out)
                                                                OVER (
                                                                   PARTITION BY a.vessel_no
                                                                   ORDER BY
                                                                      a.shifting_sl_no
                                                                )
                                                                actual_time_out,
                                                             b.sailed_dt
                                                      FROM   vs_td_berth_actual a,
                                                             vs_vsinfo_vw b
                                                     WHERE   a.vessel_no =
                                                                b.vessel_no
                                                             AND b.anc_direct_berth_dt >=
                                                                   TO_DATE (
                                                                      '01-06-2013',
                                                                      'dd-mm-rrrr'
                                                                   )
                                                             AND b.sailed_dt BETWEEN TO_DATE (
                                                                                        p_as_on_date
                                                                                        || '06:00',
                                                                                        'dd/mm/rrrr hh24:mi'
                                                                                     )
                                                                                 AND  TO_DATE (
                                                                                         p_as_on_date
                                                                                         || '05:59',
                                                                                         'dd/mm/rrrr hh24:mi'
                                                                                      )
                                                                                      + 1
                                                  ORDER BY   a.shifting_sl_no) b
                                         WHERE   b.req_order =
                                                    (SELECT   COUNT ( * ) - 1
                                                       FROM   vs_td_berth_actual
                                                      WHERE   vessel_no =
                                                                 b.vessel_no)) b,
                                       vs_mh_locmaster a
                               WHERE   a.location_cd = b.loc_cd_to(+)
                                       AND a.man_loc_cd IN
                                                (SELECT   remarks
                                                   FROM   po_m_tabdet_pcs
                                                  WHERE   tabtype = 'BD')
                                       AND a.berth_flag = 'Y'
                                       AND a.del_flag = 'N'
                            ORDER BY   b.vessel_no)
                   WHERE   CASE
                              WHEN SUBSTR (vessel_no, -4) = '0000'
                              THEN
                                 qty_handled_od
                              ELSE
                                 1
                           END > 0
                           AND CASE
                                 WHEN vessel_no = priv_vessel
                                      AND logsheet_date < priv_vessel_dt
                                 THEN
                                    0
                                 ELSE
                                    1
                              END > 0
                  UNION
                  SELECT   distinct 1 berth_order,
                           2 sl,
                           null logsheet_date,
                           'OR' berth,
                           ' ' dft,
                           a.vessel_no,
                           vw.vessel_name,
                           vw.grt_mt,
                           NVL (TO_CHAR (CEIL (vw.loa_meter)), ' ') loa,
                           ' ' cas,
                           ' ' sail_dt,
                           'Vessels At Anchorage' vessel_status,
                           INITCAP (vw.cargo_desc) cargo,
                           (SELECT   norms
                              FROM   vs_m_cargomst
                             WHERE   cargo_cd_desc = vw.cargo_desc
                                     AND del_flag = 'N')
                              AS norms,
                           vw.cargo_tonnage qty,
                           DECODE (vw.ship_operation_type,
                                   'Both',
                                   'B',
                                   'Export',
                                   'L',
                                   'Import',
                                   'D')
                              AS ld,
                           0 hooks_i,
                           0 hooks_ii,
                           0 hooks_iii,
                           (SELECT   SUM (lg.cargo_tonnage)
                              FROM   vs_td_service_lighterage lg
                             WHERE   lg.operation_date BETWEEN TO_DATE (
                                                                  p_as_on_date
                                                                  || '06:00',
                                                                  'dd/mm/rrrr hh24:mi'
                                                               )
                                                           AND  TO_DATE (
                                                                   p_as_on_date
                                                                   || '05:59',
                                                                   'dd/mm/rrrr hh24:mi'
                                                                )
                                                                + 1
                                     AND lg.vessel_no = vw.vessel_no  and DEL_FLAG='N')
                              AS qty_handled_od,
                           (SELECT   SUM (lg.cargo_tonnage)
                              FROM   vs_td_service_lighterage lg
                             WHERE   TO_DATE (lg.operation_date, 'dd-mm-rrrr') <=
                                        TO_DATE (p_as_on_date, 'dd-mm-rrrr')
                                     AND lg.vessel_no = vw.vessel_no  and DEL_FLAG='N')
                              qty_handled_ud,
                           vw.cargo_tonnage
                           - (SELECT   SUM (lg.cargo_tonnage)
                                FROM   vs_td_service_lighterage lg
                               WHERE   TO_DATE (lg.operation_date,
                                                'dd-mm-rrrr') <=
                                          TO_DATE (p_as_on_date, 'dd-mm-rrrr')
                                       AND lg.vessel_no = vw.vessel_no  and DEL_FLAG='N')
                              balance,
                           INITCAP (vw.agent_name) agent_name
                    FROM   vs_th_service_lighterage a,
                           vs_td_service_lighterage b,
                           vs_vsinfo_vw vw
                   WHERE   a.vessel_no = b.vessel_no
                           AND a.vessel_no = vw.vessel_no
                           and b.del_flag = 'N'
                           AND b.operation_date BETWEEN TO_DATE (
                                                           p_as_on_date
                                                           || '06:00',
                                                           'dd/mm/rrrr hh24:mi'
                                                        )
                                                    AND  TO_DATE (
                                                            p_as_on_date
                                                            || '05:59',
                                                            'dd/mm/rrrr hh24:mi'
                                                         )
                                                         + 1)
      ORDER BY   sl, berth_order;
END; 
/

