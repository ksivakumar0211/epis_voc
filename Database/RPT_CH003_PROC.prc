CREATE OR REPLACE PROCEDURE "RPT_CH003_PROC" (
 p_recordset OUT sys_refcursor,
 p_date DATE DEFAULT NULL,
 p_subreport_id NUMBER
)
IS
 l_shift1_cnt NUMBER := 0;
 l_shift2_cnt NUMBER := 0;
 l_shift3_cnt NUMBER := 0;
 l_ondate_cnt NUMBER := 0;
 l_update_cnt NUMBER := 0;
 l_ondate_qty NUMBER := 0;
 l_update_qty NUMBER := 0;
 l_manifest_qty NUMBER := 0;
 l_prv_qty NUMBER := 0;
BEGIN
 IF p_subreport_id = 1
 THEN
 DELETE FROM rpt_ch003_temp;

 FOR i IN (SELECT DISTINCT d.position_name, a.position_cd,
 a.actual_date_of_work, a.stevedor_agent,
 a.vcn, b.vessel_name, c.cargo_cd,
 c.cargo_cd_desc
 FROM chlp_th_agent_indent_info a,
 vs_vsinfo_endr_vw b,
 vs_m_cargomst c,
 vs_md_loc_position d,
 chlp_mh_cargo_man_scal_dtls e
 WHERE a.vcn = b.calinv_vcn
 AND a.position_cd = d.position_cd
 AND a.manning_scale_id = e.manning_scale_id
 AND e.manning_cargo_type = c.cargo_cd
 AND a.actual_date_of_work = p_date - 1)
 LOOP
 SELECT SUM (qty_of_cargo)
 INTO l_manifest_qty
 FROM chlp_th_adv_levy_chg
 WHERE tran_no IN (
 SELECT DISTINCT c.levy_cd
 FROM chlp_th_agent_indent_info c,
 chlp_mh_cargo_man_scal_dtls d,
 vs_m_cargomst e
 WHERE c.position_cd = i.position_cd
 AND c.actual_date_of_work =
 i.actual_date_of_work
 AND c.stevedor_agent = i.stevedor_agent
 AND c.vcn = i.vcn
 AND e.cargo_cd = i.cargo_cd);

 FOR j IN
 (SELECT shift_id, COUNT (berth_gang_allot_id) cnt
 FROM chlp_th_brth_wise_gng_altmnt
 WHERE indent_code IN (
 SELECT c.indent_code
 FROM chlp_th_agent_indent_info c,
 chlp_mh_cargo_man_scal_dtls d,
 vs_m_cargomst e
 WHERE c.manning_scale_id = d.manning_scale_id
 AND d.manning_cargo_type = e.cargo_cd
 AND c.position_cd = i.position_cd
 AND c.actual_date_of_work = i.actual_date_of_work
 AND c.stevedor_agent = i.stevedor_agent
 AND c.vcn = i.vcn
 AND e.cargo_cd = i.cargo_cd)
 GROUP BY shift_id)
 LOOP
 IF j.shift_id = 1
 THEN
 l_shift1_cnt := j.cnt;
 ELSIF j.shift_id = 2
 THEN
 l_shift2_cnt := j.cnt;
 ELSIF j.shift_id = 3
 THEN
 l_shift3_cnt := j.cnt;
 END IF;
 END LOOP;

 SELECT COUNT (berth_gang_allot_id) cnt
 INTO l_update_cnt
 FROM chlp_th_brth_wise_gng_altmnt
 WHERE indent_code IN (
 SELECT c.indent_code
 FROM chlp_th_agent_indent_info c,
 chlp_mh_cargo_man_scal_dtls d,
 vs_m_cargomst e
 WHERE c.manning_scale_id = d.manning_scale_id
 AND d.manning_cargo_type = e.cargo_cd
 AND c.position_cd = i.position_cd
 AND c.actual_date_of_work
 BETWEEN TO_DATE ( '01-'
 || TO_CHAR (p_date - 1, 'MON')
 || '-'
 || TO_CHAR (p_date - 1, 'RRRR'),
 'DD-MON-RRRR'
 )
 AND p_date - 1
 AND c.stevedor_agent = i.stevedor_agent
 AND c.vcn = i.vcn
 AND e.cargo_cd = i.cargo_cd);

 SELECT SUM (qty)
 INTO l_ondate_qty
 FROM po_td_logsheet_gang_tr
 WHERE indent_code IN (
 SELECT c.indent_code
 FROM chlp_th_agent_indent_info c,
 chlp_mh_cargo_man_scal_dtls d,
 vs_m_cargomst e
 WHERE c.manning_scale_id = d.manning_scale_id
 AND d.manning_cargo_type = e.cargo_cd
 AND c.position_cd = i.position_cd
 AND c.actual_date_of_work = p_date - 1
 AND c.stevedor_agent = i.stevedor_agent
 AND c.vcn = i.vcn
 AND e.cargo_cd = i.cargo_cd)
 AND detaintion_type = 'W';

 SELECT SUM (qty)
 INTO l_update_qty
 FROM po_td_logsheet_gang_tr
 WHERE indent_code IN (
 SELECT c.indent_code
 FROM chlp_th_agent_indent_info c,
 chlp_mh_cargo_man_scal_dtls d,
 vs_m_cargomst e
 WHERE c.manning_scale_id = d.manning_scale_id
 AND d.manning_cargo_type = e.cargo_cd
 AND c.position_cd = i.position_cd
 AND c.actual_date_of_work
 BETWEEN TO_DATE ( '01-'
 || TO_CHAR (p_date - 1, 'MON')
 || '-'
 || TO_CHAR (p_date - 1, 'RRRR'),
 'DD-MON-RRRR'
 )
 AND p_date - 1
 AND c.stevedor_agent = i.stevedor_agent
 AND c.vcn = i.vcn
 AND e.cargo_cd = i.cargo_cd)
 AND detaintion_type = 'W';

 INSERT INTO rpt_ch003_temp
 (berth, emp, vessel_name,
 cargo, gang_i, gang_ii,
 gang_iii,
 ondate_gang,
 update_gang, manifest, on_date,
 upto_date, balance,
 avg_gang,
 vessel_pos_date
 )
 VALUES (i.position_name, i.stevedor_agent, i.vessel_name,
 i.cargo_cd_desc, l_shift1_cnt, l_shift2_cnt,
 l_shift3_cnt,
 l_shift1_cnt + l_shift2_cnt + l_shift3_cnt,
 l_update_cnt, l_manifest_qty, l_ondate_qty,
 l_update_qty, l_manifest_qty - l_update_qty,
 ROUND ( l_ondate_qty
 / (l_shift1_cnt + l_shift2_cnt + l_shift3_cnt),
 0
 ),
 p_date
 );

 l_shift1_cnt := 0;
 l_shift2_cnt := 0;
 l_shift3_cnt := 0;
 l_ondate_cnt := 0;
 l_update_cnt := 0;
 l_ondate_qty := 0;
 l_update_qty := 0;
 l_manifest_qty := 0;
 END LOOP;

 COMMIT;

 OPEN p_recordset FOR
 SELECT *
 FROM rpt_ch003_temp
 WHERE vessel_pos_date = TO_DATE (p_date, 'dd/mm/rrrr');
 ELSIF p_subreport_id = 2
 THEN
 DELETE FROM rpt_ch003_temp_1;

 FOR i IN (SELECT DECODE (d.cargo_cd,
 'CRG/00020', 'SALT',
 'CRG/00071', 'T.COAL',
 'CARGO'
 ) berth,
 SUM (b.qty) on_date_qty
 FROM chlp_th_agent_indent_info a,
 po_td_logsheet_gang_tr b,
 chlp_mh_cargo_man_scal_dtls c,
 vs_m_cargomst d
 WHERE a.indent_code = b.indent_code
 AND a.manning_scale_id = c.manning_scale_id
 AND c.manning_cargo_type = d.cargo_cd
 AND b.detaintion_type = 'W'
 AND a.actual_date_of_work = p_date - 1
 GROUP BY DECODE (d.cargo_cd,
 'CRG/00020', 'SALT',
 'CRG/00071', 'T.COAL',
 'CARGO'
 )
 ORDER BY DECODE (d.cargo_cd,
 'CRG/00020', 'SALT',
 'CRG/00071', 'T.COAL',
 'CARGO'
 ))
 LOOP
 BEGIN
 SELECT a.prv_date_qty
 INTO l_prv_qty
 FROM (SELECT DECODE (d.cargo_cd,
 'CRG/00020', 'SALT',
 'CRG/00071', 'T.COAL',
 'CARGO'
 ) berth,
 SUM (b.qty) prv_date_qty
 FROM chlp_th_agent_indent_info a,
 po_td_logsheet_gang_tr b,
 chlp_mh_cargo_man_scal_dtls c,
 vs_m_cargomst d
 WHERE a.indent_code = b.indent_code
 AND a.manning_scale_id = c.manning_scale_id
 AND c.manning_cargo_type = d.cargo_cd
 AND b.detaintion_type = 'W'
 AND a.actual_date_of_work
 BETWEEN TO_DATE ( '01-'
 || TO_CHAR (p_date - 1,
 'MON')
 || '-'
 || TO_CHAR (p_date - 1,
 'RRRR'
 ),
 'DD-MON-RRRR'
 )
 AND p_date - 2
 GROUP BY DECODE (d.cargo_cd,
 'CRG/00020', 'SALT',
 'CRG/00071', 'T.COAL',
 'CARGO'
 )) a
 WHERE a.berth = i.berth;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 NULL;
 END;

 INSERT INTO rpt_ch003_temp_1
 (berth, on_date, previous_date,
 upto_date, vessel_pos_date
 )
 VALUES (i.berth, i.on_date_qty, l_prv_qty,
 NVL (l_prv_qty, 0) + i.on_date_qty, p_date
 );
 END LOOP;

 COMMIT;

 OPEN p_recordset FOR
 SELECT *
 FROM rpt_ch003_temp_1
 WHERE vessel_pos_date = TO_DATE (p_date, 'dd/mm/rrrr');
 END IF;
END EPISVOC.rpt_ch003_proc; 
/

