CREATE OR REPLACE PROCEDURE EPISVOC.RPT_RLY_BILL_DS2_PROC_BATCH (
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

l_sqlstr:=
'select 
CASE when e.CARGO_CONT_FLAG = ''C'' then
    e.CFS_NO||''   ''||initcap((select cargo_CD_desc from vs_m_cargomst where cargo_cd=d.CARGO_CD))||'' ''||to_char(d.ACT_CARGO_QTY,''999999.000'')
    ||'' MT    @ Rs.''||to_char(func_get_SIDING_CHARGE
    ( e.loco_flag,
      e.private_flag,
      e.CARGO_CONT_FLAG,
      e.agent_cd
    ),''9999990'') ||''     Rs.''||to_char(d.TOT_ACT_AMT,''9999990'') 
else 
    e.CFS_NO||''   ''|| initcap(RO_RAIL_END_CHG_SHOW_FN(e.ASST_BILL_NO))||'' ''||  ''Rs.''||to_char(d.TOT_ACT_AMT,''9999990'') 
end CFS_DETAILS
from GN_TH_INVOICE a,PO_MH_AGENT b,RO_TH_ENDORSE_RAIL c,RO_TD_ENDORSE_RAIL d,RO_T_RAIL_CHARGE_ASS e
where a.AGENT_CUSTOMER_ID = nvl(b.sap_party_code,b.PARTY_CD)
and a.REF_ENDORSEMENT_NO = c.ENDR_BILL_NO
and c.ENDR_BILL_NO = d.ENDR_BILL_NO
and d.ASST_BILL_NO = e.ASST_BILL_NO
and a.BILL_NO in('||P_BILL_NO_STR||') 
and d.ACT_CARGO_QTY is not null
and a.TYPE_OF_TRANSACTION = ''E'' ';

l_sqlstr:=
' SELECT e.cfs_no cfs_details, TO_CHAR (e.cargo_qty, ''999999.000'') qty,
             INITCAP ((SELECT cargo_cd_desc
                         FROM vs_m_cargomst
                        WHERE cargo_cd = d.cargo_cd)) cargo_desc,
             TO_CHAR (func_get_siding_charge (e.loco_flag,
                                              e.private_flag,
                                              e.cargo_cont_flag,
                                              e.agent_cd
                                             ),
                      ''9999990.99''
                     ) rate,
            TO_CHAR (e.tot_amt, ''9999990'') amt_wt_st,
             TO_CHAR (e.service_tax_amt, ''9999990'') st,
             TO_CHAR (e.grand_amt, ''9999990'') amount,
             ro_pay_clea_file_fn (e.cfs_no) pay_ref_no,             
             TO_CHAR (d.ACT_CARGO_QTY, ''999999.000'') act_cargo_qty,
             TO_CHAR ((d.ACT_AMT+ nvl(PENALTY_AMT,0)), ''9999990'') act_amt_wt_st,
             TO_CHAR (d.ACT_ST_AMT, ''9999990'') act_st_amt,
             TO_CHAR ((d.TOT_ACT_AMT+ nvl(PENALTY_AMT,0)), ''9999990'') act_amount,
             a.CASH_BOOK_REF_NO
        FROM gn_th_invoice a,
             po_mh_agent b,
             ro_th_endorse_rail c,
             ro_td_endorse_rail d,
             ro_t_rail_charge_ass e
       WHERE a.agent_customer_id = NVL (b.sap_party_code, b.party_cd)
         AND a.ref_endorsement_no = c.endr_bill_no
         AND c.endr_bill_no = d.endr_bill_no
         AND d.asst_bill_no = e.asst_bill_no
         and a.BILL_NO in('||P_BILL_NO_STR||') 
         AND d.act_cargo_qty IS NOT NULL
         AND e.cargo_cont_flag = ''C''
         AND a.type_of_transaction = ''E''
      UNION
      SELECT e.cfs_no cfs_details,
             TO_CHAR (ro_bill_end_chg_show_fn (e.asst_bill_no, ''qty''),
                      ''999999.000''
                     ) qty,
             NULL cargo_desc,
             TO_CHAR (ro_bill_end_chg_show_fn (e.asst_bill_no, ''rate''),
                      ''9999990.99''
                     ) rate,
            TO_CHAR ((  ro_bill_end_chg_show_fn (e.asst_bill_no, ''amount'')
                       -   ro_bill_end_chg_show_fn (e.asst_bill_no, ''amount'')
                         * 0.1236
                      ),
                      ''9999990''
                     ) amt_wt_st,
             TO_CHAR ((  ro_bill_end_chg_show_fn (e.asst_bill_no, ''amount'')
                       * 0.1236
                      ),
                      ''9999990''
                     ) st, 
             TO_CHAR (ro_bill_end_chg_show_fn (e.asst_bill_no, ''amount''),
                      ''9999990''
                     ) amount,
             ro_pay_clea_file_fn (e.cfs_no) pay_ref_no,             
             TO_CHAR (d.ACT_CARGO_QTY, ''999999.000'') act_cargo_qty,
             TO_CHAR ((d.ACT_AMT+ nvl(PENALTY_AMT,0)), ''9999990'') act_amt_wt_st,
             TO_CHAR (d.ACT_ST_AMT, ''9999990'') act_st_amt,
             TO_CHAR ((d.TOT_ACT_AMT+ nvl(PENALTY_AMT,0)), ''9999990'') act_amount,
             a.CASH_BOOK_REF_NO
        FROM gn_th_invoice a,
             po_mh_agent b,
             ro_th_endorse_rail c,
             ro_td_endorse_rail d,
             ro_t_rail_charge_ass e
       WHERE a.agent_customer_id = NVL (b.sap_party_code, b.party_cd)
         AND a.ref_endorsement_no = c.endr_bill_no
         AND c.endr_bill_no = d.endr_bill_no
         AND d.asst_bill_no = e.asst_bill_no
         and a.BILL_NO in('||P_BILL_NO_STR||') 
         AND d.act_cargo_qty IS NOT NULL
         AND e.cargo_cont_flag = ''T''
         AND a.type_of_transaction = ''E'' ';


 po_process_pkg.PO_ERROR_TRAP(l_sqlstr||'RLY OK');

OPEN P_RECORDSET FOR l_sqlstr;
 

 
exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr||sqlerrm);
end ; 
/

