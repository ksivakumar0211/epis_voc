CREATE OR REPLACE PROCEDURE EPISVOC.RPT_MISC_BILL_CFS_PROC_BATCH (
   p_recordset   OUT   sys_refcursor,
   p_bill_no           VARCHAR2
)
is
l_sqlstr       varchar2(4000);
p_bill_no_str  varchar2(4000);
begin
--Misc Bill CFS query:
 po_process_pkg.PO_ERROR_TRAP(P_BILL_NO);

--P_BILL_NO_STR:=''||replace(P_BILL_NO,',',''||','||'')||'';
P_BILL_NO_STR:=''''||replace(P_BILL_NO,',',''',''')||'''';

po_process_pkg.PO_ERROR_TRAP(P_BILL_NO_STR);

l_sqlstr:=
      ' SELECT ro_pay_clea_file_fn (MISC_CFS_NO) pay_ref_no,
             MISC_CFS_NO cfs_details, REMARKS details, '''' unit, '''' uom_desc,
             '''' rate, NVL (SERVICE_AMT, 0) amt_wt_st,
             (NVL (ST_AMT, 0) + NVL (EDU_CESS, 0) + NVL (H_EDU_CESS, 0)
             ) st_amt,
             NVL (TOT_AMT, 0) amt
        FROM VS_T_MISC_ASS
       WHERE  MISC_CFS_NO IN (SELECT ref_cfs_no FROM gn_all_ass_endr
                           WHERE ref_endr_no
                            IN (SELECT ref_endorsement_no
                             FROM gn_th_invoice
                            WHERE bill_no in ('||P_BILL_NO_STR||'))) ';
                            
 --MARINE_TRAFIC_FLAG = ''T'' and                                                 
 po_process_pkg.PO_ERROR_TRAP(l_sqlstr||'MISC CFS OK');

OPEN P_RECORDSET FOR l_sqlstr;
 
exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr||sqlerrm);
end ; 
/

