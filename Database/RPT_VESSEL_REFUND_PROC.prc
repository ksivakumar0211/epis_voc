CREATE OR REPLACE PROCEDURE "RPT_VESSEL_REFUND_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_REFUND_NO          varchar2
)
is
begin

 OPEN P_RECORDSET FOR
SELECT ROWNUM,VESSEL_NO,ANCHORAGE_DT,VESSEL_NAME,AGENT_CUSTOMER_ID,initcap(AGENT_CUSTOMER_NAME) as AGENT_CUSTOMER_NAME,REF_CFS_NO,REF_ASSESSMENT_DATE,BILL_NO,
BILL_DT,FOREIGN_COASTAL,AGENT_ADDRESS,DESCRIPTION,
case
 when description like '%Refund of Dr.Levy%'
    then 3
 when description like '%Refund of Cr.Charge%'
    then 2
 else  1 
end desc_order,
ASS_AMT,ASS_ST,ASS_TOT_AMT,ACT_AMT,ACT_ST,ACT_TOT_AMT,
REFUND_AMT,REFUND_ST, REFUND_TOT_AMT,
FILE_NAME,CASH_BOOK_REF_NO,REFUND_NO
from
(
select distinct  x.vessel_no,
(select ANCHORAGE_DT from VS_VSINFO_RPTVW where vessel_no = x.vessel_no) ANCHORAGE_DT,
n.MT_MV||' '||x.vessel_name vessel_name,x.AGENT_CUSTOMER_ID,x.AGENT_CUSTOMER_NAME,
x.REF_CFS_NO,x.REF_ASSESSMENT_DATE,z.bill_no,/*z.bill_dt,*/
(select min(bill_dt) from gn_th_bill where bill_no = z.bill_no) bill_dt,
P_refund_no refund_no,decode(m.STATUS_FOREIGN_COASTAL,'C','Coastal','F','Foreign') FOREIGN_COASTAL ,AGENT_ADDRESS,
case
    when x.gl_code in ('R447','R448','R443','R444','R423','R424','R483','R484') then
     'Refund of Dr.Levy'
    when x.gl_code in ('R252','R253') then
      'Refund of Cr.Charge'
    else
       case when x.tran_type = 'PLT' then
          'Refund of Pilotage Charge'
       when x.tran_type = 'PDS' then
         'Refund of Port Dues'
       when x.tran_type = 'BHC' then
         'Refund of Berth Hire'
       when x.tran_type = 'ANC' then
         'Refund of Anchorage'
       when x.tran_type = 'LGT' then
         'Refund of Lighterage'
       when x.tran_type = 'PLO' then
         'Refund of Addl Pilotage'
       when x.tran_type = 'TUG' then
         'Refund of Tug Boat Charge'
       when x.tran_type = 'WTS' then
         'Refund of Water Supply'
       end
end description,
x.ass_amt,x.ass_st,x.ass_tot_amt,y.act_amt,y.act_st,y.act_tot_amt,
(x.ass_amt - y.act_amt) refund_amt,(x.ass_st - y.act_st) refund_st,(x.ass_tot_amt - y.act_tot_amt) refund_tot_amt,
substr(file_name,1,(instr(file_name,'.') - 1)) file_name,y.CASH_BOOK_REF_NO
from
(
select vessel_no,vessel_name,AGENT_CUSTOMER_ID,AGENT_CUSTOMER_NAME,substr(ref_cfs_no,-3) tran_type,
(select min(REF_CFS_NO) from GN_TH_INVOICE where ref_cfs_no in (
        select REF_CFS_NO from VS_ASS_ENDR_REFUND_VW where REF_ENDR_NO in (
                select distinct ref_endorsement_no from GN_TH_INVOICE where ref_refund_no = p_REFUND_NO))) REF_CFS_NO,
(select min(REF_ASSESSMENT_DATE) from GN_TH_INVOICE where ref_cfs_no in (
        select REF_CFS_NO from VS_ASS_ENDR_REFUND_VW where REF_ENDR_NO in (
                select distinct ref_endorsement_no from GN_TH_INVOICE where ref_refund_no = p_REFUND_NO))) REF_ASSESSMENT_DATE,
gl_code,CASH_BOOK_REF_NO,
sum(REF_ASSESS_AMT) ass_amt,sum(REF_ASSESS_ST+REF_ASSESS_EDU_CESS+REF_ASSESS_H_EDU_CESS) ass_st,
sum(REF_ASSESS_TOT_AMT) ass_tot_amt
from GN_TH_INVOICE
where ref_cfs_no in (
select REF_CFS_NO from VS_ASS_ENDR_REFUND_VW where REF_ENDR_NO in (
select distinct ref_endorsement_no from GN_TH_INVOICE where ref_refund_no = p_REFUND_NO))
group by vessel_no,vessel_name,AGENT_CUSTOMER_ID,AGENT_CUSTOMER_NAME,substr(ref_cfs_no,-3),gl_code,CASH_BOOK_REF_NO) x,
(select  vessel_no,vessel_name,AGENT_CUSTOMER_ID,AGENT_CUSTOMER_NAME,ref_endorsement_no,
DECODE(substr(ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') tran_type,
gl_code,CASH_BOOK_REF_NO,
sum(REF_ACTUAL_AMT) act_amt,sum(REF_ACTUAL_ST+REF_ACTUAL_EDU_CESS+REF_ACTUAL_H_EDU_CESS) act_st,
sum(REF_ACTUAL_TOT_AMT) act_tot_amt
from GN_TH_INVOICE where
substr(ref_endorsement_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE')
and ref_refund_no = p_REFUND_NO
group by
vessel_no,vessel_name,AGENT_CUSTOMER_ID,AGENT_CUSTOMER_NAME,ref_endorsement_no,DECODE(substr(ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE'
,'ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS'),gl_code,CASH_BOOK_REF_NO
) y,GN_TH_BILL z,VS_ASS_ENDR_REFUND_VW m,VS_VSINFO_ENDR_VW n,GN_T_EDI_MSG p
where x.vessel_no = y.vessel_no
and x.AGENT_CUSTOMER_ID = y.AGENT_CUSTOMER_ID
and x.tran_type = y.tran_type
and x.gl_code = y.gl_code
and y.ref_endorsement_no = z.end_no
and y.ref_endorsement_no = m.REF_ENDR_NO
and x.vessel_no = n.vessel_no
and (x.ass_tot_amt - y.act_tot_amt) >= 50
and p.ref_no = p_REFUND_NO
)
order by desc_order;

end ; 
/

