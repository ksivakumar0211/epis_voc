CREATE OR REPLACE PROCEDURE EPISVOC.RPT_GN007_PROC (
P_RECORDSET      OUT     SYS_REFCURSOR,
P_FROM_DATE          varchar2,
P_TO_DATE          varchar2
)
is
--Assessed but not Endorsed Report 
begin

OPEN P_RECORDSET FOR 
select 
decode(zone_id,'ZONE/2',DECODE(SUBSTR(CFS_NO,-3),'BHC','5.Zone B -Marine','PDS','5.Zone B -Marine','5.Zone B -Traffic'),DECODE(SUBSTR(cfs_no,1,1), 'R','3.Refunds',decode(SUBSTR(cfs_no,-3),'BHC','1.Marine','PLT','1.Marine','PDS','1.Marine','ANC','1.Marine','MSC','1.Marine','TUG','1.Marine','LGT','1.Marine','CHD','6.CHD operation','REM','4.Pass collection','2.Traffic')))  service,
SUBSTR(CFS_NO,-3) CFS_TYPE,
vcn, vessel_no,initcap(vessel_name) vessel_name,y.agent,initcap(z.agent_nm) agent_nm,cfs_no, amt,REF_ENDR_NO 
from
(SELECT TRANSACTION_NO,
VCN, VESSEL_NO, VESSEL_NAME, NVL(AGENT_CUSTOMER_ID,BILL_TO_PARTY_ID) AGENT,
nvl(REF_CFS_NO,REFERENCE_NO) CFS_NO, 
NVL(REF_ASSESS_TOT_AMT,REFERENCE_TOT_AMT) amt,
zone_id,
(select max(REF_ENDR_NO) from GN_ALL_ASS_ENDR where REF_CFS_NO = x.REF_CFS_NO ) REF_ENDR_NO 
FROM GN_TH_INVOICE x
WHERE TYPE_OF_TRANSACTION ='A'
AND NVL(AGENT_CUSTOMER_ID,BILL_TO_PARTY_ID) IS NOT NULL
--AND PAYMENT_REALISED_FLAG is null
AND to_date(TRANSACTION_DT,'DD-MM-RRRR') BETWEEN TO_DATE(P_FROM_DATE,'DD-MM-RRRR') AND TO_DATE(P_TO_DATE,'DD-MM-RRRR')
) Y,PO_MH_AGENT Z
WHERE Y.AGENT = Z.PARTY_CD (+)
and amt > 0
and TRANSACTION_NO not in 
(select TRANSACTION_NO from GN_TH_BILL )
and cfs_no not like '%CHD%' ;

end ; 
/

