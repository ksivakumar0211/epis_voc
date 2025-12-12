CREATE OR REPLACE PROCEDURE EPISVOC.RPT_RLY_BILL_PROC_BATCH (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_BILL_NO         varchar2 default null
)
is
l_sqlstr       varchar2(32000);
p_bill_no_str  varchar2(32000);
begin

 po_process_pkg.PO_ERROR_TRAP(P_BILL_NO);

--P_BILL_NO_STR:=''||replace(P_BILL_NO,',',''||','||'')||'';
P_BILL_NO_STR:=''''||replace(P_BILL_NO,',',''',''')||'''';

po_process_pkg.PO_ERROR_TRAP(P_BILL_NO_STR);


l_sqlstr:= ' select x.ref_endorsement_no,x.ref_refund_no,
case
 when x.ref_refund_no is null then
   null
 else
   x.ref_refund_date
end ref_refund_date,
x.bill_type,x.bill_no,x.agent_customer_name, x.agent_dtl,
x.vcn, x.vessel_no, x.vessel_name, x.transaction_dt,
               x.cfs_details,
               SUBSTR (x.msg_file_name,1,(INSTR (x.msg_file_name, ''.'') - 1)) msg_file_name ,
               x.payment_ref, 
y.ass_amt,
y.ass_st,
y.ass_edu_cess,
y.ass_hedu_cess,
y.ass_tot_st,
y.ass_tds,
y.ass_grand_amt,
z.act_amt,
z.act_st,
z.act_edu_cess,
z.act_hedu_cess,
z.act_tot_st,
z.act_tds,
z.act_grand_amt,
z.refund_amt,
z.refund_st,
z.refund_edu_cess,
z.refund_hedu_cess,
z.refund_tot_st,
z.refund_tds,
z.refund_grand_amt,
z.less_stamp_chg
from
(
SELECT   distinct a.ref_endorsement_no,
(select distinct ref_refund_no from gn_th_invoice where bill_no = a.bill_no and ref_refund_no is not null) ref_refund_no,
(select distinct ref_refund_date from gn_th_invoice where bill_no = a.bill_no and ref_refund_date is not null) ref_refund_date,
''RAILWAY SIDING BILLS'' bill_type,a.bill_no,
               a.agent_customer_name, b.street_no || '' '' || b.city agent_dtl,
               a.vcn, a.vessel_no, a.vessel_name, a.transaction_dt,
               '''' cfs_details,
(select distinct msg_file_name from gn_th_invoice where bill_no = a.bill_no and msg_file_name is not null) msg_file_name,               
null payment_ref 
          FROM gn_th_invoice a,
               po_mh_agent b
               where a.agent_customer_id = b.party_cd
               and ref_endorsement_no LIKE ''%RLE''
) x,
(SELECT  b.REF_ENDR_NO,SUM (NVL (ref_assess_amt, 0)) ass_amt,
                         SUM (NVL (ref_assess_st, 0)) ass_st,
                         SUM (NVL (ref_assess_edu_cess, 0)) ass_edu_cess,
                         SUM (NVL (ref_assess_h_edu_cess, 0)) ass_hedu_cess,
                         (  SUM (NVL (ref_assess_st, 0))
                          + SUM (NVL (ref_assess_edu_cess, 0))
                          + SUM (NVL (ref_assess_h_edu_cess, 0))
                         ) ass_tot_st,
                         SUM (NVL (ref_assess_tds, 0)) ass_tds,
                         SUM (NVL (ref_assess_tot_amt, 0)) ass_grand_amt
                    FROM gn_th_invoice a,gn_all_ass_endr b
                   WHERE a.ref_cfs_no = b.ref_cfs_no
                   and b.REF_ENDR_NO LIKE ''%RLE''
group by b.REF_ENDR_NO) y,
(select ref_endorsement_no,
               (SUM (NVL (ref_actual_amt, 0)) + nvl(GN_MISC_PENALTY_AMT(ref_endorsement_no),0)) act_amt,
               SUM (NVL (ref_actual_st, 0)) act_st,
               SUM (NVL (ref_actual_edu_cess, 0)) act_edu_cess,
               SUM (NVL (ref_actual_h_edu_cess, 0)) act_hedu_cess,
               (  SUM (NVL (ref_actual_st, 0))
                + SUM (NVL (ref_actual_edu_cess, 0))
                + SUM (NVL (ref_actual_h_edu_cess, 0))
               ) act_tot_st,
               SUM (NVL (ref_actual_tds, 0)) act_tds,
               (SUM (NVL (ref_actual_tot_amt, 0)) + nvl(GN_MISC_PENALTY_AMT(ref_endorsement_no),0) ) act_grand_amt,
               SUM (NVL (ref_refund_amt, 0)) refund_amt,
               SUM (NVL (ref_refund_st, 0)) refund_st,
               SUM (NVL (ref_refund_edu_cess, 0)) refund_edu_cess,
               SUM (NVL (ref_refund_h_edu_cess, 0)) refund_hedu_cess,
               (  SUM (NVL (ref_refund_st, 0))
                + SUM (NVL (ref_refund_edu_cess, 0))
                + SUM (NVL (ref_refund_h_edu_cess, 0))
               ) refund_tot_st,
               SUM (NVL (ref_refund_tds, 0)) refund_tds,
               SUM (NVL (ref_refund_tot_amt, 0)) refund_grand_amt,
               gn_stamp_chg_calc_func (ref_endorsement_no) less_stamp_chg
from gn_th_invoice
where ref_endorsement_no LIKE ''%RLE''
AND type_of_transaction = ''E''
AND bill_no IS NOT NULL
group by ref_endorsement_no 
) z
where x.ref_endorsement_no = y.REF_ENDR_NO
and x.ref_endorsement_no = z.ref_endorsement_no(+)
and x.bill_no in('||P_BILL_NO_STR||')';



 po_process_pkg.PO_ERROR_TRAP(l_sqlstr||'RLY OK');

OPEN P_RECORDSET FOR l_sqlstr;
 

 
exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr||sqlerrm);
end ; 
/

