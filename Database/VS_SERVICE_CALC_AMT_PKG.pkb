CREATE OR REPLACE PACKAGE BODY "VS_SERVICE_CALC_AMT_PKG"
AS
 /******************************************************************************
 NAME: EPISVOC.VS_SERVICE_CALC_AMT_PKG
 PURPOSE:

 REVISIONS:
 Ver Date Author Description
 --------- ---------- --------------- ------------------------------------
 1.0 08-10-2012 1. Created this package body.
 ******************************************************************************/
 PROCEDURE vs_service_asst_calc_proc (
 p_vessel_no VARCHAR2,
 p_cal_type CHAR,
 p_party_cd VARCHAR2,
 p_trn_cd OUT VARCHAR2,
 p_service_cat VARCHAR2 DEFAULT NULL
 )
 AS
 l_service_wise_amt NUMBER;
 l_counter NUMBER;
 l_loop_counter NUMBER := 1;
 l_tot_amt NUMBER := 0;
 l_levy_amt NUMBER := 0;
 l_normal_amt NUMBER := 0;
 l_exemption_amt NUMBER := 0;
 l_cancellation_amt NUMBER := 0;
 l_rate_cd VARCHAR2 (10);
 l_other_amt NUMBER := 0;
 l_port_dues_per NUMBER;
 l_pilotage_per NUMBER;
 l_berth_hire_per NUMBER;
 l_dredging_levy NUMBER := 0;
 l_paid_amt NUMBER;
 l_detention_amt NUMBER := 0;
 l_not_util_amt NUMBER := 0;
 l_detention_sl_no NUMBER := 0;
 gl_param_str VARCHAR2 (100);
 l_vsl_conv_date DATE;
 l_amendment_number NUMBER;
 l_foreign_coastal_new CHAR (1);
 l_vsl_conv_flg CHAR (1);
 l_foreign_coastal_old CHAR (1);
 l_vsl_berth_date DATE;
 l_vsl_berth_flg CHAR (1);
 l_vsl_vacate_date DATE;
 l_vsl_vacate_flg CHAR (1);
 l_agt_conv_date DATE;
 l_agt_conv_flg CHAR (1);
 l_agt_berth_date DATE;
 l_agt_berth_flg CHAR (1);
 l_agt_vacate_date DATE;
 l_agt_vacate_flg CHAR (1);
 l_agent_cd_new VARCHAR2 (20);
 l_rate VARCHAR2 (20);
 l_pass_vesl VARCHAR2 (200);
 l_anch_hour NUMBER;
 l_anch_flg CHAR (1) := 'N';
 l_man_loc_cd VARCHAR2 (20);
 BEGIN
 /********************************** DREDGING LEVY CALCULATION *****************************/
 /* BEGIN
 SELECT port_dues_per, pilotage_per ,BERTH_HIRE_PER
 INTO l_port_dues_per, l_pilotage_per ,L_BERTH_HIRE_PER
 FROM ( SELECT *
 FROM vs_t_capt_dredging_levy
 WHERE location_cd IN
 (SELECT DISTINCT location_cd2
 FROM vs_td_service_plan a,
 vs_th_service_plan b
 WHERE a.calinv_vcn = b.calinv_vcn
 AND a.location_cd2 IS NOT NULL
 AND a.party_cd = p_party_cd
 AND b.vessel_no = p_vessel_no
 AND a.del_flag = 'N'
 AND a.serv_req_amendment_no =
 (SELECT MAX(c.serv_req_amendment_no)
 FROM vs_td_service_plan c
 WHERE c.serv_req_id =
 a.serv_req_id
 AND c.calinv_vcn =
 a.calinv_vcn))
 ORDER BY port_dues_per + pilotage_per + berth_hire_per)
 WHERE ROWNUM = 1;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_port_dues_per := 0;
 l_pilotage_per := 0;
 --L_BERTH_HIRE_PER := 0;
 END;*/

 /******************************************** END **************************************/

 /********************************************** Anchorage hour calc*********************/
 -- IF INSTR (p_service_cat, 'ST/6') > 0
 -- THEN
 SELECT SUM (CEIL ( (end_date - start_date) * 24))
 INTO l_anch_hour
 FROM vs_td_service_plan a,
 vs_th_service_plan b,
 vs_m_services c,
 vs_m_servicetype d
 WHERE a.serv_req_amendment_no =
 (SELECT MAX (c.serv_req_amendment_no)
 FROM vs_td_service_plan c
 WHERE c.serv_req_id = a.serv_req_id
 AND c.calinv_vcn = a.calinv_vcn)
 AND a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 AND a.party_cd = p_party_cd
 AND d.service_type_cd = c.service_type_cd
 AND d.service_type_cd = 'ST/6'
 AND a.bill_asst_no IS NULL
 AND a.del_flag = 'N'
 AND b.vessel_no = p_vessel_no;

 IF l_anch_hour > 12
 THEN
 l_anch_flg := 'Y';
 ELSE
 l_anch_flg := 'N';
 END IF;

 --END IF;

 /*************************************************** end *******************************/
 SELECT COUNT ( * )
 INTO l_counter
 FROM vs_td_service_plan a,
 vs_th_service_plan b,
 vs_m_services c,
 vs_m_servicetype d
 WHERE a.serv_req_amendment_no =
 (SELECT MAX (c.serv_req_amendment_no)
 FROM vs_td_service_plan c
 WHERE c.serv_req_id = a.serv_req_id
 AND c.calinv_vcn = a.calinv_vcn)
 AND a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 AND a.party_cd = p_party_cd
 AND d.service_type_cd = c.service_type_cd
 AND (d.service_type_cd =
 NVL (p_service_cat, d.service_type_cd)
 OR INSTR (p_service_cat, d.service_type_cd) > 0)
 AND a.bill_asst_no IS NULL
 AND a.del_flag = 'N'
 AND b.vessel_no = p_vessel_no;

 IF l_counter > 0
 THEN
 SELECT key_gen_proc (SYSDATE,
 'ASS',
 'VS_TH_BILL_ASST_ST',
 'BILL_ASST_NO')
 INTO p_trn_cd
 FROM DUAL;
 END IF;

 FOR i
 IN (SELECT b.zone_id,
 b.vessel_no,
 NVL ( (SELECT party_cd
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = a.priority_vessel_no),
 a.party_cd) p_code,
 d.service_type_cd,
 e.status_foreign_coastal foreign_coastal,
 e.status_foreign_coastal curr_foreign_coastal_status,
 e.vessel_type,
 e.grt_mt,
 e.reduced_grt_mt,
 f.anchorage_dt,
 NVL (f.anchorage_dt, e.expected_arrival_date)
 expected_arrival_date,
 e.imo_number,
 a.calinv_vcn,
 a.serv_req_id,
 a.serv_req_amendment_no,
 a.party_cd,
 a.service_cd,
 a.status_foreign_coastal,
 a.ref_serv_req_id,
 a.total_qty,
 a.uom_cd,
 a.status_flag,
 a.del_flag,
 a.rate_cd,
 a.no_of_tug_barge,
 a.port_conv_flag,
 a.loc_cat_cd1,
 a.loc_cat_cd2,
 a.location_cd1,
 a.location_cd2,
 a.remarks,
 a.cold_move_flag,
 a.berth_type_flag,
 a.port_premisis_flag,
 a.owned_by_port_flag,
 a.ballast_reship_unship_flag,
 a.cargo_tonnage,
 a.deck_cargo_tonnage,
 a.last_visit_dt,
 a.towage_flag,
 a.wharf_crane_avl_flag,
 a.nw_period_hday_flag,
 a.priority_vessel_no,
 a.created_by,
 a.created_on,
 a.modified_by,
 a.modified_on,
 a.start_date,
 a.end_date,
 a.cancel_service_cd,
 a.more_than_10ton_flag,
 a.harbour_type,
 'N' not_utilized_flag,
 i.man_loc_cd,
 e.cancel_flag,
 e.mt_mv
 FROM vs_td_service_plan a,
 vs_th_service_plan b,
 vs_m_services c,
 vs_m_servicetype d,
 vs_vsinfo_endr_vw e,
 vs_t_vessel_arrival f,
 vs_mh_locmaster i
 WHERE a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 AND f.calinv_vcn(+) = b.calinv_vcn
 AND b.vessel_no = e.vessel_no
 AND i.location_cd(+) = a.location_cd2
 AND d.service_type_cd = c.service_type_cd
 AND a.bill_asst_no IS NULL
 AND a.del_flag = 'N'
 AND b.vessel_no = p_vessel_no
 AND a.party_cd = p_party_cd
 AND (d.service_type_cd =
 NVL (p_service_cat, d.service_type_cd)
 OR INSTR (p_service_cat, d.service_type_cd) > 0)
 AND a.serv_req_amendment_no =
 (SELECT MAX (c.serv_req_amendment_no)
 FROM vs_td_service_plan c
 WHERE c.serv_req_id = a.serv_req_id
 AND c.calinv_vcn = a.calinv_vcn))
 LOOP
 /************************************************* end ************************************************/
 IF UPPER (i.service_type_cd) = 'ST/8'
 THEN /******************FOR TUG HIRE***********************/
 vs_tug_hire_calc_proc (i.vessel_no,
 i.zone_id,
 i.service_cd,
 i.foreign_coastal,
 i.no_of_tug_barge,
 i.start_date,
 i.end_date,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.cancel_service_cd,
 i.created_on,
 i.not_utilized_flag,
 i.serv_req_id,
 i.cancel_flag);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/3'
 THEN /******************FOR Port Dues***********************/
 vs_port_dues_calc_proc (i.start_date,
 i.service_cd,
 i.imo_number,
 i.vessel_no,
 i.vessel_type,
 i.ballast_reship_unship_flag,
 i.grt_mt,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.reduced_grt_mt,
 i.foreign_coastal,
 i.cancel_flag,
 i.serv_req_id,
 i.curr_foreign_coastal_status,
 p_cal_type,
 i.mt_mv);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/5'
 THEN /******************FOR Berth Hire***********************/
 vs_berthhire_calc_proc (i.service_cd,
 i.zone_id,
 i.foreign_coastal,
 i.grt_mt,
 i.vessel_type,
 i.berth_type_flag,
 i.port_premisis_flag,
 i.wharf_crane_avl_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.start_date,
 i.end_date,
 i.cancel_service_cd,
 i.vessel_no,
 i.cancel_flag,
 i.serv_req_id,
 i.location_cd2,
 i.mt_mv);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/23'
 THEN
 /******************FOR Miscellaneous Berth Hire***********************/
 vs_misc_berthhire_calc_proc (i.service_cd,
 i.zone_id,
 i.foreign_coastal,
 i.grt_mt,
 i.vessel_type,
 i.berth_type_flag,
 i.port_premisis_flag,
 i.wharf_crane_avl_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.start_date,
 i.end_date,
 i.cancel_service_cd,
 i.vessel_no,
 i.cancel_flag,
 i.serv_req_id,
 i.location_cd2,
 i.mt_mv);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/6'
 THEN /******************FOR Anchorage***********************/
 vs_anchorage_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.start_date,
 i.end_date,
 i.grt_mt,
 i.berth_type_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 'O', --i.harbour_type,
 i.cancel_flag,
 i.serv_req_id,
 l_anch_flg);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/24'
 THEN /******************FOR Misc Anchorage***********************/
 vs_misc_anchorage_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.start_date,
 i.end_date,
 i.grt_mt,
 i.berth_type_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.harbour_type,
 i.cancel_flag,
 i.serv_req_id);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/4'
 THEN /******************FOR Pilotage***********************/
 vs_pilotage_calc_proc (i.vessel_no,
 i.service_cd,
 i.zone_id,
 i.foreign_coastal,
 i.owned_by_port_flag,
 i.cold_move_flag,
 i.grt_mt,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.start_date,
 i.cancel_service_cd,
 i.created_on,
 i.not_utilized_flag,
 i.serv_req_id,
 i.cancel_flag);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/21'
 THEN
 /******************FOR Miscellaneous Pilotage***********************/
 vs_misc_pilotage_calc_proc (i.vessel_no,
 i.service_cd,
 i.zone_id,
 i.foreign_coastal,
 i.owned_by_port_flag,
 i.cold_move_flag,
 i.grt_mt,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.start_date,
 i.cancel_service_cd,
 i.created_on,
 i.not_utilized_flag,
 i.serv_req_id,
 i.cancel_flag,
 i.total_qty);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/19'
 THEN /******************FOR Lighterage***********************/
 vs_lighterage_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.start_date,
 i.end_date,
 i.grt_mt,
 i.berth_type_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.cancel_flag,
 i.serv_req_id);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/7'
 THEN /******************FOR Shifting***********************/
 vs_shifting_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.owned_by_port_flag,
 i.cold_move_flag,
 i.location_cd1,
 i.location_cd2,
 i.grt_mt,
 i.start_date,
 i.end_date,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.cancel_flag,
 i.serv_req_id);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/9'
 THEN /******************FOR Water Supply***********************/
 vs_water_supply_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.uom_cd,
 i.start_date,
 i.total_qty,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.cancel_service_cd,
 i.no_of_tug_barge,
 i.created_on,
 i.end_date,
 i.cancel_flag,
 i.serv_req_id);
 END IF;

 FOR j
 IN (SELECT *
 FROM vs_tmp_bill_cal_tab
 WHERE service_cd = i.service_cd
 AND serv_req_id = i.serv_req_id)
 LOOP
 IF j.trn_type = 'N'
 THEN
 l_normal_amt := l_normal_amt + j.amt;
 l_rate := j.rate;
 ELSIF j.trn_type = 'L'
 THEN
 l_levy_amt := l_levy_amt + j.amt;

 INSERT INTO vs_tdofd_asst_levy_st (bill_asst_no,
 asst_sl_no,
 levy_sl_no,
 rate_cd,
 levy_cd,
 levy_amt,
 created_by,
 created_on,
 serv_req_id,
 serv_req_amendment_no)
 VALUES (p_trn_cd,
 l_loop_counter,
 j.code_sl,
 j.rate_cd,
 j.code,
 j.amt,
 'ADMIN',
 SYSDATE,
 i.serv_req_id,
 i.serv_req_amendment_no);
 ELSIF j.trn_type = 'E'
 THEN
 l_exemption_amt := l_exemption_amt + j.amt;

 INSERT INTO vs_tdofd_asst_exemption_st (bill_asst_no,
 asst_sl_no,
 exmp_sl_no,
 rate_cd,
 exem_rate_cd,
 exmp_amt,
 created_by,
 created_on,
 serv_req_id,
 serv_req_amendment_no)
 VALUES (p_trn_cd,
 l_loop_counter,
 j.code_sl,
 j.rate_cd,
 j.code,
 j.amt,
 'ADMIN',
 SYSDATE,
 i.serv_req_id,
 i.serv_req_amendment_no);
 ELSIF j.trn_type = 'D'
 THEN
 NULL;
 ELSIF j.trn_type = 'R'
 THEN
 NULL;
 ELSIF j.trn_type = 'U'
 THEN
 l_not_util_amt := l_not_util_amt + j.amt;
 l_rate := j.rate;
 ELSIF j.trn_type = 'O'
 THEN
 l_other_amt := l_other_amt + j.amt;
 ELSIF j.trn_type = 'C'
 THEN
 l_cancellation_amt := l_cancellation_amt + j.amt;
 l_rate := j.rate;
 END IF;

 IF j.trn_type = 'E'
 THEN
 l_tot_amt := l_tot_amt - j.amt;
 ELSE
 l_tot_amt := l_tot_amt + j.amt;
 END IF;

 l_rate_cd := j.rate_cd;
 END LOOP;

 /********************************** DREDGING LEVY CALCULATION *****************************/
 IF UPPER (i.service_type_cd) = 'ST/3'
 THEN /******************FOR Port Dues***********************/
 BEGIN
 SELECT port_dues_per, man_loc_cd
 INTO l_port_dues_per, l_man_loc_cd
 FROM ( SELECT a.port_dues_per, b.man_loc_cd
 FROM vs_t_capt_dredging_levy a,
 vs_mh_locmaster b
 WHERE a.location_cd = b.location_cd
 AND a.location_cd IN
 (SELECT DISTINCT location_cd2
 FROM vs_td_service_plan a,
 vs_th_service_plan b
 WHERE a.calinv_vcn =
 b.calinv_vcn
 AND a.location_cd2 IS NOT NULL
 /*AND a.vessel_rotation =
 i.vessel_rotation*/
 AND a.del_flag = 'N'
 AND a.party_cd =
 p_party_cd
 AND b.vessel_no =
 p_vessel_no
 AND a.serv_req_amendment_no =
 (SELECT MAX(c.serv_req_amendment_no)
 FROM vs_td_service_plan c
 WHERE c.serv_req_id =
 a.serv_req_id
 AND c.calinv_vcn =
 a.calinv_vcn))
 ORDER BY port_dues_per
 + pilotage_per
 + berth_hire_per)
 WHERE ROWNUM = 1;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_port_dues_per := 0;
 END;

 l_dredging_levy := l_tot_amt /*l_normal_amt*/
 * (l_port_dues_per / 100);
 ELSIF UPPER (i.service_type_cd) = 'ST/5'
 THEN /******************FOR Berth Hire***********************/
 BEGIN
 SELECT berth_hire_per
 INTO l_berth_hire_per
 FROM vs_t_capt_dredging_levy
 WHERE location_cd = i.location_cd2;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_berth_hire_per := 0;
 END;

 l_dredging_levy :=
 (l_normal_amt + l_levy_amt + ABS (l_exemption_amt))
 * (l_berth_hire_per / 100); /*l_normal_amt*/
 ELSIF UPPER (i.service_type_cd) = 'ST/4'
 THEN /******************FOR Pilotage***********************/
 BEGIN
 SELECT pilotage_per, man_loc_cd
 INTO l_pilotage_per, l_man_loc_cd
 FROM ( SELECT a.pilotage_per, b.man_loc_cd
 FROM vs_t_capt_dredging_levy a,
 vs_mh_locmaster b
 WHERE a.location_cd = b.location_cd
 AND a.location_cd IN
 (SELECT DISTINCT location_cd2
 FROM vs_td_service_plan a,
 vs_th_service_plan b
 WHERE a.calinv_vcn =
 b.calinv_vcn
 AND a.location_cd2 IS NOT NULL
 /*AND a.vessel_rotation =
 i.vessel_rotation*/
 AND a.del_flag = 'N'
 AND a.party_cd =
 p_party_cd
 AND b.vessel_no =
 p_vessel_no
 AND a.serv_req_amendment_no =
 (SELECT MAX(c.serv_req_amendment_no)
 FROM vs_td_service_plan c
 WHERE c.serv_req_id =
 a.serv_req_id
 AND c.calinv_vcn =
 a.calinv_vcn))
 ORDER BY port_dues_per
 + pilotage_per
 + berth_hire_per)
 WHERE ROWNUM = 1;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_pilotage_per := 0;
 END;

 l_dredging_levy := l_tot_amt /*l_normal_amt*/
 * (l_pilotage_per / 100);
 END IF;

 /******************************************** END **************************************/
 SELECT DECODE (i.service_cd,
 'S/13', 'S/11',
 'S/12', 'S/11',
 'S/107', 'S/49',
 'S/108', 'S/50',
 i.service_cd)
 || ','
 || i.foreign_coastal
 || ','
 || DECODE (i.service_cd || i.vessel_type,
 'S/9VT/24', i.vessel_type,
 'ALL')
 INTO gl_param_str
 FROM DUAL;

 /* IF p_cal_type = 'A'
 THEN*/
 SELECT pval
 INTO l_pass_vesl
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.PASSENGERVESSEL';

 INSERT INTO vs_td_bill_asst_st (
 bill_asst_no,
 asst_sl_no,
 serv_req_id,
 serv_req_amendment_no,
 service_cd,
 rate_cd,
 basic_amt,
 exmp_amt,
 levy_amt,
 bill_amt,
 bill_paid_amt,
 created_by,
 created_on,
 port_conv_flag,
 dredging_levy,
 ousting_prio_chrg,
 cancel_amt,
 berth_hire_hour,
 port_dues_trip,
 not_util_amt,
 gl_code,
 loc_cd_to,
 rate,
 hour_calc_st_dt,
 hour_calc_end_dt,
 penalty_amt,
 ser_wise_ex_rate,
 dtl_remarks
 )
 VALUES (
 p_trn_cd,
 l_loop_counter,
 i.serv_req_id,
 i.serv_req_amendment_no,
 i.service_cd,
 l_rate_cd,
 l_normal_amt,
 ABS (l_exemption_amt),
 l_levy_amt,
 CASE
 WHEN UPPER (i.service_type_cd) IN
 ('ST/3', 'ST/5', 'ST/4')
 AND INSTR (l_pass_vesl, i.vessel_type || ',') >
 0
 THEN
 ( l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt)
 - ( l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt)
 * SUBSTR (l_pass_vesl, INSTR (l_pass_vesl,
 ',',
 -1,
 1)
 + 1)
 / 100
 ELSE
 l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt
 END,
 0,
 'ADMIN',
 SYSDATE,
 NVL (i.owned_by_port_flag, 'N'),
 CEIL (l_dredging_levy),
 l_other_amt,
 l_cancellation_amt,
 CASE
 WHEN UPPER (i.service_cd) IN
 ('S/9',
 'S/40',
 'S/41',
 'S/42',
 'S/43',
 'S/44',
 'S/45',
 'S/18',
 'S/31',
 'S/34',
 'S/35',
 'S/52',
 'S/53',
 'S/54',
 'S/55',
 'S/56',
 'S/57',
 'S/58',
 'S/59',
 'S/60',
 'S/13')
 THEN
 CEIL (
 ROUND ( (i.end_date - i.start_date) * 24, 2)
 )
 WHEN UPPER (i.service_cd) IN
 ('S/47', 'S/15', 'S/16', 'S/32', 'S/33')
 THEN
 g_normal_hour * 1
 + (g_night_hour + g_holiday_hour) * 1.5
 ELSE
 i.total_qty
 END,
 g_port_dues_trip,
 0,
 func_get_gl_code (gl_param_str),
 CASE
 WHEN UPPER (i.service_cd) IN ('S/9')
 THEN
 i.man_loc_cd
 ELSE
 NVL (l_man_loc_cd, i.man_loc_cd)
 END,
 l_rate,
 i.start_date,
 i.end_date,
 CASE
 WHEN SUBSTR (i.vessel_no, 1, 2) = 'ZB'
 AND SYSDATE > NVL ( /*(SELECT berthing_date
 FROM vs_vsinfo_vw
 WHERE vessel_no = i.vessel_no)*/
 i.start_date, SYSDATE)
 THEN
 CEIL(FLOOR (
 SYSDATE - NVL ( /*(SELECT berthing_date
 FROM vs_vsinfo_vw
 WHERE vessel_no =
 i.vessel_no)*/
 i.start_date, SYSDATE)
 )
 * 16.25
 * (CASE
 WHEN UPPER (i.service_type_cd) IN
 ('ST/3', 'ST/5', 'ST/4')
 AND i.vessel_type =
 SUBSTR (
 l_pass_vesl,
 1,
 INSTR (l_pass_vesl,
 ',')
 - 1
 )
 THEN
 ( l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt)
 - ( l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt)
 * SUBSTR (
 l_pass_vesl,
 INSTR (l_pass_vesl, ',')
 + 1
 )
 / 100
 ELSE
 l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt
 END)
 / (365 * 100))
 ELSE
 0
 END,
 CASE
 WHEN g_ser_wise_ex_rate = 1 THEN 0
 ELSE g_ser_wise_ex_rate
 END,
 SUBSTR (g_holiday_list,
 1,
 LENGTH (g_holiday_list) - 1)
 );

 g_port_dues_trip := NULL;
 l_other_amt := 0;
 l_levy_amt := 0;
 l_normal_amt := 0;
 l_exemption_amt := 0;
 l_tot_amt := 0;
 l_dredging_levy := 0;
 l_cancellation_amt := 0;
 l_detention_amt := 0;
 l_not_util_amt := 0;
 l_rate_cd := NULL;
 l_detention_sl_no := 0;

 IF l_loop_counter = l_counter
 THEN
 INSERT INTO vs_th_bill_asst_st (bill_asst_no,
 bill_asst_dt,
 vessel_no,
 party_cd,
 status_foreign_coastal,
 total_bill_due_amt,
 exchange_sl_no,
 created_by,
 created_on,
 zone_id,
 calinv_vcn,
 asst_reasst_flag)
 VALUES (p_trn_cd,
 SYSDATE,
 i.vessel_no,
 i.p_code,
 i.foreign_coastal,
 0,
 vs_exchance_rate (i.vessel_no),
 'ADMIN',
 SYSDATE,
 i.zone_id,
 i.calinv_vcn,
 p_cal_type);
 END IF;

 l_loop_counter := l_loop_counter + 1;
 END LOOP;

 COMMIT;
 END vs_service_asst_calc_proc;

 PROCEDURE vs_service_endr_calc_proc (
 p_vessel_no VARCHAR2,
 p_cal_type CHAR,
 p_party_cd VARCHAR2,
 p_trn_cd OUT VARCHAR2,
 p_service_cat VARCHAR2 DEFAULT NULL
 )
 AS
 l_service_wise_amt NUMBER;
 l_counter NUMBER;
 l_loop_counter NUMBER := 1;
 l_tot_amt NUMBER := 0;
 l_levy_amt NUMBER := 0;
 l_normal_amt NUMBER := 0;
 l_exemption_amt NUMBER := 0;
 l_cancellation_amt NUMBER := 0;
 l_rate_cd VARCHAR2 (10);
 l_other_amt NUMBER := 0;
 l_shifting_per NUMBER;
 l_port_dues_per NUMBER;
 l_pilotage_per NUMBER;
 l_berth_hire_per NUMBER;
 l_dredging_levy NUMBER := 0;
 l_paid_amt NUMBER;
 l_detention_amt NUMBER := 0;
 l_not_util_amt NUMBER := 0;
 l_detention_sl_no NUMBER := 0;
 gl_param_str VARCHAR2 (100);
 l_vsl_conv_date DATE;
 l_amendment_number NUMBER;
 l_foreign_coastal_new CHAR (1);
 l_vsl_conv_flg CHAR (1);
 l_foreign_coastal_old CHAR (1);
 l_vsl_berth_date DATE;
 l_vsl_berth_flg CHAR (1);
 l_vsl_vacate_date DATE;
 l_vsl_vacate_flg CHAR (1);
 l_agt_conv_date DATE;
 l_agt_conv_flg CHAR (1);
 l_agt_berth_date DATE;
 l_agt_berth_flg CHAR (1);
 l_agt_vacate_date DATE;
 l_agt_vacate_flg CHAR (1);
 l_agent_cd_new VARCHAR2 (20);
 l_rate VARCHAR2 (20);
 l_pass_vesl VARCHAR2 (200);
 l_anch_hour NUMBER;
 l_anch_flg CHAR (1) := 'N';
 l_man_loc_cd VARCHAR2 (20);
 BEGIN
 /********************************** DREDGING LEVY CALCULATION *****************************/
 -- BEGIN
 -- SELECT port_dues_per /*, pilotage_per ,BERTH_HIRE_PER */
 -- INTO l_port_dues_per /*, l_pilotage_per ,L_BERTH_HIRE_PER */
 /* FROM ( SELECT *
 FROM vs_t_capt_dredging_levy
 WHERE location_cd IN
 (SELECT DISTINCT location_cd2
 FROM vs_td_service_actual a,
 vs_th_service_actual b
 WHERE a.calinv_vcn = b.calinv_vcn
 AND a.location_cd2 IS NOT NULL
 AND a.del_flag = 'N'
 AND a.party_cd = p_party_cd
 AND b.vessel_no = p_vessel_no
 AND a.actual_serv_amendment_no =
 (SELECT MAX(c.actual_serv_amendment_no)
 FROM vs_td_service_actual c
 WHERE c.actual_serv_id =
 a.actual_serv_id
 AND c.calinv_vcn =
 a.calinv_vcn))
 ORDER BY port_dues_per + pilotage_per + berth_hire_per)
 WHERE ROWNUM = 1;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_port_dues_per := 0;
 l_pilotage_per := 0;
 --L_BERTH_HIRE_PER := 0;
 END;*/

 /******************************************** END **************************************/

 /********************************************** Anchorage hour calc*********************/
 IF INSTR (p_service_cat, 'ST/6') > 0
 THEN
 SELECT SUM (CEIL ( (end_date - start_date) * 24))
 INTO l_anch_hour
 FROM vs_td_service_actual a,
 vs_th_service_actual b,
 vs_m_services c,
 vs_m_servicetype d
 WHERE a.actual_serv_amendment_no =
 (SELECT MAX (c.actual_serv_amendment_no)
 FROM vs_td_service_actual c
 WHERE c.actual_serv_id = a.actual_serv_id
 AND c.calinv_vcn = a.calinv_vcn)
 AND a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 --AND a.party_cd = p_party_cd
 AND d.service_type_cd = c.service_type_cd
 AND d.service_type_cd = 'ST/6'
 AND a.bill_endr_no IS NULL
 AND a.del_flag = 'N'
 AND b.vessel_no = p_vessel_no;

 IF l_anch_hour > 12
 THEN
 l_anch_flg := 'Y';
 ELSE
 l_anch_flg := 'N';
 END IF;
 END IF;

 /*************************************************** end *******************************/
 SELECT COUNT ( * )
 INTO l_counter
 FROM vs_td_service_actual a,
 vs_th_service_actual b,
 vs_m_services c,
 vs_m_servicetype d
 WHERE a.actual_serv_amendment_no =
 (SELECT MAX (c.actual_serv_amendment_no)
 FROM vs_td_service_actual c
 WHERE c.actual_serv_id = a.actual_serv_id
 AND c.calinv_vcn = a.calinv_vcn)
 AND a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 AND a.party_cd = p_party_cd
 AND d.service_type_cd = c.service_type_cd
 AND (d.service_type_cd =
 NVL (p_service_cat, d.service_type_cd)
 OR INSTR (p_service_cat, d.service_type_cd) > 0)
 AND a.bill_endr_no IS NULL
 AND a.del_flag = 'N'
 AND b.vessel_no = p_vessel_no;

 IF l_counter > 0
 THEN
 SELECT key_gen_proc (SYSDATE,
 'END',
 'VS_TH_BILL_ENDR_ST',
 'BILL_ENDR_NO')
 INTO p_trn_cd
 FROM DUAL;
 END IF;

 FOR i
 IN (SELECT b.zone_id,
 b.vessel_no,
 a.party_cd p_code,
 d.service_type_cd,
 g.status_foreign_coastal foreign_coastal,
 e.status_foreign_coastal curr_foreign_coastal_status,
 e.vessel_type,
 e.grt_mt,
 e.reduced_grt_mt,
 f.anchorage_dt,
 NVL (f.anchorage_dt, e.expected_arrival_date)
 expected_arrival_date,
 e.imo_number,
 a.ref_calinv_vcn,
 a.actual_serv_id serv_req_id,
 a.actual_serv_amendment_no serv_req_amendment_no,
 a.party_cd,
 CASE
 WHEN a.service_cd IN ('S/50', 'S/108')
 AND SUBSTR (vs_process_or_not (a.party_cd,
 a.calinv_vcn,
 b.vessel_no,
 p_service_cat,
 a.vessel_rotation),
 1,
 1) = 'N'
 THEN
 'S/11'
 ELSE
 a.service_cd
 END
 service_cd,
 a.status_foreign_coastal,
 a.ref_serv_req_id,
 a.total_qty,
 a.uom_cd,
 a.status_flag,
 a.del_flag,
 a.rate_cd,
 a.no_of_tug_barge,
 a.port_conv_flag,
 a.loc_cat_cd1,
 a.loc_cat_cd2,
 a.location_cd1,
 a.location_cd2,
 a.remarks,
 a.cold_move_flag,
 a.berth_type_flag,
 a.port_premisis_flag,
 a.owned_by_port_flag,
 a.ballast_reship_unship_flag,
 a.cargo_tonnage,
 a.deck_cargo_tonnage,
 a.last_visit_dt,
 a.towage_flag,
 a.wharf_crane_avl_flag,
 a.nw_period_hday_flag,
 a.priority_vessel_no,
 a.created_by,
 a.created_on,
 a.modified_by,
 a.modified_on,
 g.start_date,
 g.end_date,
 NULL cancel_service_cd,
 a.more_than_10ton_flag,
 a.harbour_type,
 NVL (a.not_utilized_flag, 'N') not_utilized_flag,
 h.man_loc_cd,
 NVL (a.not_utilized_flag, e.cancel_flag) cancel_flag,
 a.vessel_rotation,
 NVL (a.pay_or_not, 'Y') pay_or_not,
 vs_process_or_not (a.party_cd,
 a.calinv_vcn,
 b.vessel_no,
 p_service_cat,
 a.vessel_rotation)
 process_flg,
 e.mt_mv
 FROM vs_td_service_actual a,
 vs_th_service_actual b,
 vs_m_services c,
 vs_m_servicetype d,
 vs_vsinfo_endr_vw e,
 vs_t_vessel_arrival f,
 vs_mh_locmaster h,
 table(vs_vessel_conv_fn (p_vessel_no,
 p_party_cd,
 p_service_cat)) g
 WHERE a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 AND f.calinv_vcn(+) = a.calinv_vcn
 AND a.calinv_vcn = e.calinv_vcn
 AND d.service_type_cd = c.service_type_cd
 AND h.location_cd(+) = a.location_cd2
 AND a.party_cd = p_party_cd
 AND b.vessel_no = p_vessel_no
 AND a.bill_endr_no IS NULL
 AND g.actual_serv_id = a.actual_serv_id
 AND a.del_flag = 'N'
 AND (d.service_type_cd =
 NVL (p_service_cat, d.service_type_cd)
 OR INSTR (p_service_cat, d.service_type_cd) > 0)
 AND a.actual_serv_amendment_no =
 (SELECT MAX (c.actual_serv_amendment_no)
 FROM vs_td_service_actual c
 WHERE c.actual_serv_id = a.actual_serv_id
 AND c.calinv_vcn = a.calinv_vcn))
 LOOP
 IF SUBSTR (i.process_flg, 1, 1) = 'N'
 AND i.service_cd IN ('S/49', 'S/107')
 THEN
 GOTO loop_end;
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/8'
 THEN /******************FOR TUG HIRE***********************/
 vs_tug_hire_calc_proc (i.vessel_no,
 i.zone_id,
 i.service_cd,
 i.foreign_coastal,
 i.no_of_tug_barge,
 i.start_date,
 i.end_date,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.cancel_service_cd,
 i.created_on,
 i.not_utilized_flag,
 i.serv_req_id,
 i.cancel_flag,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/3'
 THEN /******************FOR Port Dues***********************/
 vs_port_dues_calc_proc (i.start_date,
 i.service_cd,
 i.imo_number,
 i.vessel_no,
 i.vessel_type,
 i.ballast_reship_unship_flag,
 i.grt_mt,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.reduced_grt_mt,
 i.foreign_coastal,
 i.cancel_flag,
 i.serv_req_id,
 i.curr_foreign_coastal_status,
 p_cal_type,
 i.mt_mv,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/5'
 THEN /******************FOR Berth Hire***********************/
 vs_berthhire_calc_proc (i.service_cd,
 i.zone_id,
 i.foreign_coastal,
 i.grt_mt,
 i.vessel_type,
 i.berth_type_flag,
 i.port_premisis_flag,
 i.wharf_crane_avl_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.start_date,
 i.end_date,
 i.cancel_service_cd,
 i.vessel_no,
 i.cancel_flag,
 i.serv_req_id,
 i.location_cd2,
 i.mt_mv,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/23'
 THEN
 /******************FOR Miscellaneous Berth Hire***********************/
 vs_misc_berthhire_calc_proc (i.service_cd,
 i.zone_id,
 i.foreign_coastal,
 i.grt_mt,
 i.vessel_type,
 i.berth_type_flag,
 i.port_premisis_flag,
 i.wharf_crane_avl_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.start_date,
 i.end_date,
 i.cancel_service_cd,
 i.vessel_no,
 i.cancel_flag,
 i.serv_req_id,
 i.location_cd2,
 i.mt_mv,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/6'
 THEN /******************FOR Anchorage***********************/
 vs_anchorage_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.start_date,
 i.end_date,
 i.grt_mt,
 i.berth_type_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 'O', --i.harbour_type,
 i.cancel_flag,
 i.serv_req_id,
 l_anch_flg,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/24'
 THEN /******************FOR Misc Anchorage***********************/
 vs_misc_anchorage_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.start_date,
 i.end_date,
 i.grt_mt,
 i.berth_type_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.harbour_type,
 i.cancel_flag,
 i.serv_req_id,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/4'
 THEN /******************FOR Pilotage***********************/
 vs_pilotage_calc_proc (i.vessel_no,
 i.service_cd,
 i.zone_id,
 i.foreign_coastal,
 i.owned_by_port_flag,
 i.cold_move_flag,
 i.grt_mt,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.start_date,
 i.cancel_service_cd,
 i.created_on,
 i.not_utilized_flag,
 i.serv_req_id,
 i.cancel_flag,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/21'
 THEN
 /******************FOR Miscellaneous Pilotage***********************/
 vs_misc_pilotage_calc_proc (i.vessel_no,
 i.service_cd,
 i.zone_id,
 i.foreign_coastal,
 i.owned_by_port_flag,
 i.cold_move_flag,
 i.grt_mt,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.start_date,
 i.cancel_service_cd,
 i.created_on,
 i.not_utilized_flag,
 i.serv_req_id,
 i.cancel_flag,
 i.total_qty,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/19'
 THEN /******************FOR Lighterage***********************/
 vs_lighterage_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.start_date,
 i.end_date,
 i.grt_mt,
 i.berth_type_flag,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.cancel_flag,
 i.serv_req_id,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/7'
 THEN /******************FOR Shifting***********************/
 vs_shifting_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.owned_by_port_flag,
 i.cold_move_flag,
 i.location_cd1,
 i.location_cd2,
 i.grt_mt,
 i.start_date,
 i.end_date,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.cancel_flag,
 i.serv_req_id,
 i.pay_or_not);
 END IF;

 IF UPPER (i.service_type_cd) = 'ST/9'
 THEN /******************FOR Water Supply***********************/
 vs_water_supply_calc_proc (i.vessel_no,
 i.service_cd,
 i.foreign_coastal,
 i.uom_cd,
 i.start_date,
 i.total_qty,
 i.expected_arrival_date,
 i.anchorage_dt,
 i.cancel_service_cd,
 i.no_of_tug_barge,
 i.created_on,
 i.end_date,
 i.cancel_flag,
 i.serv_req_id,
 i.pay_or_not);
 END IF;

 FOR j
 IN (SELECT *
 FROM vs_tmp_bill_cal_tab
 WHERE service_cd = i.service_cd
 AND serv_req_id = i.serv_req_id)
 LOOP
 IF j.trn_type = 'N'
 THEN
 l_normal_amt := l_normal_amt + j.amt;
 l_rate := j.rate;
 ELSIF j.trn_type = 'L'
 THEN
 l_levy_amt := l_levy_amt + j.amt;

 INSERT INTO vs_tdofd_endr_levy_st (bill_endr_no,
 endr_sl_no,
 levy_sl_no,
 rate_cd,
 levy_cd,
 levy_amt,
 created_by,
 created_on,
 actual_serv_id)
 VALUES (p_trn_cd,
 l_loop_counter,
 j.code_sl,
 j.rate_cd,
 j.code,
 j.amt,
 'ADMIN',
 SYSDATE,
 i.serv_req_id);
 ELSIF j.trn_type = 'E'
 THEN
 l_exemption_amt := l_exemption_amt + j.amt;

 INSERT INTO vs_tdofd_endr_exemption_st (bill_endr_no,
 endr_sl_no,
 exmp_sl_no,
 rate_cd,
 exem_rate_cd,
 exmp_amt,
 created_by,
 created_on,
 actual_serv_id)
 VALUES (p_trn_cd,
 l_loop_counter,
 j.code_sl,
 j.rate_cd,
 j.code,
 j.amt,
 'ADMIN',
 SYSDATE,
 i.serv_req_id);
 ELSIF j.trn_type = 'D'
 THEN
 IF p_cal_type = 'E'
 THEN
 l_detention_amt := l_detention_amt + j.amt;
 l_detention_sl_no := j.code_sl;
 l_rate := j.rate || ',';

 INSERT INTO vs_tdofd_endr_detention_st (bill_endr_no,
 endr_sl_no,
 deten_sl_no,
 rate_cd,
 deten_chrg_cd,
 deten_amt,
 created_by,
 created_on,
 actual_serv_id)
 VALUES (p_trn_cd,
 l_loop_counter,
 j.code_sl,
 j.rate_cd,
 j.code,
 j.amt,
 'ADMIN',
 SYSDATE,
 i.serv_req_id);
 END IF;

 NULL;
 ELSIF j.trn_type = 'R'
 THEN
 IF p_cal_type = 'E'
 THEN
 l_detention_amt := l_detention_amt + j.amt;
 l_rate := l_rate || j.rate;

 INSERT INTO vs_tdofdd_endr_rec_deten_st (
 bill_endr_no,
 endr_sl_no,
 rec_deten_sl_no,
 deten_chrg_cd,
 recur_deten_chrg_cd,
 rec_deten_amt,
 created_by,
 created_on,
 actual_serv_id,
 deten_sl_no
 )
 VALUES (p_trn_cd,
 l_loop_counter,
 j.code_sl,
 j.sup_cd,
 j.code,
 j.amt,
 'ADMIN',
 SYSDATE,
 i.serv_req_id,
 l_detention_sl_no);
 END IF;

 NULL;
 ELSIF j.trn_type = 'U'
 THEN
 l_not_util_amt := l_not_util_amt + j.amt;
 l_rate := j.rate;
 ELSIF j.trn_type = 'O'
 THEN
 l_other_amt := l_other_amt + j.amt;
 ELSIF j.trn_type = 'C'
 THEN
 l_cancellation_amt := l_cancellation_amt + j.amt;
 l_rate := j.rate;
 END IF;

 IF j.trn_type = 'E'
 THEN
 l_tot_amt := l_tot_amt - j.amt;
 ELSE
 l_tot_amt := l_tot_amt + j.amt;
 END IF;

 l_rate_cd := j.rate_cd;
 END LOOP;

 DELETE FROM vs_tmp_bill_cal_tab;

 /********************************** DREDGING LEVY CALCULATION *****************************/
 IF UPPER (i.service_type_cd) = 'ST/3' AND i.cancel_flag = 'N'
 THEN /******************FOR Port Dues***********************/
 BEGIN
 SELECT port_dues_per, man_loc_cd
 INTO l_port_dues_per, l_man_loc_cd
 FROM ( SELECT a.port_dues_per, b.man_loc_cd
 FROM vs_t_capt_dredging_levy a,
 vs_mh_locmaster b
 WHERE a.location_cd = b.location_cd
 AND a.location_cd IN
 (SELECT DISTINCT location_cd2
 FROM vs_td_service_actual a,
 vs_th_service_actual b
 WHERE a.calinv_vcn =
 b.calinv_vcn
 AND a.location_cd2 IS NOT NULL
 /*AND a.vessel_rotation =
 i.vessel_rotation*/
 AND a.del_flag = 'N'
 --AND a.party_cd = p_party_cd
 AND b.vessel_no =
 p_vessel_no
 AND a.actual_serv_amendment_no =
 (SELECT MAX(c.actual_serv_amendment_no)
 FROM vs_td_service_actual c
 WHERE c.actual_serv_id =
 a.actual_serv_id
 AND c.calinv_vcn =
 a.calinv_vcn))
 ORDER BY port_dues_per
 + pilotage_per
 + berth_hire_per)
 WHERE ROWNUM = 1;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_port_dues_per := 0;
 END;

 l_dredging_levy := l_tot_amt /*l_normal_amt*/
 * (l_port_dues_per / 100);
 ELSIF UPPER (i.service_type_cd) = 'ST/5' AND i.cancel_flag = 'N'
 THEN /******************FOR Berth Hire***********************/
 BEGIN
 SELECT berth_hire_per
 INTO l_berth_hire_per
 FROM vs_t_capt_dredging_levy
 WHERE location_cd = i.location_cd2;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_berth_hire_per := 0;
 END;

 l_dredging_levy := /*g_berthhire_amt */
 (l_normal_amt + l_levy_amt + ABS (l_exemption_amt))
 * (l_berth_hire_per / 100);
 ELSIF UPPER (i.service_type_cd) = 'ST/4' AND i.cancel_flag = 'N'
 THEN /******************FOR Pilotage***********************/
 BEGIN
 SELECT pilotage_per, man_loc_cd
 INTO l_pilotage_per, l_man_loc_cd
 FROM ( SELECT a.pilotage_per, b.man_loc_cd
 FROM vs_t_capt_dredging_levy a,
 vs_mh_locmaster b
 WHERE a.location_cd = b.location_cd
 AND a.location_cd IN
 (SELECT DISTINCT location_cd2
 FROM vs_td_service_actual a,
 vs_th_service_actual b
 WHERE a.calinv_vcn =
 b.calinv_vcn
 AND a.location_cd2 IS NOT NULL
 AND a.vessel_rotation =
 i.vessel_rotation
 AND a.del_flag = 'N'
 --AND a.party_cd = p_party_cd
 AND b.vessel_no =
 p_vessel_no
 AND a.actual_serv_amendment_no =
 (SELECT MAX(c.actual_serv_amendment_no)
 FROM vs_td_service_actual c
 WHERE c.actual_serv_id =
 a.actual_serv_id
 AND c.calinv_vcn =
 a.calinv_vcn))
 ORDER BY port_dues_per
 + pilotage_per
 + berth_hire_per)
 WHERE ROWNUM = 1;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_pilotage_per := 0;
 END;

 l_dredging_levy := /*l_tot_amt*/
 l_normal_amt * (l_pilotage_per / 100);
 END IF;

 /******************************************** END **************************************/
 SELECT DECODE (i.service_cd,
 'S/13', 'S/11',
 'S/12', 'S/11',
 'S/107', 'S/49',
 'S/108', 'S/50',
 i.service_cd)
 || ','
 || i.foreign_coastal
 || ','
 || DECODE (i.service_cd || i.vessel_type,
 'S/9VT/24', i.vessel_type,
 'ALL')
 INTO gl_param_str
 FROM DUAL;

 SELECT pval
 INTO l_pass_vesl
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.PASSENGERVESSEL';

 INSERT INTO vs_td_bill_endr_st (
 bill_endr_no,
 endr_sl_no,
 actual_serv_id,
 service_cd,
 rate_cd,
 basic_amt,
 exmp_amt,
 levy_amt,
 bill_amt,
 bill_paid_amt,
 created_by,
 created_on,
 port_conv_flag,
 dredging_levy,
 ousting_prio_chrg,
 cancel_amt,
 berth_hire_hour,
 port_dues_trip,
 detention_amt,
 not_util_amt,
 gl_code,
 actual_party_cd,
 loc_cd_to,
 rate,
 cancel_flag,
 hour_calc_st_dt,
 hour_calc_end_dt,
 fc_flag,
 ser_wise_ex_rate,
 dtl_remarks
 )
 VALUES (
 p_trn_cd,
 l_loop_counter,
 i.serv_req_id,
 i.service_cd,
 l_rate_cd,
 l_normal_amt,
 ABS (l_exemption_amt),
 l_levy_amt,
 CASE
 WHEN UPPER (i.service_type_cd) IN
 ('ST/3', 'ST/5', 'ST/4')
 AND INSTR (l_pass_vesl, i.vessel_type || ',') >
 0
 THEN
 ( l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt
 + l_detention_amt
 + l_not_util_amt)
 - ( l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt
 + l_detention_amt
 + l_not_util_amt)
 * SUBSTR (l_pass_vesl, INSTR (l_pass_vesl,
 ',',
 -1,
 1)
 + 1)
 / 100
 ELSE
 l_normal_amt
 + l_levy_amt
 - l_exemption_amt
 + l_other_amt
 + CEIL (l_dredging_levy)
 + l_cancellation_amt
 + l_detention_amt
 + l_not_util_amt
 END,
 0,
 'ADMIN',
 SYSDATE,
 NVL (i.owned_by_port_flag, 'N'),
 CEIL (l_dredging_levy),
 l_other_amt,
 l_cancellation_amt,
 CASE
 WHEN UPPER (i.service_cd) = 'S/9'
 AND i.anchorage_dt IS NULL
 AND i.cancel_flag = 'Y'
 THEN
 24
 WHEN UPPER (i.service_cd) IN
 ('S/9',
 'S/40',
 'S/41',
 'S/42',
 'S/43',
 'S/44',
 'S/45',
 'S/18',
 'S/31',
 'S/34',
 'S/35',
 'S/52',
 'S/53',
 'S/54',
 'S/55',
 'S/56',
 'S/57',
 'S/58',
 'S/59',
 'S/60',
 'S/13')
 THEN
 CEIL ( ROUND((i.end_date - i.start_date) * 24,2))
 WHEN UPPER (i.service_cd) IN
 ('S/47', 'S/15', 'S/16', 'S/32', 'S/33')
 THEN
 g_normal_hour * 1
 + (g_night_hour + g_holiday_hour) * 1.5
 ELSE
 i.total_qty
 END,
 g_port_dues_trip,
 l_detention_amt,
 l_not_util_amt,
 func_get_gl_code (gl_param_str),
 i.party_cd,
 CASE
 WHEN UPPER (i.service_cd) IN ('S/9')
 THEN
 i.man_loc_cd
 WHEN UPPER (i.service_cd) IN ('S/11')
 THEN
 SUBSTR (i.process_flg, 3)
 ELSE
 /* NVL (l_man_loc_cd, */
 i.man_loc_cd /*)*/
 END,
 l_rate,
 i.cancel_flag,
 i.start_date,
 i.end_date,
 i.foreign_coastal,
 CASE
 WHEN g_ser_wise_ex_rate = 1 THEN 0
 ELSE g_ser_wise_ex_rate
 END,
 SUBSTR (g_holiday_list,
 1,
 LENGTH (g_holiday_list) - 1)
 );

 g_port_dues_trip := NULL;
 l_other_amt := 0;
 l_levy_amt := 0;
 l_normal_amt := 0;
 l_exemption_amt := 0;
 l_tot_amt := 0;
 l_dredging_levy := 0;
 l_cancellation_amt := 0;
 l_detention_amt := 0;
 l_not_util_amt := 0;
 l_rate_cd := NULL;
 l_man_loc_cd := NULL;
 l_detention_sl_no := 0;

 <<loop_end>>
 IF l_loop_counter = l_counter
 THEN
 INSERT INTO vs_th_bill_endr_st (bill_endr_no,
 bill_endr_dt,
 vessel_no,
 party_cd,
 status_foreign_coastal,
 total_bill_due_amt,
 exchange_sl_no,
 created_by,
 created_on,
 zone_id,
 calinv_vcn)
 VALUES (p_trn_cd,
 SYSDATE,
 i.vessel_no,
 i.p_code,
 i.foreign_coastal,
 0,
 vs_exchance_rate (i.vessel_no),
 'ADMIN',
 SYSDATE,
 i.zone_id,
 i.ref_calinv_vcn);
 END IF;

 l_loop_counter := l_loop_counter + 1;
 END LOOP;

 COMMIT;
 END vs_service_endr_calc_proc;

 PROCEDURE vs_shifting_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_owned_by_port_flag CHAR,
 p_movement_type_flag CHAR,
 p_loc_cd_from VARCHAR2,
 p_loc_cd_to VARCHAR2,
 p_grt_mt NUMBER,
 p_start_date DATE,
 p_end_date DATE,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_exchange_rate NUMBER := 1;
 l_rate NUMBER;
 l_diff_cat_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_calc_amt NUMBER;
 l_min_charge NUMBER;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 l_loc_cat_form VARCHAR2 (10);
 l_loc_cat_to VARCHAR2 (10);
 BEGIN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd),
 DECODE (p_status_foreign_coastal,
 'C', outside_rate_inr,
 outside_rate_usd),
 rate_cd,
 NVL (
 DECODE (p_status_foreign_coastal,
 'C', inside_min_charge_inr,
 inside_min_charge_usd),
 0
 ),
 DECODE (p_status_foreign_coastal,
 'F', in_convt_usd_to_inr_flag,
 'N')
 INTO l_rate,
 l_diff_cat_rate,
 l_rate_cd,
 l_min_charge,
 l_convt_usd_to_inr_flag
 FROM vs_m_normal_rate
 WHERE service_cd = p_service_cd
 AND p_grt_mt BETWEEN min_size AND NVL (max_size, 999999999)
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (valid_from)
 AND TRUNC (
 valid_upto
 );

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 IF p_vessel_cancel IN ('Y', 'T')
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_owned_by_port_flag = 'N'
 THEN
 SELECT loc_cat_cd
 INTO l_loc_cat_form
 FROM vs_mh_locmaster
 WHERE location_cd = p_loc_cd_from;

 SELECT loc_cat_cd
 INTO l_loc_cat_to
 FROM vs_mh_locmaster
 WHERE location_cd = p_loc_cd_to;

 IF l_loc_cat_form IN ('LCAT/7', 'LCAT/5')
 AND l_loc_cat_to IN ('LCAT/7', 'LCAT/5')
 THEN
 IF l_loc_cat_form = l_loc_cat_to
 THEN
 l_calc_amt := l_rate * p_grt_mt * l_exchange_rate;
 ELSE
 l_calc_amt :=
 l_diff_cat_rate * p_grt_mt * l_exchange_rate;
 END IF;
 ELSE
 l_calc_amt := 0;
 END IF;
 ELSE
 l_calc_amt := 0;
 END IF;

 IF p_movement_type_flag = 'Y' AND l_calc_amt > 0
 THEN
 FOR i IN (SELECT unit_applicable_per, levy_cd, levy_sl
 FROM vs_m_levy_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_calc_amt * (i.unit_applicable_per) / 100,
 'L',
 i.levy_cd,
 i.levy_sl,
 NULL,
 p_serv_req_id,
 NULL);
 END LOOP;

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 CASE
 WHEN l_loc_cat_form = l_loc_cat_to
 THEN
 l_rate
 ELSE
 l_diff_cat_rate
 END
 /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 CASE
 WHEN l_loc_cat_form = l_loc_cat_to
 THEN
 l_rate
 ELSE
 l_diff_cat_rate
 END
 /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;
 END IF;
 END IF;
 END vs_shifting_calc_proc;

 PROCEDURE vs_tug_hire_calc_proc (
 p_vessel_no VARCHAR2,
 p_zone_id VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_no_of_tug_barge NUMBER,
 p_start_date DATE,
 p_end_date DATE,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_cancel_service_cd VARCHAR2,
 p_created_on DATE,
 p_not_utilized_flag CHAR,
 p_serv_req_id VARCHAR2,
 p_vessel_cancel CHAR,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 l_exchange_rate NUMBER := 1;
 l_w_st_time VARCHAR2 (10) := NULL;
 l_w_end_time VARCHAR2 (10) := NULL;
 l_w_applicable_per NUMBER := 0;
 l_h_applicable_per NUMBER := 0;
 l_n_amt NUMBER;
 l_nt_amt NUMBER;
 l_h_amt NUMBER;
 l_w_code VARCHAR2 (10);
 l_w_code_sl NUMBER (3);
 l_h_code VARCHAR2 (10);
 l_h_code_sl NUMBER (3);
 l_rate_utilized NUMBER;
 l_detention_time NUMBER;
 l_d_no NUMBER;
 l_r_d_no NUMBER;
 BEGIN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 DECODE (p_status_foreign_coastal,
 'F', in_convt_usd_to_inr_flag,
 'N'),
 DECODE (p_status_foreign_coastal,
 'C', not_utilized_inr,
 not_utilized_usd)
 rate_utilized
 INTO l_rate,
 l_rate_cd,
 l_convt_usd_to_inr_flag,
 l_rate_utilized
 FROM vs_m_normal_rate
 WHERE service_cd = p_service_cd
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (valid_from)
 AND TRUNC (
 valid_upto
 );

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 -- l_exchange_rate := vs_exchance_rate (p_vessel_no);
 BEGIN
 SELECT exchange_rate
 INTO l_exchange_rate
 FROM vs_t_usd_exchange_rate
 WHERE TRUNC (exchange_date) = TRUNC (p_start_date)
 AND del_flag = 'N';
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 SELECT a.exchange_rate
 INTO l_exchange_rate
 FROM ( SELECT exchange_rate
 FROM vs_t_usd_exchange_rate
 WHERE del_flag = 'N'
 ORDER BY exchange_date DESC) a
 WHERE ROWNUM = 1;
 END;
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 IF p_vessel_cancel IN ('Y') --, 'T')
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_cancel_service_cd IS NULL
 OR (p_start_date - p_created_on) * 24 < 6
 THEN
 IF p_not_utilized_flag = 'Y'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_rate_utilized
 * NVL (p_no_of_tug_barge, 1)
 * l_exchange_rate,
 'U',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate_utilized
 /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 g_holiday_hour := 0;
 g_night_hour := 0;
 g_normal_hour := 0;

 FOR i IN (SELECT period_from,
 period_to,
 unit_applicable_per,
 non_work_prd_hld_flag,
 levy_cd,
 levy_sl
 FROM vs_m_levy_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 IF i.non_work_prd_hld_flag = 'W'
 THEN
 l_w_st_time := i.period_from;
 l_w_end_time := i.period_to;
 l_w_applicable_per := i.unit_applicable_per;
 l_w_code := i.levy_cd;
 l_w_code_sl := i.levy_sl;
 ELSIF i.non_work_prd_hld_flag = 'H'
 THEN
 l_h_applicable_per := i.unit_applicable_per;
 l_h_code := i.levy_cd;
 l_h_code_sl := i.levy_sl;
 END IF;
 END LOOP;

 g_holiday_list := NULL;
 holiday_nonholiday_div_proc (p_start_date,
 p_end_date,
 p_zone_id,
 l_w_st_time,
 l_w_end_time);

 IF g_normal_hour > 0
 THEN
 IF l_h_applicable_per > 0
 THEN
 l_n_amt :=
 l_rate
 * NVL (p_no_of_tug_barge, 1)
 * g_normal_hour
 * l_exchange_rate;

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_n_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 ELSE
 l_n_amt :=
 l_rate
 * NVL (p_no_of_tug_barge, 1)
 * (g_normal_hour + g_holiday_hour)
 * l_exchange_rate;

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_n_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 END IF;
 END IF;

 IF g_night_hour > 0
 THEN
 --l_nt_amt := L_RATE*P_NO_OF_TUG_BARGE*g_night_hour*L_EXCHANGE_RATE + (L_EXCHANGE_RATE*L_RATE*P_NO_OF_TUG_BARGE*g_night_hour)*(l_w_applicable_per/100);
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 ( l_exchange_rate
 * l_rate
 * NVL (p_no_of_tug_barge, 1)
 * g_night_hour)
 * (l_w_applicable_per / 100),
 'L',
 l_w_code,
 l_w_code_sl,
 NULL,
 p_serv_req_id,
 NULL
 );

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_rate
 * NVL (p_no_of_tug_barge, 1)
 * g_night_hour
 * l_exchange_rate,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate
 /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 END IF;

 IF g_holiday_hour > 0 AND l_h_applicable_per > 0
 THEN
 --l_h_amt := L_RATE*P_NO_OF_TUG_BARGE*g_holiday_hour*L_EXCHANGE_RATE + (L_EXCHANGE_RATE*L_RATE*P_NO_OF_TUG_BARGE*g_holiday_hour)*(l_h_applicable_per/100);
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 ( l_exchange_rate
 * l_rate
 * NVL (p_no_of_tug_barge, 1)
 * g_holiday_hour)
 * (l_h_applicable_per / 100),
 'L',
 l_h_code,
 l_h_code_sl,
 NULL,
 p_serv_req_id,
 NULL
 );

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_rate
 * NVL (p_no_of_tug_barge, 1)
 * g_holiday_hour
 * l_exchange_rate,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate
 /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 END IF;
 /*BEGIN
 SELECT SUM((END_TIME-START_TIME)*24*60) INTO L_DETENTION_TIME FROM VS_TD_DETENTION
 WHERE SERV_REQ_ID = P_SERV_REQ_ID;
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 L_DETENTION_TIME := 0;
 END;
 IF L_DETENTION_TIME > 0 THEN

 FOR I IN
 (SELECT A.DETEN_CHRG_CD,A.DETEN_CHRG_SL,A.UNIT_APPLICABLE_PER ,
 DECODE(P_STATUS_FOREIGN_COASTAL,'C',A.DETEN_CHRG_INR,A.DETEN_CHRG_USD) RATE
 FROM VS_M_DETENTION_RATE A
 WHERE
 A.RATE_CD = L_RATE_CD)
 LOOP
 INSERT INTO VS_TMP_BILL_CAL_TAB VALUES(P_SERVICE_CD,L_RATE_CD,I.RATE*P_NO_OF_TUG_BARGE*L_EXCHANGE_RATE,'D'
 ,I.DETEN_CHRG_CD,I.DETEN_CHRG_SL,NULL,P_SERV_REQ_ID,NULL);
 FOR J IN
 (SELECT B.RECUR_DETEN_CHRG_CD,B.RECUR_SL,B.UNIT_APPLICABLE_PER ,
 DECODE(P_STATUS_FOREIGN_COASTAL,'C',B.RECUR_DETEN_CHRG_INR,B.RECUR_DETEN_CHRG_USD) RATE
 FROM VS_M_RECUR_DETEN_RATE B
 WHERE
 B.DETEN_CHRG_CD = I.DETEN_CHRG_CD)
 LOOP
 DETENTION_TIME_CALC_PROC(L_DETENTION_TIME
 ,I.UNIT_APPLICABLE_PER,J.UNIT_APPLICABLE_PER,L_D_NO,L_R_D_NO);
 IF L_R_D_NO > 0 THEN
 INSERT INTO VS_TMP_BILL_CAL_TAB VALUES(P_SERVICE_CD,L_RATE_CD,J.RATE*L_R_D_NO*P_NO_OF_TUG_BARGE*L_EXCHANGE_RATE,'R'
 ,J.RECUR_DETEN_CHRG_CD,J.RECUR_SL,I.DETEN_CHRG_CD,P_SERV_REQ_ID,NULL);
 END IF;
 END LOOP;
 END LOOP;
 END IF;*/
 END IF;
 ELSE
 FOR i
 IN (SELECT cancel_chrg_cd,
 cancel_sl,
 DECODE (p_status_foreign_coastal,
 'C', min_charge_inr,
 min_charge_usd)
 rate
 FROM vs_m_cancellation_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 ( NVL (p_no_of_tug_barge, 1)
 * i.rate
 * l_exchange_rate),
 'C',
 i.cancel_chrg_cd,
 i.cancel_sl,
 NULL,
 p_serv_req_id,
 i.rate
 /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END LOOP;
 END IF;
 END IF;
 END IF;
 END vs_tug_hire_calc_proc;

 PROCEDURE vs_anchorage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_start_date DATE,
 p_end_date DATE,
 p_grt_mt NUMBER,
 p_berth_type_flag CHAR,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_harbour_type VARCHAR2,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_anch_flg CHAR,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_exchange_rate NUMBER := 1;
 l_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_calc_amt NUMBER;
 l_min_charge NUMBER;
 l_hour NUMBER;
 l_double_bank NUMBER;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 BEGIN
 SELECT DECODE (p_status_foreign_coastal || p_harbour_type,
 'CI',
 inside_rate_inr,
 'FI',
 inside_rate_usd,
 'CO',
 outside_rate_inr,
 'FO',
 outside_rate_usd)
 rate,
 rate_cd,
 NVL (DECODE (p_status_foreign_coastal || p_harbour_type,
 'CI',
 inside_min_charge_inr,
 'FI',
 inside_min_charge_usd,
 'CO',
 outside_min_charge_inr,
 'FO',
 outside_min_charge_usd), 0)
 min_charge,
 DECODE (p_berth_type_flag, 'Y', double_bank_percent, 0),
 DECODE (p_status_foreign_coastal || p_harbour_type,
 'FI', in_convt_usd_to_inr_flag,
 'FO', out_convt_usd_to_inr_flag,
 'N')
 INTO l_rate,
 l_rate_cd,
 l_min_charge,
 l_double_bank,
 l_convt_usd_to_inr_flag
 FROM vs_m_normal_rate
 WHERE service_cd = p_service_cd
 AND p_grt_mt BETWEEN min_size AND NVL (max_size, 999999999)
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (valid_from)
 AND TRUNC (
 valid_upto
 );

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 /* IF p_vessel_cancel = 'Y'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate
 || ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')
 );
 ELSE */
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 SELECT CEIL ( (p_end_date - p_start_date) * 24)
 INTO l_hour
 FROM DUAL;

 IF p_anch_flg = 'Y'
 THEN
 l_calc_amt := p_grt_mt * l_hour * l_rate * l_exchange_rate;

 IF l_double_bank > 0
 THEN
 l_calc_amt := l_calc_amt * (l_double_bank / 100);
 END IF;

 IF (l_min_charge * l_exchange_rate * l_hour) > l_calc_amt
 THEN
 l_calc_amt := (l_min_charge * l_exchange_rate * l_hour);

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_min_charge /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;
 END IF;
 -- END IF;
 END vs_anchorage_calc_proc;

 PROCEDURE vs_misc_anchorage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_start_date DATE,
 p_end_date DATE,
 p_grt_mt NUMBER,
 p_berth_type_flag CHAR,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_harbour_type VARCHAR2,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_exchange_rate NUMBER := 1;
 l_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_calc_amt NUMBER;
 l_min_charge NUMBER;
 l_hour NUMBER;
 l_double_bank NUMBER;
 l_bsd_grt_flag VARCHAR2 (1);
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 BEGIN
 SELECT DECODE (p_status_foreign_coastal || p_harbour_type,
 'CI',
 inside_rate_inr,
 'FI',
 inside_rate_usd,
 'CO',
 outside_rate_inr,
 'FO',
 outside_rate_usd)
 rate,
 rate_cd,
 NVL (DECODE (p_status_foreign_coastal || p_harbour_type,
 'CI',
 inside_min_charge_inr,
 'FI',
 inside_min_charge_usd,
 'CO',
 outside_min_charge_inr,
 'FO',
 outside_min_charge_usd), 0)
 min_charge,
 DECODE (p_berth_type_flag, 'Y', double_bank_percent, 0),
 bsd_grt_flag,
 DECODE (p_status_foreign_coastal || p_harbour_type,
 'FI', in_convt_usd_to_inr_flag,
 'FO', out_convt_usd_to_inr_flag,
 'N')
 INTO l_rate,
 l_rate_cd,
 l_min_charge,
 l_double_bank,
 l_bsd_grt_flag,
 l_convt_usd_to_inr_flag
 FROM vs_m_normal_rate
 WHERE service_cd = p_service_cd
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (valid_from)
 AND TRUNC (
 valid_upto
 );

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 /* IF p_vessel_cancel = 'Y'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate
 || ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')
 );
 ELSE */
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 SELECT CEIL ( (p_end_date - p_start_date) * 24)
 INTO l_hour
 FROM DUAL;

 IF l_hour > 12
 THEN
 IF l_bsd_grt_flag = 'Y'
 THEN
 l_calc_amt := p_grt_mt * l_hour * l_rate * l_exchange_rate;
 ELSE
 l_calc_amt := l_hour * l_rate * l_exchange_rate;
 END IF;

 IF l_double_bank > 0
 THEN
 l_calc_amt := l_calc_amt * (l_double_bank / 100);
 END IF;

 IF (l_min_charge * l_exchange_rate * l_hour) > l_calc_amt
 THEN
 l_calc_amt := (l_min_charge * l_exchange_rate * l_hour);

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_min_charge /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;
 END IF;
 -- END IF;
 END vs_misc_anchorage_calc_proc;

 PROCEDURE vs_lighterage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_start_date DATE,
 p_end_date DATE,
 p_grt_mt NUMBER,
 p_berth_type_flag CHAR,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_exchange_rate NUMBER := 1;
 l_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_calc_amt NUMBER;
 l_min_charge NUMBER;
 l_hour NUMBER;
 l_double_bank NUMBER;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 BEGIN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 NVL (
 DECODE (p_status_foreign_coastal,
 'C', inside_min_charge_inr,
 inside_min_charge_usd),
 0
 ),
 DECODE (p_berth_type_flag, 'Y', double_bank_percent, 0),
 DECODE (p_status_foreign_coastal,
 'F', in_convt_usd_to_inr_flag,
 'N')
 INTO l_rate,
 l_rate_cd,
 l_min_charge,
 l_double_bank,
 l_convt_usd_to_inr_flag
 FROM vs_m_normal_rate
 WHERE service_cd = p_service_cd
 AND p_grt_mt BETWEEN min_size AND NVL (max_size, 999999999)
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (valid_from)
 AND TRUNC (
 valid_upto
 );

 SELECT CEIL ( (p_end_date - p_start_date) * 24) INTO l_hour FROM DUAL;

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 /* IF p_vessel_cancel = 'Y'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate
 || ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')
 );
 ELSE */
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 l_calc_amt := p_grt_mt * l_hour * l_rate * l_exchange_rate;

 IF l_double_bank > 0
 THEN
 l_calc_amt := l_calc_amt * (l_double_bank / 100);
 END IF;

 IF (l_min_charge * l_exchange_rate * l_hour) > l_calc_amt
 THEN
 l_calc_amt := (l_min_charge * l_exchange_rate * l_hour);

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_min_charge /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;
 END IF;
 -- END IF;
 END vs_lighterage_calc_proc;

 PROCEDURE vs_water_supply_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_uom_cd VARCHAR2,
 p_start_date DATE,
 p_total_qty NUMBER,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_cancel_service_cd VARCHAR2,
 p_no_of_tug_barge NUMBER,
 p_created_on DATE,
 p_end_date DATE,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_exchange_rate NUMBER := 1;
 l_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_calc_amt NUMBER;
 l_min_charge NUMBER;
 l_applicable_per NUMBER;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 l_d_no NUMBER;
 l_r_d_no NUMBER;
 BEGIN
 BEGIN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 NVL (
 DECODE (p_status_foreign_coastal,
 'C', inside_min_charge_inr,
 inside_min_charge_usd),
 0
 ),
 unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'F', in_convt_usd_to_inr_flag,
 'N')
 INTO l_rate,
 l_rate_cd,
 l_min_charge,
 l_applicable_per,
 l_convt_usd_to_inr_flag
 FROM vs_m_normal_rate
 WHERE service_cd = p_service_cd AND uom_cd = p_uom_cd
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (
 valid_from
 )
 AND TRUNC (
 valid_upto
 );
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_rate := 0;
 END;

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 IF p_vessel_cancel IN ('Y', 'T')
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_cancel_service_cd IS NULL
 OR (p_start_date - p_created_on) * 24 < 3
 THEN
 IF l_rate > 0
 THEN
 l_calc_amt :=
 l_rate
 * CEIL (p_total_qty / l_applicable_per)
 * l_exchange_rate;

 IF (l_min_charge * l_exchange_rate) > l_calc_amt
 THEN
 l_calc_amt := (l_min_charge * l_exchange_rate);
 END IF;
 ELSE
 l_calc_amt := 0;
 END IF;

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_calc_amt,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );

 IF (p_end_date - p_start_date) * 24 > 24
 THEN
 FOR i
 IN (SELECT deten_chrg_cd,
 deten_chrg_sl,
 unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C', deten_chrg_inr,
 deten_chrg_usd)
 rate
 FROM vs_m_detention_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 detention_time_calc_proc (
 ( (p_end_date - p_start_date) * 24) - 24,
 i.unit_applicable_per,
 i.unit_applicable_per,
 l_d_no,
 l_r_d_no
 );

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 i.rate
 * (l_d_no + l_r_d_no)
 * l_exchange_rate,
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END LOOP;
 END IF;
 ELSE
 FOR i
 IN (SELECT cancel_chrg_cd,
 cancel_sl,
 DECODE (p_status_foreign_coastal,
 'C', min_charge_inr,
 min_charge_usd)
 rate
 FROM vs_m_cancellation_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 (p_no_of_tug_barge * i.rate * l_exchange_rate),
 'C',
 i.cancel_chrg_cd,
 i.cancel_sl,
 NULL,
 p_serv_req_id,
 i.rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END LOOP;
 END IF;
 END IF;
 END IF;
 END vs_water_supply_calc_proc;

 PROCEDURE vs_port_dues_calc_proc (
 p_start_date DATE,
 p_service_cd VARCHAR2,
 p_imo_number VARCHAR2,
 p_vessel_no VARCHAR2,
 p_vessel_type VARCHAR2,
 p_ballast_reship_unship_flag CHAR,
 p_grt_mt NUMBER,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_reduced_grt_mt NUMBER,
 p_status_foreign_coastal CHAR,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_curr_foreign_coastal_status VARCHAR2,
 p_cal_type CHAR,
 p_mt_mv VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_calc_amt NUMBER (12, 3);
 l_str_sv VARCHAR2 (1000);
 l_str_ot VARCHAR2 (1000);
 l_str_ss VARCHAR2 (1000);
 l_vs_type_ot_exists NUMBER := 0;
 anchorage_dt_1st_time DATE;
 anchorage_dt_2nd_time DATE;
 l_exchange_rate NUMBER (12, 3) := 1;
 l_counter NUMBER;
 l_grt_mt NUMBER (12, 3) := 0;
 l_free_period NUMBER := 0;
 l_unit_applicable_per NUMBER (12, 3);
 l_exemption_amt NUMBER (12, 3) := 0;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 l_ballast_re_unship_flag VARCHAR2 (1);
 l_exam_cd VARCHAR2 (10);
 l_exam_sl NUMBER;
 l_min_anchorage_dt DATE;
 l_priv_vessel_no VARCHAR2 (20);
 l_priv_anchorage_dt DATE;
 BEGIN
 SELECT pval
 INTO l_str_sv
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.SERVICETYPE.PORTDUES.SV';

 SELECT pval
 INTO l_str_ot
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.SERVICETYPE.PORTDUES.OT';

 SELECT pval
 INTO l_str_ss
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.SERVICETYPE.PORTDUES.SS';

 IF INSTR (l_str_ss, p_vessel_type || ',') > 0
 THEN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 a.free_period,
 DECODE (p_status_foreign_coastal,
 'F', a.in_convt_usd_to_inr_flag,
 'N')
 INTO l_rate,
 l_rate_cd,
 l_free_period,
 l_convt_usd_to_inr_flag
 FROM vs_m_normal_rate a
 WHERE a.service_cd = p_service_cd
 AND UPPER (TRIM (rate_details)) = 'SHIPS/STEAMERS'
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (
 a.valid_from
 )
 AND TRUNC(a.valid_upto);
 ELSIF INSTR (l_str_sv, p_vessel_type || ',') > 0
 THEN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 a.free_period,
 DECODE (p_status_foreign_coastal,
 'F', a.in_convt_usd_to_inr_flag,
 'N')
 INTO l_rate,
 l_rate_cd,
 l_free_period,
 l_convt_usd_to_inr_flag
 FROM vs_m_normal_rate a
 WHERE a.service_cd = p_service_cd
 AND UPPER (TRIM (rate_details)) = 'SAILING VESSEL'
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (
 a.valid_from
 )
 AND TRUNC(a.valid_upto);
 ELSIF INSTR (l_str_ot, p_vessel_type || ',') > 0
 THEN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 a.free_period,
 DECODE (p_status_foreign_coastal,
 'F', a.in_convt_usd_to_inr_flag,
 'N')
 INTO l_rate,
 l_rate_cd,
 l_free_period,
 l_convt_usd_to_inr_flag
 FROM vs_m_normal_rate a
 WHERE a.service_cd = p_service_cd
 AND UPPER (TRIM (rate_details)) = 'SHIPS/STEAMERS'
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (
 a.valid_from
 )
 AND TRUNC(a.valid_upto);

 l_vs_type_ot_exists := 1;
 END IF;

 IF p_mt_mv = 'MT'
 THEN
 l_grt_mt := NVL (p_reduced_grt_mt, p_grt_mt);
 ELSE
 l_grt_mt := p_grt_mt;
 END IF;

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 IF p_vessel_cancel IN ('Y', 'T') AND p_anchorage_dt IS NULL
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_status_foreign_coastal = 'F'
 THEN
 BEGIN
 SELECT unit_applicable_per, exem_cd, exem_sl
 INTO l_unit_applicable_per, l_exam_cd, l_exam_sl
 FROM vs_m_exemption_rate
 WHERE rate_cd = l_rate_cd
 AND port_operation_flag =
 DECODE (p_ballast_reship_unship_flag,
 'B', 'B1',
 p_ballast_reship_unship_flag);
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_unit_applicable_per := 100;
 END;

 IF l_unit_applicable_per = 100
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_grt_mt
 * l_rate
 * l_exchange_rate
 * (l_unit_applicable_per / 100),
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate
 /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_grt_mt * l_rate * l_exchange_rate,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_grt_mt
 * l_rate
 * l_exchange_rate
 * (l_unit_applicable_per / 100),
 'E',
 l_exam_cd,
 l_exam_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 ELSE
 vs_port_dues_trip_proc (
 p_vessel_no,
 p_imo_number,
 NVL (p_anchorage_dt, p_expected_arrival_date),
 l_counter,
 l_ballast_re_unship_flag,
 l_priv_vessel_no,
 l_priv_anchorage_dt
 );

 IF l_ballast_re_unship_flag IS NULL
 THEN
 l_ballast_re_unship_flag := p_ballast_reship_unship_flag;
 END IF;

 g_port_dues_trip := l_counter;

 IF l_counter > 2
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 BEGIN
 SELECT unit_applicable_per, exem_cd, exem_sl
 INTO l_unit_applicable_per, l_exam_cd, l_exam_sl
 FROM vs_m_exemption_rate
 WHERE rate_cd = l_rate_cd
 AND port_operation_flag =
 DECODE (l_ballast_re_unship_flag,
 'B', 'B' || l_counter,
 l_ballast_re_unship_flag);
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_unit_applicable_per := 100;
 END;

 IF l_counter = 2 AND l_ballast_re_unship_flag = 'G'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 ELSE
 IF l_unit_applicable_per = 100
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_grt_mt
 * l_rate
 * l_exchange_rate
 * (l_unit_applicable_per / 100),
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate
 /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_grt_mt * l_rate * l_exchange_rate,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_grt_mt
 * l_rate
 * l_exchange_rate
 * (l_unit_applicable_per / 100),
 'E',
 l_exam_cd,
 l_exam_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 END IF;
 END IF;
 END IF;
 END IF;
 END IF;
 END vs_port_dues_calc_proc;

 PROCEDURE vs_pilotage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_zone_id VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_owned_by_port_flag CHAR,
 p_cold_move_flag CHAR,
 p_grt_mt NUMBER,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_start_date DATE,
 p_cancel_service_cd VARCHAR2,
 p_created_on DATE,
 p_not_utilized_flag CHAR,
 p_serv_req_id VARCHAR2,
 p_vessel_cancel CHAR,
 p_pay_or_not CHAR DEFAULT 'Y' ,
 p_default NUMBER DEFAULT 1
 )
 AS
 l_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_pilotage_amt NUMBER (12, 3);
 l_unit_applicable_per NUMBER (12, 3);
 l_unit_applicable_per_levy NUMBER (12, 3);
 l_levy_amt NUMBER (12, 3);
 l_min_charge NUMBER (12, 3);
 l_exchange_rate NUMBER (12, 3) := 1;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 l_pilotage_amt_base NUMBER (12, 3);
 l_pilotage_amt_levy NUMBER (12, 3) := 0;
 l_levy_cd VARCHAR (10);
 l_levy_sl NUMBER;
 l_not_utilized_amt NUMBER;
 l_rate_utilized NUMBER;
 l_detention_time NUMBER;
 l_d_no NUMBER;
 l_r_d_no NUMBER;
 BEGIN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 NVL (
 DECODE (p_status_foreign_coastal,
 'C', inside_min_charge_inr,
 inside_min_charge_usd),
 0
 ),
 DECODE (p_status_foreign_coastal,
 'F', in_convt_usd_to_inr_flag,
 'N'),
 unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C', not_utilized_inr,
 not_utilized_usd)
 rate_utilized
 INTO l_rate,
 l_rate_cd,
 l_min_charge,
 l_convt_usd_to_inr_flag,
 l_unit_applicable_per,
 l_rate_utilized
 FROM vs_m_normal_rate
 WHERE service_cd =
 DECODE (p_service_cd,
 'S/107', 'S/49',
 'S/108', 'S/50',
 p_service_cd)
 AND p_grt_mt BETWEEN NVL (min_size, 0)
 AND NVL (max_size, 999999999)
 AND TRUNC (NVL (p_start_date, p_expected_arrival_date)) BETWEEN TRUNC(valid_from)
 AND TRUNC(valid_upto);

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 IF p_vessel_cancel IN ('Y', 'T')
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_cancel_service_cd IS NULL
 OR ( (p_start_date - p_created_on) * 24 < 1
 AND p_owned_by_port_flag = 'N')
 THEN
 IF p_owned_by_port_flag = 'Y'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_service_cd = 'S/11'
 THEN
 l_pilotage_amt := l_rate * p_grt_mt * l_exchange_rate;
 ELSE
 l_pilotage_amt :=
 (l_rate * p_grt_mt * l_exchange_rate)
 * (l_unit_applicable_per / 100);
 END IF;

 l_pilotage_amt_base := (l_pilotage_amt / p_default);

 IF (l_min_charge * l_exchange_rate) > l_pilotage_amt
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_min_charge * l_exchange_rate,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_min_charge /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );

 IF p_cold_move_flag = 'Y'
 THEN
 FOR i
 IN (SELECT unit_applicable_per, levy_cd, levy_sl
 FROM vs_m_levy_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 l_levy_cd := i.levy_cd;
 l_levy_sl := i.levy_sl;
 l_pilotage_amt_levy :=
 (l_min_charge * l_exchange_rate)
 * (i.unit_applicable_per / 100);
 END LOOP;
 END IF;

 IF l_pilotage_amt_levy > 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_pilotage_amt_levy,
 'L',
 l_levy_cd,
 l_levy_sl,
 NULL,
 p_serv_req_id,
 NULL);
 END IF;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_pilotage_amt_base,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );

 IF p_cold_move_flag = 'Y'
 THEN
 FOR i
 IN (SELECT unit_applicable_per, levy_cd, levy_sl
 FROM vs_m_levy_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 l_levy_cd := i.levy_cd;
 l_levy_sl := i.levy_sl;
 l_pilotage_amt_levy :=
 (l_pilotage_amt)
 * (i.unit_applicable_per / 100);
 l_pilotage_amt :=
 l_pilotage_amt
 + (l_pilotage_amt)
 * (i.unit_applicable_per / 100);
 END LOOP;
 END IF;

 IF l_pilotage_amt_levy > 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_pilotage_amt_levy,
 'L',
 l_levy_cd,
 l_levy_sl,
 NULL,
 p_serv_req_id,
 NULL);
 END IF;
 END IF;
 END IF;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'C',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;
 END IF;
 END IF;
 END vs_pilotage_calc_proc;

 PROCEDURE vs_misc_pilotage_calc_proc (
 p_vessel_no VARCHAR2,
 p_service_cd VARCHAR2,
 p_zone_id VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_owned_by_port_flag CHAR,
 p_cold_move_flag CHAR,
 p_grt_mt NUMBER,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_start_date DATE,
 p_cancel_service_cd VARCHAR2,
 p_created_on DATE,
 p_not_utilized_flag CHAR,
 p_serv_req_id VARCHAR2,
 p_vessel_cancel CHAR,
 p_total_qty NUMBER,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_rate NUMBER;
 l_rate_cd VARCHAR2 (10);
 l_pilotage_amt NUMBER (12, 3);
 l_unit_applicable_per NUMBER (12, 3);
 l_levy_amt NUMBER (12, 3);
 l_min_charge NUMBER (12, 3);
 l_exchange_rate NUMBER (12, 3) := 1;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 l_pilotage_amt_base NUMBER (12, 3);
 l_pilotage_amt_levy NUMBER (12, 3) := 0;
 l_levy_cd VARCHAR (10);
 l_levy_sl NUMBER;
 l_not_utilized_amt NUMBER;
 l_rate_utilized NUMBER;
 l_detention_time NUMBER;
 l_d_no NUMBER;
 l_r_d_no NUMBER;
 BEGIN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 NVL (
 DECODE (p_status_foreign_coastal,
 'C', inside_min_charge_inr,
 inside_min_charge_usd),
 0
 ),
 DECODE (p_status_foreign_coastal,
 'F', in_convt_usd_to_inr_flag,
 'N'),
 unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C', not_utilized_inr,
 not_utilized_usd)
 rate_utilized
 INTO l_rate,
 l_rate_cd,
 l_min_charge,
 l_convt_usd_to_inr_flag,
 l_unit_applicable_per,
 l_rate_utilized
 FROM vs_m_normal_rate
 WHERE service_cd =
 DECODE (p_service_cd,
 'S/13', 'S/11',
 'S/12', 'S/50',
 p_service_cd)
 AND p_grt_mt BETWEEN NVL (min_size, 0)
 AND NVL (max_size, 999999999)
 AND TRUNC (NVL (p_start_date, p_expected_arrival_date)) BETWEEN TRUNC(valid_from)
 AND TRUNC(valid_upto);

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 IF p_vessel_cancel IN ('Y', 'T')
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_cancel_service_cd IS NULL
 OR ( (p_start_date - p_created_on) * 24 < 1
 AND p_owned_by_port_flag = 'N')
 THEN
 IF p_owned_by_port_flag = 'Y'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSIF p_service_cd = 'S/13'
 THEN
 l_detention_time := CEIL (p_total_qty / 60);

 IF l_detention_time > 0
 THEN
 FOR i
 IN (SELECT a.deten_chrg_cd,
 a.deten_chrg_sl,
 a.unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C', a.deten_chrg_inr,
 a.deten_chrg_usd)
 rate
 FROM vs_m_detention_rate a
 WHERE a.rate_cd = l_rate_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 i.rate * l_exchange_rate,
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 i.rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );

 FOR j
 IN (SELECT b.recur_deten_chrg_cd,
 b.recur_sl,
 b.unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C', b.recur_deten_chrg_inr,
 b.recur_deten_chrg_usd)
 rate
 FROM vs_m_recur_deten_rate b
 WHERE b.deten_chrg_cd = i.deten_chrg_cd)
 LOOP
 detention_time_calc_proc (l_detention_time,
 i.unit_applicable_per,
 j.unit_applicable_per,
 l_d_no,
 l_r_d_no);

 IF l_r_d_no > 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 j.rate
 * l_r_d_no
 * l_exchange_rate,
 'R',
 j.recur_deten_chrg_cd,
 j.recur_sl,
 i.deten_chrg_cd,
 p_serv_req_id,
 j.rate
 /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 END IF;
 END LOOP;
 END LOOP;
 END IF;
 ELSIF p_service_cd = 'S/12'
 THEN
 SELECT /*l_pilotage_amt*/
 ( l_rate * p_grt_mt * l_exchange_rate)
 * (pval / 100)
 INTO l_not_utilized_amt
 FROM tc_gn_m_systemparams
 WHERE pkey = 'vs.bill.notUtilized.pilotage.per';

 /* l_pilotage_amt :=
 (l_rate * p_grt_mt * l_exchange_rate)
 * (l_unit_applicable_per / 100);*/
 IF l_not_utilized_amt > (l_rate_utilized * l_exchange_rate)
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_not_utilized_amt,
 'U',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_rate_utilized * l_exchange_rate,
 'U',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate_utilized /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 END IF;
 ELSE
 IF p_service_cd = 'S/8'
 THEN
 l_pilotage_amt := (l_rate * l_exchange_rate);
 ELSIF p_service_cd = 'S/7'
 THEN
 l_pilotage_amt :=
 (l_rate * p_grt_mt * l_exchange_rate)
 * (l_unit_applicable_per / 100);
 ELSIF p_service_cd = 'S/46'
 THEN
 l_pilotage_amt :=
 (l_rate * p_grt_mt * l_exchange_rate)
 * (l_unit_applicable_per / 100);
 ELSIF p_service_cd = 'S/48'
 THEN
 l_pilotage_amt := (l_rate * l_exchange_rate);
 END IF;

 l_pilotage_amt_base := l_pilotage_amt;

 IF p_cold_move_flag = 'Y'
 THEN
 FOR i IN (SELECT unit_applicable_per, levy_cd, levy_sl
 FROM vs_m_levy_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 l_levy_cd := i.levy_cd;
 l_levy_sl := i.levy_sl;
 l_pilotage_amt_levy :=
 (l_pilotage_amt) * (i.unit_applicable_per / 100);
 l_pilotage_amt :=
 l_pilotage_amt
 + (l_pilotage_amt) * (i.unit_applicable_per / 100);
 END LOOP;
 END IF;
 END IF;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'C',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;
 END IF;
 END IF;
 END vs_misc_pilotage_calc_proc;

 PROCEDURE vs_berthhire_calc_proc (
 p_service_cd VARCHAR2,
 p_zone_id VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_grt_mt NUMBER,
 p_vessel_type VARCHAR2,
 p_berth_type_flag VARCHAR2,
 p_bt VARCHAR2,
 p_wharf_crane_avl VARCHAR2,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_start_date DATE,
 p_end_date DATE,
 p_cancel_service_cd VARCHAR2,
 p_vessel_no VARCHAR2,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_location_cd2 VARCHAR2,
 p_mt_mv VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_rate NUMBER;
 l_rate_cd VARCHAR (10);
 l_berthhire_amt NUMBER (12, 3);
 l_unit_applicable_per NUMBER (12, 3);
 l_unit_appl_per_levy NUMBER (12, 3) := 0;
 l_unit_appl_per_ex NUMBER (12, 3) := 0;
 l_levy_code VARCHAR (10);
 l_levy_sl NUMBER;
 l_exem_cd VARCHAR (10);
 l_exem_sl NUMBER;
 l_hour NUMBER;
 l_levy_amt NUMBER (12, 3);
 l_exemption_amt NUMBER (12, 3);
 l_min_charge NUMBER (12, 3);
 l_str_ot VARCHAR2 (800);
 l_berthhire_100 VARCHAR2 (800);
 l_berthhire_24_amt NUMBER (12, 3);
 l_exchange_rate NUMBER (12, 3) := 1;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 l_double_bank NUMBER;
 l_berthhire_amt_base NUMBER (12, 3) := 0;
 l_berthhire_24_amt_base NUMBER (12, 3) := 0;
 l_berthhire_amt_levy NUMBER (12, 3) := 0;
 l_berthhire_24_amt_levy NUMBER (12, 3) := 0;
 l_berthhire_amt_ex NUMBER (12, 3) := 0;
 l_berthhire_24_amt_ex NUMBER (12, 3) := 0;
 l_detention_time NUMBER;
 l_basicper NUMBER;
 l_berthhire_tot_amt NUMBER := 0;
 l_berthhire_24_tot_amt NUMBER := 0;
 BEGIN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 NVL (
 DECODE (p_status_foreign_coastal,
 'C', inside_min_charge_inr,
 inside_min_charge_usd),
 0
 ),
 DECODE (p_status_foreign_coastal,
 'F', in_convt_usd_to_inr_flag,
 'N'),
 DECODE (p_berth_type_flag, 'Y', double_bank_percent, 0)
 INTO l_rate,
 l_rate_cd,
 l_min_charge,
 l_convt_usd_to_inr_flag,
 l_double_bank
 FROM vs_m_normal_rate
 WHERE service_cd = p_service_cd
 AND p_grt_mt BETWEEN NVL (min_size, 0)
 AND NVL (max_size, 999999999)
 AND TRUNC (p_expected_arrival_date) BETWEEN TRUNC (valid_from)
 AND TRUNC (
 valid_upto
 );

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 IF p_vessel_cancel = 'T'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_cancel_service_cd IS NULL
 THEN
 SELECT pval
 INTO l_str_ot
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.SERVICETYPE.PORTDUES.OT';

 SELECT pval
 INTO l_basicper
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.BILL.BERTHHIRE.BASICPER';

 SELECT pval
 INTO l_berthhire_100
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.ASSENDR.BERTHHIRE.100';

 SELECT ROUND ( (p_end_date - p_start_date) * 24, 2)
 INTO l_hour
 FROM DUAL;

 l_hour := CEIL (l_hour);

 IF p_vessel_cancel = 'N'
 THEN
 /* IF p_bt = 'P'
 THEN
 l_berthhire_amt :=
 p_grt_mt * l_hour * l_rate * l_exchange_rate;
 l_berthhire_24_amt :=
 p_grt_mt * 24 * l_rate * l_exchange_rate;
 ELSIF p_bt = 'O'
 THEN
 l_berthhire_amt :=
 p_grt_mt * l_hour * l_rate * l_exchange_rate;
 l_berthhire_24_amt :=
 p_grt_mt * 24 * l_rate * l_exchange_rate;
 ELSE*/
 l_berthhire_amt :=
 p_grt_mt * l_hour * l_rate * l_exchange_rate;
 l_berthhire_24_amt := 0;



 --END IF;
 IF l_double_bank > 0
 THEN
 l_berthhire_amt :=
 l_berthhire_amt * (l_double_bank / 100);
 l_berthhire_24_amt :=
 l_berthhire_24_amt * (l_double_bank / 100);
 END IF;

 IF INSTR (l_berthhire_100, p_location_cd2 || ',') > 0
 AND p_wharf_crane_avl = 'N'
 THEN
 l_berthhire_amt_base := l_berthhire_amt;
 l_berthhire_24_amt_base := l_berthhire_24_amt;
 l_berthhire_tot_amt := l_berthhire_amt_base;
 l_berthhire_24_tot_amt := l_berthhire_24_amt_base;
 ELSE
 l_berthhire_amt_base :=
 l_berthhire_amt * (l_basicper / 100);
 l_berthhire_24_amt_base :=
 l_berthhire_24_amt * (l_basicper / 100);
 l_berthhire_tot_amt := l_berthhire_amt_base;
 l_berthhire_24_tot_amt := l_berthhire_24_amt_base;
 END IF;

 IF p_mt_mv = 'MT'
 --INSTR (l_str_ot, p_vessel_type || ',') > 0
 THEN
 FOR i IN (SELECT unit_applicable_per, levy_cd, levy_sl
 FROM vs_m_levy_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 l_levy_code := i.levy_cd;
 l_levy_sl := i.levy_sl;
 l_unit_appl_per_levy := i.unit_applicable_per;
 l_berthhire_amt_levy :=
 (l_berthhire_amt) * (i.unit_applicable_per / 100);
 l_berthhire_24_amt_levy :=
 (l_berthhire_24_amt)
 * (i.unit_applicable_per / 100);
 l_berthhire_tot_amt :=
 l_berthhire_tot_amt + l_berthhire_amt_levy;
 l_berthhire_24_tot_amt :=
 l_berthhire_24_tot_amt + l_berthhire_24_amt_levy;
 END LOOP;
 END IF;

 IF p_wharf_crane_avl = 'Y'
 THEN
 FOR i IN (SELECT unit_applicable_per, exem_cd, exem_sl
 FROM vs_m_exemption_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 l_exem_cd := i.exem_cd;
 l_exem_sl := i.exem_sl;
 l_unit_appl_per_ex := i.unit_applicable_per;
 l_berthhire_amt_ex :=
 -CEIL( (l_berthhire_amt)
 * (i.unit_applicable_per / 100));
 l_berthhire_24_amt_ex :=
 -CEIL( (l_berthhire_24_amt)
 * (i.unit_applicable_per / 100));
 l_berthhire_tot_amt :=
 l_berthhire_tot_amt - l_berthhire_amt_ex;
 l_berthhire_24_tot_amt :=
 l_berthhire_24_tot_amt - l_berthhire_24_amt_ex;
 END LOOP;
 END IF;

 IF (l_hour * l_min_charge * l_exchange_rate)
 * (CASE
 WHEN INSTR (l_berthhire_100,
 p_location_cd2 || ',') > 0
 AND p_wharf_crane_avl = 'N'
 THEN
 100
 ELSE
 l_basicper
 END
 / 100) > l_berthhire_amt_base
 THEN
 g_berthhire_amt :=
 (l_hour * l_min_charge * l_exchange_rate);


 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 (l_hour * l_min_charge * l_exchange_rate)
 * (CASE
 WHEN INSTR (l_berthhire_100,
 p_location_cd2 || ',') >
 0
 AND p_wharf_crane_avl = 'N'
 THEN
 100
 ELSE
 l_basicper
 END
 / 100),
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_min_charge
 /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );

 IF p_bt = 'P'
 THEN
 IF (24 * l_min_charge * l_exchange_rate) >
 (l_hour * l_min_charge * l_exchange_rate) /* * (l_unit_appl_per_levy / 100)
 + ( (l_hour * l_min_charge * l_exchange_rate)
 + (l_hour * l_min_charge * l_exchange_rate)
 * (l_unit_appl_per_levy / 100))*/
 * .75
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 24 * l_min_charge * l_exchange_rate,
 'O',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 NULL);
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 ( ( l_hour
 * l_min_charge
 * l_exchange_rate) /* + ( l_hour
 * l_min_charge
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100)*/
 )
 * .75,
 'O',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 ELSIF p_bt = 'O'
 THEN
 IF (24 * l_min_charge * l_exchange_rate) >
 (l_hour * l_min_charge * l_exchange_rate)
 /* * (l_unit_appl_per_levy / 100)
 + ( (l_hour * l_min_charge * l_exchange_rate)
 + (l_hour * l_min_charge * l_exchange_rate)
 * (l_unit_appl_per_levy / 100))*/
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 24 * l_min_charge * l_exchange_rate,
 'O',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 NULL);
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 ( ( l_hour
 * l_min_charge
 * l_exchange_rate) /*+ ( l_hour
 * l_min_charge
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100)*/
 ),
 'O',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 END IF;

 IF l_berthhire_amt_levy > 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 ( l_hour
 * l_min_charge
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100),
 'L',
 l_levy_code,
 l_levy_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;

 IF l_berthhire_amt_ex < 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 - ( l_hour
 * l_min_charge
 * l_exchange_rate)
 * (l_unit_appl_per_ex / 100),
 'E',
 l_exem_cd,
 l_exem_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 ELSE
 g_berthhire_amt := l_berthhire_amt;

 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_berthhire_amt_base,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );

 IF p_bt = 'P'
 THEN
 IF (p_grt_mt * 24 * l_rate * l_exchange_rate) >
 (p_grt_mt * l_hour * l_rate * l_exchange_rate) /* * (l_unit_appl_per_levy / 100)
 + ( ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate)
 + ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100))*/
 * .75
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 CASE
 WHEN p_wharf_crane_avl = 'Y'
 THEN
 ( p_grt_mt
 * 24
 * l_rate
 * l_exchange_rate)
 ELSE
 ( p_grt_mt
 * 24
 * l_rate
 * l_exchange_rate)
 * (l_basicper / 100)
 END,
 'O',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 NULL
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 CASE
 WHEN p_wharf_crane_avl = 'Y'
 THEN
 ( ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate) /*+ ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100)*/
 )
 * .75
 ELSE
 ( ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate) /*+ ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100)*/
 )
 * (l_basicper / 100)
 * .75
 END,
 'O',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 ELSIF p_bt = 'O'
 THEN
 IF (p_grt_mt * 24 * l_rate * l_exchange_rate) >
 (p_grt_mt * l_hour * l_rate * l_exchange_rate)
 /* * (l_unit_appl_per_levy / 100)
 + ( ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate)
 + ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100))*/
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 CASE
 WHEN p_wharf_crane_avl = 'Y'
 THEN
 ( p_grt_mt
 * 24
 * l_min_charge
 * l_exchange_rate)
 ELSE
 ( p_grt_mt
 * 24
 * l_min_charge
 * l_exchange_rate)
 * (l_basicper / 100)
 END,
 'O',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 NULL
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 CASE
 WHEN p_wharf_crane_avl = 'Y'
 THEN
 ( ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate) /* + ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100)*/
 )
 ELSE
 ( ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate) /* + ( p_grt_mt
 * l_hour
 * l_rate
 * l_exchange_rate)
 * (l_unit_appl_per_levy / 100)*/
 )
 * (l_basicper / 100)
 END,
 'O',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 END IF;

 IF l_berthhire_amt_levy > 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_berthhire_amt_levy,
 'L',
 l_levy_code,
 l_levy_sl,
 NULL,
 p_serv_req_id,
 NULL);
 END IF;

 IF l_berthhire_amt_ex < 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_berthhire_amt_ex,
 'E',
 l_exem_cd,
 l_exem_sl,
 NULL,
 p_serv_req_id,
 NULL);
 END IF;
 END IF;
 --END IF;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 p_grt_mt * l_hour * l_rate * l_exchange_rate,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END IF;

 BEGIN
 SELECT SUM(CEIL (
 (b.readiness_time - a.add_charg_st_dt) * 24
 ))
 INTO l_detention_time
 FROM vs_t_notice_vberth a, vs_t_ow_pilotage_certf b
 WHERE a.vessel_no = b.vessel_no
 AND a.vessel_no = p_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_detention_time := 0;
 END;

 IF p_vessel_cancel = 'N'
 THEN
 IF l_detention_time > 0
 THEN
 IF p_service_cd IN ('S/57', 'S/58')
 THEN
 IF l_detention_time - 48 > 0
 THEN
 FOR i
 IN (SELECT a.deten_chrg_cd,
 a.deten_chrg_sl,
 a.unit_applicable_per
 FROM vs_m_detention_rate a
 WHERE a.rate_cd = l_rate_cd)
 LOOP
 IF (48 * l_min_charge * l_exchange_rate) <
 p_grt_mt * l_rate * 48 * l_exchange_rate
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 p_grt_mt
 * l_rate
 * 48
 * l_exchange_rate
 * (i.unit_applicable_per
 / 100),
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 48
 * l_min_charge
 * l_exchange_rate
 * (i.unit_applicable_per
 / 100),
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;

 FOR j
 IN (SELECT b.recur_deten_chrg_cd,
 b.recur_sl,
 b.unit_applicable_per
 FROM vs_m_recur_deten_rate b
 WHERE b.deten_chrg_cd = i.deten_chrg_cd)
 LOOP
 IF (l_detention_time
 - 48 * l_min_charge * l_exchange_rate) <
 p_grt_mt * l_rate * l_detention_time
 - 48 * l_exchange_rate
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 p_grt_mt
 * l_rate
 * l_detention_time
 - 48 * l_exchange_rate
 * (j.unit_applicable_per
 / 100),
 'R',
 j.recur_deten_chrg_cd,
 j.recur_sl,
 i.deten_chrg_cd,
 p_serv_req_id,
 NULL
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_detention_time
 - 48
 * l_min_charge
 * l_exchange_rate
 * (j.unit_applicable_per
 / 100),
 'R',
 j.recur_deten_chrg_cd,
 j.recur_sl,
 i.deten_chrg_cd,
 p_serv_req_id,
 NULL
 );
 END IF;
 END LOOP;
 END LOOP;
 ELSE
 FOR i
 IN (SELECT a.deten_chrg_cd,
 a.deten_chrg_sl,
 a.unit_applicable_per
 FROM vs_m_detention_rate a
 WHERE a.rate_cd = l_rate_cd)
 LOOP
 IF ( l_detention_time
 * l_min_charge
 * l_exchange_rate) <
 p_grt_mt
 * l_rate
 * l_detention_time
 * l_exchange_rate
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 p_grt_mt
 * l_rate
 * l_detention_time
 * l_exchange_rate
 * (i.unit_applicable_per
 / 100),
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_detention_time
 * l_min_charge
 * l_exchange_rate
 * (i.unit_applicable_per
 / 100),
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 END LOOP;
 END IF;
 ELSE
 FOR i
 IN (SELECT a.deten_chrg_cd,
 a.deten_chrg_sl,
 a.unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C', a.deten_chrg_inr,
 a.deten_chrg_usd)
 rate
 FROM vs_m_detention_rate a
 WHERE a.rate_cd = l_rate_cd)
 LOOP
 IF l_detention_time < i.unit_applicable_per
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 i.rate * l_detention_time,
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL);
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 i.rate * i.unit_applicable_per,
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL);

 FOR j
 IN ( SELECT b.recur_deten_chrg_cd,
 b.recur_sl,
 b.unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C',
 b.recur_deten_chrg_inr,
 b.recur_deten_chrg_usd)
 rate
 FROM vs_m_recur_deten_rate b
 WHERE b.deten_chrg_cd = i.deten_chrg_cd
 ORDER BY b.recur_sl)
 LOOP
 IF l_detention_time
 - (i.unit_applicable_per * j.recur_sl) <
 j.unit_applicable_per
 OR j.recur_sl > 1
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 j.rate
 * (l_detention_time
 - (i.unit_applicable_per
 * j.recur_sl)),
 'R',
 j.recur_deten_chrg_cd,
 j.recur_sl,
 i.deten_chrg_cd,
 p_serv_req_id,
 NULL
 );

 EXIT;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 j.rate
 * j.unit_applicable_per,
 'R',
 j.recur_deten_chrg_cd,
 j.recur_sl,
 i.deten_chrg_cd,
 p_serv_req_id,
 NULL
 );
 END IF;
 END LOOP;
 END IF;
 END LOOP;
 END IF;
 END IF;
 END IF;
 ELSE
 IF p_vessel_cancel = 'N'
 THEN
 FOR i
 IN (SELECT cancel_chrg_cd, cancel_sl, unit_applicable_per
 FROM vs_m_cancellation_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 ( i.unit_applicable_per
 * p_grt_mt
 * l_rate
 * l_exchange_rate),
 'C',
 i.cancel_chrg_cd,
 i.cancel_sl,
 NULL,
 p_serv_req_id,
 l_rate
 /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );
 END LOOP;
 END IF;
 END IF;
 END IF;
 END IF;
 END vs_berthhire_calc_proc;

 PROCEDURE vs_misc_berthhire_calc_proc (
 p_service_cd VARCHAR2,
 p_zone_id VARCHAR2,
 p_status_foreign_coastal CHAR,
 p_grt_mt NUMBER,
 p_vessel_type VARCHAR2,
 p_berth_type_flag VARCHAR2,
 p_bt VARCHAR2,
 p_wharf_crane_avl VARCHAR2,
 p_expected_arrival_date DATE,
 p_anchorage_dt DATE,
 p_start_date DATE,
 p_end_date DATE,
 p_cancel_service_cd VARCHAR2,
 p_vessel_no VARCHAR2,
 p_vessel_cancel CHAR,
 p_serv_req_id VARCHAR2,
 p_location_cd2 VARCHAR2,
 p_mt_mv VARCHAR2,
 p_pay_or_not CHAR DEFAULT 'Y'
 )
 AS
 l_rate NUMBER;
 l_rate_cd VARCHAR (10);
 l_berthhire_amt NUMBER (12, 3);
 l_unit_applicable_per NUMBER (12, 3);
 l_levy_code VARCHAR (10);
 l_levy_sl NUMBER;
 l_exem_cd VARCHAR (10);
 l_exem_sl NUMBER;
 l_hour NUMBER;
 l_grt NUMBER;
 l_levy_amt NUMBER (12, 3);
 l_exemption_amt NUMBER (12, 3);
 l_min_charge NUMBER (12, 3);
 l_str_ot VARCHAR2 (800);
 l_berthhire_24_amt NUMBER (12, 3);
 l_exchange_rate NUMBER (12, 3) := 1;
 l_convt_usd_to_inr_flag VARCHAR2 (1);
 l_double_bank NUMBER;
 l_berthhire_amt_base NUMBER (12, 3) := 0;
 l_berthhire_24_amt_base NUMBER (12, 3) := 0;
 l_berthhire_amt_levy NUMBER (12, 3) := 0;
 l_berthhire_24_amt_levy NUMBER (12, 3) := 0;
 l_berthhire_amt_ex NUMBER (12, 3) := 0;
 l_berthhire_24_amt_ex NUMBER (12, 3) := 0;
 l_detention_time NUMBER;
 l_berthhire_100 VARCHAR2 (800);
 l_basicper NUMBER;
 l_berthhire_tot_amt NUMBER := 0;
 l_berthhire_24_tot_amt NUMBER := 0;
 l_unit_appl_per_levy NUMBER (12, 3) := 0;
 l_unit_appl_per_ex NUMBER (12, 3) := 0;
 BEGIN
 SELECT DECODE (p_status_foreign_coastal,
 'C', inside_rate_inr,
 inside_rate_usd)
 rate,
 rate_cd,
 NVL (
 DECODE (p_status_foreign_coastal,
 'C', inside_min_charge_inr,
 inside_min_charge_usd),
 0
 ),
 DECODE (p_status_foreign_coastal,
 'F', in_convt_usd_to_inr_flag,
 'N'),
 DECODE (p_berth_type_flag, 'Y', double_bank_percent, 0)
 INTO l_rate,
 l_rate_cd,
 l_min_charge,
 l_convt_usd_to_inr_flag,
 l_double_bank
 FROM vs_m_normal_rate
 WHERE service_cd = p_service_cd
 AND p_grt_mt BETWEEN NVL (min_size, 0)
 AND NVL (max_size, 999999999)
 AND TRUNC (p_start_date) BETWEEN TRUNC (valid_from)
 AND TRUNC (valid_upto);

 IF p_status_foreign_coastal = 'F' AND l_convt_usd_to_inr_flag = 'N'
 THEN
 l_exchange_rate := vs_exchance_rate (p_vessel_no);
 END IF;

 g_ser_wise_ex_rate := l_exchange_rate;

 IF p_vessel_cancel IN ('Y', 'T')
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 IF p_pay_or_not = 'N'
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 0,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 ELSE
 SELECT pval
 INTO l_str_ot
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.SERVICETYPE.PORTDUES.OT';

 SELECT pval
 INTO l_basicper
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.BILL.BERTHHIRE.BASICPER';

 SELECT pval
 INTO l_berthhire_100
 FROM tc_gn_m_systemparams
 WHERE UPPER (pkey) = 'VS.ASSENDR.BERTHHIRE.100';

 IF p_service_cd IN ('S/59')
 THEN
 l_grt := p_grt_mt;
 ELSE
 l_grt := 1;
 END IF;

 IF p_cancel_service_cd IS NULL
 THEN
 SELECT ROUND ( (p_end_date - p_start_date) * 24,2)
 INTO l_hour
 FROM DUAL;

 l_hour := CEIL (l_hour);
 
 /* IF p_bt = 'P'
 THEN
 l_berthhire_amt := l_grt * l_hour * l_rate * l_exchange_rate;
 l_berthhire_24_amt := l_grt * 24 * l_rate * l_exchange_rate;
 ELSIF p_bt = 'O'
 THEN
 l_berthhire_amt := l_grt * l_hour * l_rate * l_exchange_rate;
 l_berthhire_24_amt := l_grt * 24 * l_rate * l_exchange_rate;
 ELSE*/
 l_berthhire_amt := l_grt * l_hour * l_rate * l_exchange_rate;
 l_berthhire_24_amt := 0;

 -- END IF;
 IF l_double_bank > 0
 THEN
 l_berthhire_amt := l_berthhire_amt * (l_double_bank / 100);
 l_berthhire_24_amt :=
 l_berthhire_24_amt * (l_double_bank / 100);
 END IF;

 l_berthhire_amt_base := l_berthhire_amt;
 l_berthhire_24_amt_base := l_berthhire_24_amt;

 IF INSTR (l_berthhire_100, p_location_cd2 || ',') > 0
 AND p_wharf_crane_avl = 'N'
 THEN
 l_berthhire_amt_base := l_berthhire_amt;
 l_berthhire_24_amt_base := l_berthhire_24_amt;
 l_berthhire_tot_amt := l_berthhire_amt_base;
 l_berthhire_24_tot_amt := l_berthhire_24_amt_base;
 ELSE
 l_berthhire_amt_base := l_berthhire_amt * (l_basicper / 100);
 l_berthhire_24_amt_base :=
 l_berthhire_24_amt * (l_basicper / 100);
 l_berthhire_tot_amt := l_berthhire_amt_base;
 l_berthhire_24_tot_amt := l_berthhire_24_amt_base;
 END IF;

 IF p_mt_mv = 'MT'
 --INSTR (l_str_ot, p_vessel_type || ',') > 0
 THEN
 FOR i IN (SELECT unit_applicable_per, levy_cd, levy_sl
 FROM vs_m_levy_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 l_levy_code := i.levy_cd;
 l_levy_sl := i.levy_sl;
 l_unit_appl_per_levy := i.unit_applicable_per;
 l_berthhire_amt_levy :=
 (l_berthhire_amt) * (i.unit_applicable_per / 100);
 l_berthhire_24_amt_levy :=
 (l_berthhire_24_amt) * (i.unit_applicable_per / 100);
 l_berthhire_tot_amt :=
 l_berthhire_tot_amt + l_berthhire_amt_levy;
 l_berthhire_24_tot_amt :=
 l_berthhire_24_tot_amt + l_berthhire_24_amt_levy;
 END LOOP;
 END IF;

 IF p_wharf_crane_avl = 'Y'
 THEN
 FOR i IN (SELECT unit_applicable_per, exem_cd, exem_sl
 FROM vs_m_exemption_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 l_exem_cd := i.exem_cd;
 l_exem_sl := i.exem_sl;
 l_unit_appl_per_ex := i.unit_applicable_per;
 l_berthhire_amt_ex :=
 -CEIL (
 (l_berthhire_amt) * (i.unit_applicable_per / 100)
 );
 l_berthhire_24_amt_ex :=
 -CEIL( (l_berthhire_24_amt)
 * (i.unit_applicable_per / 100));
 l_berthhire_tot_amt :=
 l_berthhire_tot_amt - l_berthhire_amt_ex;
 l_berthhire_24_tot_amt :=
 l_berthhire_24_tot_amt - l_berthhire_24_amt_ex;
 END LOOP;
 END IF;

 IF (l_hour * l_min_charge * l_exchange_rate)
 * (CASE
 WHEN INSTR (l_berthhire_100, p_location_cd2 || ',') >
 0
 AND p_wharf_crane_avl = 'N'
 THEN
 100
 ELSE
 l_basicper
 END
 / 100) > l_berthhire_amt_base
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 (l_hour * l_min_charge * l_exchange_rate)
 * (CASE
 WHEN INSTR (l_berthhire_100,
 p_location_cd2 || ',') > 0
 AND p_wharf_crane_avl = 'N'
 THEN
 100
 ELSE
 l_basicper
 END
 / 100),
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_min_charge
 /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );

 IF l_berthhire_amt_levy > 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 (l_hour * l_min_charge * l_exchange_rate)
 * (l_unit_appl_per_levy / 100),
 'L',
 l_levy_code,
 l_levy_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;

 IF l_berthhire_amt_ex < 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 - ( l_hour
 * l_min_charge
 * l_exchange_rate)
 * (l_unit_appl_per_ex / 100),
 'E',
 l_exem_cd,
 l_exem_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END IF;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_berthhire_amt_base,
 'N',
 NULL,
 NULL,
 NULL,
 p_serv_req_id,
 l_rate /*|| ' '
 || DECODE (l_exchange_rate,
 1, 'INR',
 'USD')*/
 );

 IF l_berthhire_amt_levy > 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_berthhire_amt_levy,
 'L',
 l_levy_code,
 l_levy_sl,
 NULL,
 p_serv_req_id,
 NULL);
 END IF;

 IF l_berthhire_amt_ex < 0
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 l_berthhire_amt_ex,
 'E',
 l_exem_cd,
 l_exem_sl,
 NULL,
 p_serv_req_id,
 NULL);
 END IF;
 END IF;

 BEGIN
 SELECT SUM(CEIL (
 (b.readiness_time - a.add_charg_st_dt) * 24
 ))
 INTO l_detention_time
 FROM vs_t_notice_vberth a, vs_t_ow_pilotage_certf b
 WHERE a.vessel_no = b.vessel_no
 AND a.vessel_no = p_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_detention_time := 0;
 END;

 IF l_detention_time > 0
 THEN
 IF p_service_cd IN ('S/57', 'S/58')
 THEN
 IF l_detention_time - 48 > 0
 THEN
 FOR i
 IN (SELECT a.deten_chrg_cd,
 a.deten_chrg_sl,
 a.unit_applicable_per
 FROM vs_m_detention_rate a
 WHERE a.rate_cd = l_rate_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_rate
 * 48
 * l_exchange_rate
 * (i.unit_applicable_per / 100),
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL
 );

 FOR j
 IN (SELECT b.recur_deten_chrg_cd,
 b.recur_sl,
 b.unit_applicable_per
 FROM vs_m_recur_deten_rate b
 WHERE b.deten_chrg_cd = i.deten_chrg_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_rate * l_detention_time
 - 48 * l_exchange_rate
 * (j.unit_applicable_per / 100),
 'R',
 j.recur_deten_chrg_cd,
 j.recur_sl,
 i.deten_chrg_cd,
 p_serv_req_id,
 NULL
 );
 END LOOP;
 END LOOP;
 ELSE
 FOR i
 IN (SELECT a.deten_chrg_cd,
 a.deten_chrg_sl,
 a.unit_applicable_per
 FROM vs_m_detention_rate a
 WHERE a.rate_cd = l_rate_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 l_rate
 * l_detention_time
 * l_exchange_rate
 * (i.unit_applicable_per / 100),
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL
 );
 END LOOP;
 END IF;
 ELSE
 FOR i
 IN (SELECT a.deten_chrg_cd,
 a.deten_chrg_sl,
 a.unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C', a.deten_chrg_inr,
 a.deten_chrg_usd)
 rate
 FROM vs_m_detention_rate a
 WHERE a.rate_cd = l_rate_cd)
 LOOP
 IF l_detention_time < i.unit_applicable_per
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 i.rate * l_detention_time,
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL);
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 i.rate * i.unit_applicable_per,
 'D',
 i.deten_chrg_cd,
 i.deten_chrg_sl,
 NULL,
 p_serv_req_id,
 NULL);

 FOR j
 IN ( SELECT b.recur_deten_chrg_cd,
 b.recur_sl,
 b.unit_applicable_per,
 DECODE (p_status_foreign_coastal,
 'C', b.recur_deten_chrg_inr,
 b.recur_deten_chrg_usd)
 rate
 FROM vs_m_recur_deten_rate b
 WHERE b.deten_chrg_cd = i.deten_chrg_cd
 ORDER BY b.recur_sl)
 LOOP
 IF l_detention_time
 - (i.unit_applicable_per * j.recur_sl) <
 j.unit_applicable_per
 OR j.recur_sl > 1
 THEN
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 j.rate
 * (l_detention_time
 - (i.unit_applicable_per
 * j.recur_sl)),
 'R',
 j.recur_deten_chrg_cd,
 j.recur_sl,
 i.deten_chrg_cd,
 p_serv_req_id,
 NULL
 );

 EXIT;
 ELSE
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (p_service_cd,
 l_rate_cd,
 j.rate * j.unit_applicable_per,
 'R',
 j.recur_deten_chrg_cd,
 j.recur_sl,
 i.deten_chrg_cd,
 p_serv_req_id,
 NULL);
 END IF;
 END LOOP;
 END IF;
 END LOOP;
 END IF;
 END IF;
 ELSE
 FOR i
 IN (SELECT cancel_chrg_cd, cancel_sl, unit_applicable_per
 FROM vs_m_cancellation_rate
 WHERE rate_cd = l_rate_cd)
 LOOP
 INSERT INTO vs_tmp_bill_cal_tab
 VALUES (
 p_service_cd,
 l_rate_cd,
 ( i.unit_applicable_per
 * l_grt
 * l_rate
 * l_exchange_rate),
 'C',
 i.cancel_chrg_cd,
 i.cancel_sl,
 NULL,
 p_serv_req_id,
 l_rate
 /*|| ' '
 || DECODE (l_exchange_rate, 1, 'INR', 'USD')*/
 );
 END LOOP;
 END IF;
 END IF;
 END IF;
 END vs_misc_berthhire_calc_proc;

 PROCEDURE holiday_nonholiday_div_proc (p_start_dt DATE,
 p_end_dt DATE,
 p_zone_id VARCHAR2,
 p_start_time VARCHAR2,
 p_end_time VARCHAR2)
 AS
 TYPE hour_list
 IS
 RECORD (
 st_date DATE,
 end_date DATE,
 night_hour NUMBER,
 normal_hour NUMBER,
 type_flg CHAR
 );

 TYPE hour_list_obj IS TABLE OF hour_list;

 hour_list_tab hour_list_obj;
 l_cnt NUMBER := 0;
 l_h_cnt NUMBER;
 l_holiday_name VARCHAR2 (50);
 BEGIN
 hour_list_tab := hour_list_obj ();

 WHILE (p_start_dt + l_cnt <
 TO_DATE (TO_CHAR (p_end_dt, 'DD-MON-RRRR') || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'))
 LOOP
 hour_list_tab.EXTEND ();

 IF TRUNC (p_start_dt + l_cnt) = TRUNC (p_end_dt)
 THEN
 IF TRUNC (p_start_dt) = TRUNC (p_end_dt)
 THEN
 BEGIN
 SELECT COUNT ( * ) OVER (ORDER BY holiday_date),
 holiday_name
 INTO l_h_cnt, l_holiday_name
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) = TRUNC (p_start_dt);
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 NULL;
 END;

 IF l_h_cnt > 0 OR TO_CHAR (p_start_dt, 'D') = 1
 THEN
 hour_list_tab (hour_list_tab.LAST).st_date := p_start_dt;
 hour_list_tab (hour_list_tab.LAST).end_date := p_end_dt;
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL ( (p_end_dt - p_start_dt) * 24);
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 hour_list_tab (hour_list_tab.LAST).type_flg := 'H';

 IF TO_CHAR (p_start_dt, 'D') = 1
 THEN
 g_holiday_list := 'SUNDAY,';
 ELSE
 g_holiday_list := UPPER (l_holiday_name) || ',';
 END IF;
 ELSE
 hour_list_tab (hour_list_tab.LAST).st_date := p_start_dt;
 hour_list_tab (hour_list_tab.LAST).end_date := p_end_dt;

 IF p_zone_id = 'ZONE/1'
 AND p_start_time IS NOT NULL
 AND p_end_time IS NOT NULL
 THEN
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL (vs_day_night_val_fn (p_start_dt,
 p_end_dt,
 p_start_time,
 p_end_time,
 'D'));
 hour_list_tab (hour_list_tab.LAST).night_hour :=
 CEIL (vs_day_night_val_fn (p_start_dt,
 p_end_dt,
 p_start_time,
 p_end_time,
 'N'));
 ELSE
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL ( (p_end_dt - p_start_dt) * 24);
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 END IF;

 hour_list_tab (hour_list_tab.LAST).type_flg := 'W';
 END IF;
 ELSE
 BEGIN
 SELECT COUNT ( * ) OVER (ORDER BY holiday_date),
 holiday_name
 INTO l_h_cnt, l_holiday_name
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) =
 TRUNC(TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ));
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 NULL;
 END;

 IF l_h_cnt > 0
 OR TO_CHAR (
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 'D'
 ) = 1
 THEN
 hour_list_tab (hour_list_tab.LAST).st_date :=
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).end_date := p_end_dt;
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL( (p_end_dt
 - TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ))
 * 24);
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 hour_list_tab (hour_list_tab.LAST).type_flg := 'H';

 IF TO_CHAR (
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 'D'
 ) = 1
 THEN
 g_holiday_list := g_holiday_list || 'SUNDAY,';
 ELSE
 g_holiday_list :=
 g_holiday_list || UPPER (l_holiday_name) || ',';
 END IF;
 ELSE
 hour_list_tab (hour_list_tab.LAST).st_date :=
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).end_date := p_end_dt;

 IF p_zone_id = 'ZONE/1'
 AND p_start_time IS NOT NULL
 AND p_end_time IS NOT NULL
 THEN
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL(vs_day_night_val_fn (
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 p_end_dt,
 p_start_time,
 p_end_time,
 'D'
 ));
 hour_list_tab (hour_list_tab.LAST).night_hour :=
 CEIL(vs_day_night_val_fn (
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 p_end_dt,
 p_start_time,
 p_end_time,
 'N'
 ));
 ELSE
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL( (p_end_dt
 - TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ))
 * 24);
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 END IF;

 hour_list_tab (hour_list_tab.LAST).type_flg := 'W';
 END IF;
 END IF;
 ELSE
 IF l_cnt = 0
 THEN
 BEGIN
 SELECT COUNT ( * ) OVER (ORDER BY holiday_date),
 holiday_name
 INTO l_h_cnt, l_holiday_name
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) = TRUNC (p_start_dt);
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 NULL;
 END;

 IF l_h_cnt > 0 OR TO_CHAR (p_start_dt, 'D') = 1
 THEN
 hour_list_tab (hour_list_tab.LAST).st_date := p_start_dt;
 hour_list_tab (hour_list_tab.LAST).end_date :=
 TO_DATE (
 TO_CHAR (p_start_dt, 'DD-MON-RRRR') || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL( (TO_DATE (
 TO_CHAR (p_start_dt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 )
 - p_start_dt)
 * 24);
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 hour_list_tab (hour_list_tab.LAST).type_flg := 'H';

 IF TO_CHAR (p_start_dt, 'D') = 1
 THEN
 g_holiday_list := g_holiday_list || 'SUNDAY,';
 ELSE
 g_holiday_list :=
 g_holiday_list || UPPER (l_holiday_name) || ',';
 END IF;
 ELSE
 hour_list_tab (hour_list_tab.LAST).st_date := p_start_dt;
 hour_list_tab (hour_list_tab.LAST).end_date :=
 TO_DATE (
 TO_CHAR (p_start_dt, 'DD-MON-RRRR') || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 );

 IF p_zone_id = 'ZONE/1'
 AND p_start_time IS NOT NULL
 AND p_end_time IS NOT NULL
 THEN
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL(vs_day_night_val_fn (
 p_start_dt,
 TO_DATE (
 TO_CHAR (p_start_dt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 p_start_time,
 p_end_time,
 'D'
 ));
 hour_list_tab (hour_list_tab.LAST).night_hour :=
 CEIL(vs_day_night_val_fn (
 p_start_dt,
 TO_DATE (
 TO_CHAR (p_start_dt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 p_start_time,
 p_end_time,
 'N'
 ));
 ELSE
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL( (TO_DATE (
 TO_CHAR (p_start_dt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 )
 - p_start_dt)
 * 24);
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 END IF;

 hour_list_tab (hour_list_tab.LAST).type_flg := 'W';
 END IF;
 ELSE
 BEGIN
 SELECT COUNT ( * ) OVER (ORDER BY holiday_date),
 holiday_name
 INTO l_h_cnt, l_holiday_name
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) =
 TRUNC(TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ));
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 NULL;
 END;

 IF l_h_cnt > 0
 OR TO_CHAR (
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 'D'
 ) = 1
 THEN
 hour_list_tab (hour_list_tab.LAST).st_date :=
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).end_date :=
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).normal_hour := 24;
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 hour_list_tab (hour_list_tab.LAST).type_flg := 'H';

 IF TO_CHAR (
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 'D'
 ) = 1
 THEN
 g_holiday_list := g_holiday_list || 'SUNDAY,';
 ELSE
 g_holiday_list :=
 g_holiday_list || UPPER (l_holiday_name) || ',';
 END IF;
 ELSE
 hour_list_tab (hour_list_tab.LAST).st_date :=
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).end_date :=
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 );

 IF p_zone_id = 'ZONE/1'
 AND p_start_time IS NOT NULL
 AND p_end_time IS NOT NULL
 THEN
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL(vs_day_night_val_fn (
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 p_start_time,
 p_end_time,
 'D'
 ));
 hour_list_tab (hour_list_tab.LAST).night_hour :=
 CEIL(vs_day_night_val_fn (
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 TO_DATE (
 TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 p_start_time,
 p_end_time,
 'N'
 ));
 ELSE
 hour_list_tab (hour_list_tab.LAST).normal_hour := 24;
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 END IF;

 hour_list_tab (hour_list_tab.LAST).type_flg := 'W';
 END IF;
 END IF;
 END IF;

 l_cnt := l_cnt + 1;
 END LOOP;

 FOR i IN hour_list_tab.FIRST .. hour_list_tab.LAST
 LOOP
 IF hour_list_tab (i).type_flg = 'W'
 THEN
 g_night_hour := g_night_hour + hour_list_tab (i).night_hour;
 g_normal_hour := g_normal_hour + hour_list_tab (i).normal_hour;
 ELSE
 g_holiday_hour := g_holiday_hour + hour_list_tab (i).normal_hour;
 END IF;
 END LOOP;
 END holiday_nonholiday_div_proc;

 FUNCTION vs_day_night_val_fn (p_from_date DATE,
 p_to_date DATE,
 p_night_start_time VARCHAR2,
 p_night_end_time VARCHAR2,
 p_type_flag VARCHAR2)
 RETURN NUMBER
 IS
 l_start_check_val DATE;
 l_end_check_val DATE;
 l_start_dt DATE;
 l_end_dt DATE;
 d NUMBER (10, 2) := 0;
 n NUMBER (10, 2) := 0;
 l_date_count NUMBER := 0;
 l_day_value NUMBER := 0;
 l_day_night_count NUMBER := 0;
 /*======================================*/
 --Example
 --p_night_start_time : 18:00
 --p_night_end_time : 6:00

 --SELECT Vs_Dtv_Fn (TO_DATE('12/7/2012 00:00','dd/mm/rrrr hh24:mi') , TO_DATE('12/7/2012 5:00','dd/mm/rrrr hh24:mi'),'18:00','6:00','N') FROM dual;

 /*=====================================*/
 BEGIN
 SELECT (TO_DATE (
 TO_CHAR (TRUNC (p_from_date) || ' ' || p_night_start_time),
 'dd/mm/rrrr HH24:MI'
 )
 - TO_DATE (
 TO_CHAR (TRUNC (p_from_date) || ' ' || p_night_end_time),
 'dd/mm/rrrr HH24:MI'
 ))
 * 24
 INTO l_day_value
 FROM DUAL;

 SELECT TRUNC (p_to_date) - TRUNC (p_from_date)
 INTO l_date_count
 FROM DUAL;

 SELECT TO_DATE (
 TO_CHAR (TRUNC (p_from_date) || ' ' || p_night_start_time),
 'dd/mm/rrrr HH24:MI'
 )
 INTO l_start_check_val
 FROM DUAL;

 SELECT TO_DATE (
 TO_CHAR (TRUNC (p_from_date) || ' ' || p_night_end_time),
 'dd/mm/rrrr HH24:MI'
 )
 INTO l_end_check_val
 FROM DUAL;

 IF l_date_count = 0
 THEN
 IF p_from_date BETWEEN l_end_check_val AND l_start_check_val
 THEN
 IF p_to_date <= l_start_check_val
 THEN
 d := d + ( (p_to_date - p_from_date) * 24);
 ELSE
 d := d + ( (l_start_check_val - p_from_date) * 24);
 END IF;
 ELSIF p_from_date <= l_end_check_val AND p_to_date <= l_end_check_val
 THEN
 d := d;
 ELSIF p_from_date <= l_end_check_val AND p_to_date BETWEEN l_end_check_val AND l_start_check_val
 THEN
 d := d + ( (p_to_date - l_end_check_val) * 24);
 ELSIF p_from_date <= l_end_check_val AND p_to_date >= l_start_check_val
 THEN
 d := d + ( (l_start_check_val - l_end_check_val) * 24);
 ELSIF p_from_date >= l_start_check_val
 THEN
 d := d;
 END IF;
 ELSE
 SELECT TO_DATE (
 TO_CHAR (TRUNC (p_to_date) || ' ' || p_night_start_time),
 'dd/mm/rrrr HH24:MI'
 )
 INTO l_start_dt
 FROM DUAL;

 SELECT TO_DATE (
 TO_CHAR (TRUNC (p_to_date) || ' ' || p_night_end_time),
 'dd/mm/rrrr HH24:MI'
 )
 INTO l_end_dt
 FROM DUAL;

 IF p_from_date < l_end_check_val
 THEN
 d := d;
 ELSIF p_from_date BETWEEN l_end_check_val AND l_start_check_val
 THEN
 d := d - ( (p_from_date - l_end_check_val) * 24);
 ELSIF p_from_date >= l_start_check_val
 THEN
 d := d - ( (l_start_check_val - l_end_check_val) * 24);
 END IF;

 IF p_to_date >= l_start_dt
 THEN
 d := d + ( (l_start_dt - l_end_dt) * 24);
 ELSIF p_to_date BETWEEN l_end_dt AND l_start_dt
 THEN
 d := d + ( (p_to_date - l_end_dt) * 24);
 ELSIF p_to_date <= l_end_dt
 THEN
 d := d;
 END IF;

 d := d + (l_date_count * l_day_value);
 END IF;

 SELECT (p_to_date - p_from_date) * 24 INTO l_day_night_count FROM DUAL;

 n := l_day_night_count - d;

 IF p_type_flag = 'N'
 THEN
 RETURN (n);
 ELSIF p_type_flag = 'D'
 THEN
 RETURN (d);
 END IF;
 END vs_day_night_val_fn;

 FUNCTION key_gen_proc (p_gen_date IN DATE DEFAULT SYSDATE ,
 p_prefix IN VARCHAR2,
 p_table_nm VARCHAR2,
 p_column_nm VARCHAR2)
 RETURN VARCHAR2
 IS
 l_transaction_no VARCHAR2 (20);
 l_month VARCHAR2 (2);
 l_year VARCHAR2 (2);
 l_ret_year VARCHAR2 (5);
 l_srl_no VARCHAR2 (7);
 l_sql LONG;
 BEGIN
 /* PREFIX -- > TRN */
 BEGIN
 SELECT TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'MM'),
 TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'RR')
 INTO l_month, l_year
 FROM DUAL;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 raise_application_error (-20001, 'Wrong Date Parameters....');
 END;

 IF l_month IN ('01', '02', '03')
 THEN
 l_ret_year := TO_CHAR (TO_NUMBER (l_year) - 1) || '-' || l_year;
 ELSE
 l_ret_year := l_year || '-' || TO_CHAR (TO_NUMBER (l_year) + 1);
 END IF;

 BEGIN
 EXECUTE IMMEDIATE 'SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('
 || p_column_nm
 || ',7,4))),0) + 1),4,0)
 FROM '
 || p_table_nm
 || ' where SUBSTR('
 || p_column_nm
 || ',1,5) = '
 || ''''
 || l_ret_year
 || ''''
 INTO l_srl_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_srl_no := '0001';
 END;

 l_transaction_no := l_ret_year || '/' || l_srl_no || '/' || p_prefix;
 RETURN (l_transaction_no);
 END key_gen_proc;

 PROCEDURE detention_time_calc_proc (p_total_time NUMBER,
 p_first_int_time NUMBER,
 p_next_int_time NUMBER,
 p_d_no OUT NUMBER,
 p_r_d_no OUT NUMBER)
 AS
 l_div_value NUMBER;
 l_mod_value NUMBER;
 l_calc_value NUMBER;
 BEGIN
 l_calc_value := p_total_time - p_first_int_time;

 IF l_calc_value <= 0
 THEN
 p_d_no := 1;
 p_r_d_no := 0;
 ELSE
 l_div_value := FLOOR (l_calc_value / p_next_int_time);
 l_mod_value := MOD (l_calc_value, p_next_int_time);

 IF l_mod_value > 0
 THEN
 l_div_value := l_div_value + 1;
 END IF;

 p_d_no := 1;
 p_r_d_no := l_div_value;
 END IF;
 END detention_time_calc_proc;

 FUNCTION vs_exchance_rate (p_vessel_no VARCHAR2)
 RETURN NUMBER
 IS
 l_exchange_rate NUMBER := 0;
 l_date DATE;
 l_status_foreign_coastal VARCHAR (1);
 BEGIN
 BEGIN
 IF INSTR (p_vessel_no, 'ZB') > 0
 THEN
 SELECT actual_time_in
 INTO l_date
 FROM vs_td_berth_actual
 WHERE vessel_no = p_vessel_no AND movement_type = 'I';
 ELSE
 SELECT anchorage_dt
 INTO l_date
 FROM vs_t_vessel_arrival
 WHERE vessel_no = p_vessel_no;
 END IF;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 BEGIN
 SELECT vessel_along_berth_dt
 INTO l_date
 FROM vs_t_iw_pilotage_certf
 WHERE direct_berth_flag = 'Y' AND vessel_no = p_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 BEGIN
 SELECT cancel_dt
 INTO l_date
 FROM vs_t_vessel_number
 WHERE cancel_flag = 'Y' AND vessel_no = p_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_date := NULL;
 END;
 END;
 END;

 BEGIN
 SELECT 'Y'
 INTO l_status_foreign_coastal
 FROM DUAL
 WHERE 'F' =
 ANY (SELECT status_foreign_coastal
 FROM (SELECT conv_date,
 status_foreign_coastal,
 LAG (status_foreign_coastal, 1)
 OVER (ORDER BY conv_date)
 prev_status_foreign_coastal
 FROM (SELECT conv_date,
 status_foreign_coastal
 FROM po_t_calinv_pcs a
 WHERE calinv_vcn =
 (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no =
 p_vessel_no)
 AND conv_type = 'VSL'
 UNION
 SELECT NVL (
 conv_date,
 TO_DATE (
 '01-JAN-1900',
 'DD-MON-YYYY'
 )
 )
 conv_date,
 status_foreign_coastal
 FROM po_t_calinv_pcs
 WHERE calinv_vcn =
 (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no =
 p_vessel_no)
 AND conv_date IS NULL
 AND approved_reject_by IS NOT NULL)));
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_status_foreign_coastal := 'N';
 END;

 IF l_status_foreign_coastal = 'Y'
 THEN
 IF l_date IS NOT NULL
 THEN
 BEGIN
 SELECT exchange_rate
 INTO l_exchange_rate
 FROM vs_t_usd_exchange_rate
 WHERE TRUNC (exchange_date) = TRUNC (l_date)
 AND del_flag = 'N';
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 SELECT a.exchange_rate
 INTO l_exchange_rate
 FROM ( SELECT exchange_rate
 FROM vs_t_usd_exchange_rate
 WHERE del_flag = 'N'
 ORDER BY exchange_date DESC) a
 WHERE ROWNUM = 1;
 END;
 ELSE
 SELECT a.exchange_rate
 INTO l_exchange_rate
 FROM ( SELECT exchange_rate
 FROM vs_t_usd_exchange_rate
 WHERE del_flag = 'N'
 ORDER BY exchange_date DESC) a
 WHERE ROWNUM = 1;
 END IF;

 RETURN l_exchange_rate;
 ELSE
 RETURN l_exchange_rate;
 END IF;
 END vs_exchance_rate;

 PROCEDURE vs_port_dues_trip_proc (p_vessel_no VARCHAR2,
 p_imo_number VARCHAR2,
 p_anchorage_dt DATE,
 p_trip_cnt OUT NUMBER,
 p_ballast_re_unship_flg OUT VARCHAR2,
 p_priv_vessel_no OUT VARCHAR2,
 p_priv_anchorage_dt OUT DATE)
 AS
 l_first_anc_dt DATE := p_anchorage_dt - 30;
 l_trip_cnt NUMBER := 1;
 l_ballast_re_unship_flg VARCHAR2 (1) := NULL;
 l_vessel_no VARCHAR (20) := NULL;
 l_anchorage_dt DATE := NULL;
 l_min_anchorage DATE;
 l_max_anchorage DATE;
 l_inactive VARCHAR2 (1) := 'N';
 BEGIN
 /*UPDATE vs_t_bill_internal_calc
 SET status_foreign_coastal =
 (SELECT status_foreign_coastal
 FROM vs_vsinfo_vw
 WHERE vessel_no = p_vessel_no)
 WHERE vessel_no = p_vessel_no;*/

 SELECT MIN (anchorage_dt)
 INTO l_min_anchorage
 FROM vs_t_bill_internal_calc
 WHERE imo_number = p_imo_number AND inactive IS NULL;

 l_max_anchorage := l_min_anchorage + 30;

 WHILE l_max_anchorage < p_anchorage_dt
 LOOP
 UPDATE vs_t_bill_internal_calc
 SET inactive = 'Y'
 WHERE imo_number = p_imo_number
 AND anchorage_dt BETWEEN l_min_anchorage
 AND l_max_anchorage;

 l_min_anchorage := l_max_anchorage;
 l_max_anchorage := l_max_anchorage + 30;
 END LOOP;

 BEGIN
 SELECT inactive
 INTO l_inactive
 FROM vs_t_bill_internal_calc
 WHERE vessel_no = p_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_inactive := 'N';
 END;

 IF l_inactive = 'Y'
 THEN
 SELECT ballast_re_unship_flag,
 priv_anchorage_dt,
 trip_no,
 priv_vessel_no
 INTO l_ballast_re_unship_flg,
 l_anchorage_dt,
 l_trip_cnt,
 l_vessel_no
 FROM vs_t_bill_internal_calc
 WHERE vessel_no = p_vessel_no;


 p_trip_cnt := l_trip_cnt;
 p_ballast_re_unship_flg := l_ballast_re_unship_flg;
 p_priv_vessel_no := l_vessel_no;
 p_priv_anchorage_dt := l_anchorage_dt;
 ELSE
 FOR i
 IN ( SELECT status_foreign_coastal,
 ballast_re_unship_flag,
 vessel_no,
 anchorage_dt
 FROM vs_t_bill_internal_calc
 WHERE anchorage_dt BETWEEN l_first_anc_dt AND p_anchorage_dt
 AND imo_number = p_imo_number
 AND vessel_no <> p_vessel_no
 AND inactive IS NULL
 ORDER BY anchorage_dt)
 LOOP
 l_trip_cnt := l_trip_cnt + 1;
 l_ballast_re_unship_flg := i.ballast_re_unship_flag;
 l_vessel_no := i.vessel_no;
 l_anchorage_dt := i.anchorage_dt;

 IF i.status_foreign_coastal = 'F'
 THEN
 l_trip_cnt := 1;
 l_ballast_re_unship_flg := NULL;
 l_vessel_no := NULL;
 l_anchorage_dt := NULL;
 END IF;
 END LOOP;

 UPDATE vs_t_bill_internal_calc
 SET priv_anchorage_dt = l_anchorage_dt,
 trip_no = l_trip_cnt,
 priv_vessel_no = l_vessel_no
 WHERE vessel_no = p_vessel_no;

 p_trip_cnt := l_trip_cnt;
 p_ballast_re_unship_flg := l_ballast_re_unship_flg;
 p_priv_vessel_no := l_vessel_no;
 p_priv_anchorage_dt := l_anchorage_dt;
 END IF;
 END;

 FUNCTION vs_process_or_not (p_party_cd VARCHAR2,
 p_calinv_vcn VARCHAR2,
 p_vessel_no VARCHAR2,
 p_service_cat VARCHAR2,
 p_vessel_rotation NUMBER)
 RETURN VARCHAR2
 AS
 l_f_cold_move_flag VARCHAR2 (1);
 l_f_status_foreign_coastal VARCHAR2 (1);
 l_f_location_cd2 VARCHAR2 (10);
 l_s_location_cd2 VARCHAR2 (10);
 l_s_cold_move_flag VARCHAR2 (1);
 l_s_status_foreign_coastal VARCHAR2 (1);
 BEGIN
 IF INSTR (p_service_cat, 'ST/4') > 0
 THEN
 FOR i
 IN (SELECT ROWNUM sl,
 a.cold_move_flag,
 b.status_foreign_coastal,
 (SELECT man_loc_cd
 FROM vs_mh_locmaster
 WHERE location_cd = a.location_cd2)
 man_loc_cd
 FROM vs_td_service_actual a,
 table(vs_vessel_conv_fn (p_vessel_no,
 p_party_cd,
 p_service_cat)) b
 WHERE a.calinv_vcn = p_calinv_vcn
 AND a.party_cd = p_party_cd
 AND a.service_cd IN ('S/50', 'S/49', 'S/108', 'S/107')
 AND a.vessel_rotation = p_vessel_rotation
 AND a.actual_serv_id = b.actual_serv_id)
 LOOP
 IF i.sl = 1
 THEN
 l_f_cold_move_flag := i.cold_move_flag;
 l_f_status_foreign_coastal := i.status_foreign_coastal;
 l_f_location_cd2 := i.man_loc_cd;
 ELSE
 l_s_cold_move_flag := i.cold_move_flag;
 l_s_status_foreign_coastal := i.status_foreign_coastal;
 l_s_location_cd2 := i.man_loc_cd;
 END IF;
 END LOOP;

 IF l_f_cold_move_flag = l_s_cold_move_flag
 AND l_f_status_foreign_coastal = l_s_status_foreign_coastal
 THEN
 IF l_f_location_cd2 = l_s_location_cd2
 THEN
 RETURN 'N' || ',' || l_f_location_cd2;
 ELSE
 RETURN 'N'
 || ','
 || l_f_location_cd2
 || ','
 || l_s_location_cd2;
 END IF;
 ELSE
 RETURN 'Y';
 END IF;
 ELSE
 RETURN 'Y';
 END IF;
 END;
END EPISVOC.vs_service_calc_amt_pkg; 
/

