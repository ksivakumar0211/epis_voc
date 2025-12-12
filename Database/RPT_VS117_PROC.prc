CREATE OR REPLACE PROCEDURE "RPT_VS117_PROC" (
P_RECORDSET     OUT     SYS_REFCURSOR,
p_from_date      IN      VARCHAR2,
p_to_date        IN      VARCHAR2,
p_zone_id       IN      VARCHAR2
)
is
begin

    OPEN P_RECORDSET FOR
        select x.BILL_DT, x.refund_no, initcap(x.AGENT_CUSTOMER_NAME) AGENT_CUSTOMER_NAME,  
        (select min(ninv.REF_CFS_NO) from GN_TH_INVOICE ninv where ninv.VESSEL_NO=x.VESSEL_NO and ninv.AGENT_CUSTOMER_ID = x.AGENT_CUSTOMER_ID 
        and substr(ninv.REF_CFS_NO,-3) = x.SERVICE) CFS_NO,
        x.VESSEL_NO,
        DECODE(SERVICE,'PDS','PDR','PLT','PIR','BHC','BHR','ANC','ANR','LGT','LGR','PLO','POR','TUG','TGR','WTS','WTR','MSC','MSR') SERVICE,
        BILL_AMT 
        from
        (
        select to_char(bill.BILL_DT,'dd-mm-rrrr') BILL_DT, inv.REF_REFUND_NO refund_no, inv.AGENT_CUSTOMER_NAME, inv.AGENT_CUSTOMER_ID,
        bill.BILL_NO,  
        inv.VESSEL_NO, 
        DECODE(substr(inv.REF_ENDORSEMENT_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') SERVICE,  
        sum(nvl(inv.REF_REFUND_TOT_AMT,0) - nvl(inv.REF_ASSESS_TOT_AMT,0)) BILL_AMT
        from GN_TH_INVOICE inv, GN_TH_BILL bill
        where inv.BILL_NO = bill.BILL_NO
        and inv.TYPE_OF_TRANSACTION = 'E'
        and inv.REF_REFUND_NO is not null
        AND substr(inv.ref_endorsement_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE')
        AND inv.REF_REFUND_TOT_AMT>0
        and bill.BILL_DT BETWEEN TO_DATE(p_from_date, 'DD/MM/RRRR') AND TO_DATE(p_to_date, 'DD/MM/RRRR')
        and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id
        group by  to_char(bill.BILL_DT,'dd-mm-rrrr'), inv.REF_REFUND_NO, inv.AGENT_CUSTOMER_NAME, inv.AGENT_CUSTOMER_ID, bill.BILL_NO,inv.VESSEL_NO, 
        substr(inv.REF_ENDORSEMENT_NO,-3)
        union
        select to_char(bill.BILL_DT,'dd-mm-rrrr') BILL_DT, inv.REF_REFUND_NO refund_no, inv.AGENT_CUSTOMER_NAME, inv.AGENT_CUSTOMER_ID,
        bill.BILL_NO,  
        inv.VESSEL_NO, 
        DECODE(substr(inv.REF_ENDORSEMENT_NO,-3),'MSE','MSC') SERVICE, 
        sum(nvl(inv.REF_REFUND_TOT_AMT,0) - nvl(inv.REF_ASSESS_TOT_AMT,0)) BILL_AMT
        from GN_TH_INVOICE inv, GN_TH_BILL bill, VS_TH_MISC_END misc
        where inv.BILL_NO = bill.BILL_NO
        and inv.REF_ENDORSEMENT_NO = misc.ENDR_NO
        and misc.ENDR_NO = bill.END_NO
        and misc.MARINE_TRAFIC_FLAG = 'M'
        and inv.TYPE_OF_TRANSACTION = 'E'
        AND substr(inv.ref_endorsement_no,-3) in ('MSE') 
        AND inv.REF_REFUND_TOT_AMT>0
        and inv.REF_REFUND_NO is not null
        and bill.BILL_DT BETWEEN TO_DATE(p_from_date, 'DD/MM/RRRR') AND TO_DATE(p_to_date, 'DD/MM/RRRR')
        and nvl(inv.ZONE_ID,'ZONE/1') = p_zone_id
        group by  to_char(bill.BILL_DT,'dd-mm-rrrr'), inv.REF_REFUND_NO, inv.AGENT_CUSTOMER_NAME, inv.AGENT_CUSTOMER_ID, bill.BILL_NO,inv.VESSEL_NO, 
        substr(inv.REF_ENDORSEMENT_NO,-3)
        ORDER BY refund_no
        )x
        order by x.BILL_DT, x.refund_no;

end; 
/

