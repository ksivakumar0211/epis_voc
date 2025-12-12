CREATE OR REPLACE PROCEDURE "RPT_VS004_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_TO_DATE           varchar2 default null,
P_FROM_DATE         varchar2 default null
)
is
begin

OPEN P_RECORDSET FOR
/*
select to_char(bill.BILL_DT,'dd-mm-rrrr') BILL_DT, bill.BILL_NO, inv.AGENT_CUSTOMER_NAME, inv.REF_CFS_NO,
inv.VESSEL_NO,
DECODE(substr(inv.REF_ENDORSEMENT_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC','NA') SERVICE,
sum(inv.REF_ACTUAL_TOT_AMT) BILL_AMT,
sum(inv.REF_ACTUAL_ST + inv.REF_ACTUAL_EDU_CESS + inv.REF_ACTUAL_H_EDU_CESS) ST
from GN_TH_INVOICE inv, GN_TH_BILL bill
where inv.BILL_NO = bill.BILL_NO
AND DECODE(substr(inv.ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC','NA') !='NA'
AND inv.REF_ACTUAL_ST >0
and bill.BILL_DT BETWEEN TO_DATE(P_FROM_DATE, 'DD/MM/RRRR') AND TO_DATE(P_TO_DATE, 'DD/MM/RRRR')
group by  to_char(bill.BILL_DT,'dd-mm-rrrr'), bill.BILL_NO, inv.AGENT_CUSTOMER_NAME, inv.REF_CFS_NO,inv.VESSEL_NO,
substr(inv.REF_ENDORSEMENT_NO,-3)
ORDER BY bill.BILL_NO;
*/
select to_char(bill.BILL_DT,'dd-mm-rrrr') BILL_DT, bill.BILL_NO BILL_NO, initcap(inv.AGENT_CUSTOMER_NAME) AGENT_CUSTOMER_NAME, inv.REF_CFS_NO,
inv.VESSEL_NO,
DECODE(substr(inv.REF_ENDORSEMENT_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') SERVICE,
sum(inv.REF_ACTUAL_TOT_AMT) BILL_AMT,
sum(inv.REF_ACTUAL_ST + inv.REF_ACTUAL_EDU_CESS + inv.REF_ACTUAL_H_EDU_CESS) ST
from GN_TH_INVOICE inv, GN_TH_BILL bill
where inv.BILL_NO = bill.BILL_NO
--AND DECODE(substr(inv.ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC','NA') !='NA'
AND substr(inv.ref_endorsement_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') 
AND inv.REF_ACTUAL_ST >0
and nvl(inv.ZONE_ID,'ZONE/1') = 'ZONE/1'
and bill.BILL_DT BETWEEN TO_DATE(P_FROM_DATE, 'DD/MM/RRRR') AND TO_DATE(P_TO_DATE, 'DD/MM/RRRR')
group by  to_char(bill.BILL_DT,'dd-mm-rrrr'), bill.BILL_NO, inv.AGENT_CUSTOMER_NAME, inv.REF_CFS_NO,inv.VESSEL_NO,
substr(inv.REF_ENDORSEMENT_NO,-3)
union
select to_char(bill.BILL_DT,'dd-mm-rrrr') BILL_DT, bill.BILL_NO BILL_NO, initcap(inv.AGENT_CUSTOMER_NAME) AGENT_CUSTOMER_NAME, inv.REF_CFS_NO,
inv.VESSEL_NO,
DECODE(substr(inv.REF_ENDORSEMENT_NO,-3),'MSE','MSC') SERVICE,
sum(inv.REF_ACTUAL_TOT_AMT) BILL_AMT,
sum(inv.REF_ACTUAL_ST + inv.REF_ACTUAL_EDU_CESS + inv.REF_ACTUAL_H_EDU_CESS) ST
from GN_TH_INVOICE inv, GN_TH_BILL bill, VS_TH_MISC_END endr
where inv.BILL_NO = bill.BILL_NO
and inv.REF_ENDORSEMENT_NO = endr.ENDR_NO
and endr.ENDR_NO = bill.END_NO
--AND DECODE(substr(inv.ref_endorsement_no,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC','NA') !='NA'
AND substr(inv.ref_endorsement_no,-3) in ('MSE') 
AND endr.MARINE_TRAFIC_FLAG = 'M'
AND inv.REF_ACTUAL_ST >0
and nvl(inv.ZONE_ID,'ZONE/1') = 'ZONE/1'
and bill.BILL_DT BETWEEN TO_DATE(P_FROM_DATE, 'DD/MM/RRRR') AND TO_DATE(P_TO_DATE, 'DD/MM/RRRR')
group by  to_char(bill.BILL_DT,'dd-mm-rrrr'), bill.BILL_NO, inv.AGENT_CUSTOMER_NAME, inv.REF_CFS_NO,inv.VESSEL_NO,
substr(inv.REF_ENDORSEMENT_NO,-3)
ORDER BY BILL_NO;

end ; 
/

