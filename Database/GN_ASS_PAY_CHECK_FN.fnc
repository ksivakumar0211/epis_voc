CREATE OR REPLACE FUNCTION EPISVOC.GN_ASS_PAY_CHECK_FN (p_endorsement_no VARCHAR2)
RETURN varchar2
IS
l_check_cnt          NUMBER;
l_cnt                NUMBER;
l_str                varchar2 (20);
l_assess_cnt         NUMBER;

BEGIN


  if substr(p_endorsement_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') then
  
     select count(SERV_REQ_ID) into l_assess_cnt from VS_TD_BILL_ASST
     where BILL_ASST_NO in 
     (
     select BILL_ASST_NO from VS_TH_BILL_ASST
     where (VESSEL_NO,PARTY_CD) 
     in (select distinct VESSEL_NO,PARTY_CD from VS_TH_BILL_ENDR where BILL_ENDR_NO = p_endorsement_no));
     
     if l_assess_cnt > 0 then
   
       select count(*) into l_cnt 
       from GN_TH_INVOICE 
       where REF_CFS_NO in
       (
         select SERV_REQ_ID from VS_TD_BILL_ASST
         where BILL_ASST_NO in 
         (
         select BILL_ASST_NO from VS_TH_BILL_ASST
         where (VESSEL_NO,PARTY_CD) 
         in (select distinct VESSEL_NO,PARTY_CD from VS_TH_BILL_ENDR where BILL_ENDR_NO = p_endorsement_no))
       )
       and PAYMENT_REALISED_FLAG IS NULL
       and nvl(REF_ASSESS_TOT_AMT,0) > 0   --- This is included [ 'Payment Done' ia applicable if assessment amount is zero ]
       and TYPE_OF_TRANSACTION = 'A';
       
       
       if l_cnt > 0 then
         l_str :=  'Payment Pending';
       else
         l_str := 'Payment Done';
       end if;
     else
        l_str := 'Payment Done';
     end if;
 else    
   select COUNT(*) into l_check_cnt
   from GN_ALL_ASS_ENDR A,GN_TH_INVOICE B
   where A.ref_endr_no = NVL(B.REF_ENDORSEMENT_NO,B.REF_CFS_NO)
   AND A.ref_endr_no = p_endorsement_no;

   if l_check_cnt = 0 then
       RAISE_APPLICATION_ERROR(-20001,'Wrong Endorsement Number....');
   else

       SELECT COUNT(*) into l_cnt
       from GN_TH_INVOICE where REF_CFS_NO in
       (select REF_CFS_NO from GN_ALL_ASS_ENDR where ref_endr_no = p_endorsement_no)
       and PAYMENT_REALISED_FLAG IS NULL
       and nvl(REF_ASSESS_TOT_AMT,0) > 0   --- This is included [ 'Payment Done' ia applicable if assessment amount is zero ]
       and TYPE_OF_TRANSACTION = 'A';

       if l_cnt > 0 then
         l_str :=  'Payment Pending';
       else
         l_str := 'Payment Done';
       end if;
   end if;
 end if;
       RETURN (l_str);
END; 
/

