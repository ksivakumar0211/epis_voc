CREATE OR REPLACE PROCEDURE "RPT_VS249_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_zone_id                IN          varchar2    default  null
)
is
begin

OPEN P_RECORDSET FOR
SELECT vw.vessel_no, INITCAP (vw.vessel_name) vessel_nm,
       to_date(TO_CHAR (vw.anc_direct_berth_dt, 'dd-mm-rrrr hh24:mi'),'dd-mm-rrrr hh24:mi') anchorage_dt,
       (SELECT to_date(TO_CHAR (certf.anch_weigh_dt,
                        'dd-mm-rrrr hh24:mi'),'dd-mm-rrrr hh24:mi')
          FROM vs_t_iw_pilotage_certf certf
         WHERE certf.vessel_no = vw.vessel_no) signal_time,
       to_date(TO_CHAR (vw.iw_plt_board_dt, 'dd-mm-rrrr hh24:mi'),'dd-mm-rrrr hh24:mi') boarded_dt,
       to_date(TO_CHAR (vw.berthing_date, 'dd-mm-rrrr hh24:mi'),'dd-mm-rrrr hh24:mi') berth_dt,
       to_date(TO_CHAR (vw.sailed_dt, 'dd-mm-rrrr hh24:mi'),'dd-mm-rrrr hh24:mi') sailed_dt,
       vs_datediff_in_hhmi_fn (vw.sailed_dt, vw.anc_direct_berth_dt) trt,
       (SELECT vs_to_hhmi
                  (  24
                   * NVL ((SELECT SUM (nvl((end_time - start_time),0))
                             FROM vs_td_detention d, vs_th_detention c
                            WHERE c.dtn_id = d.dtn_id
                              AND c.vessel_no = vw.vessel_no
                             -- AND d.dtn_cd IN (SELECT dm.dtn_cd
                                               --  FROM vs_m_detention dm
                                                --WHERE dm.port_conv_flag = 'Y'
                                              --  )
                                                ),
                          0
                         )
                   * 60
                  )
          FROM DUAL) pre_berth_port_ac,
       vs_datediff_in_hhmi_fn (vw.sailed_dt, vw.anc_direct_berth_dt) trt2
  FROM vs_vsinfo_vw vw
  where vw.sailed_dt between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
  and nvl(vw.zone_id,'ZONE/1') = p_zone_id
  order by anchorage_dt, vessel_no;
end; 
/

