CREATE OR REPLACE PROCEDURE "VS_AGENT_CONV_PROC" (
 p_vessel_no VARCHAR2,
 p_service_cat VARCHAR2
)
AS
 l_agent_code VARCHAR2 (20);
 l_cnt2 NUMBER;
 l_cnt3 NUMBER;
 l_cnt4 NUMBER;
 l_conv_date DATE;
 l_actual_serv_id VARCHAR2 (20);
 l_end_man_code VARCHAR2 (10);
 l_no_data_found NUMBER;

 TYPE obj_actual_serv_id
 IS
 TABLE OF vs_td_service_actual.actual_serv_id%TYPE;

 TYPE obj_act_serv_id_ref
 IS
 TABLE OF vs_td_service_actual.actual_serv_id%TYPE
 INDEX BY VARCHAR2 (10);

 tab_act_serv_id_ref obj_act_serv_id_ref; /*:= obj_act_serv_id_ref ();*/
 tab_actual_serv_id obj_actual_serv_id := obj_actual_serv_id ();
BEGIN
 IF SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN
 vs_endr_data_gen_zoneb_pkg.vs_endr_data_gen (p_vessel_no);
 ELSE
 vs_endr_data_gen_pkg.vs_endr_data_gen (p_vessel_no);
 END IF;


 UPDATE vs_td_service_actual
 SET approved = NULL
 WHERE calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no)
 AND bill_endr_no IS NULL;

 -- IF p_service_cat <> 'ST/8'
 -- THEN
 FOR i
 IN (SELECT DECODE (a.service_cd,
 'S/12', d.service_type_cd || a.service_cd,
 d.service_type_cd)
 service_type_cd,
 a.party_cd,
 a.actual_serv_id,
 a.calinv_vcn,
 a.service_cd,
 a.total_qty,
 a.uom_cd,
 a.status_flag,
 a.rate_cd,
 a.no_of_tug_barge,
 a.port_conv_flag,
 a.loc_cat_cd1,
 a.loc_cat_cd2,
 a.location_cd1,
 a.location_cd2,
 a.not_utilized_flag,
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
 a.start_date,
 a.end_date,
 a.more_than_10ton_flag,
 a.harbour_type,
 a.del_flag,
 a.ref_calinv_vcn,
 a.vessel_rotation,
 a.pay_or_not
 FROM vs_td_service_actual_st a,
 vs_th_service_actual b,
 vs_m_services c,
 vs_m_servicetype d
 WHERE a.actual_serv_amendment_no =
 (SELECT MAX (c.actual_serv_amendment_no)
 FROM vs_td_service_actual_st c
 WHERE c.actual_serv_id = a.actual_serv_id
 AND c.calinv_vcn = a.calinv_vcn)
 AND a.calinv_vcn = b.calinv_vcn
 AND c.service_cd = a.service_cd
 AND d.service_type_cd = c.service_type_cd
 /*AND (d.service_type_cd =
 NVL (p_service_cat, d.service_type_cd)
 OR INSTR (p_service_cat, d.service_type_cd) > 0)*/
 AND a.bill_endr_no IS NULL
 AND a.del_flag = 'N'
 AND b.vessel_no = p_vessel_no)
 LOOP
 FOR j
 IN (SELECT conv_date, agent_code
 FROM po_t_calinv_pcs
 WHERE calinv_vcn = NVL (i.ref_calinv_vcn, i.calinv_vcn)
 AND conv_type = 'AGT'
 UNION
 SELECT NVL (conv_date, TO_DATE ('01-JAN-1900', 'DD-MON-YYYY'))
 conv_date,
 agent_code
 FROM po_t_calinv_pcs
 WHERE calinv_vcn = NVL (i.ref_calinv_vcn, i.calinv_vcn)
 AND conv_date IS NULL
 AND approved_reject_by IS NOT NULL
 ORDER BY conv_date DESC)
 LOOP
 IF i.start_date > j.conv_date
 AND i.service_type_cd IN
 ('ST/3', 'ST/4', 'ST/21S/12', 'ST/7', 'ST/9', 'ST/8')
 THEN
 SELECT end_man_code
 INTO l_end_man_code
 FROM vs_m_services
 WHERE service_cd = i.service_cd;

 BEGIN
 SELECT DISTINCT actual_serv_id
 INTO l_actual_serv_id
 FROM vs_td_service_actual
 WHERE ref_serv_id = i.actual_serv_id;

 DELETE FROM vs_td_service_actual
 WHERE ref_serv_id = i.actual_serv_id;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_actual_serv_id :=
 CASE
 WHEN SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN
 gn_tran_pk_zoneb_gen_fn (l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID',
 4,
 i.start_date)
 ELSE
 vs_serviceplan_key_gen_fn (i.start_date,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID')
 END;
 END;

 INSERT INTO vs_td_service_actual (
 actual_serv_id,
 actual_serv_amendment_no,
 calinv_vcn,
 service_cd,
 total_qty,
 uom_cd,
 status_flag,
 rate_cd,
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
 start_date,
 end_date,
 more_than_10ton_flag,
 harbour_type,
 party_cd,
 created_by,
 created_on,
 ref_serv_id,
 del_flag,
 ref_calinv_vcn,
 vessel_rotation,
 not_utilized_flag,
 pay_or_not,
 approved
 )
 VALUES (
 l_actual_serv_id,
 0,
 i.calinv_vcn,
 i.service_cd,
 i.total_qty,
 i.uom_cd,
 i.status_flag,
 i.rate_cd,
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
 i.start_date,
 i.end_date,
 i.more_than_10ton_flag,
 i.harbour_type,
 DECODE (i.service_type_cd,
 'ST/8', i.party_cd,
 j.agent_code),
 'ADMIN',
 SYSDATE,
 i.actual_serv_id,
 i.del_flag,
 NVL (i.ref_calinv_vcn, i.calinv_vcn),
 i.vessel_rotation,
 i.not_utilized_flag,
 i.pay_or_not,
 'A'
 );

 /*PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 j.status_foreign_coastal,
 i.start_date,
 i.end_date
 ));*/
 EXIT;
 END IF;

 IF i.start_date > j.conv_date
 AND i.service_type_cd IN
 ('ST/5',
 'ST/23',
 'ST/8',
 'ST/19',
 'ST/21',
 'ST/6',
 'ST/24')
 THEN
 SELECT end_man_code
 INTO l_end_man_code
 FROM vs_m_services
 WHERE service_cd = i.service_cd;

 SELECT COUNT (DISTINCT actual_serv_id)
 INTO l_cnt4
 FROM vs_td_service_actual
 WHERE ref_serv_id = i.actual_serv_id;

 IF l_cnt4 > 0
 THEN
 SELECT DISTINCT actual_serv_id
 BULK COLLECT
 INTO tab_actual_serv_id
 FROM vs_td_service_actual
 WHERE ref_serv_id = i.actual_serv_id;

 DELETE FROM vs_td_service_actual
 WHERE ref_serv_id = i.actual_serv_id;
 END IF;

 SELECT COUNT ( * )
 INTO l_cnt2
 FROM po_t_calinv_pcs
 WHERE calinv_vcn = NVL (i.ref_calinv_vcn, i.calinv_vcn)
 AND conv_type = 'AGT'
 AND conv_date BETWEEN i.start_date AND i.end_date;

 l_cnt3 := 1;

 IF l_cnt2 > 0
 THEN
 l_agent_code := j.agent_code;
 l_conv_date := i.start_date;

 FOR k
 IN ( SELECT conv_date, agent_code
 FROM po_t_calinv_pcs
 WHERE calinv_vcn = NVL (i.ref_calinv_vcn, i.calinv_vcn)
 AND conv_type = 'AGT'
 AND conv_date BETWEEN i.start_date AND i.end_date
 ORDER BY conv_date ASC)
 LOOP
 IF l_cnt4 = 0
 THEN
 l_actual_serv_id :=
 CASE
 WHEN SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN
 gn_tran_pk_zoneb_gen_fn (
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID',
 4,
 l_conv_date
 )
 ELSE
 vs_serviceplan_key_gen_fn (
 l_conv_date,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID'
 )
 END;
 ELSE
 IF tab_actual_serv_id.COUNT >= l_cnt3
 THEN
 l_actual_serv_id := tab_actual_serv_id (l_cnt3);
 ELSE
 l_actual_serv_id :=
 CASE
 WHEN SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN
 gn_tran_pk_zoneb_gen_fn (
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID',
 4,
 i.start_date
 )
 ELSE
 vs_serviceplan_key_gen_fn (
 i.start_date,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID'
 )
 END;
 END IF;
 END IF;

 INSERT INTO vs_td_service_actual (
 actual_serv_id,
 actual_serv_amendment_no,
 calinv_vcn,
 service_cd,
 total_qty,
 uom_cd,
 status_flag,
 rate_cd,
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
 start_date,
 end_date,
 more_than_10ton_flag,
 harbour_type,
 party_cd,
 created_by,
 created_on,
 ref_serv_id,
 del_flag,
 ref_calinv_vcn,
 vessel_rotation,
 not_utilized_flag,
 pay_or_not,
 approved
 )
 VALUES (
 l_actual_serv_id,
 0,
 i.calinv_vcn,
 i.service_cd,
 CASE
 WHEN i.service_cd = 'S/13'
 THEN
 CEIL( (k.conv_date - l_conv_date)
 * 24
 * 60)
 ELSE
 CEIL (
 (k.conv_date - l_conv_date) * 24
 )
 END,
 i.uom_cd,
 i.status_flag,
 i.rate_cd,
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
 l_conv_date,
 k.conv_date,
 i.more_than_10ton_flag,
 i.harbour_type,
 l_agent_code,
 'ADMIN',
 SYSDATE,
 i.actual_serv_id,
 i.del_flag,
 NVL (i.ref_calinv_vcn, i.calinv_vcn),
 i.vessel_rotation,
 i.not_utilized_flag,
 i.pay_or_not,
 'A'
 );

 /*PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 l_status_foreign_coastal,
 l_conv_date,
 k.conv_date
 ));*/
 l_agent_code := k.agent_code;
 l_conv_date := k.conv_date;
 l_cnt3 := l_cnt3 + 1;
 END LOOP;

 IF l_cnt4 = 0
 THEN
 l_actual_serv_id :=
 CASE
 WHEN SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN
 gn_tran_pk_zoneb_gen_fn (l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID',
 4,
 l_conv_date)
 ELSE
 vs_serviceplan_key_gen_fn (l_conv_date,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID')
 END;
 ELSE
 IF tab_actual_serv_id.COUNT >= l_cnt3
 THEN
 l_actual_serv_id := tab_actual_serv_id (l_cnt3);
 ELSE
 l_actual_serv_id :=
 CASE
 WHEN SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN
 gn_tran_pk_zoneb_gen_fn (
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID',
 4,
 i.start_date
 )
 ELSE
 vs_serviceplan_key_gen_fn (
 i.start_date,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID'
 )
 END;
 END IF;
 END IF;

 INSERT INTO vs_td_service_actual (
 actual_serv_id,
 actual_serv_amendment_no,
 calinv_vcn,
 service_cd,
 total_qty,
 uom_cd,
 status_flag,
 rate_cd,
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
 start_date,
 end_date,
 more_than_10ton_flag,
 harbour_type,
 party_cd,
 created_by,
 created_on,
 ref_serv_id,
 del_flag,
 ref_calinv_vcn,
 vessel_rotation,
 not_utilized_flag,
 pay_or_not,
 approved
 )
 VALUES (
 l_actual_serv_id,
 0,
 i.calinv_vcn,
 i.service_cd,
 CASE
 WHEN i.service_cd = 'S/13'
 THEN
 CEIL (
 (i.end_date - l_conv_date) * 24 * 60
 )
 ELSE
 CEIL ( (i.end_date - l_conv_date) * 24)
 END,
 i.uom_cd,
 i.status_flag,
 i.rate_cd,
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
 l_conv_date,
 i.end_date,
 i.more_than_10ton_flag,
 i.harbour_type,
 l_agent_code,
 'ADMIN',
 SYSDATE,
 i.actual_serv_id,
 i.del_flag,
 NVL (i.ref_calinv_vcn, i.calinv_vcn),
 i.vessel_rotation,
 i.not_utilized_flag,
 i.pay_or_not,
 'A'
 );
 /*PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 l_status_foreign_coastal,
 l_conv_date,
 i.end_date
 ));*/
 ELSE
 IF l_cnt4 = 0
 THEN
 l_actual_serv_id :=
 CASE
 WHEN SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN
 gn_tran_pk_zoneb_gen_fn (l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID',
 4,
 i.start_date)
 ELSE
 vs_serviceplan_key_gen_fn (i.start_date,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID')
 END;
 ELSE
 IF tab_actual_serv_id.COUNT >= l_cnt3
 THEN
 l_actual_serv_id := tab_actual_serv_id (l_cnt3);
 ELSE
 l_actual_serv_id :=
 CASE
 WHEN SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN
 gn_tran_pk_zoneb_gen_fn (
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID',
 4,
 i.start_date
 )
 ELSE
 vs_serviceplan_key_gen_fn (
 i.start_date,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID'
 )
 END;
 END IF;
 END IF;

 INSERT INTO vs_td_service_actual (
 actual_serv_id,
 actual_serv_amendment_no,
 calinv_vcn,
 service_cd,
 total_qty,
 uom_cd,
 status_flag,
 rate_cd,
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
 start_date,
 end_date,
 more_than_10ton_flag,
 harbour_type,
 party_cd,
 created_by,
 created_on,
 ref_serv_id,
 del_flag,
 ref_calinv_vcn,
 vessel_rotation,
 not_utilized_flag,
 pay_or_not,
 approved
 )
 VALUES (
 l_actual_serv_id,
 0,
 i.calinv_vcn,
 i.service_cd,
 CASE
 WHEN i.service_cd = 'S/13'
 THEN
 CEIL (
 (i.end_date - i.start_date) * 24 * 60
 )
 ELSE
 CEIL ( (i.end_date - i.start_date) * 24)
 END,
 i.uom_cd,
 i.status_flag,
 i.rate_cd,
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
 i.start_date,
 i.end_date,
 i.more_than_10ton_flag,
 i.harbour_type,
 j.agent_code,
 'ADMIN',
 SYSDATE,
 i.actual_serv_id,
 i.del_flag,
 NVL (i.ref_calinv_vcn, i.calinv_vcn),
 i.vessel_rotation,
 i.not_utilized_flag,
 i.pay_or_not,
 'A'
 );
 /*PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 j.status_foreign_coastal,
 i.start_date,
 i.end_date
 ));*/
 END IF;

 EXIT;
 END IF;
 END LOOP;
 END LOOP;


 DELETE FROM vs_td_service_actual
 WHERE approved IS NULL
 AND calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no)
 AND bill_endr_no IS NULL;



 -- ELSE
 --vs_tug_data_process (p_vessel_no);
 -- END IF;

 /* FOR i IN (SELECT actual_serv_id, service_cd
 FROM vs_td_service_actual a
 WHERE calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no)
 AND pay_or_not = 'N'
 AND a.actual_serv_amendment_no =
 (SELECT MAX (c.actual_serv_amendment_no)
 FROM vs_td_service_actual c
 WHERE c.actual_serv_id = a.actual_serv_id
 AND c.calinv_vcn = a.calinv_vcn))
 LOOP
 --tab_act_serv_id_ref.EXTEND ();
 tab_act_serv_id_ref (i.service_cd) := i.actual_serv_id;
 END LOOP;*/

 /************************** for reund

 DELETE FROM vs_td_service_actual
 WHERE calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no)
 AND pay_or_not = 'N';

 FOR j IN
 (SELECT o.*
 FROM vs_td_service_plan o, vs_m_services a
 WHERE calinv_vcn = (SELECT calinv_vcn
 FROM vs_vsinfo_endr_vw
 WHERE vessel_no = p_vessel_no)
 AND o.service_cd = a.service_cd
 AND a.service_type_cd NOT IN (
 SELECT b.service_type_cd
 FROM vs_td_service_actual_st a, vs_m_services b
 WHERE a.calinv_vcn = o.calinv_vcn
 AND a.service_cd = b.service_cd)
 AND o.serv_req_amendment_no =
 (SELECT MAX (c.serv_req_amendment_no)
 FROM vs_td_service_plan c
 WHERE c.serv_req_id = o.serv_req_id
 AND c.calinv_vcn = o.calinv_vcn))
 LOOP
 IF tab_act_serv_id_ref.COUNT = 0
 THEN
 SELECT end_man_code
 INTO l_end_man_code
 FROM vs_m_services
 WHERE service_cd = j.service_cd;

 l_actual_serv_id :=
 CASE
 WHEN SUBSTR (p_vessel_no, 1, 2) = 'ZB'
 THEN gn_tran_pk_zoneb_gen_fn (l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID',
 4,
 j.start_date
 )
 ELSE vs_serviceplan_key_gen_fn (j.start_date,
 l_end_man_code,
 'VS_TD_SERVICE_ACTUAL',
 'ACTUAL_SERV_ID'
 )
 END;
 ELSE
 l_actual_serv_id := tab_act_serv_id_ref (j.service_cd);
 END IF;

 INSERT INTO vs_td_service_actual
 (actual_serv_id, actual_serv_amendment_no, calinv_vcn,
 service_cd, total_qty, uom_cd, status_flag,
 rate_cd, no_of_tug_barge, port_conv_flag,
 loc_cat_cd1, loc_cat_cd2, location_cd1,
 location_cd2, cold_move_flag, berth_type_flag,
 port_premisis_flag, owned_by_port_flag,
 ballast_reship_unship_flag, cargo_tonnage,
 deck_cargo_tonnage, last_visit_dt, towage_flag,
 wharf_crane_avl_flag, nw_period_hday_flag,
 priority_vessel_no, start_date, end_date,
 more_than_10ton_flag, harbour_type, party_cd,
 created_by, created_on, del_flag, pay_or_not,
 ref_calinv_vcn
 )
 VALUES (l_actual_serv_id, 0, j.calinv_vcn,
 j.service_cd, j.total_qty, j.uom_cd, j.status_flag,
 j.rate_cd, j.no_of_tug_barge, j.port_conv_flag,
 j.loc_cat_cd1, j.loc_cat_cd2, j.location_cd1,
 j.location_cd2, j.cold_move_flag, j.berth_type_flag,
 j.port_premisis_flag, j.owned_by_port_flag,
 j.ballast_reship_unship_flag, j.cargo_tonnage,
 j.deck_cargo_tonnage, j.last_visit_dt, j.towage_flag,
 j.wharf_crane_avl_flag, j.nw_period_hday_flag,
 j.priority_vessel_no, j.start_date, j.end_date,
 j.more_than_10ton_flag, j.harbour_type, j.party_cd,
 'ADMIN', SYSDATE, j.del_flag, 'N',
 j.calinv_vcn
 );
 END LOOP;


 *********************/

 COMMIT;
END EPISVOC.vs_agent_conv_proc; 
/

