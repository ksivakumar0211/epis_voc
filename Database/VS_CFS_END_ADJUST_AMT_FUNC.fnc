CREATE OR REPLACE FUNCTION EPISVOC.VS_CFS_END_ADJUST_AMT_FUNC
(
p_endorsement_no          in varchar2
) RETURN number IS
l_cnt                        number;
l_adjust_cfs_refund_amt      number (14,2);
l_stamp_charge_value         TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_dbn_crn_flag               varchar2 (1);
l_ref_endorsement_date        date;
BEGIN

    select count(*) into l_cnt 
    from VS_T_ADJUSTMENT_CFS_END
    where END_NO = p_endorsement_no;
    
    begin
        select distinct ref_endorsement_date into l_ref_endorsement_date 
        from gn_th_invoice where ref_endorsement_no = p_endorsement_no;
    exception when no_data_found then
        l_ref_endorsement_date := sysdate;
    end;
    select VS_CFS_END_ADJUST_DBN_CRN_FUNC(p_endorsement_no) into l_dbn_crn_flag from dual;
    
    if l_cnt > 0 then
    
      if l_dbn_crn_flag = 'C' then
      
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
      else
         l_stamp_charge_value := 0;
      end if;
        select ADJUST_CFS_REFUND_AMT 
        into l_adjust_cfs_refund_amt
        from VS_T_ADJUSTMENT_CFS_END
        where END_NO = p_endorsement_no;
        
      if l_adjust_cfs_refund_amt >= 5001 then
         l_adjust_cfs_refund_amt := l_adjust_cfs_refund_amt  - l_stamp_charge_value;
      else
         l_adjust_cfs_refund_amt := l_adjust_cfs_refund_amt;
      end if;
    else
           l_adjust_cfs_refund_amt := 0;
    end if;
    RETURN (l_adjust_cfs_refund_amt);
END; 
/

