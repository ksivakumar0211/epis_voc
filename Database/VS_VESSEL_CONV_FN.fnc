CREATE OR REPLACE FUNCTION "VS_VESSEL_CONV_FN" (
 p_vessel_no VARCHAR2,
 p_party_cd VARCHAR2,
 p_service_cat VARCHAR2
)
 RETURN vs_vessel_conv_tab PIPELINED
AS
 l_status_foreign_coastal VARCHAR2 (1);
 l_cnt2 NUMBER;
 l_conv_date DATE;
BEGIN
 FOR i IN (SELECT DECODE(a.service_cd,'S/12',d.service_type_cd||a.service_cd,d.service_type_cd) service_type_cd
 ,a.service_cd,a.status_foreign_coastal, a.calinv_vcn, a.actual_serv_id,
 a.start_date, a.end_date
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
 AND ( d.service_type_cd =
 NVL (p_service_cat, d.service_type_cd)
 OR INSTR (p_service_cat, d.service_type_cd) > 0
 )
 AND a.bill_endr_no IS NULL
 AND a.del_flag = 'N'
 AND b.vessel_no = p_vessel_no)
 LOOP
 /*IF i.service_cd = 'S/13' THEN
 PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 i.status_foreign_coastal,
 i.start_date,
 i.end_date
 ));
 ELSE*/
 FOR j IN
 (SELECT conv_date, status_foreign_coastal
 FROM (SELECT conv_date, status_foreign_coastal,
 LAG
 (status_foreign_coastal,
 1
 ) OVER (ORDER BY conv_date)
 prev_status_foreign_coastal
 FROM (SELECT conv_date, status_foreign_coastal
 FROM po_t_calinv_pcs a
 WHERE calinv_vcn = i.calinv_vcn
 AND conv_type = 'VSL'
 UNION
 SELECT NVL (conv_date,
 TO_DATE ('01-JAN-1900', 'DD-MON-YYYY')
 ) conv_date,
 status_foreign_coastal
 FROM po_t_calinv_pcs
 WHERE calinv_vcn = i.calinv_vcn
 AND conv_date IS NULL
 AND approved_reject_by IS NOT NULL)) b
 WHERE ( b.status_foreign_coastal <>
 b.prev_status_foreign_coastal
 OR b.prev_status_foreign_coastal IS NULL
 )
 ORDER BY b.conv_date DESC)
 LOOP
 IF i.start_date > j.conv_date
 AND i.service_type_cd IN
 ('ST/3', 'ST/4', 'ST/21S/12', 'ST/7', 'ST/9')
 THEN
 PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 j.status_foreign_coastal,
 i.start_date,
 i.end_date
 ));
 EXIT;
 END IF;

 IF i.start_date > j.conv_date
 AND i.service_type_cd IN
 ('ST/5', 'ST/23', 'ST/8', 'ST/19', 'ST/21', 'ST/6', 'ST/24')
 THEN
 SELECT COUNT (*)
 INTO l_cnt2
 FROM (SELECT conv_date, status_foreign_coastal,
 LAG
 (status_foreign_coastal,
 1
 ) OVER (ORDER BY conv_date)
 prev_status_foreign_coastal
 FROM (SELECT conv_date, status_foreign_coastal
 FROM po_t_calinv_pcs a
 WHERE calinv_vcn = i.calinv_vcn
 AND conv_type = 'VSL'
 UNION
 SELECT NVL (conv_date,
 TO_DATE ('01-JAN-1900', 'DD-MON-YYYY')
 ) conv_date,
 status_foreign_coastal
 FROM po_t_calinv_pcs
 WHERE calinv_vcn = i.calinv_vcn
 AND conv_date IS NULL
 AND approved_reject_by IS NOT NULL)) b
 WHERE ( b.status_foreign_coastal <>
 b.prev_status_foreign_coastal
 OR b.prev_status_foreign_coastal IS NULL
 )
 AND b.conv_date BETWEEN i.start_date AND i.end_date;

 IF l_cnt2 > 0
 THEN
 l_status_foreign_coastal := j.status_foreign_coastal;
 l_conv_date := i.start_date;

 FOR k IN
 (SELECT conv_date, status_foreign_coastal
 FROM (SELECT conv_date, status_foreign_coastal,
 LAG
 (status_foreign_coastal,
 1
 ) OVER (ORDER BY conv_date)
 prev_status_foreign_coastal
 FROM (SELECT conv_date, status_foreign_coastal
 FROM po_t_calinv_pcs a
 WHERE calinv_vcn = i.calinv_vcn
 AND conv_type = 'VSL'
 UNION
 SELECT NVL
 (conv_date,
 TO_DATE ('01-JAN-1900',
 'DD-MON-YYYY'
 )
 ) conv_date,
 status_foreign_coastal
 FROM po_t_calinv_pcs
 WHERE calinv_vcn = i.calinv_vcn
 AND conv_date IS NULL
 AND approved_reject_by IS NOT NULL)) b
 WHERE ( b.status_foreign_coastal <>
 b.prev_status_foreign_coastal
 OR b.prev_status_foreign_coastal IS NULL
 )
 AND b.conv_date BETWEEN i.start_date AND i.end_date
 ORDER BY b.conv_date ASC)
 LOOP
 PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 l_status_foreign_coastal,
 l_conv_date,
 k.conv_date
 ));
 l_status_foreign_coastal := k.status_foreign_coastal;
 l_conv_date := k.conv_date;
 END LOOP;

 PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 l_status_foreign_coastal,
 l_conv_date,
 i.end_date
 ));
 ELSE
 PIPE ROW (vs_vessel_conv_obj (i.actual_serv_id,
 j.status_foreign_coastal,
 i.start_date,
 i.end_date
 ));
 END IF;

 EXIT;
 END IF;
 END LOOP;
 -- END IF;
 END LOOP;
END EPISVOC.vs_vessel_conv_fn; 
/

