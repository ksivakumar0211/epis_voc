CREATE OR REPLACE FORCE VIEW EPISVOC.VS_ENDR_HDR_ADDJ_VW
(VESSEL_NO, ENDR_NO, ASST_TOTAL, ADD_TOTAL, ACTUAL_TOTAL)
AS 
select vessel_no, endr_no, asst_total, add_total, (asst_total + add_total) actual_total
from
(
select vessel_no, endr_no, asst_total, 
case when add_asst_total is not null
then add_asst_total
else add_refund_total
end add_total
from
(
select distinct a.ref_endorsement_no endr_no, a.vessel_no,
(select sum(nvl(inv.ref_assess_tot_amt,0)) from gn_th_invoice inv
where inv.ref_cfs_no in (select distinct hist.serv_req_id from  vs_t_bill_endr_asst_hist hist 
where hist.bill_endr_no = a.ref_endorsement_no))  asst_total,
(select sum(nvl(ninv.ref_assess_tot_amt,0)- nvl(ninv.ref_refund_tot_amt,0))  from gn_th_invoice ninv
where ninv.ref_cfs_no in (select distinct ac.cfs_no from gn_end_additional_cfs_hist ac 
where ac.endorsement_no = a.ref_endorsement_no)
) add_asst_total,
(select sum(nvl(ninv.ref_assess_tot_amt,0)- nvl(ninv.ref_refund_tot_amt,0))  from gn_th_invoice ninv
where ninv.ref_endorsement_no = a.ref_endorsement_no) add_refund_total
from gn_th_invoice a 
where substr(a.ref_endorsement_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE')
--where ref_endorsement_no = '13-14/0009/BHE'  
)
)
order by vessel_no desc, endr_no
/



