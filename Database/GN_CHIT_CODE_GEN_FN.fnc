CREATE OR REPLACE FUNCTION "GN_CHIT_CODE_GEN_FN" 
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
 l_ret_year varchar2 (2);
 l_srl_no varchar2 (6);
 BEGIN
 begin
 select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
 into l_month, l_year
 from dual;
 exception
 when no_data_found then
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 end;
 
 l_ret_year := l_year;
 
 begin
 
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(CHIT_NO,4,6))),0) + 1),6,0)
 INTO l_srl_no
 FROM CT_T_CONTAINER_IN_PORT_AREA 
 where SUBSTR(CHIT_NO,1,2) = l_ret_year; 
 
 /* EXECUTE IMMEDIATE 'SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('||p_col_name||', 6,'||p_srl_no_length||'))),0) + 1),'||p_srl_no_length||',0)'
 ||' FROM '|| p_tab_name
 ||' where SUBSTR('||p_col_name||', 1,2) = '||''''||l_ret_year||''''
 INTO l_srl_no; */
 
 exception
 when no_data_found then
 if p_srl_no_length = 6 then
 l_srl_no := '000001';
 elsif p_srl_no_length = 5 then
 l_srl_no := '00001';
 elsif p_srl_no_length = 4 then
 l_srl_no := '0001';
 else
 RAISE_APPLICATION_ERROR(-20001,'Wrong last Parameters....');
 end if;
 end;
 l_val := l_ret_year||'/'||l_srl_no||'/'||p_postfix;

 return (l_val);
END EPISVOC.GN_CHIT_CODE_GEN_FN; 
/

