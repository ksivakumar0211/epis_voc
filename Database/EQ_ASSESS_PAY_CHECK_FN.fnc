CREATE OR REPLACE FUNCTION EPISVOC.EQ_ASSESS_PAY_CHECK_FN(P_CFS_NO VARCHAR2) 
RETURN varchar2
IS
l_cnt                NUMBER;
l_str                varchar2 (20);
BEGIN
   SELECT COUNT(*) into l_cnt
   from GN_TH_INVOICE 
   where REF_CFS_NO = P_CFS_NO
   and NVL(PAYMENT_REALISED_FLAG,'N') = 'N'
   and nvl(REF_ASSESS_TOT_AMT,0) > 0   
   and TYPE_OF_TRANSACTION = 'A';

   if l_cnt > 0 then
     l_str :=  'Payment Pending';
   else
     l_str := 'Payment Done';
   end if;
   RETURN (l_str);
END; 
/

