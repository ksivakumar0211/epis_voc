CREATE OR REPLACE PROCEDURE "PROC_RPT_CT001_TEMP_1" (
P_RECORDSET OUT SYS_REFCURSOR,
P_PERIOD varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin

 OPEN P_RECORDSET FOR
 SELECT a.sical_line_code line, a.sical_line_name line_name,
 b.demand_note_rent_id period, a.container_no cont_no,
 d.party_cd AGENT, a.free free, a.slab1 slb1, a.slab2 slb2,
 a.slab3 slb3,
 ct_process_pkg.get_exchange_rate
 (TO_CHAR (c.sical_landing_date_time,
 'dd/mm/yyyy'
 )
 ) ex_rate,
 b.rent_charge amount,
 TO_CHAR (c.sical_landing_date_time, 'dd-mm-yyyy') start_date,
 TO_CHAR (c.in_date, 'dd-mm-yyyy') from_date,
 TO_CHAR (c.out_date, 'dd-mm-yyyy') TO_DATE, a.cont_type cont_type,
 d.icd_cfs_fsc_none pc, d.imp_exp_trns imp_exp
 FROM (SELECT forthnight,chit_no,sical_line_code, sical_line_name, container_no, party_cd,
 SUM (free) free, SUM (slab1) slab1, SUM (slab2) slab2,
 SUM (slab3) slab3, sical_landing_date_time,
 SUBSTR (rent_id, 3, 2) cont_type,
 SUBSTR (rent_id, 6, 1) imp_exp
 FROM (SELECT forthnight,chit_no,sical_line_code, sical_line_name, container_no,
 DECODE (slab, 0, rec, 0) free,
 DECODE (slab, 1, rec, 0) slab1,
 DECODE (slab, 2, rec, 0) slab2,
 DECODE (slab, 3, rec, 0) slab3,
 sical_landing_date_time, rent_id, party_cd
 FROM (SELECT forthnight,chit_no,sical_line_code, sical_line_name,
 container_no, slab, COUNT (slab) rec,
 sical_landing_date_time, rent_id,
 party_cd
 FROM ct_td_port_in_cont_status_hst
 WHERE forthnight = p_period
 GROUP BY chit_no,sical_line_code,
 sical_line_name,
 container_no,
 slab,
 sical_landing_date_time,
 rent_id,
 party_cd,forthnight
 ORDER BY 1, 2))
 GROUP BY chit_no,sical_line_code,
 sical_line_name,
 container_no,
 sical_landing_date_time,
 rent_id,
 party_cd,forthnight) a,
 ct_td_rent_demand_note b,
 ct_t_port_in_cont_status c,
 ct_t_container_in_port_area d
 WHERE a.chit_no = b.chit_no
 --AND a.container_no = b.container_no
 AND b.chit_no = c.chit_no
 -- AND b.container_no = c.container_no
 AND c.chit_no = d.chit_no
 -- AND c.container_no = d.container_no 
 and a.forthnight=DEMAND_NOTE_RENT_ID
 AND b.demand_note_rent_id = p_period
 --and b.RENT_CHARGE > 0
ORDER BY from_date; --a.sical_line_code, cont_no;
 end EPISVOC.PROC_RPT_CT001_TEMP_1; 
/

