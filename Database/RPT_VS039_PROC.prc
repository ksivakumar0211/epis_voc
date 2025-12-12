CREATE OR REPLACE PROCEDURE "RPT_VS039_PROC" (
P_RECORDSET                 OUT         SYS_REFCURSOR,
from_date                   varchar2    default  null,
to_dt                     varchar2    default  null
)
is
begin
 OPEN P_RECORDSET FOR 
  select ROWNUM as SL_NO, to_char(bill.BILL_DT,'dd-mm-rrrr') as BILL_DATE, inv.BILL_NO, 
(Select ag.AGENT_NM from PO_MH_AGENT ag where ag.PARTY_CD = bill.AGENT_CODE) as PARTY_NAME ,
 inv.VESSEL_NO, endr.DREDGING_LEVY as DL_AMT
from GN_TH_BILL bill, GN_TH_INVOICE inv, VS_TD_BILL_ENDR endr
where bill.BILL_NO = inv.BILL_NO
and bill.TRANSACTION_NO = inv.TRANSACTION_NO
and   bill.END_NO = inv.REF_ENDORSEMENT_NO
and inv.REF_ENDORSEMENT_NO = endr.BILL_ENDR_NO
and inv.GL_CODE in ('R423', 'R424', 'R443', 'R444', 'R447', 'R448', 'R483', 'R484')
and endr.DREDGING_LEVY >0
and to_date(bill.BILL_DT,'dd-mm-rrrr') between to_date(from_date,'dd-mm-rrrr') and to_date(to_dt,'dd-mm-rrrr')  
order by BILL_DATE,SL_NO;
end; 
/

