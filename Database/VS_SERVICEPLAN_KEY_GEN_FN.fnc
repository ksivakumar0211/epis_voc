CREATE OR REPLACE FUNCTION "VS_SERVICEPLAN_KEY_GEN_FN" 
(
p_gen_date in date default sysdate,
p_prefix in varchar2,
P_TABLE_NM VARCHAR2,
P_COLUMN_NM VARCHAR2 ) RETURN varchar2 IS
l_transaction_no VARCHAR2(20);
l_month varchar2 (2);
l_year varchar2 (2);
l_ret_year varchar2 (5);
l_srl_no varchar2 (7);
L_SQL LONG;
BEGIN
 /* PREFIX -- > TRN */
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

EXECUTE IMMEDIATE 'SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('||P_COLUMN_NM
 ||',7,4))),0) + 1),4,0)
 FROM '||P_TABLE_NM
 ||' where SUBSTR('||P_COLUMN_NM||',1,5) = '||''''||l_ret_year||''''||' AND '||P_COLUMN_NM||' LIKE '||''''||'%'||p_prefix||'''' INTO l_srl_no;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_transaction_no := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 RETURN (l_transaction_no);
 
END EPISVOC.vs_serviceplan_key_gen_fn ; 
/

