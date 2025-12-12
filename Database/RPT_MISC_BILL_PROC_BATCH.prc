CREATE OR REPLACE PROCEDURE EPISVOC.RPT_MISC_BILL_PROC_BATCH (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_BILL_NO         varchar2 default null
)
is
l_sqlstr       varchar2(4000);
p_bill_no_str  varchar2(4000);
begin

 po_process_pkg.PO_ERROR_TRAP(P_BILL_NO);

--P_BILL_NO_STR:=''||replace(P_BILL_NO,',',''||','||'')||'';
P_BILL_NO_STR:=''''||replace(P_BILL_NO,',',''',''')||'''';

po_process_pkg.PO_ERROR_TRAP(P_BILL_NO_STR);

--l_sqlstr:=
--'select  
--(select agent_nm from po_mh_agent where PARTY_CD=b.AGENT_CUSTOMER_ID)  AGENT_NAME,
--(select STREET_NO||'' ''||PLACE||'' ''||CITY||'' ''||DISTRICT||'' ''||POSTAL_CODE||'' ''||(select COUNTRY_NAME from vs_m_country where country_cd=p.country_cd) from po_mh_agent p where PARTY_CD=b.AGENT_CUSTOMER_ID) agent_address,
--b.VESSEL_NAME,
--b.VESSEL_NO,
--b.BILL_no,
--MISC_CFS_NO||'' ''||a.REMARKS||'' ON ''||To_char(MISC_CFS_DT,''DD/MM/RRRR'') CFS_DETAILS,
--SERVICE_AMT,
--REF_ASSESS_AMT,
--REF_ASSESS_ST,
--REF_ASSESS_EDU_CESS,
--REF_ASSESS_H_EDU_CESS,
--REF_ASSESS_TDS,
--REF_ASSESS_TOT_AMT from
--VS_T_MISC_ASS a,GN_TH_INVOICE b
--where b.REF_CFS_NO=a.MISC_CFS_NO
--and TYPE_OF_TRANSACTION=''A''
--and  BILL_NO  in('||P_BILL_NO_STR||') ';

l_sqlstr:=
' select  
(select agent_nm from po_mh_agent where PARTY_CD=b.AGENT_CUSTOMER_ID)  AGENT_NAME,
(select STREET_NO||'' ''||PLACE||'' ''||CITY||'' ''||DISTRICT||'' ''||POSTAL_CODE||'' ''||(select COUNTRY_NAME from vs_m_country where country_cd=p.country_cd) from po_mh_agent p where PARTY_CD=b.AGENT_CUSTOMER_ID) agent_address,
b.VESSEL_NAME,
b.VESSEL_NO,
b.BILL_no,
(SELECT X.MISC_CFS_NO||'' ''||X.REMARKS||'' ON ''||To_char(X.MISC_CFS_DT,''DD/MM/RRRR'') 
FROM VS_T_MISC_ASS X WHERE MISC_CFS_NO IN (SELECT MISC_CFS_NO FROM VS_TD_MISC_END WHERE ENDR_NO = a.ENDR_NO) AND ROWNUM = 1) CFS_DETAILS,
(SELECT X.SERVICE_AMT 
FROM VS_T_MISC_ASS X WHERE MISC_CFS_NO IN (SELECT MISC_CFS_NO FROM VS_TD_MISC_END WHERE ENDR_NO = a.ENDR_NO)) SERVICE_AMT,
REF_ACTUAL_AMT REF_ASSESS_AMT,
REF_ACTUAL_ST REF_ASSESS_ST,
REF_ACTUAL_EDU_CESS REF_ASSESS_EDU_CESS,
REF_ACTUAL_H_EDU_CESS REF_ASSESS_H_EDU_CESS,
REF_ACTUAL_TDS REF_ASSESS_TDS,
REF_ACTUAL_TOT_AMT REF_ASSESS_TOT_AMT 
from VS_TH_MISC_END a,GN_TH_INVOICE b
where b.REF_ENDORSEMENT_NO = a.ENDR_NO
and TYPE_OF_TRANSACTION    =''E''
AND B.GL_CODE NOT IN
(SELECT pval 
        FROM GN_M_ADJUST_PARAMS
        WHERE pkey = ''gn.refundStampCharge.Glcode''
        AND TRUNC(TO_DATE(NVL(B.TRANSACTION_DT,SYSDATE),''dd/mm/rrrr'')) 
        BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE(''31/12/2025'',''DD/MM/RRRR''))
)
and  BILL_NO  in('||P_BILL_NO_STR||') '; 




 po_process_pkg.PO_ERROR_TRAP(l_sqlstr||'MISC OK');

OPEN P_RECORDSET FOR l_sqlstr;
 

 
exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr||sqlerrm);
end ; 
/

