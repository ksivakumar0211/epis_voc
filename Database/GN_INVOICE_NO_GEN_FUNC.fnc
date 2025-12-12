CREATE OR REPLACE FUNCTION "GN_INVOICE_NO_GEN_FUNC" 
(
p_gen_date          in date default sysdate,
p_prefix          in varchar2
) RETURN varchar2 IS
l_transaction_no             GN_TH_INVOICE.TRANSACTION_NO%type;
l_month                       varchar2 (2);
l_year                       varchar2 (2);
l_ret_year                   varchar2 (5);
l_srl_no                    varchar2 (7);
BEGIN
    /*  PREFIX  -- > TRN  */
       begin
          select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
         into l_month, l_year
         from dual;
         exception
         when no_data_found then
           RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
        end;

         if l_month in ('01','02','03') then
            l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
         else
            l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
         end if;
        begin
            SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(transaction_no,7,7))),0) + 1),7,0)
            INTO l_srl_no
            FROM GN_TH_INVOICE
            where SUBSTR(transaction_no,1,5) = l_ret_year;
        exception
         when no_data_found then
           l_srl_no := '0000001';
        end;

            l_transaction_no := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

      RETURN (l_transaction_no);
END     ; 
/

