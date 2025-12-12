CREATE OR REPLACE FUNCTION "GN_EDI_MESSAGE_ID_GEN_FUNC" 
(
p_tran_type          in varchar2,
p_bank_cd          in varchar2,
p_gen_date          in date default sysdate

) RETURN varchar2 IS
l_message_id                 GN_T_EDI_MSG.MESSAGE_ID%type;
l_year                       varchar2 (4);
l_year_last_digit           varchar2 (1);
l_srl_no                    varchar2 (4);
BEGIN

  /* Sample message ID         TPT-CRN-UTI-2011-2015-UTI-1-2015


    /* p_tran_type    = 'CRN'  -- for Credit Note
       p_tran_type    = 'DBN'  -- for Debit Note
    */
    /* p_bank_cd    = 'SBI'  -- for State Bank of India
    */
       begin
          select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RRRR')
         into l_year
         from dual;
         exception
         when no_data_found then
           RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
        end;

       begin
          select substr(l_year,4,1)
         into l_year_last_digit
         from dual;
         exception
         when no_data_found then
           RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
        end;


        begin
            SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(MESSAGE_ID, 14,4))),0) + 1),4,0)
            INTO l_srl_no
            FROM GN_T_EDI_MSG
            where SUBSTR(MESSAGE_ID,4,3) = p_tran_type
            AND SUBSTR(MESSAGE_ID,7,3) = p_bank_cd
            AND SUBSTR(MESSAGE_ID,10,4) = l_year;
        exception
         when no_data_found then
           l_srl_no := '0001';
        end;



            l_message_id := 'TPT'||p_tran_type||p_bank_cd||l_year||l_srl_no||p_bank_cd||l_year_last_digit||l_srl_no;

      RETURN (l_message_id);
END     ; 
/

