CREATE OR REPLACE PROCEDURE "RPT_PO428_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_period             varchar2,
p_subreport_id       number)
is
begin
 if p_subreport_id=1 then
    OPEN P_RECORDSET FOR
    SELECT   ROWNUM, perform_indi, period_curr, period_prev, db_pac_mech_cur,
         db_pac_mech_pre, db_pa_conv_cur, db_pa_conv_pre, db_tot_mech_cur,
         db_tot_mech_pre, db_tot_conv_cur, db_tot_conv_pre, lb_pa_cur,
         lb_pa_pre, lb_tot_cur, lb_tot_pre, brk_blk_pa_cur, brk_blk_pa_pre,
         brk_blk_tot_cur, brk_blk_tot_pre, cont_pa_cur, cont_pa_pre,
         cont_tot_cur, cont_tot_pre, tot_pa_cur, tot_pa_pre, total_tot_cur,
         total_tot_pre
    FROM rpt_po428_temp1
    WHERE period_curr LIKE p_period
    ORDER BY ROWNUM;
 elsif p_subreport_id=2 then
     OPEN P_RECORDSET FOR
     SELECT   ROWNUM, perform_indi, period_curr, period_prev, db_mech_cur,
         db_mech_pre, db_conv_cur, db_conv_pre, lb_cur, lb_pre, brk_blk_cur,
         brk_blk_pre, cont_cur, cont_pre, tot_cur, tot_pre
     FROM rpt_po428_temp2
     WHERE period_curr LIKE p_period
     ORDER BY ROWNUM;
 end if;    
 end; 
/

