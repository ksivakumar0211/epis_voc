CREATE OR REPLACE PROCEDURE "RPT_PO054_PROC_1" (
   p_recordset       OUT   sys_refcursor,
   p_to_date               VARCHAR2 DEFAULT NULL,
   p_sub_report_id         VARCHAR2
)
IS
BEGIN
   IF p_sub_report_id = 1
   THEN
      OPEN p_recordset FOR
         SELECT MONTH, total_traffic_for_month_act,
                total_traffic_for_month_tar, total_traffic_upto_month_act,
                total_traffic_upto_month_tar,
                ROUND ((  total_traffic_upto_month_act
                        * 100
                        / total_traffic_upto_month_tar
                       ),
                       2
                      ) total_traffic_perc,
                cont_traffic_for_month_act, cont_traffic_for_month_tar,
                cont_traffic_upto_month_act, cont_traffic_upto_month_tar,
                ROUND ((  cont_traffic_upto_month_act
                        * 100
                        / cont_traffic_upto_month_tar
                       ),
                       2
                      ) cont_traffic_perc,
                t_date
           FROM (SELECT   LPAD (mm || YEAR, 6, '0'),
                             '01/'
                          || LPAD (   TO_CHAR (TO_DATE (p_to_date,
                                                        'dd/mm/rrrr'
                                                       ),
                                               'mm'
                                              )
                                   || '/'
                                   || YEAR,
                                   7,
                                   '0'
                                  ) ddx,
                          TO_DATE ('01/' || LPAD (mm || '/' || YEAR, 7, '0'),
                                   'dd/mm/rrrr'
                                  ) dd,
                          yearmonth MONTH,
                          ROUND
                             (  (SELECT SUM (qty_mt)
                                   FROM po_th_logsheet_tr a,
                                        po_td_logsheet_car_tr b
                                  WHERE a.log_sheet_no = b.log_sheet_no
                                    AND TO_CHAR (logsheet_date, 'mmrrrr') =
                                                     LPAD (mm || YEAR, 6, '0'))
                              / 100000,
                              2
                             ) total_traffic_for_month_act,
                          ROUND
                             (  (SELECT SUM (qty_mt)
                                   FROM po_th_logsheet_tr a,
                                        po_td_logsheet_car_tr b
                                  WHERE a.log_sheet_no = b.log_sheet_no
                                    AND TO_CHAR (logsheet_date, 'mmrrrr') =
                                           LPAD (   mm
                                                 || TO_CHAR (TO_NUMBER (  YEAR
                                                                        - 1
                                                                       )
                                                            ),
                                                 6,
                                                 '0'
                                                ))
                              / 100000,
                              2
                             ) total_traffic_for_month_tar,
                          ROUND
                             (  (SELECT SUM (qty_mt)
                                   FROM po_th_logsheet_tr a,
                                        po_td_logsheet_car_tr b
                                  WHERE a.log_sheet_no = b.log_sheet_no
                                    AND TO_DATE (logsheet_date, 'dd/mm/rrrr')
                                           BETWEEN TO_DATE ('01/04/' || YEAR,
                                                            'dd/mm/rrrr'
                                                           )
                                               AND LAST_DAY
                                                      (TO_DATE (   '01/'
                                                                || LPAD
                                                                      (   mm
                                                                       || '/'
                                                                       || YEAR,
                                                                       7,
                                                                       '0'
                                                                      ),
                                                                'dd/mm/rrrr'
                                                               )
                                                      ))
                              / 100000,
                              2
                             ) total_traffic_upto_month_act,
                          ROUND
                             (  (SELECT SUM (qty_mt)
                                   FROM po_th_logsheet_tr a,
                                        po_td_logsheet_car_tr b
                                  WHERE a.log_sheet_no = b.log_sheet_no
                                    AND TO_DATE (logsheet_date, 'dd/mm/rrrr')
                                           BETWEEN TO_DATE (   '01/04/'
                                                            || (YEAR - 1),
                                                            'dd/mm/rrrr'
                                                           )
                                               AND LAST_DAY
                                                     (TO_DATE (   '01/'
                                                               || LPAD
                                                                     (   mm
                                                                      || '/'
                                                                      || (  YEAR
                                                                          - 1
                                                                         ),
                                                                      7,
                                                                      '0'
                                                                     ),
                                                               'dd/mm/rrrr'
                                                              )
                                                     ))
                              / 100000,
                              2
                             ) total_traffic_upto_month_tar,
                          0 total_traffic_perc,
                          ROUND
                             (  (SELECT SUM (ia_teus + ea_teus + ra_teus)
                                   FROM po_th_logsheet_tr a,
                                        po_td_logsheet_cont_summ_tr b
                                  WHERE a.log_sheet_no = b.log_sheet_no
                                    AND TO_CHAR (logsheet_date, 'mmrrrr') =
                                                     LPAD (mm || YEAR, 6, '0'))
                              / 100000,
                              2
                             ) cont_traffic_for_month_act,
                          ROUND
                             (  (SELECT SUM (ia_teus + ea_teus + ra_teus)
                                   FROM po_th_logsheet_tr a,
                                        po_td_logsheet_cont_summ_tr b
                                  WHERE a.log_sheet_no = b.log_sheet_no
                                    AND TO_CHAR (logsheet_date, 'mmrrrr') =
                                           LPAD (   mm
                                                 || TO_CHAR (TO_NUMBER (  YEAR
                                                                        - 1
                                                                       )
                                                            ),
                                                 6,
                                                 '0'
                                                ))
                              / 100000,
                              2
                             ) cont_traffic_for_month_tar,
                          ROUND
                             (  (SELECT SUM (ia_teus + ea_teus + ra_teus)
                                   FROM po_th_logsheet_tr a,
                                        po_td_logsheet_cont_summ_tr b
                                  WHERE a.log_sheet_no = b.log_sheet_no
                                    AND TO_DATE (logsheet_date, 'dd/mm/rrrr')
                                           BETWEEN TO_DATE ('01/04/' || YEAR,
                                                            'dd/mm/rrrr'
                                                           )
                                               AND LAST_DAY
                                                      (TO_DATE (   '01/'
                                                                || LPAD
                                                                      (   mm
                                                                       || '/'
                                                                       || YEAR,
                                                                       7,
                                                                       '0'
                                                                      ),
                                                                'dd/mm/rrrr'
                                                               )
                                                      ))
                              / 100000,
                              2
                             ) cont_traffic_upto_month_act,
                          ROUND
                             (  (SELECT SUM (ia_teus + ea_teus + ra_teus)
                                   FROM po_th_logsheet_tr a,
                                        po_td_logsheet_cont_summ_tr b
                                  WHERE a.log_sheet_no = b.log_sheet_no
                                    AND TO_DATE (logsheet_date, 'dd/mm/rrrr')
                                           BETWEEN TO_DATE (   '01/04/'
                                                            || (YEAR - 1),
                                                            'dd/mm/rrrr'
                                                           )
                                               AND LAST_DAY
                                                     (TO_DATE (   '01/'
                                                               || LPAD
                                                                     (   mm
                                                                      || '/'
                                                                      || (  YEAR
                                                                          - 1
                                                                         ),
                                                                      7,
                                                                      '0'
                                                                     ),
                                                               'dd/mm/rrrr'
                                                              )
                                                     ))
                              / 100000,
                              2
                             ) cont_traffic_upto_month_tar,
                          0 cont_traffic_perc,
                          TO_DATE (p_to_date, 'dd/mm/rrrr') t_date
                     FROM po_fin_year_vw
                    WHERE fiscal_year =
                             CASE
                                WHEN TO_NUMBER
                                              (TO_CHAR (TO_DATE (p_to_date,
                                                                 'dd/mm/rrrr'
                                                                ),
                                                        'mm'
                                                       )
                                              ) IN (1, 2, 3)
                                   THEN TO_NUMBER
                                              (TO_CHAR (TO_DATE (p_to_date,
                                                                 'dd/mm/rrrr'
                                                                ),
                                                        'rr'
                                                       )
                                              )
                                ELSE   TO_NUMBER
                                              (TO_CHAR (TO_DATE (p_to_date,
                                                                 'dd/mm/rrrr'
                                                                ),
                                                        'rr'
                                                       )
                                              )
                                     + 1
                             END
                 ORDER BY fiscal);
   ELSIF p_sub_report_id = 2
   THEN
      OPEN p_recordset FOR
         SELECT MONTH, total_traffic_for_month_act_1,
                total_traffic_for_month_tar_1, total_traffic_upto_month_act_1,
                total_traffic_upto_month_tar_1,
                DECODE
                   (total_traffic_upto_month_tar_1,
                    0, 0.00,
                    ROUND ((  total_traffic_upto_month_act_1
                            * 100
                            / total_traffic_upto_month_tar_1
                           ),
                           2
                          )
                   ) total_traffic_perc_1,
                cont_traffic_for_month_act_1, cont_traffic_for_month_tar_1,
                cont_traffic_upto_month_act_1, cont_traffic_upto_month_tar_1,
                DECODE
                    (cont_traffic_upto_month_tar_1,
                     0, 0.00,
                     ROUND ((  cont_traffic_upto_month_act_1
                             * 100
                             / cont_traffic_upto_month_tar_1
                            ),
                            2
                           )
                    ) cont_traffic_perc_1,
                t_date_1
           FROM (SELECT   LPAD (mm || YEAR, 6, '0'),
                             '01/'
                          || LPAD (   TO_CHAR (TO_DATE (p_to_date,
                                                        'dd/mm/rrrr'
                                                       ),
                                               'mm'
                                              )
                                   || '/'
                                   || YEAR,
                                   7,
                                   '0'
                                  ) ddx,
                          TO_DATE ('01/' || LPAD (mm || '/' || YEAR, 7, '0'),
                                   'dd/mm/rrrr'
                                  ) dd,
                          yearmonth MONTH,
                          NVL
                             (ROUND (  (SELECT SUM (qty_mt)
                                          FROM po_th_logsheet_tr a,
                                               po_td_logsheet_car_tr b
                                         WHERE a.log_sheet_no = b.log_sheet_no
                                           AND TO_CHAR (logsheet_date,
                                                        'mmrrrr'
                                                       ) =
                                                     LPAD (mm || YEAR, 6, '0'))
                                     / 100000,
                                     2
                                    ),
                              0.00
                             ) total_traffic_for_month_act_1,
                          NVL
                             (ROUND
                                  (  (SELECT SUM (qty_mt)
                                        FROM po_th_logsheet_tr a,
                                             po_td_logsheet_car_tr b
                                       WHERE a.log_sheet_no = b.log_sheet_no
                                         AND TO_CHAR (logsheet_date, 'mmrrrr') =
                                                LPAD
                                                   (   mm
                                                    || TO_CHAR
                                                            (TO_NUMBER (  YEAR
                                                                        - 1
                                                                       )
                                                            ),
                                                    6,
                                                    '0'
                                                   ))
                                   / 100000,
                                   2
                                  ),
                              0.00
                             ) total_traffic_for_month_tar_1,
                          NVL
                             (ROUND
                                 (  (SELECT SUM (qty_mt)
                                       FROM po_th_logsheet_tr a,
                                            po_td_logsheet_car_tr b
                                      WHERE a.log_sheet_no = b.log_sheet_no
                                        AND TO_DATE (logsheet_date,
                                                     'dd/mm/rrrr'
                                                    )
                                               BETWEEN TO_DATE (   '01/04/'
                                                                || YEAR,
                                                                'dd/mm/rrrr'
                                                               )
                                                   AND LAST_DAY
                                                         (TO_DATE
                                                               (   '01/'
                                                                || LPAD
                                                                      (   mm
                                                                       || '/'
                                                                       || YEAR,
                                                                       7,
                                                                       '0'
                                                                      ),
                                                                'dd/mm/rrrr'
                                                               )
                                                         ))
                                  / 100000,
                                  2
                                 ),
                              0.00
                             ) total_traffic_upto_month_act_1,
                          NVL
                             (ROUND
                                 (  (SELECT SUM (qty_mt)
                                       FROM po_th_logsheet_tr a,
                                            po_td_logsheet_car_tr b
                                      WHERE a.log_sheet_no = b.log_sheet_no
                                        AND TO_DATE (logsheet_date,
                                                     'dd/mm/rrrr'
                                                    )
                                               BETWEEN TO_DATE (   '01/04/'
                                                                || (YEAR - 1
                                                                   ),
                                                                'dd/mm/rrrr'
                                                               )
                                                   AND LAST_DAY
                                                         (TO_DATE
                                                              (   '01/'
                                                               || LPAD
                                                                     (   mm
                                                                      || '/'
                                                                      || (  YEAR
                                                                          - 1
                                                                         ),
                                                                      7,
                                                                      '0'
                                                                     ),
                                                               'dd/mm/rrrr'
                                                              )
                                                         ))
                                  / 100000,
                                  2
                                 ),
                              0.00
                             ) total_traffic_upto_month_tar_1,
                          0.00 total_traffic_perc_1,
                          NVL
                             (ROUND (  (SELECT SUM (ia_teus + ea_teus
                                                    + ra_teus
                                                   )
                                          FROM po_th_logsheet_tr a,
                                               po_td_logsheet_cont_summ_tr b
                                         WHERE a.log_sheet_no = b.log_sheet_no
                                           AND TO_CHAR (logsheet_date,
                                                        'mmrrrr'
                                                       ) =
                                                     LPAD (mm || YEAR, 6, '0'))
                                     / 100000,
                                     2
                                    ),
                              0.00
                             ) cont_traffic_for_month_act_1,
                          NVL
                             (ROUND
                                  (  (SELECT SUM (ia_teus + ea_teus + ra_teus)
                                        FROM po_th_logsheet_tr a,
                                             po_td_logsheet_cont_summ_tr b
                                       WHERE a.log_sheet_no = b.log_sheet_no
                                         AND TO_CHAR (logsheet_date, 'mmrrrr') =
                                                LPAD
                                                   (   mm
                                                    || TO_CHAR
                                                            (TO_NUMBER (  YEAR
                                                                        - 1
                                                                       )
                                                            ),
                                                    6,
                                                    '0'
                                                   ))
                                   / 100000,
                                   2
                                  ),
                              0.00
                             ) cont_traffic_for_month_tar_1,
                          NVL
                             (ROUND
                                 (  (SELECT SUM (ia_teus + ea_teus + ra_teus)
                                       FROM po_th_logsheet_tr a,
                                            po_td_logsheet_cont_summ_tr b
                                      WHERE a.log_sheet_no = b.log_sheet_no
                                        AND TO_DATE (logsheet_date,
                                                     'dd/mm/rrrr'
                                                    )
                                               BETWEEN TO_DATE (   '01/04/'
                                                                || YEAR,
                                                                'dd/mm/rrrr'
                                                               )
                                                   AND LAST_DAY
                                                         (TO_DATE
                                                               (   '01/'
                                                                || LPAD
                                                                      (   mm
                                                                       || '/'
                                                                       || YEAR,
                                                                       7,
                                                                       '0'
                                                                      ),
                                                                'dd/mm/rrrr'
                                                               )
                                                         ))
                                  / 100000,
                                  2
                                 ),
                              0.00
                             ) cont_traffic_upto_month_act_1,
                          NVL
                             (ROUND
                                 (  (SELECT SUM (ia_teus + ea_teus + ra_teus)
                                       FROM po_th_logsheet_tr a,
                                            po_td_logsheet_cont_summ_tr b
                                      WHERE a.log_sheet_no = b.log_sheet_no
                                        AND TO_DATE (logsheet_date,
                                                     'dd/mm/rrrr'
                                                    )
                                               BETWEEN TO_DATE (   '01/04/'
                                                                || (YEAR - 1
                                                                   ),
                                                                'dd/mm/rrrr'
                                                               )
                                                   AND LAST_DAY
                                                         (TO_DATE
                                                              (   '01/'
                                                               || LPAD
                                                                     (   mm
                                                                      || '/'
                                                                      || (  YEAR
                                                                          - 1
                                                                         ),
                                                                      7,
                                                                      '0'
                                                                     ),
                                                               'dd/mm/rrrr'
                                                              )
                                                         ))
                                  / 100000,
                                  2
                                 ),
                              0.00
                             ) cont_traffic_upto_month_tar_1,
                          0.00 cont_traffic_perc_1,
                          TO_DATE (p_to_date, 'dd/mm/rrrr') t_date_1, fiscal
                     FROM po_fin_year_vw
                    WHERE fiscal_year =
                               CASE
                                  WHEN TO_NUMBER
                                              (TO_CHAR (TO_DATE (p_to_date,
                                                                 'dd/mm/rrrr'
                                                                ),
                                                        'mm'
                                                       )
                                              ) IN (1, 2, 3)
                                     THEN TO_NUMBER
                                              (TO_CHAR (TO_DATE (p_to_date,
                                                                 'dd/mm/rrrr'
                                                                ),
                                                        'rr'
                                                       )
                                              )
                                  ELSE   TO_NUMBER
                                              (TO_CHAR (TO_DATE (p_to_date,
                                                                 'dd/mm/rrrr'
                                                                ),
                                                        'rr'
                                                       )
                                              )
                                       + 1
                               END
                             - 1
                 --and TO_NUMBER(fiscal)<=201307
                 --TO_NUMBER(to_char(EXTRACT(YEAR FROM (TO_DATE(:p_to_date,'DD/MM/YYYY')+365)))||to_char(ADD_MONTHS(TO_DATE(:p_to_date,'DD/MM/YYYY'), 0),'MM'))
                 --AND TO_NUMBER(fiscal)>=TO_NUMBER(to_char(EXTRACT(YEAR FROM TO_DATE(:p_to_date,'DD/MM/YYYY')))||to_char('01'))
                 ORDER BY fiscal);
   END IF;
END; 
/

