CREATE OR REPLACE PROCEDURE "RPT_VS026_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null
)
is
begin

 OPEN P_RECORDSET FOR
 
 /*
 Select c.VESSEL_NAME VESSEL_NAME, c.VESSEL_NO, c.ANCHORAGE_DT ANCHORED_DATE,'' AGENT_CODE, c.AGENT_NM AGENT_NAME,
  b.SERVICE_CD SERVICE, b.GROSS_AMT ENDORSE_AMOUNT, b.TRADE_NOTICE_EXMP_CD CONCESSION1,
b.TRADE_NOTICE_EXMP_AMT CONCESSION2,
( Select exm.EXEMP_DETAILS from VS_M_TRADE_NOTICE_EXMP exm where exm.EXEMP_CD = b.TRADE_NOTICE_EXMP_CD) as DESCRIPTION,
a.BILL_ENDR_NO, to_char(a.BILL_ENDR_DT,'dd-mm-yyyy') as BILL_NO_DATE
from VS_TH_BILL_ENDR a, VS_TD_BILL_ENDR b, VS_VSINFO_RPTVW c
where a.BILL_ENDR_NO = b.BILL_ENDR_NO
and  a.VESSEL_NO = c.VESSEL_NO
and b.TRADE_NOTICE_EXMP_AMT>0
and a.BILL_ENDR_DT between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy')
union
 Select c.VESSEL_NAME VESSEL_NAME, c.VESSEL_NO, c.ANCHORAGE_DT ANCHORED_DATE,'' AGENT_CODE, c.AGENT_NM AGENT_NAME,
  b.SERVICE_CD SERVICE, b.GROSS_AMT ENDORSE_AMOUNT, b.TRADE_NOTICE_EXMP_CD CONCESSION1,
b.EXMP_AMT CONCESSION2,
' ' as DESCRIPTION,
a.BILL_ENDR_NO, to_char(a.BILL_ENDR_DT,'dd-mm-yyyy') as BILL_NO_DATE
from VS_TH_BILL_ENDR a, VS_TD_BILL_ENDR b, VS_VSINFO_RPTVW c
where a.BILL_ENDR_NO = b.BILL_ENDR_NO
and  a.VESSEL_NO = c.VESSEL_NO
and b.EXMP_AMT>0 and a.BILL_ENDR_NO not like '%BHC'
and a.BILL_ENDR_DT between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy')
order by  VESSEL_NAME;
*/

Select c.VESSEL_NAME VESSEL_NAME, c.VESSEL_NO, to_date(c.ANCHORAGE_DT,'dd-mm-rrrr hh24:mi') ANCHORED_DATE,
inv.AGENT_CUSTOMER_ID AGENT_CODE, initcap(inv.AGENT_CUSTOMER_NAME) AGENT_NAME,
decode(substr(a.BILL_ENDR_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC') SERVICE, 
sum(b.GROSS_AMT) ENDORSE_AMOUNT, sum(b.EXMP_AMT) CONCESSION1, '33.33' CONCESSION2, 
initcap(c.VESSEL_TYPENM) DESCRIPTION,
inv.BILL_NO BILL_ENDR_NO, to_char(bill.BILL_DT,'dd-mm-yyyy') BILL_NO_DATE
from VS_TH_BILL_ENDR a, VS_TD_BILL_ENDR b, VS_VSINFO_VW c, GN_TH_INVOICE inv,GN_TH_BILL bill
where a.BILL_ENDR_NO = b.BILL_ENDR_NO
and  a.VESSEL_NO = c.VESSEL_NO
and a.BILL_ENDR_NO = inv.REF_ENDORSEMENT_NO
and inv.TRANSACTION_NO = bill.TRANSACTION_NO
and c.VESSEL_TYPE in ('VT/27','VT/98','VT/99','VT/100','VT/101')
and nvl(c.ZONE_ID,'ZONE/1') = 'ZONE/1'
and bill.BILL_DT between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy')
group by c.VESSEL_NAME,c.VESSEL_NO,c.ANCHORAGE_DT, inv.AGENT_CUSTOMER_ID, inv.AGENT_CUSTOMER_NAME,
substr(a.BILL_ENDR_NO,-3), c.VESSEL_TYPENM, inv.BILL_NO, to_char(bill.BILL_DT,'dd-mm-yyyy')
order by VESSEL_NAME;

end; 
/

