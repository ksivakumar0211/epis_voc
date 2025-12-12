CREATE OR REPLACE FUNCTION "GN_REFUND_NO_VAL_CHECK_FN" (p_endorsement_no VARCHAR2,p_gl_code VARCHAR2)
RETURN varchar2
IS
l_check_end_cnt        NUMBER;
l_check_ass_cnt        NUMBER;
l_refund_amt        NUMBER;
l_refund_no         GN_TH_INVOICE.REF_REFUND_NO%type;
l_str                varchar2 (50);
l_dbn_crn_flag       varchar2 (1);
BEGIN

select VS_CFS_END_ADJUST_DBN_CRN_FUNC(p_endorsement_no) into l_dbn_crn_flag from dual;

if l_dbn_crn_flag not in ('D','C') then

   select COUNT(*) into l_check_end_cnt
   from GN_TH_INVOICE
   where REF_ENDORSEMENT_NO = p_endorsement_no
   and GL_CODE = p_gl_code;

   if l_check_end_cnt = 0 then
        select COUNT(*) into l_check_ass_cnt
        from GN_TH_INVOICE
        where REF_CFS_NO = p_endorsement_no
        and GL_CODE = p_gl_code;

        if l_check_ass_cnt = 0 then
           RAISE_APPLICATION_ERROR(-20001,'Wrong Endorsement Number....');
        else
          l_refund_amt:= 0;
        end if;
   else
        select sum(nvl(REF_REFUND_TOT_AMT,0)) into l_refund_amt
       from GN_TH_INVOICE
       where REF_ENDORSEMENT_NO = p_endorsement_no
       and GL_CODE = p_gl_code;
   end if;

    if l_refund_amt >= 51 then
       select GN_REFUND_NO_GEN_FN('R',sysdate) into l_refund_no from dual;
       l_str :=  l_refund_no||','||to_char(l_refund_amt);
    elsif l_refund_amt > 0 and l_refund_amt < 51 then
       l_str :=  'X'||','||to_char(l_refund_amt);
    elsif l_refund_amt = 0 then
        l_str := 'N,0';
    end if;
    
    
elsif l_dbn_crn_flag in ('C') then
    select GN_REFUND_NO_GEN_FN('R',sysdate) into l_refund_no from dual;
    select VS_CFS_END_ADJUST_AMT_FUNC(p_endorsement_no) into l_refund_amt from dual;
    
    if l_refund_amt >= 51 then
        l_str :=  l_refund_no||','||to_char(l_refund_amt);
    elsif l_refund_amt > 0 and l_refund_amt < 51 then
       l_str :=  'X'||','||to_char(l_refund_amt);
    elsif l_refund_amt = 0 then
        l_str := 'N,0';
    end if;   
    
elsif l_dbn_crn_flag in ('D') then
    l_str := 'N,0';
end if;
    RETURN (l_str);
END; 
/

