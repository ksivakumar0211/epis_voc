CREATE OR REPLACE PROCEDURE EPISVOC.RPT_TRANSIT_BILL_PROC_BATCH (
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
'select SERVICE_NAME||'' BILL'' SERVICE_DESC,BILL_NO,
a.AGENT_NAME,a.AGENT_ADDRESS,a.VESSEL_NAME,
a.VESSEL_NO,TO_CHAR(b.TRANSACTION_DT,''DD/MM/RRRR'') TRANSACTION_DT,
''Slab ''||SLAB_NO,''@''||ASSESS_RATE||'' Per MT Per Day'' ASSESS_RATE,
to_char(INTERVAL_START_DATE,''dd/mm/yy'')||''-''||to_char(INTERVAL_END_DATE,''dd/mm/yy'') Intervals,
INTERVAL_DAYS||'' Days'' INTERVAL_DAYS, ''Qty ''||to_char(QTY_TONS,''99999999.90'') QUANTITY,ASSESS_AMT,
REF_ASSESS_AMT,REF_ASSESS_ST,REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS,REF_ASSESS_TDS,REF_ASSESS_TOT_AMT,
RUPPEE_TO_WORD(REF_ASSESS_TOT_AMT) RS_IN_WORDS
from GN_ALL_ASS_ENDR a, gn_th_invoice b
where REF_ENDR_NO=REF_ENDORSEMENT_NO
and  BILL_NO  in('||P_BILL_NO_STR||') 
order by SLAB_NO';

 po_process_pkg.PO_ERROR_TRAP(l_sqlstr||'TRANSIT OK');

OPEN P_RECORDSET FOR l_sqlstr;
 

 
exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr||sqlerrm);
end ; 
/

