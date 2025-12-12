CREATE OR REPLACE FUNCTION EPISVOC.GN_BILL_PAY_STATUS_FN_CR (p_vsl_no VARCHAR2,p_agent_no varchar2)
RETURN varchar2
IS
l_check_cnt          NUMBER;
l_cnt                NUMBER;
l_str                varchar2 (20);
l_assess_cnt         NUMBER;

BEGIN


--      SELECT COUNT(*) into l_cnt
--       from GN_TH_INVOICE where VESSEL_NO||'/'||AGENT_CUSTOMER_ID in
--       (select REF_CFS_NO from GN_ALL_ASS_ENDR where ref_endr_no = p_endorsement_no)
--       and PAYMENT_REALISED_FLAG IS NULL
--       and nvl(REF_ASSESS_TOT_AMT,0) > 0   --- This is included [ 'Payment Done' ia applicable if assessment amount is zero ]
--       and TYPE_OF_TRANSACTION = 'A';

      SELECT COUNT(*) into l_cnt
       from GN_TH_INVOICE where VESSEL_NO=p_vsl_no and AGENT_CUSTOMER_ID=p_agent_no
       and PAYMENT_REALISED_FLAG IS NULL
       and nvl(REF_ASSESS_TOT_AMT,0) > 0   --- This is included [ 'Payment Done' ia applicable if assessment amount is zero ]
       and TYPE_OF_TRANSACTION = 'A';

--l_cnt := 0;
       if l_cnt > 0 then
         l_str :=  '0';
       else
         l_str := '1';
       end if;


       RETURN (l_str);
END; 
/

