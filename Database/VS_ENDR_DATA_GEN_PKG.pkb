CREATE OR REPLACE PACKAGE BODY "VS_ENDR_DATA_GEN_PKG"
AS
 /******************************************************************************
 NAME: EPISVOC.VS_ENDR_DATA_GEN_PKG
 PURPOSE:

 REVISIONS:
 Ver Date Author Description
 --------- ---------- --------------- ------------------------------------
 1.0 3/2/2013 1. Created this package body.
 ******************************************************************************/

 PROCEDURE vs_endr_data_gen (p_vessel_no IN VARCHAR2)
 IS
 l_actual_serv_id VARCHAR2 (20);
 l_sailed_date DATE;
 l_anchorage_dt DATE;
 l_calinv_vcn VARCHAR2 (20);
 l_cnt NUMBER;
 l_cnt1 NUMBER;
 l_out_mov_flg VARCHAR2 (1);
 l_pilotage_certf_no VARCHAR2 (20);
 l_end_date DATE;
 l_movement_type VARCHAR2 (1);
 l_vessel_no VARCHAR2 (20);

 TYPE vs_certf_process_data
 IS
 RECORD (
 pilotage_certf_no VARCHAR2 (20),
 vessel_no VARCHAR2 (20),
 cold_move_flag VARCHAR2 (1),
 from_location_cd VARCHAR2 (10),
 to_location_cd VARCHAR2 (10),
 deten_from_dt DATE,
 deten_upto_dt DATE,
 start_dt DATE,
 end_date DATE,
 direct_berth_flag VARCHAR2 (1),
 actual_time_in DATE,
 ref_vessel_no VARCHAR2 (20),
 movement_purpose_flag VARCHAR2 (1),
 movement_type VARCHAR2 (1),
 berth_type_flag VARCHAR2 (1),
 calinv_vcn VARCHAR2 (20)
 );

 TYPE vs_certf_process_data_obj IS TABLE OF vs_certf_process_data;


 vs_certf_process_data_tab vs_certf_process_data_obj;
 BEGIN
 vs_service_wise_cnt_tab ('PLT') := 0;
 vs_service_wise_cnt_tab ('TUG') := 0;
 vs_service_wise_cnt_tab ('ANC') := 0;
 vs_service_wise_cnt_tab ('LGT') := 0;
 vs_service_wise_cnt_tab ('PDS') := 0;
 vs_service_wise_cnt_tab ('BHC') := 0;


 SELECT b.pilotage_certf_no,
 b.vessel_no,
 DECODE (b.cold_move_flag, 'C', 'Y', 'N') cold_move_flag,
 b.from_location_cd,
 b.to_location_cd,
 b.deten_from_dt,
 b.deten_upto_dt,
 b.start_dt,
 b.end_date,
 b.direct_berth_flag,
 a.actual_time_in,
 a.ref_vessel_no,
 DECODE (a.movement_purpose_flag, 'P', 'Y', 'N')
 movement_purpose_flag,
 a.movement_type,
 a.berth_type_flag,
 c.calinv_vcn
 BULK COLLECT
 INTO vs_certf_process_data_tab
 FROM vs_th_berth_actual c,
 vs_td_berth_actual a,
 table(vs_fetch_certf_data_fn(cursor(SELECT movement_type,
 vessel_no,
 shifting_sl_no
 FROM vs_td_berth_actual
 WHERE vessel_no =
 p_vessel_no))) b
 WHERE a.vessel_no = b.vessel_no
 AND a.shifting_sl_no = b.shifting_sl_no
 AND a.vessel_no = c.vessel_no
 ORDER BY a.shifting_sl_no;

 IF vs_certf_process_data_tab.COUNT > 0
 THEN
 l_out_mov_flg := 'N';

 FOR i IN vs_certf_process_data_tab.FIRST .. vs_certf_process_data_tab.LAST
 LOOP
 IF vs_certf_process_data_tab (i).movement_type = 'I'
 THEN
 inward_service_plan (
 vs_certf_process_data_tab (i).calinv_vcn,
 vs_certf_process_data_tab (i).ref_vessel_no,
 vs_certf_process_data_tab (i).pilotage_certf_no,
 vs_certf_process_data_tab (i).movement_purpose_flag,
 vs_certf_process_data_tab (i).cold_move_flag,
 vs_certf_process_data_tab (i).vessel_no,
 vs_certf_process_data_tab (i).from_location_cd,
 vs_certf_process_data_tab (i).to_location_cd,
 vs_certf_process_data_tab (i).deten_from_dt,
 vs_certf_process_data_tab (i).deten_upto_dt,
 vs_certf_process_data_tab (i).start_dt,
 vs_certf_process_data_tab (i).end_date,
 vs_certf_process_data_tab (i).movement_type
 );
 ELSIF vs_certf_process_data_tab (i).movement_type = 'S'
 THEN
 shifting_service_plan (
 vs_certf_process_data_tab (i).calinv_vcn,
 vs_certf_process_data_tab (i).ref_vessel_no,
 vs_certf_process_data_tab (i).pilotage_certf_no,
 vs_certf_process_data_tab (i).movement_purpose_flag,
 vs_certf_process_data_tab (i).cold_move_flag,
 vs_certf_process_data_tab (i).vessel_no,
 vs_certf_process_data_tab (i).from_location_cd,
 vs_certf_process_data_tab (i).to_location_cd,
 vs_certf_process_data_tab (i).deten_from_dt,
 vs_certf_process_data_tab (i).deten_upto_dt,
 vs_certf_process_data_tab (i).start_dt,
 vs_certf_process_data_tab (i).end_date,
 vs_certf_process_data_tab (i).movement_type
 );
 ELSIF vs_certf_process_data_tab (i).movement_type = 'O'
 THEN
 outward_service_plan (
 vs_certf_process_data_tab (i).calinv_vcn,
 vs_certf_process_data_tab (i).ref_vessel_no,
 vs_certf_process_data_tab (i).pilotage_certf_no,
 vs_certf_process_data_tab (i).movement_purpose_flag,
 vs_certf_process_data_tab (i).cold_move_flag,
 vs_certf_process_data_tab (i).vessel_no,
 vs_certf_process_data_tab (i).from_location_cd,
 vs_certf_process_data_tab (i).to_location_cd,
 vs_certf_process_data_tab (i).deten_from_dt,
 vs_certf_process_data_tab (i).deten_upto_dt,
 vs_certf_process_data_tab (i).start_dt,
 vs_certf_process_data_tab (i).end_date,
 vs_certf_process_data_tab (i).movement_type
 );
 END IF;


 IF vs_certf_process_data_tab (i).movement_type = 'I'
 AND vs_certf_process_data_tab (i).direct_berth_flag <> 'Y'
 THEN
 BEGIN
 SELECT anchorage_dt
 INTO l_anchorage_dt
 FROM vs_t_vessel_arrival
 WHERE calinv_vcn =
 vs_certf_process_data_tab (i).calinv_vcn;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_anchorage_dt := NULL;
 END;


 pilotage_service_gen (
 vs_certf_process_data_tab (i).calinv_vcn,
 vs_certf_process_data_tab (i).pilotage_certf_no,
 l_anchorage_dt,
 vs_certf_process_data_tab (i).start_dt,
 vs_certf_process_data_tab (i).movement_type,
 vs_certf_process_data_tab (i).vessel_no
 );
 ELSIF vs_certf_process_data_tab (i).movement_type = 'S' AND vs_certf_process_data_tab(i).from_location_cd = 'LOC/65'
 THEN
 l_out_mov_flg := 'Y';

 pilotage_service_gen (
 vs_certf_process_data_tab (i).calinv_vcn,
 vs_certf_process_data_tab (i).pilotage_certf_no,
 g_end_date,
 vs_certf_process_data_tab (i).start_dt,
 vs_certf_process_data_tab (i).movement_type,
 vs_certf_process_data_tab (i).vessel_no
 );
 ELSIF vs_certf_process_data_tab (i).movement_type = 'S' AND vs_certf_process_data_tab(i).to_location_cd = 'LOC/65'
 THEN
 l_calinv_vcn := vs_certf_process_data_tab (i).calinv_vcn;
 l_pilotage_certf_no :=
 vs_certf_process_data_tab (i).pilotage_certf_no;
 l_end_date := vs_certf_process_data_tab (i).end_date;
 l_movement_type := vs_certf_process_data_tab (i).movement_type;
 l_vessel_no := vs_certf_process_data_tab (i).vessel_no;
 ELSIF vs_certf_process_data_tab (i).movement_type = 'O' AND vs_certf_process_data_tab(i).actual_time_in IS NOT NULL
 THEN
 BEGIN
 SELECT sailed_date
 INTO l_sailed_date
 FROM vs_t_sail_out
 WHERE calinv_vcn =
 vs_certf_process_data_tab (i).calinv_vcn;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_sailed_date := NULL;
 END;

 l_out_mov_flg := 'Y';

 pilotage_service_gen (
 vs_certf_process_data_tab (i).calinv_vcn,
 vs_certf_process_data_tab (i).pilotage_certf_no,
 vs_certf_process_data_tab (i).actual_time_in,
 l_sailed_date,
 vs_certf_process_data_tab (i).movement_type,
 vs_certf_process_data_tab (i).vessel_no
 );
 END IF;

 g_from_location_cd :=
 vs_certf_process_data_tab (i).from_location_cd;
 g_to_location_cd := vs_certf_process_data_tab (i).to_location_cd;
 g_start_dt := vs_certf_process_data_tab (i).start_dt;
 g_end_date := vs_certf_process_data_tab (i).end_date;
 g_berth_type_flag := vs_certf_process_data_tab (i).berth_type_flag;
 g_movement_type := vs_certf_process_data_tab (i).movement_type;
 END LOOP;

 IF l_out_mov_flg = 'N' AND l_pilotage_certf_no IS NOT NULL
 THEN
 BEGIN
 SELECT sailed_date
 INTO l_sailed_date
 FROM vs_t_sail_out
 WHERE calinv_vcn = l_calinv_vcn;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_sailed_date := NULL;
 END;

 pilotage_service_gen (l_calinv_vcn,
 l_pilotage_certf_no,
 l_end_date,
 l_sailed_date,
 l_movement_type,
 l_vessel_no);
 END IF;
 ELSE
 SELECT COUNT ( * )
 INTO l_cnt
 FROM vs_th_berth_actual c, vs_td_berth_actual a
 WHERE c.vessel_no = a.vessel_no AND c.vessel_no = p_vessel_no;

 IF l_cnt = 0
 THEN
 BEGIN
 SELECT anchorage_dt
 INTO l_anchorage_dt
 FROM vs_t_vessel_arrival
 WHERE vessel_no = p_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 NULL;
 END;

 SELECT calinv_vcn
 INTO l_calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no;

 BEGIN
 SELECT sailed_date
 INTO l_sailed_date
 FROM vs_t_sail_out
 WHERE calinv_vcn = l_calinv_vcn;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_sailed_date := NULL;
 END;

 IF l_anchorage_dt IS NOT NULL AND l_sailed_date IS NOT NULL
 THEN
 UPDATE vs_t_vessel_number
 SET cancel_flag = 'T'
 WHERE vessel_no = p_vessel_no;


 SELECT COUNT ( * )
 INTO l_cnt1
 FROM vs_th_service_actual
 WHERE calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no);

 IF l_cnt1 = 0
 THEN
 INSERT INTO vs_th_service_actual (calinv_vcn,
 vessel_no,
 vsl_type_cd,
 created_by,
 created_on,
 zone_id)
 SELECT calinv_vcn,
 vessel_no,
 vsl_type_cd,
 'ADMIN',
 SYSDATE,
 zone_id
 FROM vs_th_service_plan
 WHERE calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no);
 END IF;


 pilotage_service_gen (l_calinv_vcn,
 l_calinv_vcn,
 l_anchorage_dt,
 l_sailed_date,
 'I',
 p_vessel_no);
 END IF;
 END IF;
 END IF;

 vs_tug_data_process (p_vessel_no);

 FOR i
 IN (SELECT a.calinv_vcn,
 a.serv_req_id,
 a.service_cd,
 a.total_qty,
 a.uom_cd,
 a.status_flag,
 a.del_flag,
 a.no_of_tug_barge,
 a.port_conv_flag,
 a.loc_cat_cd1,
 a.loc_cat_cd2,
 a.location_cd1,
 a.location_cd2,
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
 'ADMIN',
 SYSDATE,
 a.start_date,
 a.end_date,
 a.more_than_10ton_flag,
 a.harbour_type,
 a.party_cd,
 b.end_man_code
 FROM vs_td_service_plan a, vs_m_services b
 WHERE calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no)
 AND a.service_cd = b.service_cd
 AND b.service_type_cd NOT IN
 (SELECT b.service_type_cd
 FROM vs_t_end_certf_st a, vs_m_services b
 WHERE calinv_vcn = a.calinv_vcn
 AND a.service_cd = b.service_cd)
 AND a.del_flag = 'N'
 AND serv_req_amendment_no =
 (SELECT MAX (c.serv_req_amendment_no)
 FROM vs_td_service_plan c
 WHERE c.serv_req_id = a.serv_req_id
 AND c.calinv_vcn = a.calinv_vcn))
 LOOP
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (
 i.start_date,
 i.end_man_code,
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab (i.end_man_code)
 );


 vs_service_wise_cnt_tab (i.end_man_code) :=
 vs_service_wise_cnt_tab (i.end_man_code) + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (
 party_cd,
 calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 service_cd,
 total_qty,
 uom_cd,
 status_flag,
 del_flag,
 no_of_tug_barge,
 port_conv_flag,
 loc_cat_cd1,
 loc_cat_cd2,
 location_cd1,
 location_cd2,
 cold_move_flag,
 berth_type_flag,
 port_premisis_flag,
 owned_by_port_flag,
 ballast_reship_unship_flag,
 cargo_tonnage,
 deck_cargo_tonnage,
 last_visit_dt,
 towage_flag,
 wharf_crane_avl_flag,
 nw_period_hday_flag,
 priority_vessel_no,
 created_by,
 created_on,
 start_date,
 end_date,
 more_than_10ton_flag,
 harbour_type,
 ref_calinv_vcn,
 pilotage_certf_no,
 pay_or_not
 )
 VALUES (
 i.party_cd,
 i.calinv_vcn,
 l_actual_serv_id,
 0,
 i.service_cd,
 i.total_qty,
 i.uom_cd,
 i.status_flag,
 i.del_flag,
 i.no_of_tug_barge,
 i.port_conv_flag,
 i.loc_cat_cd1,
 i.loc_cat_cd2,
 i.location_cd1,
 i.location_cd2,
 i.cold_move_flag,
 i.berth_type_flag,
 i.port_premisis_flag,
 i.owned_by_port_flag,
 i.ballast_reship_unship_flag,
 i.cargo_tonnage,
 i.deck_cargo_tonnage,
 i.last_visit_dt,
 i.towage_flag,
 i.wharf_crane_avl_flag,
 i.nw_period_hday_flag,
 i.priority_vessel_no,
 'ADMIN',
 SYSDATE,
 CASE
 WHEN i.service_cd = 'S/6'
 THEN
 NVL (l_anchorage_dt, i.start_date)
 ELSE
 i.start_date
 END,
 CASE
 WHEN i.service_cd = 'S/6' THEN NULL
 ELSE i.end_date
 END,
 i.more_than_10ton_flag,
 i.harbour_type,
 i.calinv_vcn,
 i.serv_req_id,
 CASE WHEN i.service_cd = 'S/6' THEN NULL ELSE 'N' END
 );
 END LOOP;


 UPDATE vs_td_service_actual_st
 SET approved = NULL
 WHERE calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no)
 AND bill_endr_no IS NULL AND approved <> 'C';

 MERGE INTO vs_td_service_actual_st a
 USING vs_t_end_certf_st b
 ON ( a.pilotage_certf_no = b.pilotage_certf_no
 AND a.service_cd = b.service_cd
 AND NVL (a.anch_cnt, 1) = NVL (b.anch_cnt, 1))
 WHEN MATCHED
 THEN
 UPDATE SET
 a.party_cd = b.party_cd,
 a.calinv_vcn = b.calinv_vcn,
 a.status_foreign_coastal = b.status_foreign_coastal,
 a.total_qty = b.total_qty,
 a.uom_cd = b.uom_cd,
 a.status_flag = b.status_flag,
 a.del_flag = b.del_flag,
 a.no_of_tug_barge = b.no_of_tug_barge,
 a.port_conv_flag = b.port_conv_flag,
 a.location_cd1 = b.location_cd1,
 a.location_cd2 = b.location_cd2,
 a.cold_move_flag = b.cold_move_flag,
 a.berth_type_flag = b.berth_type_flag,
 a.port_premisis_flag = b.port_premisis_flag,
 a.owned_by_port_flag = b.owned_by_port_flag,
 a.ballast_reship_unship_flag = b.ballast_reship_unship_flag,
 a.wharf_crane_avl_flag = b.wharf_crane_avl_flag,
 a.created_by = b.created_by,
 a.created_on = b.created_on,
 a.start_date = b.start_date,
 a.end_date = b.end_date,
 a.vessel_rotation = b.vessel_rotation,
 a.ref_calinv_vcn = b.ref_calinv_vcn,
 a.pay_or_not = b.pay_or_not,
 a.approved = 'A'
 WHEN NOT MATCHED
 THEN
 INSERT (party_cd,
 calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 status_flag,
 del_flag,
 no_of_tug_barge,
 port_conv_flag,
 location_cd1,
 location_cd2,
 cold_move_flag,
 berth_type_flag,
 port_premisis_flag,
 owned_by_port_flag,
 ballast_reship_unship_flag,
 wharf_crane_avl_flag,
 created_by,
 created_on,
 start_date,
 end_date,
 ref_calinv_vcn,
 pilotage_certf_no,
 service_cd,
 vessel_rotation,
 anch_cnt,
 pay_or_not,
 approved)
 VALUES (b.party_cd,
 b.calinv_vcn,
 b.actual_serv_id,
 b.actual_serv_amendment_no,
 b.status_foreign_coastal,
 b.total_qty,
 b.uom_cd,
 b.status_flag,
 b.del_flag,
 b.no_of_tug_barge,
 b.port_conv_flag,
 b.location_cd1,
 b.location_cd2,
 b.cold_move_flag,
 b.berth_type_flag,
 b.port_premisis_flag,
 b.owned_by_port_flag,
 b.ballast_reship_unship_flag,
 b.wharf_crane_avl_flag,
 b.created_by,
 b.created_on,
 b.start_date,
 b.end_date,
 b.ref_calinv_vcn,
 b.pilotage_certf_no,
 b.service_cd,
 b.vessel_rotation,
 b.anch_cnt,
 b.pay_or_not,
 'A');

 DELETE FROM vs_td_service_actual_st
 WHERE approved IS NULL
 AND calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no)
 AND bill_endr_no IS NULL;

 DELETE FROM vs_t_end_certf_st;
 --END IF;
 END;

 FUNCTION vs_fetch_certf_data_fn (p_sql sys_refcursor)
 RETURN vs_certf_data_tab
 PIPELINED
 PARALLEL_ENABLE(PARTITION p_sql BY ANY)
 IS
 l_vs_certf_data vs_certf_data;
 l_movement_type vs_td_berth_actual.movement_type%TYPE;
 l_vessel_no vs_td_berth_actual.vessel_no%TYPE;
 l_shifting_sl_no vs_td_berth_actual.shifting_sl_no%TYPE;
 BEGIN
 LOOP
 FETCH p_sql INTO l_movement_type, l_vessel_no, l_shifting_sl_no;

 EXIT WHEN p_sql%NOTFOUND;

 IF l_movement_type = 'I'
 THEN
 SELECT vs_certf_data (iw_pilotage_certf_no,
 vessel_no,
 shifting_sl_no,
 cold_move_flag,
 from_location_cd,
 to_location_cd,
 deten_from_dt,
 deten_upto_dt,
 pilot_board_dt,
 vessel_along_berth_dt,
 direct_berth_flag)
 INTO l_vs_certf_data
 FROM vs_t_iw_pilotage_certf
 WHERE vessel_no = l_vessel_no
 AND shifting_sl_no = l_shifting_sl_no;

 PIPE ROW (l_vs_certf_data);
 ELSIF l_movement_type = 'S'
 THEN
 SELECT vs_certf_data (shift_pilotage_certf_no,
 vessel_no,
 shifting_sl_no,
 cold_move_flag,
 from_location_cd,
 to_location_cd,
 deten_from_dt,
 deten_upto_dt,
 vessel_vacate_dt,
 vessel_secured_dt,
 NULL)
 INTO l_vs_certf_data
 FROM vs_t_shift_pilotage_certf
 WHERE vessel_no = l_vessel_no
 AND shifting_sl_no = l_shifting_sl_no;

 PIPE ROW (l_vs_certf_data);
 ELSIF l_movement_type = 'O'
 THEN
 SELECT vs_certf_data (ow_pilotage_certf_no,
 vessel_no,
 shifting_sl_no,
 cold_move_flag,
 from_location_cd,
 to_location_cd,
 deten_from_dt,
 deten_upto_dt,
 berth_vacate_dt,
 pilot_disem_dt,
 NULL)
 INTO l_vs_certf_data
 FROM vs_t_ow_pilotage_certf
 WHERE vessel_no = l_vessel_no
 AND shifting_sl_no = l_shifting_sl_no;

 PIPE ROW (l_vs_certf_data);
 END IF;
 END LOOP;

 CLOSE p_sql;

 RETURN;
 END vs_fetch_certf_data_fn;

 PROCEDURE inward_service_plan (p_calinv_vcn VARCHAR2,
 p_ref_vessel_no VARCHAR2,
 p_pilotage_certf_no VARCHAR2,
 p_movement_purpose_flag VARCHAR2,
 p_cold_move_flag VARCHAR2,
 p_vessel_no VARCHAR2,
 p_from_location_cd VARCHAR2,
 p_to_location_cd VARCHAR2,
 p_deten_from_dt DATE,
 p_deten_upto_dt DATE,
 p_start_dt DATE,
 p_end_dt DATE,
 p_movement_type VARCHAR2)
 IS
 l_cnt1 NUMBER;
 l_actual_serv_id VARCHAR2 (20);
 l_anchorage_dt DATE;
 l_ballast_cargo_bc VARCHAR2 (1);
 BEGIN
 BEGIN
 SELECT anchorage_dt
 INTO l_anchorage_dt
 FROM vs_t_vessel_arrival
 WHERE calinv_vcn = p_calinv_vcn;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_anchorage_dt := NULL;
 END;


 SELECT CV.ballast_cargo_bc
 INTO l_ballast_cargo_bc
 FROM vs_th_berman_voyage_pcs bh,
 vs_td_berman_berth_pcs bb,
 po_t_calinv_pcs CV
 WHERE bh.berman_document_number = bb.berman_document_number
 AND bh.berman_ammendment_number = bb.berman_ammendment_number
 AND bh.berman_vcn = CV.calinv_vcn
 AND CV.calinv_amendment_number =
 (SELECT MAX (calinv_amendment_number)
 FROM po_t_calinv_pcs
 WHERE calinv_vcn = CV.calinv_vcn)
 AND bh.berman_vcn = p_calinv_vcn;

 SELECT COUNT ( * )
 INTO l_cnt1
 FROM vs_th_service_actual
 WHERE calinv_vcn = p_calinv_vcn;


 IF l_cnt1 = 0
 THEN
 INSERT INTO vs_th_service_actual (calinv_vcn,
 vessel_no,
 vsl_type_cd,
 created_by,
 created_on,
 zone_id)
 SELECT calinv_vcn,
 vessel_no,
 vsl_type_cd,
 'ADMIN',
 SYSDATE,
 zone_id
 FROM vs_th_service_plan
 WHERE calinv_vcn = p_calinv_vcn;
 END IF;



 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (COALESCE (l_anchorage_dt, p_end_dt),
 'PDS',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PDS'));

 vs_service_wise_cnt_tab ('PDS') := vs_service_wise_cnt_tab ('PDS') + 1;

 -- g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 total_qty,
 uom_cd,
 del_flag,
 ballast_reship_unship_flag,
 created_by,
 created_on,
 start_date,
 pilotage_certf_no,
 ref_calinv_vcn)
 SELECT p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/6',
 grt_mt,
 'U/126',
 'N',
 DECODE (l_ballast_cargo_bc, 'B', 'B', 'G'),
 'ADMIN',
 SYSDATE,
 COALESCE (l_anchorage_dt, p_end_dt),
 p_pilotage_certf_no,
 p_calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE calinv_vcn = p_calinv_vcn;



 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_start_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));

 vs_service_wise_cnt_tab ('PLT') := vs_service_wise_cnt_tab ('PLT') + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 cold_move_flag,
 owned_by_port_flag,
 created_by,
 created_on,
 del_flag,
 start_date,
 pilotage_certf_no,
 ref_calinv_vcn,
 location_cd2,
 vessel_rotation)
 SELECT p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/49',
 status_foreign_coastal,
 grt_mt,
 'U/126',
 p_cold_move_flag,
 p_movement_purpose_flag,
 'ADMIN',
 SYSDATE,
 'N',
 p_start_dt,
 p_pilotage_certf_no,
 CASE
 WHEN p_ref_vessel_no IS NOT NULL
 THEN
 (SELECT a.calinv_vcn
 FROM vs_vsinfo_endr_vw a
 WHERE a.vessel_no = p_ref_vessel_no)
 ELSE
 p_calinv_vcn
 END,
 p_to_location_cd,
 g_rotation
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no;


 IF p_deten_from_dt IS NOT NULL AND p_deten_upto_dt IS NOT NULL
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_deten_from_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));

 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn)
 SELECT p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/13',
 status_foreign_coastal,
 CEIL ( (p_deten_upto_dt - p_deten_from_dt) * 24 * 60),
 'U/7',
 'ADMIN',
 SYSDATE,
 'N',
 p_deten_from_dt,
 p_deten_upto_dt,
 p_pilotage_certf_no,
 CASE
 WHEN p_ref_vessel_no IS NOT NULL
 THEN
 (SELECT a.calinv_vcn
 FROM vs_vsinfo_endr_vw a
 WHERE a.vessel_no = p_ref_vessel_no)
 ELSE
 p_calinv_vcn
 END
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no;
 END IF;

 IF p_movement_type <> g_movement_type
 THEN
 FOR i
 IN (SELECT calinv_vcn,
 deten_from_dt,
 deten_upto_dt,
 iw_pilotage_certf_no,
 certf_type_flag,
 pilot_board_dt
 FROM vs_t_iw_pilotage_certf
 WHERE certf_type_flag IN ('C', 'D')
 AND vessel_no = p_vessel_no)
 LOOP
 IF i.certf_type_flag = 'C'
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.pilot_board_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));

 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn)
 VALUES (i.calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/12',
 NULL,
 NULL,
 'U/126',
 'ADMIN',
 SYSDATE,
 'N',
 i.pilot_board_dt,
 NULL,
 i.iw_pilotage_certf_no,
 i.calinv_vcn);
 END IF;


 IF i.deten_from_dt IS NOT NULL AND i.deten_upto_dt IS NOT NULL
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.deten_from_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));



 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 -- g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (
 calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn
 )
 VALUES (
 i.calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/13',
 NULL,
 CEIL( (i.deten_upto_dt - i.deten_from_dt)
 * 24
 * 60),
 'U/7',
 'ADMIN',
 SYSDATE,
 'N',
 i.deten_from_dt,
 i.deten_upto_dt,
 i.iw_pilotage_certf_no,
 i.calinv_vcn
 );
 END IF;
 END LOOP;
 END IF;
 END inward_service_plan;

 PROCEDURE outward_service_plan (p_calinv_vcn VARCHAR2,
 p_ref_vessel_no VARCHAR2,
 p_pilotage_certf_no VARCHAR2,
 p_movement_purpose_flag VARCHAR2,
 p_cold_move_flag VARCHAR2,
 p_vessel_no VARCHAR2,
 p_from_location_cd VARCHAR2,
 p_to_location_cd VARCHAR2,
 p_deten_from_dt DATE,
 p_deten_upto_dt DATE,
 p_start_dt DATE,
 p_end_dt DATE,
 p_movement_type VARCHAR2)
 IS
 l_cnt1 NUMBER;
 l_actual_serv_id VARCHAR2 (20);
 l_wharf_crane_avl_flag VARCHAR2 (1);
 BEGIN
 SELECT wharf_crane_avl_flag
 INTO l_wharf_crane_avl_flag
 FROM vs_mh_locmaster
 WHERE location_cd = g_to_location_cd;

 SELECT COUNT ( * )
 INTO l_cnt1
 FROM vs_th_service_actual
 WHERE calinv_vcn = p_calinv_vcn;

 IF l_cnt1 = 0
 THEN
 INSERT INTO vs_th_service_actual (calinv_vcn,
 vessel_no,
 vsl_type_cd,
 created_by,
 created_on,
 zone_id)
 SELECT calinv_vcn,
 vessel_no,
 vsl_type_cd,
 'ADMIN',
 SYSDATE,
 zone_id
 FROM vs_th_service_plan
 WHERE calinv_vcn = p_calinv_vcn;
 END IF;


 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (g_end_date,
 'BHC',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('BHC'));

 vs_service_wise_cnt_tab ('BHC') := vs_service_wise_cnt_tab ('BHC') + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 total_qty,
 uom_cd,
 del_flag,
 location_cd1,
 location_cd2,
 port_premisis_flag,
 start_date,
 end_date,
 created_by,
 created_on,
 pilotage_certf_no,
 wharf_crane_avl_flag,
 ref_calinv_vcn,
 vessel_rotation)
 VALUES (p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/9',
 CEIL ( (p_start_dt - g_end_date) * 24),
 'U/6',
 'N',
 NULL,
 g_to_location_cd,
 g_berth_type_flag,
 g_end_date,
 p_start_dt,
 'ADMIN',
 SYSDATE,
 p_pilotage_certf_no,
 l_wharf_crane_avl_flag,
 p_calinv_vcn,
 g_rotation);

 --g_counter := g_counter + 1;

 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_start_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));

 vs_service_wise_cnt_tab ('PLT') := vs_service_wise_cnt_tab ('PLT') + 1;



 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 cold_move_flag,
 owned_by_port_flag,
 created_by,
 created_on,
 del_flag,
 start_date,
 pilotage_certf_no,
 ref_calinv_vcn,
 location_cd2,
 vessel_rotation)
 SELECT p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/50',
 status_foreign_coastal,
 grt_mt,
 'U/126',
 p_cold_move_flag,
 p_movement_purpose_flag,
 'ADMIN',
 SYSDATE,
 'N',
 p_start_dt,
 p_pilotage_certf_no,
 CASE
 WHEN p_ref_vessel_no IS NOT NULL
 THEN
 (SELECT a.calinv_vcn
 FROM vs_vsinfo_endr_vw a
 WHERE a.vessel_no = p_ref_vessel_no)
 ELSE
 p_calinv_vcn
 END,
 p_from_location_cd,
 g_rotation
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no;



 IF p_deten_from_dt IS NOT NULL AND p_deten_upto_dt IS NOT NULL
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_deten_from_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));


 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 -- g_counter := g_counter + 1;


 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn)
 SELECT p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/13',
 status_foreign_coastal,
 CEIL ( (p_deten_upto_dt - p_deten_from_dt) * 24 * 60),
 'U/7',
 'ADMIN',
 SYSDATE,
 'N',
 p_deten_from_dt,
 p_deten_upto_dt,
 p_pilotage_certf_no,
 CASE
 WHEN p_ref_vessel_no IS NOT NULL
 THEN
 (SELECT a.calinv_vcn
 FROM vs_vsinfo_endr_vw a
 WHERE a.vessel_no = p_ref_vessel_no)
 ELSE
 p_calinv_vcn
 END
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no;
 END IF;

 IF p_movement_type <> g_movement_type
 THEN
 FOR i
 IN (SELECT calinv_vcn,
 deten_from_dt,
 deten_upto_dt,
 ow_pilotage_certf_no,
 certf_type_flag,
 pilot_board_dt
 FROM vs_t_ow_pilotage_certf
 WHERE certf_type_flag IN ('C', 'D')
 AND vessel_no = p_vessel_no)
 LOOP
 IF i.certf_type_flag = 'C'
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.pilot_board_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));
 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 -- g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn)
 VALUES (i.calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/12',
 NULL,
 NULL,
 'U/126',
 'ADMIN',
 SYSDATE,
 'N',
 i.pilot_board_dt,
 NULL,
 i.ow_pilotage_certf_no,
 i.calinv_vcn);
 END IF;


 IF i.deten_from_dt IS NOT NULL AND i.deten_upto_dt IS NOT NULL
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.deten_from_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));

 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 -- g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (
 calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn
 )
 VALUES (
 i.calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/13',
 NULL,
 CEIL( (i.deten_upto_dt - i.deten_from_dt)
 * 24
 * 60),
 'U/7',
 'ADMIN',
 SYSDATE,
 'N',
 i.deten_from_dt,
 i.deten_upto_dt,
 i.ow_pilotage_certf_no,
 i.calinv_vcn
 );
 END IF;
 END LOOP;
 END IF;
 END outward_service_plan;

 PROCEDURE shifting_service_plan (p_calinv_vcn VARCHAR2,
 p_ref_vessel_no VARCHAR2,
 p_pilotage_certf_no VARCHAR2,
 p_movement_purpose_flag VARCHAR2,
 p_cold_move_flag VARCHAR2,
 p_vessel_no VARCHAR2,
 p_from_location_cd VARCHAR2,
 p_to_location_cd VARCHAR2,
 p_deten_from_dt DATE,
 p_deten_upto_dt DATE,
 p_start_dt DATE,
 p_end_dt DATE,
 p_movement_type VARCHAR2)
 IS
 l_cnt1 NUMBER;
 l_actual_serv_id VARCHAR2 (20);
 l_wharf_crane_avl_flag VARCHAR2 (1);
 BEGIN
 SELECT wharf_crane_avl_flag
 INTO l_wharf_crane_avl_flag
 FROM vs_mh_locmaster
 WHERE location_cd = g_to_location_cd;



 SELECT COUNT ( * )
 INTO l_cnt1
 FROM vs_th_service_actual
 WHERE calinv_vcn = p_calinv_vcn;

 IF l_cnt1 = 0
 THEN
 INSERT INTO vs_th_service_actual (calinv_vcn,
 vessel_no,
 vsl_type_cd,
 created_by,
 created_on,
 zone_id)
 SELECT calinv_vcn,
 vessel_no,
 vsl_type_cd,
 'ADMIN',
 SYSDATE,
 zone_id
 FROM vs_th_service_plan
 WHERE calinv_vcn = p_calinv_vcn;
 END IF;

 IF p_from_location_cd <> 'LOC/65'
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (g_end_date,
 'BHC',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('BHC'));
 vs_service_wise_cnt_tab ('BHC') :=
 vs_service_wise_cnt_tab ('BHC') + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 total_qty,
 uom_cd,
 del_flag,
 location_cd1,
 location_cd2,
 port_premisis_flag,
 start_date,
 end_date,
 created_by,
 created_on,
 pilotage_certf_no,
 wharf_crane_avl_flag,
 ref_calinv_vcn,
 vessel_rotation)
 VALUES (p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/9',
 CEIL ( (p_start_dt - g_end_date) * 24),
 'U/6',
 'N',
 NULL,
 g_to_location_cd,
 g_berth_type_flag,
 g_end_date,
 p_start_dt,
 'ADMIN',
 SYSDATE,
 p_pilotage_certf_no,
 l_wharf_crane_avl_flag,
 p_calinv_vcn,
 g_rotation);
 -- g_counter := g_counter + 1;
 END IF;

 IF p_deten_from_dt IS NOT NULL AND p_deten_upto_dt IS NOT NULL
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_deten_from_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));

 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn)
 SELECT p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/13',
 status_foreign_coastal,
 CEIL ( (p_deten_upto_dt - p_deten_from_dt) * 24 * 60),
 'U/7',
 'ADMIN',
 SYSDATE,
 'N',
 p_deten_from_dt,
 p_deten_upto_dt,
 p_pilotage_certf_no,
 CASE
 WHEN p_ref_vessel_no IS NOT NULL
 THEN
 (SELECT a.calinv_vcn
 FROM vs_vsinfo_endr_vw a
 WHERE a.vessel_no = p_ref_vessel_no)
 ELSE
 p_calinv_vcn
 END
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no;
 END IF;

 IF p_to_location_cd = 'LOC/65'
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_start_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));
 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 -- g_counter := g_counter + 1;



 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 cold_move_flag,
 owned_by_port_flag,
 created_by,
 created_on,
 del_flag,
 start_date,
 pilotage_certf_no,
 ref_calinv_vcn,
 location_cd2,
 vessel_rotation)
 SELECT p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/108',
 status_foreign_coastal,
 grt_mt,
 'U/126',
 p_cold_move_flag,
 p_movement_purpose_flag,
 'ADMIN',
 SYSDATE,
 'N',
 p_start_dt,
 p_pilotage_certf_no,
 CASE
 WHEN p_ref_vessel_no IS NOT NULL
 THEN
 (SELECT a.calinv_vcn
 FROM vs_vsinfo_endr_vw a
 WHERE a.vessel_no = p_ref_vessel_no)
 ELSE
 p_calinv_vcn
 END,
 p_from_location_cd,
 g_rotation
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no;
 g_rotation := g_rotation + 1;
 ELSIF p_from_location_cd = 'LOC/65'
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_start_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));

 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 cold_move_flag,
 owned_by_port_flag,
 created_by,
 created_on,
 del_flag,
 start_date,
 pilotage_certf_no,
 ref_calinv_vcn,
 location_cd2,
 vessel_rotation)
 SELECT p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/107',
 status_foreign_coastal,
 grt_mt,
 'U/126',
 p_cold_move_flag,
 p_movement_purpose_flag,
 'ADMIN',
 SYSDATE,
 'N',
 p_start_dt,
 p_pilotage_certf_no,
 CASE
 WHEN p_ref_vessel_no IS NOT NULL
 THEN
 (SELECT a.calinv_vcn
 FROM vs_vsinfo_endr_vw a
 WHERE a.vessel_no = p_ref_vessel_no)
 ELSE
 p_calinv_vcn
 END,
 p_to_location_cd,
 g_rotation
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no;
 ELSE
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_start_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));

 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 total_qty,
 uom_cd,
 del_flag,
 location_cd1,
 location_cd2,
 cold_move_flag,
 owned_by_port_flag,
 start_date,
 end_date,
 created_by,
 created_on,
 pilotage_certf_no,
 ref_calinv_vcn,
 vessel_rotation)
 VALUES (p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/14',
 NULL,
 NULL,
 'N',
 p_from_location_cd,
 p_to_location_cd,
 p_cold_move_flag,
 p_movement_purpose_flag,
 p_start_dt,
 p_end_dt,
 'ADMIN',
 SYSDATE,
 p_pilotage_certf_no,
 CASE
 WHEN p_ref_vessel_no IS NOT NULL
 THEN
 (SELECT a.calinv_vcn
 FROM vs_vsinfo_endr_vw a
 WHERE a.vessel_no = p_ref_vessel_no)
 ELSE
 p_calinv_vcn
 END,
 g_rotation);
 -- g_counter := g_counter + 1;
 END IF;

 IF p_movement_type <> g_movement_type
 THEN
 FOR i
 IN (SELECT calinv_vcn,
 deten_from_dt,
 deten_upto_dt,
 shift_pilotage_certf_no,
 certf_type_flag,
 pilot_board_dt
 FROM vs_t_shift_pilotage_certf
 WHERE certf_type_flag IN ('C', 'D')
 AND vessel_no = p_vessel_no)
 LOOP
 IF i.certf_type_flag = 'C'
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.pilot_board_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));
 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn)
 VALUES (i.calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/12',
 NULL,
 NULL,
 'U/126',
 'ADMIN',
 SYSDATE,
 'N',
 i.pilot_board_dt,
 NULL,
 i.shift_pilotage_certf_no,
 i.calinv_vcn);
 END IF;


 IF i.deten_from_dt IS NOT NULL AND i.deten_upto_dt IS NOT NULL
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.deten_from_dt,
 'PLT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('PLT'));
 vs_service_wise_cnt_tab ('PLT') :=
 vs_service_wise_cnt_tab ('PLT') + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (
 calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 status_foreign_coastal,
 total_qty,
 uom_cd,
 created_by,
 created_on,
 del_flag,
 start_date,
 end_date,
 pilotage_certf_no,
 ref_calinv_vcn
 )
 VALUES (
 i.calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/13',
 NULL,
 CEIL( (i.deten_upto_dt - i.deten_from_dt)
 * 24
 * 60),
 'U/7',
 'ADMIN',
 SYSDATE,
 'N',
 i.deten_from_dt,
 i.deten_upto_dt,
 i.shift_pilotage_certf_no,
 i.calinv_vcn
 );
 END IF;
 END LOOP;
 END IF;
 END shifting_service_plan;

 PROCEDURE pilotage_service_gen (p_calinv_vcn VARCHAR2,
 p_pilotage_certf_no VARCHAR2,
 p_start_dt DATE,
 p_end_dt DATE,
 p_movement_type VARCHAR2,
 p_vessel_no VARCHAR2)
 IS
 l_cnt1 NUMBER;
 l_actual_serv_id VARCHAR2 (20);
 l_lighterage_nd_dt DATE;
 l_lighterage_st_dt DATE;
 l_lighterage_hour NUMBER;

 TYPE obj_anc_final_time IS RECORD (st_dt_time DATE, end_dt_time DATE);

 TYPE tab_anc_final_time IS TABLE OF obj_anc_final_time;

 tab_anc_final_time_var tab_anc_final_time := tab_anc_final_time ();
 BEGIN
 SELECT COUNT ( * )
 INTO l_cnt1
 FROM vs_th_service_actual
 WHERE calinv_vcn = p_calinv_vcn;

 IF l_cnt1 = 0
 THEN
 INSERT INTO vs_th_service_actual (calinv_vcn,
 vessel_no,
 vsl_type_cd,
 created_by,
 created_on,
 zone_id)
 SELECT calinv_vcn,
 vessel_no,
 vsl_type_cd,
 'ADMIN',
 SYSDATE,
 zone_id
 FROM vs_th_service_plan
 WHERE calinv_vcn = p_calinv_vcn;
 END IF;

 BEGIN
 SELECT NVL (CEIL ( (completion_dt - commence_dt) * 24), 0),
 commence_dt,
 completion_dt
 INTO l_lighterage_hour, l_lighterage_st_dt, l_lighterage_nd_dt
 FROM vs_th_service_lighterage
 WHERE vessel_no = p_vessel_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_lighterage_hour := -1;
 END;

 IF l_lighterage_hour = 0
 THEN
 SELECT CEIL ( (MAX (operation_date) - MIN (operation_date)) * 24),
 MIN (operation_date),
 MAX (operation_date)
 INTO l_lighterage_hour, l_lighterage_st_dt, l_lighterage_nd_dt
 FROM vs_td_service_lighterage
 WHERE vessel_no = p_vessel_no
 GROUP BY vessel_no;
 END IF;


 IF p_movement_type = 'I' AND l_lighterage_hour > 0
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (p_start_dt,
 'LGT',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('LGT'));

 vs_service_wise_cnt_tab ('LGT') :=
 vs_service_wise_cnt_tab ('LGT') + 1;

 -- g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 total_qty,
 uom_cd,
 del_flag,
 start_date,
 end_date,
 created_by,
 created_on,
 pilotage_certf_no,
 ref_calinv_vcn)
 VALUES (p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/31',
 CEIL ( (l_lighterage_nd_dt - l_lighterage_st_dt) * 24),
 'U/6',
 'N',
 l_lighterage_st_dt,
 l_lighterage_nd_dt,
 'ADMIN',
 SYSDATE,
 p_pilotage_certf_no,
 p_calinv_vcn);
 END IF;

 IF l_lighterage_st_dt BETWEEN p_start_dt AND p_end_dt
 THEN
 tab_anc_final_time_var.EXTEND ();
 tab_anc_final_time_var (tab_anc_final_time_var.LAST).st_dt_time :=
 p_start_dt;
 tab_anc_final_time_var (tab_anc_final_time_var.LAST).end_dt_time :=
 l_lighterage_st_dt;
 END IF;

 IF l_lighterage_nd_dt BETWEEN p_start_dt AND p_end_dt
 THEN
 tab_anc_final_time_var.EXTEND ();
 tab_anc_final_time_var (tab_anc_final_time_var.LAST).st_dt_time :=
 l_lighterage_nd_dt;
 tab_anc_final_time_var (tab_anc_final_time_var.LAST).end_dt_time :=
 p_end_dt;
 ELSIF (l_lighterage_st_dt NOT BETWEEN p_start_dt AND p_end_dt AND l_lighterage_nd_dt NOT BETWEEN p_start_dt AND p_end_dt) OR (l_lighterage_st_dt IS NULL AND l_lighterage_nd_dt IS NULL)
 THEN
 tab_anc_final_time_var.EXTEND ();
 tab_anc_final_time_var (tab_anc_final_time_var.LAST).st_dt_time :=
 p_start_dt;
 tab_anc_final_time_var (tab_anc_final_time_var.LAST).end_dt_time :=
 p_end_dt;
 END IF;

 FOR l IN tab_anc_final_time_var.FIRST .. tab_anc_final_time_var.LAST
 LOOP
 IF CEIL( (tab_anc_final_time_var (l).end_dt_time
 - tab_anc_final_time_var (l).st_dt_time)
 * 24) > 0
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (
 tab_anc_final_time_var (l).st_dt_time,
 'ANC',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('ANC')
 );


 vs_service_wise_cnt_tab ('ANC') :=
 vs_service_wise_cnt_tab ('ANC') + 1;

 --g_counter := g_counter + 1;



 INSERT INTO vs_t_end_certf_st (
 calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 total_qty,
 uom_cd,
 del_flag,
 start_date,
 end_date,
 created_by,
 created_on,
 pilotage_certf_no,
 ref_calinv_vcn,
 anch_cnt
 )
 VALUES (
 p_calinv_vcn,
 l_actual_serv_id,
 0,
 NULL,
 'S/18',
 CEIL( (tab_anc_final_time_var (l).end_dt_time
 - tab_anc_final_time_var (l).st_dt_time)
 * 24),
 'U/6',
 'N',
 tab_anc_final_time_var (l).st_dt_time,
 tab_anc_final_time_var (l).end_dt_time,
 'ADMIN',
 SYSDATE,
 p_pilotage_certf_no,
 p_calinv_vcn,
 l
 );
 END IF;
 END LOOP;
 END pilotage_service_gen;

 FUNCTION vs_serviceplan_key_gen_fn (p_gen_date IN DATE DEFAULT SYSDATE ,
 p_prefix IN VARCHAR2,
 p_table_nm VARCHAR2,
 p_column_nm VARCHAR2,
 p_counter NUMBER)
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
 || ',7,4))),0) + 1)'
 || '+'
 || p_counter
 || ',4,0)
 FROM '
 || p_table_nm
 || ' where SUBSTR('
 || p_column_nm
 || ',1,5) = '
 || ''''
 || l_ret_year
 || ''''
 || ' AND '
 || p_column_nm
 || ' LIKE '
 || ''''
 || '%'
 || p_prefix
 || ''''
 INTO l_srl_no;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_srl_no := '0001';
 END;

 l_transaction_no := l_ret_year || '/' || l_srl_no || '/' || p_prefix;

 RETURN (l_transaction_no);
 END vs_serviceplan_key_gen_fn;

 PROCEDURE vs_tug_data_process (p_vessel_no VARCHAR2)
 AS
 l_cnt1 NUMBER;
 -- l_cnt4 NUMBER;
 l_end_man_code VARCHAR2 (10);
 l_actual_serv_id VARCHAR2 (20);

 -- l_cnt3 NUMBER := 1;

 TYPE obj_actual_serv_id
 IS
 TABLE OF vs_td_service_actual.actual_serv_id%TYPE;

 tab_actual_serv_id obj_actual_serv_id := obj_actual_serv_id ();
 BEGIN
 SELECT COUNT ( * )
 INTO l_cnt1
 FROM vs_th_service_actual a, vs_vsinfo_vw b
 WHERE a.calinv_vcn = b.calinv_vcn AND b.vessel_no = p_vessel_no;

 IF l_cnt1 = 0
 THEN
 INSERT INTO vs_th_service_actual (calinv_vcn,
 vessel_no,
 vsl_type_cd,
 created_by,
 created_on,
 zone_id)
 SELECT a.calinv_vcn,
 a.vessel_no,
 a.vsl_type_cd,
 'ADMIN',
 SYSDATE,
 a.zone_id
 FROM vs_th_service_plan a, vs_vsinfo_vw b
 WHERE a.calinv_vcn = b.calinv_vcn
 AND b.vessel_no = p_vessel_no;
 END IF;

 SELECT end_man_code
 INTO l_end_man_code
 FROM vs_m_services
 WHERE service_cd = 'S/16';

 /*SELECT COUNT (DISTINCT actual_serv_id)
 INTO l_cnt4
 FROM vs_td_service_actual a, vs_vsinfo_vw b, vs_m_services c
 WHERE a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 AND b.vessel_no = p_vessel_no
 AND c.service_type_cd = 'ST/8';

 IF l_cnt4 > 0
 THEN
 SELECT DISTINCT actual_serv_id
 BULK COLLECT INTO tab_actual_serv_id
 FROM vs_td_service_actual a, vs_vsinfo_vw b, vs_m_services c
 WHERE a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 AND b.vessel_no = p_vessel_no
 AND c.service_type_cd = 'ST/8';

 FORALL j IN tab_actual_serv_id.FIRST .. tab_actual_serv_id.LAST
 DELETE FROM vs_td_service_actual
 WHERE actual_serv_id = tab_actual_serv_id (j);
 END IF;*/

 FOR i
 IN (SELECT a.tug_util_no,
 a.party_cd,
 a.start_time,
 a.end_time,
 b.calinv_vcn,
 c.service_cd
 FROM vs_t_tug_utilization a, vs_vsinfo_vw b, vs_m_tug c
 WHERE a.vessel_no = b.vessel_no
 AND a.tug_cd = c.tug_cd
 AND b.vessel_no = p_vessel_no
 AND a.party_cd IS NOT NULL)
 LOOP
 /* IF l_cnt4 = 0
 THEN
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.start_time,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID'
 );
 ELSE
 IF tab_actual_serv_id.COUNT >= l_cnt3
 THEN
 l_actual_serv_id := tab_actual_serv_id (l_cnt3);
 ELSE
 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.start_time,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID'
 );
 END IF;
 END IF;*/

 l_actual_serv_id :=
 vs_serviceplan_key_gen_fn (i.start_time,
 'TUG',
 'VS_TD_SERVICE_ACTUAL_ST',
 'ACTUAL_SERV_ID',
 vs_service_wise_cnt_tab ('TUG'));

 vs_service_wise_cnt_tab ('TUG') :=
 vs_service_wise_cnt_tab ('TUG') + 1;

 --g_counter := g_counter + 1;

 INSERT INTO vs_t_end_certf_st (calinv_vcn,
 actual_serv_id,
 actual_serv_amendment_no,
 party_cd,
 service_cd,
 total_qty,
 uom_cd,
 del_flag,
 start_date,
 end_date,
 created_by,
 created_on,
 ref_calinv_vcn,
 pilotage_certf_no)
 VALUES (i.calinv_vcn,
 l_actual_serv_id,
 0,
 i.party_cd,
 i.service_cd,
 CEIL ( (i.end_time - i.start_time) * 24),
 'U/6',
 'N',
 i.start_time,
 i.end_time,
 'ADMIN',
 SYSDATE,
 i.calinv_vcn,
 i.tug_util_no);
 --l_cnt3 := l_cnt3 + 1;
 END LOOP;
 END vs_tug_data_process;
END EPISVOC.vs_endr_data_gen_pkg; 
/

