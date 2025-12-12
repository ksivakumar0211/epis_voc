CREATE OR REPLACE PROCEDURE "RPT_VS035_PROC" (
P_RECORDSET                 OUT         SYS_REFCURSOR,
P_FROM_DATE                  varchar2    default  null,
P_TO_DATE                     varchar2    default  null
)
is
begin

OPEN P_RECORDSET FOR
/*
select to_char(bill.BILL_DT,'dd-mm-rrrr') BILL_DT, inv.REF_REFUND_NO, initcap(inv.AGENT_CUSTOMER_NAME) AGENT_CUSTOMER_NAME, bill.BILL_NO,
inv.VESSEL_NO,
DECODE(substr(inv.REF_ENDORSEMENT_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC','NA') SERVICE,
sum(inv.REF_REFUND_TOT_AMT) BILL_AMT
from GN_TH_INVOICE inv, GN_TH_BILL bill
where inv.BILL_NO = bill.BILL_NO
and inv.TYPE_OF_TRANSACTION = 'E'
AND DECODE(substr(inv.ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC','NA') !='NA'
AND inv.REF_REFUND_TOT_AMT>0
and inv.VESSEL_NO is not null
and bill.BILL_DT BETWEEN TO_DATE(P_FROM_DATE, 'DD/MM/RRRR') AND TO_DATE(P_TO_DATE, 'DD/MM/RRRR')
group by  to_char(bill.BILL_DT,'dd-mm-rrrr'), inv.REF_REFUND_NO, inv.AGENT_CUSTOMER_NAME, bill.BILL_NO,inv.VESSEL_NO,
substr(inv.REF_ENDORSEMENT_NO,-3)
ORDER BY inv.REF_REFUND_NO;
*/
select to_char(bill.BILL_DT,'dd-mm-rrrr') BILL_DT, inv.REF_REFUND_NO REF_REFUND_NO, initcap(inv.AGENT_CUSTOMER_NAME) AGENT_CUSTOMER_NAME, bill.BILL_NO,
inv.VESSEL_NO,
DECODE(substr(inv.REF_ENDORSEMENT_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') SERVICE,
sum(nvl(inv.REF_REFUND_TOT_AMT,0) - nvl(inv.REF_ASSESS_TOT_AMT,0) ) BILL_AMT
from GN_TH_INVOICE inv, GN_TH_BILL bill
where inv.BILL_NO = bill.BILL_NO
and inv.TYPE_OF_TRANSACTION = 'E'
and inv.REF_REFUND_NO is not null
AND substr(inv.ref_endorsement_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE')
AND inv.REF_REFUND_TOT_AMT>0
and nvl(inv.ZONE_ID,'ZONE/1') = 'ZONE/1'
and inv.VESSEL_NO is not null
and bill.BILL_DT BETWEEN TO_DATE(P_FROM_DATE, 'DD/MM/RRRR') AND TO_DATE(P_TO_DATE, 'DD/MM/RRRR')
group by  to_char(bill.BILL_DT,'dd-mm-rrrr'), inv.REF_REFUND_NO, inv.AGENT_CUSTOMER_NAME, bill.BILL_NO,inv.VESSEL_NO,
substr(inv.REF_ENDORSEMENT_NO,-3)
union
select to_char(bill.BILL_DT,'dd-mm-rrrr') BILL_DT, inv.REF_REFUND_NO REF_REFUND_NO, initcap(inv.AGENT_CUSTOMER_NAME) AGENT_CUSTOMER_NAME, bill.BILL_NO,
inv.VESSEL_NO,
DECODE(substr(inv.REF_ENDORSEMENT_NO,-3),'MSE','MSC') SERVICE,
sum(nvl(inv.REF_REFUND_TOT_AMT,0) - nvl(inv.REF_ASSESS_TOT_AMT,0) ) BILL_AMT
from GN_TH_INVOICE inv, GN_TH_BILL bill, VS_TH_MISC_END endr
where inv.BILL_NO = bill.BILL_NO
and inv.REF_ENDORSEMENT_NO = endr.ENDR_NO
and endr.ENDR_NO = bill.END_NO
and inv.TYPE_OF_TRANSACTION = 'E'
and inv.REF_REFUND_NO is not null
AND substr(inv.ref_endorsement_no,-3) in ('MSE') 
AND endr.MARINE_TRAFIC_FLAG = 'M'
AND inv.REF_REFUND_TOT_AMT>0
and nvl(inv.ZONE_ID,'ZONE/1') = 'ZONE/1'
and inv.VESSEL_NO is not null
and bill.BILL_DT BETWEEN TO_DATE(P_FROM_DATE, 'DD/MM/RRRR') AND TO_DATE(P_TO_DATE, 'DD/MM/RRRR')
group by  to_char(bill.BILL_DT,'dd-mm-rrrr'), inv.REF_REFUND_NO, inv.AGENT_CUSTOMER_NAME, bill.BILL_NO,inv.VESSEL_NO,
substr(inv.REF_ENDORSEMENT_NO,-3)
ORDER BY BILL_DT, REF_REFUND_NO;

end; 
/

