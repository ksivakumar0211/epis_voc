CREATE OR REPLACE FUNCTION EPISVOC.GN_STAMP_CHG_CREDIT_NOTE_FUNC
(
p_credit_note_no         in varchar2
) RETURN number IS
l_stamp_charge_value         TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;
l_credit_note_date           date;
l_grand_tot_amt              VS_T_CREDIT_NOTE.GRAND_TOT_AMT%TYPE;
BEGIN
    
    begin
        select distinct credit_note_date,GRAND_TOT_AMT 
        into l_credit_note_date,l_grand_tot_amt 
        from VS_T_CREDIT_NOTE 
        where credit_note_no = p_credit_note_no;
    exception when no_data_found then
        l_credit_note_date := sysdate;
        l_grand_tot_amt    := 0;
    end;
      
    BEGIN
        SELECT pval INTO l_stamp_charge_value
        FROM GN_M_ADJUST_PARAMS
        WHERE pkey = 'gn.refundStampCharge.Value'
        AND TRUNC(TO_DATE(NVL(l_credit_note_date,SYSDATE),'dd/mm/rrrr')) 
        BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR'));
    EXCEPTION
    WHEN NO_DATA_FOUND THEN
       l_stamp_charge_value := 0;
    END;

   if l_grand_tot_amt >= 5001 then
      l_stamp_charge_value := l_stamp_charge_value;
   else
      l_stamp_charge_value := 0;
   end if;
   
   
   RETURN (l_stamp_charge_value);
END; 
/

