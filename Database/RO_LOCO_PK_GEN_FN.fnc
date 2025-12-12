CREATE OR REPLACE FUNCTION EPISVOC.RO_LOCO_PK_GEN_FN
    (p_postfix          in varchar2,
     p_gen_date          in date default sysdate
    )
    RETURN VARCHAR2 IS
     l_val        varchar2 (20);
     l_month                   varchar2 (2);
     l_year                       varchar2 (2);
     l_ret_year                   varchar2 (5);
     l_srl_no                    varchar2 (20);
    BEGIN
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
            SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(LOCO_IND_NO,   7,5))),0) + 1),5,0) INTO l_srl_no
            FROM RO_T_LOCO_REQUISITION
            where SUBSTR(LOCO_IND_NO, 1,5) = l_ret_year
            and SUBSTR(LOCO_IND_NO, -4) = p_postfix;
        
        exception
         when no_data_found then
         
                 l_srl_no := '00001';

        end;

            l_val := l_ret_year||'/'||l_srl_no||'/'||p_postfix;

            return (l_val);
END RO_LOCO_PK_GEN_FN; 
/

