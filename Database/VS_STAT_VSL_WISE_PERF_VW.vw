CREATE OR REPLACE FORCE VIEW EPISVOC.VS_STAT_VSL_WISE_PERF_VW
(BERTHING_DATE, CARGO_CATEGORY, VESSEL_NO, VESSEL_NAME, CARGO_DESC, 
 CARGO_TONNAGE, SHIP_OPERATION_TYPE, SERVICE_TIME, TOT_IDLE_TIME, PORT_TOT_IDLE_TIME, 
 BERTH_HRS, PILOTAGE_HRS, TOTAL_PRE_BERTH_DETN, PRE_BERTH_PORT_AC, IDLE_AT_PORT, 
 TOTAL_TRT, TRT_PORT_AC, BERTH_DAY_OUTPUT, NO_OF_GANGS, SAILED_DT, 
 ANCHORAGE_DT, REG_DT, ZONE_ID)
AS 
select 
BERTHING_DATE, CARGO_CATEGORY, VESSEL_NO, VESSEL_NAME, CARGO_DESC, 
 CARGO_TONNAGE, SHIP_OPERATION_TYPE, SERVICE_TIME, TOT_IDLE_TIME, PORT_TOT_IDLE_TIME, 
 nvl(SERVICE_TIME,0)+nvl(TOT_IDLE_TIME,0) BERTH_HRS, PILOTAGE_HRS, TOTAL_PRE_BERTH_DETN, PRE_BERTH_PORT_AC, IDLE_AT_PORT, 
 --round(((nvl(SERVICE_TIME,0)+nvl(TOT_IDLE_TIME,0)+nvl(PILOTAGE_HRS,0)+nvl(TOTAL_PRE_BERTH_DETN,0)+nvl(IDLE_AT_PORT,0))/(24*60)),2) 
 round((SERVICE_TIME/(24*60)),2)+round((TOT_IDLE_TIME/(24*60)),2)+nvl(TOTAL_PRE_BERTH_DETN,0)+nvl(PILOTAGE_HRS,0)+nvl(IDLE_AT_PORT,0) TOTAL_TRT, 
 round((SERVICE_TIME/(24*60)),2)+round((TOT_IDLE_TIME/(24*60)),2)+nvl(PILOTAGE_HRS,0)+nvl(PRE_BERTH_PORT_AC,0) TRT_PORT_AC, 
 decode((round((SERVICE_TIME/(24*60)),2)+round((TOT_IDLE_TIME/(24*60)),2)),0,0,CARGO_TONNAGE/(round((SERVICE_TIME/(24*60)),2)+round((TOT_IDLE_TIME/(24*60)),2))) BERTH_DAY_OUTPUT, NO_OF_GANGS, SAILED_DT, 
 ANCHORAGE_DT, REG_DT, ZONE_ID
