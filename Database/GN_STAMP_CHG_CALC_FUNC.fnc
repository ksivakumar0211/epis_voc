CREATE OR REPLACE FUNCTION EPISVOC.GN_STAMP_CHG_CALC_FUNC
(
p_endorsement_no          in varchar2
) RETURN number IS
l_stamp_charge_value         TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_ref_endorsement_date        date;
l_refund_amt                 gn_th_invoice.REF_REFUND_TOT_AMT%TYPE;
BEGIN
    
    begin
        select trunc(ref_endorsement_date),sum(nvl(REF_REFUND_TOT_AMT,0)) into l_ref_endorsement_date,l_refund_amt
        from gn_th_invoice 
        where ref_endorsement_no = p_endorsement_no
        group by trunc(ref_endorsement_date);
    exception when no_data_found then
        l_ref_endorsement_date := sysdate;
        l_refund_amt           := 0;
    end;
      
    BEGIN
        SELECT pval INTO l_stamp_charge_value
        FROM GN_M_ADJUST_PARAMS
        WHERE pkey = 'gn.refundStampCharge.Value'
        AND TRUNC(TO_DATE(NVL(l_ref_endorsement_date,SYSDATE),'dd/mm/rrrr')) 
        BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR'));
    EXCEPTION
    WHEN NO_DATA_FOUND THEN
       l_stamp_charge_value := 0;
    END;

   if l_refund_amt >= 5001 then
    l_stamp_charge_value := l_stamp_charge_value;
   else
    l_stamp_charge_value := 0;
   end if;
    RETURN (l_stamp_charge_value);
END; 
/

