CREATE OR REPLACE PROCEDURE EPISVOC.RPT_GN007_CHD_PROC (
P_RECORDSET      OUT     SYS_REFCURSOR,
P_FROM_DATE          varchar2,
P_TO_DATE          varchar2
)
is
--Assessed but not Endorsed Report (CHD)
begin

OPEN P_RECORDSET FOR 

select 'CHD operation'  service,REF_ENDR_NO ,
SUBSTR(CFS_NO,-3) CFS_TYPE,
vcn, vessel_no,initcap(vessel_name) vessel_name,y.agent,initcap(z.agent_nm) agent_nm,cfs_no, amt 
from
(SELECT 
VCN, VESSEL_NO, VESSEL_NAME, NVL(AGENT_CUSTOMER_ID,BILL_TO_PARTY_ID) AGENT,
nvl(REF_CFS_NO,REFERENCE_NO) CFS_NO, 
NVL(REF_ASSESS_TOT_AMT,REFERENCE_TOT_AMT) amt,
zone_id,
(select REF_ENDR_NO from GN_ALL_ASS_ENDR where REF_CFS_NO = x.REF_CFS_NO ) REF_ENDR_NO 
FROM GN_TH_INVOICE x
WHERE TYPE_OF_TRANSACTION ='A'
AND NVL(AGENT_CUSTOMER_ID,BILL_TO_PARTY_ID) IS NOT NULL
--AND PAYMENT_REALISED_FLAG is null
AND to_date(TRANSACTION_DT,'DD-MM-RRRR') BETWEEN TO_DATE(P_FROM_DATE,'DD-MM-RRRR') AND TO_DATE(P_TO_DATE,'DD-MM-RRRR')
) Y,PO_MH_AGENT Z
WHERE Y.AGENT = Z.PARTY_CD (+)
and amt > 0
and cfs_no not in 
(select REF_CFS_NO from GN_ALL_ASS_ENDR)
and cfs_no like '%CHD%' ;

end ; 
/