from (
select
BERTHING_DATE, CARGO_CATEGORY, VESSEL_NO, VESSEL_NAME, CARGO_DESC, 
 CARGO_TONNAGE, SHIP_OPERATION_TYPE, 
 case when SERVICE_TIME <0 then 0 else SERVICE_TIME end SERVICE_TIME, 
 case when TOT_IDLE_TIME <0 then 0 else TOT_IDLE_TIME end TOT_IDLE_TIME , 
 PORT_TOT_IDLE_TIME, 
 BERTH_HRS, PILOTAGE_HRS, TOTAL_PRE_BERTH_DETN, PRE_BERTH_PORT_AC, IDLE_AT_PORT, 
 TOTAL_TRT, TRT_PORT_AC, BERTH_DAY_OUTPUT, NO_OF_GANGS, SAILED_DT, 
 ANCHORAGE_DT, REG_DT, ZONE_ID
 from
 (
SELECT DISTINCT BERTHING_DATE,
--cat.cargo_category,
nvl((select (select DECODE(CARGO_CATEGORY,'CON','Container',CARGO_CATEGORY) CARGO_CATEGORY from VS_M_CARGOTYPE where CARGO_TYPE_CD=xx.CARGO_TYPE_CD) from VS_M_CARGOMST xx where CARGO_CD=(SELECT NVL(cargo_desc,'CONTAINER')
          FROM po_td_logsheet_car_tr d, po_th_logsheet_tr c
         WHERE c.log_sheet_no = d.log_sheet_no
           AND c.vcn = a.calinv_vcn
           and QTY_MT =  (select  max(QTY_MT) from  po_td_logsheet_car_tr where log_sheet_no =c.log_sheet_no )
           and rownum=1
           )),'Container') cargo_category,
 a.vessel_no,              
                 initcap(a.vessel_name) vessel_name, 
                  NVL((SELECT (select initcap(CARGO_CD_DESC) from VS_M_CARGOMST where CARGO_CD=cargo_desc) cargo_desc
          FROM po_td_logsheet_car_tr d, po_th_logsheet_tr c
         WHERE c.log_sheet_no = d.log_sheet_no
           AND c.vcn = a.calinv_vcn
           and QTY_MT =  (select  max(QTY_MT) from  po_td_logsheet_car_tr where log_sheet_no =c.log_sheet_no )
           and rownum=1
           ),'Container') cargo_desc,
 (select 
sum(nvl((select sum(QTY_MT) 
from PO_TD_LOGSHEET_CAR_TR y
where LOG_SHEET_NO=x.LOG_SHEET_NO),0)
+
nvl((select sum((NVL (ia_teus, 0) + NVL (ea_teus, 0)
       + (NVL (ra_teus, 0)))*15)
  FROM po_td_logsheet_cont_summ_tr 
  where LOG_SHEET_NO=x.LOG_SHEET_NO),0))
from
PO_TH_LOGSHEET_TR x
where  vcn= a.calinv_vcn) cargo_tonnage,
          -- a.cargo_tonnage, 
           a.ship_operation_type,
--       (SELECT vs_datediff_in_hhmi_fn
--                        ((SELECT TO_DATE (b.in_time, 'DD/MM/RRRR HH24:MI')
--                            FROM vs_berth_wise_vsl_mov_vw b
--                           WHERE b.vessel_no = a.vessel_no
--                             AND movement_type = 'Outward'),
--                         (SELECT TO_DATE (b.in_time, 'DD/MM/RRRR HH24:MI')
--                            FROM vs_berth_wise_vsl_mov_vw b
--                           WHERE b.vessel_no = a.vessel_no
--                             AND movement_type = 'Inward')
--                        )
--          FROM DUAL) service_time, 
        round((nvl((round(((((select ACTUAL_TIME_OUT 
        from vs_td_berth_actual 
        where movement_type='O' 
        and vessel_no=a.VESSEL_NO)) - (select ACTUAL_TIME_IN 
        from vs_td_berth_actual 
        where movement_type='I' 
        and vessel_no=a.VESSEL_NO))*24*60))),0)
        -nvl(((select MAX(ACTUAL_TIME_IN)- MIN(ACTUAL_TIME_OUT)
        from vs_td_berth_actual 
        where movement_type='S' 
        and vessel_no=a.VESSEL_NO)*24*60),0)) 
        -  nvl((select (sum((UPTO_TIME-FROM_TIME)*24*60)) 
        from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
          where l.LOG_SHEET_NO=s.LOG_SHEET_NO 
          and l.vcn = a.calinv_vcn),0)
          )   service_time,    
--       (SELECT nvl(SUM (c.dtn_duration),0)
--          FROM po_td_logsheet_sftstop_tr c,
--               po_th_logsheet_tr d
--         WHERE c.log_sheet_no = d.log_sheet_no
--           AND d.vcn = a.calinv_vcn) tot_idle_time,
        NVL((select (sum((UPTO_TIME-FROM_TIME)*24*60)) 
        from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
        where l.LOG_SHEET_NO=s.LOG_SHEET_NO 
        and l.vcn = a.calinv_vcn)
        +nvl(((select MAX(ACTUAL_TIME_IN)- MIN(ACTUAL_TIME_OUT)
        from vs_td_berth_actual 
        where movement_type='S' 
        and vessel_no=a.VESSEL_NO)*24*60),0),0) tot_idle_time,
       (SELECT round(nvl(SUM (c.dtn_duration),0)/(24*60),2)
          FROM po_td_logsheet_sftstop_tr c,
               po_th_logsheet_tr d
         WHERE c.log_sheet_no = d.log_sheet_no
           AND d.vcn = a.calinv_vcn
           AND reason_code IN
                     (select REASON_CD from po_m_reason where REASON_OPTION='P'))
                                                           port_tot_idle_time,
--       (SELECT vs_datediff_in_hhmi_fn
--                           ((SELECT TO_DATE (b.in_time, 'DD/MM/RRRR HH24:MI')
--                               FROM vs_berth_wise_vsl_mov_vw b
--                              WHERE b.vessel_no = a.vessel_no
--                                AND movement_type = 'Outward'),
--                            (SELECT TO_DATE (b.in_time, 'DD/MM/RRRR HH24:MI')
--                               FROM vs_berth_wise_vsl_mov_vw b
--                              WHERE b.vessel_no = a.vessel_no
--                                AND movement_type = 'Inward')
--                           )
--          FROM DUAL)  berth_hrs,
        round(((round(((((select ACTUAL_TIME_OUT 
        from vs_td_berth_actual 
        where movement_type='O' 
        and vessel_no=a.VESSEL_NO)) - (select ACTUAL_TIME_IN 
        from vs_td_berth_actual 
        where movement_type='I' 
        and vessel_no=a.VESSEL_NO))*24*60)))
        -nvl(((select MAX(ACTUAL_TIME_IN)- MIN(ACTUAL_TIME_OUT)
        from vs_td_berth_actual 
        where movement_type='S' 
        and vessel_no=a.VESSEL_NO)*24*60),0)) 
        -  (select (sum((UPTO_TIME-FROM_TIME)*24*60)) 
        from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
          where l.LOG_SHEET_NO=s.LOG_SHEET_NO 
          and l.vcn = a.calinv_vcn)
          ) 
          +
          (select (sum((UPTO_TIME-FROM_TIME)*24*60)) 
        from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
        where l.LOG_SHEET_NO=s.LOG_SHEET_NO 
        and l.vcn = a.calinv_vcn)  berth_hrs,
       round((SELECT nvl(((SELECT SUM(c.VESSEL_ALONG_BERTH_DT - c.pilot_board_dt) /*(nvl(pilot_work_compl_dt,VESSEL_ALONG_BERTH_DT) - pilot_board_dt)*24*/
                                FROM vs_t_iw_pilotage_certf c
                               WHERE c.vessel_no = a.vessel_no)
                           + nvl((SELECT SUM (d.pilot_disem_dt - d.BERTH_VACATE_DT)
                                FROM vs_t_ow_pilotage_certf d
                               WHERE d.vessel_no = a.vessel_no),0)
                          /* + nvl((SELECT SUM (pilot_work_compl_dt - pilot_board_dt)*24
                                FROM vs_t_shift_pilotage_certf e
                               WHERE e.vessel_no = a.vessel_no),0)*/
                          ),0)
          FROM DUAL),2) pilotage_hrs,
       round((SELECT  nvl((SELECT SUM (end_time - start_time)
          FROM vs_td_detention d, vs_th_detention c
         WHERE c.dtn_id = d.dtn_id
           AND c.vessel_no = a.vessel_no),0) FROM DUAL),2) total_pre_berth_detn,
       round((SELECT  nvl((SELECT SUM (end_time - start_time)
          FROM vs_td_detention d, vs_th_detention c
         WHERE c.dtn_id = d.dtn_id
           AND c.vessel_no = a.vessel_no
           AND d.dtn_cd IN (select dm.DTN_CD from VS_M_DETENTION dm where dm.PORT_CONV_FLAG = 'Y'
           /*'DTN/000022', 'DTN/000023'*/)),0) FROM DUAL),2) pre_berth_port_ac,
       round((SELECT  nvl((SELECT SUM (  TO_DATE (NVL (berth_out_time, SYSDATE),
                               'DD/MM/RRRR HH24:MI'
                              )
                    - TO_DATE (in_time, 'DD/MM/RRRR HH24:MI')
                   )
          FROM vs_berth_wise_vsl_mov_vw d
         WHERE d.vessel_no = a.vessel_no
           AND movement_type = 'Shifting'
           AND berth_to = 'OR'),0)
                        FROM DUAL),2) idle_at_port,
         round((select ( nvl(((SELECT TO_DATE (b.in_time, 'DD/MM/RRRR HH24:MI')
                            FROM vs_berth_wise_vsl_mov_vw b
                           WHERE b.vessel_no = a.vessel_no
                             AND movement_type = 'Outward')-
                         (SELECT TO_DATE (b.in_time, 'DD/MM/RRRR HH24:MI')
                            FROM vs_berth_wise_vsl_mov_vw b
                           WHERE b.vessel_no = a.vessel_no
                             AND movement_type = 'Inward')
                        ),0)
       + (nvl((SELECT SUM (pilot_work_compl_dt - pilot_board_dt)
               FROM vs_t_iw_pilotage_certf c
              WHERE c.vessel_no = a.vessel_no),0)
          + nvl((SELECT SUM (pilot_disem_dt - pilot_board_dt)
               FROM vs_t_ow_pilotage_certf d
              WHERE d.vessel_no = a.vessel_no),0)
          + nvl((SELECT SUM (pilot_work_compl_dt - pilot_board_dt)
               FROM vs_t_shift_pilotage_certf e
              WHERE e.vessel_no = a.vessel_no),0)
         )
       + nvl((SELECT SUM (end_time - start_time)
            FROM vs_td_detention d, vs_th_detention c
           WHERE c.dtn_id = d.dtn_id
             AND c.vessel_no = a.vessel_no
             AND d.dtn_cd IN (select dm.DTN_CD from VS_M_DETENTION dm where dm.PORT_CONV_FLAG = 'Y' /*'DTN/000022', 'DTN/000023')*/
     )),0)) FROM DUAL),2) total_trt,
       0 trt_port_ac,
         decode((SELECT nvl(SUM (work_finish_time - work_commence_time),1)
            FROM po_th_logsheet_tr
           WHERE vcn = a.calinv_vcn),0,0,
       (select sum(QTY_MT) from VS_LOGSHEET_SHIFT_CARGO_VW c where c.vcn = a.calinv_vcn)/ (SELECT nvl(SUM (work_finish_time - work_commence_time),1)
            FROM po_th_logsheet_tr
           WHERE vcn = a.calinv_vcn))
             berth_day_output,
       (SELECT COUNT (DISTINCT gang_no)
          FROM po_td_logsheet_car_tr d, po_th_logsheet_tr c
         WHERE c.log_sheet_no = d.log_sheet_no
           AND c.vcn = a.calinv_vcn) no_of_gangs, cat.SAILED_DT, cat.ANCHORAGE_DT, cat.REG_DT, ZONE_ID
  FROM vs_vsinfo_vw a, vs_stat_vsinfo_vslcat_vw cat
  where a.VESSEL_NO = cat.VESSEL_NO 
    --order by cat.CARGO_CAT_ORDER, a.vessel_no
    order by a.vessel_no))
/



