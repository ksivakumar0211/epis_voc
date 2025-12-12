CREATE OR REPLACE FUNCTION "GN_TRAN_PRIMARY_KEY_GEN_FN" 
 (p_postfix in varchar2,
 p_tab_name in varchar2,
 p_col_name in varchar2,
 p_srl_no_length in number,
 p_gen_date in date default sysdate
 )
 RETURN VARCHAR2 IS
 l_val varchar2 (20);
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (20);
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
 EXECUTE IMMEDIATE 'SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('||p_col_name||', 7,'||p_srl_no_length||'))),0) + 1),'||p_srl_no_length||',0)'
 ||' FROM '|| p_tab_name
 ||' where SUBSTR('||p_col_name||', 1,5) = '||''''||l_ret_year||''''
 ||' and SUBSTR('||p_col_name||', -3) = '||''''||p_postfix||''''
 INTO l_srl_no;
 exception
 when no_data_found then
 if p_srl_no_length = 5 then
 l_srl_no := '00001';
 elsif p_srl_no_length = 4 then
 l_srl_no := '0001';
 elsif p_srl_no_length = 6 then
 l_srl_no := '000001';
 else
 RAISE_APPLICATION_ERROR(-20001,'Wrong last Parameters....');
 end if;
 end;

 l_val := l_ret_year||'/'||l_srl_no||'/'||p_postfix;

 return (l_val);
END EPISVOC.GN_TRAN_PRIMARY_KEY_GEN_FN; 
/

