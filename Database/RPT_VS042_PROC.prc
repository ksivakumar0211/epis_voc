CREATE OR REPLACE PROCEDURE "RPT_VS042_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_ag_cd                    IN          varchar2    default  null,
p_zone_id                IN          varchar2    default  null
)
is
begin
OPEN P_RECORDSET FOR
WITH vs042 AS
     ( SELECT   vessel_no, voyage, grt, INITCAP (vs_name) vs_name,
               INITCAP (agent_code) agent_code, cancel_flag, anc_date,
               berth_date, vac_date, sail_date,
               NVL((SELECT NVL (NVL (ser_wise_ex_rate, exchange_sl_no),
                            0
                           )
                  FROM vs_td_bill_asst ast, vs_th_bill_asst asd
                 WHERE ast.bill_asst_no = asd.bill_asst_no
                   AND ast.serv_req_id = cfs_number
                   AND ROWNUM = 1),0) exc_rate,
               cfs_number, cfs_date, cfs_amt, endr_date, endr_amt, bill_no,
               bill_date, bill_amt, refund, refund_date, refund_amt,
               payment_ref_no, payment_ref_dt, refund_pay_ref_no, refund_pay_ref_dt
          FROM ( 
          SELECT   x.vessel_no, x.voyage, x.grt, x.vs_name,
                         x.agent_code, x.cancel_flag, x.anc_date,
                         x.berth_date, x.vac_date, x.sail_date,
                         x.cfs_no cfs_number, x.cfs_date,
                         SUM (x.cfs_amt) cfs_amt, x.endr_no,
                         (SELECT TO_CHAR (MIN (ginv.transaction_dt),'dd-mm-rrrr' )
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no) endr_date,
                         (SELECT SUM (ginv.ref_actual_tot_amt)
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no and 
                           ginv.type_of_transaction ='E' ) endr_amt,
                         (SELECT MIN (ginv.bill_no)
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no) bill_no,
                         (SELECT TO_CHAR (MIN (bill.bill_dt),
                                          'dd-mm-rrrr')
                            FROM gn_th_invoice ginv, gn_th_bill bill
                           WHERE bill.bill_no = ginv.bill_no
                           and ginv.ref_endorsement_no = x.endr_no) bill_date,
                         (SELECT SUM (ginv.ref_actual_tot_amt)
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no and 
                           ginv.type_of_transaction ='E') bill_amt,
                         (SELECT MAX (ginv.ref_refund_no)
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no and 
                           ginv.ref_refund_no is not null) refund,
                         (SELECT TO_CHAR
                                      (MAX (ginv.ref_refund_date),
                                       'dd-mm-rrrr' )
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no and 
                           ginv.ref_refund_no is not null) refund_date,
                         (SELECT SUM (nvl(ginv.ref_refund_tot_amt,0) - nvl(ginv.ref_assess_tot_amt,0))
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no and 
                           ginv.ref_refund_no is not null and ginv.gl_code !='E301') refund_amt,
                         x.payment_ref_no, x.payment_ref_dt,                         
                         (SELECT MAX (ginv.ref_refund_inst_no)
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no and                    
                           ginv.ref_refund_no is not null) refund_pay_ref_no,    
                         (SELECT TO_CHAR
                                      (MAX (ginv.ref_refund_inst_date),
                                       'dd-mm-rrrr' )
                            FROM gn_th_invoice ginv
                           WHERE ginv.ref_endorsement_no = x.endr_no and 
                           ginv.ref_refund_no is not null) refund_pay_ref_dt                         
                    FROM (               
                    SELECT vw.vessel_no,
                                 vw.status_foreign_coastal voyage,
                                 CASE
                                    WHEN vw.mt_mv = 'MT'
                                       THEN vw.reduced_grt_mt
                                    ELSE vw.grt_mt
                                 END grt,
                                 vw.vessel_name vs_name,
                                 inv.agent_customer_name agent_code,
                                 (SELECT DECODE (nu.cancel_flag,
                                                 'Y', 'Y',
                                                 'N'
                                                )
                                    FROM vs_t_vessel_number nu
                                   WHERE nu.vessel_no = vw.vessel_no)
                                                                  cancel_flag,
                                 TO_CHAR (vw.anc_direct_berth_dt,
                                          'dd-mm-rrrr hh24:mi'
                                         ) anc_date,
                                 TO_CHAR (vw.berthing_date,
                                          'dd-mm-rrrr hh24:mi'
                                         ) berth_date,
                                 (SELECT TO_CHAR
                                               (act.actual_time_out,
                                                'dd-mm-rrrr hh24:mi'
                                               )
                                    FROM vs_td_berth_actual act
                                   WHERE act.vessel_no = vw.vessel_no
                                     AND act.movement_type = 'O') vac_date,
                                 TO_CHAR (vw.sailed_dt,
                                          'dd-mm-rrrr hh24:mi'
                                         ) sail_date,
                                 inv.ref_cfs_no cfs_no,
                                 TO_CHAR (inv.transaction_dt,
                                          'dd-mm-rrrr'
                                         ) cfs_date,
                                 (nvl(inv.ref_assess_tot_amt,0) - nvl(inv.ref_refund_tot_amt,0)) cfs_amt,
                                 inv.ref_assess_inst_no payment_ref_no,
                                 TO_CHAR
                                     (inv.ref_assess_inst_date,
                                      'dd-mm-rrrr'
                                     ) payment_ref_dt,
                                     (
                                     select max(nx.endr_no) from
                                     (
                                     select hist.BILL_ENDR_NO endr_no, hist.serv_req_id cfs_no 
                                     from vs_t_bill_endr_asst_hist hist
                                     union
                                     select addh.endorsement_no endr_no, addh.cfs_no 
                                     from gn_end_additional_cfs_hist addh
                                     )nx 
                                     where nx.cfs_no = inv.ref_cfs_no ) endr_no
                            FROM vs_vsinfo_vw vw, gn_th_invoice inv
                           WHERE vw.vessel_no = inv.vessel_no
                            -- AND inv.agent_category = 'ST'
                            -- and vw.vessel_no = '13-14/0422'
                             AND SUBSTR (inv.ref_cfs_no, -3) in ('PDS','PLT','BHC','ANC','LGT','PLO','TUG','WTS')
                             AND inv.agent_customer_id =
                                    DECODE (p_ag_cd,
                                            'All', vw.party_cd,
                                            p_ag_cd
                                           )
                             AND NVL (vw.zone_id, 'ZONE/1') = p_zone_id
                             AND NVL (inv.payment_realised_flag, 'N') = 'Y'
                             AND vw.sailed_dt BETWEEN TO_DATE (p_from_date,
                                                               'dd-mm-rrrr'
                                                              )
                                                  AND TO_DATE (p_to_date,
                                                               'dd-mm-rrrr'
                                                              )
                             AND inv.type_of_transaction = 'A'                        
                          UNION                          
                          SELECT vw.vessel_no,
                                 vw.status_foreign_coastal voyage,
                                 CASE
                                    WHEN vw.mt_mv = 'MT'
                                       THEN vw.reduced_grt_mt
                                    ELSE vw.grt_mt
                                 END grt,
                                 vw.vessel_name vs_name,
                                 inv.agent_customer_name agent_code,
                                 (SELECT DECODE (nu.cancel_flag,
                                                 'Y', 'Y',
                                                 'N'
                                                )
                                    FROM vs_t_vessel_number nu
                                   WHERE nu.vessel_no = vw.vessel_no)
                                                                  cancel_flag,
                                 TO_CHAR (vw.anc_direct_berth_dt,
                                          'dd-mm-rrrr hh24:mi'
                                         ) anc_date,
                                 TO_CHAR (vw.berthing_date,
                                          'dd-mm-rrrr hh24:mi'
                                         ) berth_date,
                                 (SELECT TO_CHAR
                                               (act.actual_time_out,
                                                'dd-mm-rrrr hh24:mi'
                                               )
                                    FROM vs_td_berth_actual act
                                   WHERE act.vessel_no = vw.vessel_no
                                     AND act.movement_type = 'O') vac_date,
                                 TO_CHAR (vw.sailed_dt,
                                          'dd-mm-rrrr hh24:mi'
                                         ) sail_date,                    
                                 inv.ref_cfs_no cfs_no,
                                 TO_CHAR (inv.transaction_dt,
                                          'dd-mm-rrrr'
                                         ) cfs_date,
                                 (nvl(inv.ref_assess_tot_amt,0) - nvl(inv.ref_refund_tot_amt,0)) cfs_amt,
                                 inv.ref_assess_inst_no payment_ref_no,
                                 TO_CHAR
                                     (inv.ref_assess_inst_date,
                                      'dd-mm-rrrr'
                                     ) payment_ref_dt,
                                 (select hist.endr_no endr_no from vs_td_misc_end hist
                                 where hist.misc_cfs_no = inv.ref_cfs_no ) endr_no
                            FROM vs_vsinfo_vw vw,
                                 gn_th_invoice inv,
                                 vs_t_misc_ass mis
                           WHERE vw.vessel_no = inv.vessel_no
                             AND inv.ref_cfs_no = mis.misc_cfs_no
                             AND vw.vessel_no = mis.vessel_no
                             AND mis.marine_trafic_flag = 'M'
                             AND inv.agent_customer_id =
                                    DECODE (p_ag_cd,
                                            'All', vw.party_cd,
                                            p_ag_cd
                                           )
                             AND NVL (vw.zone_id, 'ZONE/1') = p_zone_id
                             --and vw.vessel_no = '13-14/0422'
                             AND NVL (inv.payment_realised_flag, 'N') = 'Y'
                             AND vw.sailed_dt BETWEEN TO_DATE (p_from_date,
                                                               'dd-mm-rrrr'
                                                              )
                                                  AND TO_DATE (p_to_date,
                                                               'dd-mm-rrrr'
                                                              )
                             AND inv.type_of_transaction = 'A') x
                GROUP BY x.vessel_no,
                         x.voyage,
                         x.grt,
                         x.vs_name,
                         x.agent_code,
                         x.cancel_flag,
                         x.anc_date,
                         x.berth_date,
                         x.vac_date,
                         x.sail_date,
                         x.cfs_no,
                         x.cfs_date,
                         x.payment_ref_no,
                         x.payment_ref_dt,
                         x.endr_no                     
                         )
      ORDER BY vessel_no, agent_code, cfs_number, bill_no)
SELECT vessel_no, voyage, grt,  vs_name,
                agent_code, cancel_flag, anc_date,
               berth_date, vac_date, sail_date,
               exc_rate,
               cfs_number, cfs_date, cfs_amt,
               case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                endr_date
                else
                null end endr_date ,
                case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                endr_amt
                else
                null end endr_amt,
                 case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                bill_no
                else
                null end bill_no,
                case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                bill_date
                else
                null end bill_date,
                case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                bill_amt
                else
                null end bill_amt,
                case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                refund
                else
                null end refund,
                case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                refund_date
                else
                null end refund_date,
                case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                refund_amt
                else
                null end refund_amt,
               payment_ref_no, payment_ref_dt, 
               case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
               refund_pay_ref_no
               else
                null end refund_pay_ref_no,
                case when bill_no <> nvl(lag(bill_no,1) over(ORDER BY vessel_no, agent_code, bill_no),0) then
                 refund_pay_ref_dt
                 else
                null end refund_pay_ref_dt
  FROM vs042;

end; 
/

