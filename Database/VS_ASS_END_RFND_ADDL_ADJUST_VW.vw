CREATE OR REPLACE FORCE VIEW EPISVOC.VS_ASS_END_RFND_ADDL_ADJUST_VW
(VESSEL_NO, AGENT_CUSTOMER_ID, P_TYPE, TOT_ASSESS_AMT, TOT_ACT_AMT, 
 NORMAL_REFUND, ADJUSTED_REFUND, ADJUSTED_ADDL_PAY)
AS 
select x.VESSEL_NO,x.AGENT_CUSTOMER_ID,x.p_type,x.TOT_ASSESS_AMT,y.tot_act_amt,y.normal_refund,y.adjusted_refund,y.adjusted_addl_pay
from
(select substr(ref_cfs_no,-3) p_type,
a.VESSEL_NO,a.AGENT_CUSTOMER_ID,
sum(nvl(a.REF_ASSESS_TOT_AMT,0)) TOT_ASSESS_AMT
from gn_th_invoice a
where substr(ref_cfs_no,-3) in ('PDS','PLT','BHC','ANC','LGT','PLO','TUG','WTS','MSC') 
group by substr(ref_cfs_no,-3),a.VESSEL_NO,a.AGENT_CUSTOMER_ID) X,
(select p_type,VESSEL_NO,AGENT_CUSTOMER_ID,sum(ACT_AMT) tot_act_amt,normal_refund,adjusted_refund,adjusted_addl_pay
from
(
select decode(substr(a.ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC') p_type,
a.VESSEL_NO,a.AGENT_CUSTOMER_ID,nvl(a.REF_ACTUAL_TOT_AMT,0) ACT_AMT,
CASE
  WHEN (SELECT VS_CFS_END_ADJUST_DBN_CRN_FUNC(ref_endorsement_no) FROM DUAL) = 'X' THEN
    (select sum(nvl(x.REF_REFUND_TOT_AMT,0)) from gn_th_invoice x where x.ref_endorsement_no = a.REF_ENDORSEMENT_NO)
  else
     0
  end normal_refund,
case
  when (SELECT VS_CFS_END_ADJUST_DBN_CRN_FUNC(ref_endorsement_no) FROM DUAL) = 'C' THEN
     (SELECT VS_CFS_END_ADJUST_AMT_FUNC(ref_endorsement_no) FROM DUAL)
  else 
      0 
  END adjusted_refund,
case
  when (SELECT VS_CFS_END_ADJUST_DBN_CRN_FUNC(ref_endorsement_no) FROM DUAL) = 'D' THEN
     (SELECT VS_CFS_END_ADJUST_AMT_FUNC(ref_endorsement_no) FROM DUAL)
  else 
      0 
END adjusted_addl_pay
from gn_th_invoice a where ref_endorsement_no is not null
)
where p_type in ('PDS','PLT','BHC','ANC','LGT','PLO','TUG','WTS','MSC') 
group by p_type,VESSEL_NO,AGENT_CUSTOMER_ID,normal_refund,adjusted_refund,adjusted_addl_pay) Y
where  X.VESSEL_NO      = Y.VESSEL_NO
and X.AGENT_CUSTOMER_ID = Y.AGENT_CUSTOMER_ID
and X.p_type            = Y.p_type
order by 1,2
/



