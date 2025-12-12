CREATE OR REPLACE PROCEDURE EPISVOC.RPT_EQ_HIRE_BILL_PROC_BATCH (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_BILL_NO         varchar2 default null
)
is
l_sqlstr       varchar2(4000);
p_bill_no_str  varchar2(400);
begin

 po_process_pkg.PO_ERROR_TRAP(P_BILL_NO);

--P_BILL_NO_STR:=''||replace(P_BILL_NO,',',''||','||'')||'';
P_BILL_NO_STR:=''''||replace(P_BILL_NO,',',''',''')||'''';

po_process_pkg.PO_ERROR_TRAP(P_BILL_NO_STR);

l_sqlstr:=
'SELECT  (select MAX(bill_no) from GN_TH_INVOICE where REF_ENDORSEMENT_NO=(select MAX(REF_ENDR_NO) from GN_ALL_ASS_ENDR where REF_CFS_NO=EQ_HIRE_ASSM_ID)) BILL_NO,
EQ_HIRE_ASSM_ID,HIRE_ASSM_SRL_NO,EQUIP_TYPE_DESC,val,
CFS_NO,VESSEL_NO,VESSEL_NAME,
nvl(STREET_NO,'' '')STREET_NO,nvl(PLACE,'' '')PLACE,
nvl(CITY,'' '') CITY,nvl(DISTRICT,'' '') DISTRICT,
nvl(POSTAL_CODE,'' '') POSTAL_CODE,nvl(AGENT_NM,'' '') AGENT_NM,ANCHORAGE_DT,
AMT,ONLY_ST,edu_cess,h_edu_cess,tds,grand_tot,(SELECT
ruppee_to_word(grand_tot) FROM dual)
FROM (
SELECT a.EQ_HIRE_ASSM_ID,b.HIRE_ASSM_SRL_NO,f.EQUIP_TYPE_DESC,
(g.RATE_DETAILS||'' ''||B.UNIT||'' ''||h.UOM_DESC||'' @''||TO_CHAR(b.RATE_VALUE,''99999.09'')) val,
b.CFS_NO,d.VESSEL_NO,d.VESSEL_NAME,
c.STREET_NO,c.PLACE,c.CITY,c.DISTRICT,c.POSTAL_CODE,c.AGENT_NM
,e.ANCHORAGE_DT, b.ACT_AMOUNT AMT,
ROUND((SELECT pval/100 FROM TC_GN_M_SYSTEMPARAMS WHERE pkey = ''eq.ass.onlyservicetax'') * b.ACT_AMOUNT) only_ST,
ROUND(ROUND((SELECT pval/100 FROM TC_GN_M_SYSTEMPARAMS WHERE pkey = ''eq.ass.onlyservicetax'') * b.ACT_AMOUNT) * (SELECT pval/100 FROM TC_GN_M_SYSTEMPARAMS WHERE pkey = ''eq.ass.edu_cess_on_st'')) edu_cess,
ROUND(ROUND((SELECT pval/100 FROM TC_GN_M_SYSTEMPARAMS WHERE pkey = ''eq.ass.onlyservicetax'') * b.ACT_AMOUNT) *(SELECT pval/100 FROM TC_GN_M_SYSTEMPARAMS WHERE pkey = ''eq.ass.higher_edu_cess_on_st'')) h_edu_cess,
b.ACT_TDS tds,
(NVL(B.ACT_AMOUNT,0) + NVL(B.ACT_ST,0)) grand_tot
FROM EQ_TH_EQUIP_HIRE_ASS a ,EQ_ASS_END_USAGE_VW b,PO_MH_AGENT
c,VS_VSINFO_VW d,
VS_T_VESSEL_ARRIVAL e,EQ_MH_EQUIP_TYPE f,EQ_M_RATE g,VS_M_UOM h
WHERE a.EQ_HIRE_ASSM_ID = b.EQ_HIRE_ASSM_ID
AND a.VCN = d.CALINV_VCN
AND a.AGENT_CD = c.PARTY_CD
AND a.VCN = e.CALINV_VCN (+)
AND b.RATE_CODE = g.RATE_CD
AND g.UNIT_UOM = h.UOM_CD
AND b.EQUIP_TYPE_CD = f.EQUIP_TYPE_CD
) 
WHERE EQ_HIRE_ASSM_ID IN (SELECT REF_CFS_NO FROM GN_ALL_ASS_ENDR WHERE REF_ENDR_NO  IN (SELECT REF_ENDORSEMENT_NO FROM GN_TH_INVOICE WHERE BILL_NO  in('||P_BILL_NO_STR||') ))
 ';

 po_process_pkg.PO_ERROR_TRAP(l_sqlstr||'EQ HIRE OK');

OPEN P_RECORDSET FOR l_sqlstr;
 

 
exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr||sqlerrm);
end ; 
/

