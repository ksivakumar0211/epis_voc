CREATE OR REPLACE FUNCTION "GEN_EQ_BILL_NO_FN" 
	(
	p_gen_date		 in date default sysdate,
	p_prefix	 in varchar2
	)
	RETURN VARCHAR2 IS
 l_Bil_no 		 	 	 GN_TH_INVOICE.BILL_NO%TYPE;
	 l_month				 varchar2 (2);
	 l_year					 varchar2 (2);
	 l_ret_year				 varchar2 (5);
	 l_srl_no 				 varchar2 (7);

	BEGIN
	 l_Bil_no := 'XXX';
		/* p_prefix	= 'BIL' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(bill_no,7,7))),0) + 1),7,0)
 INTO l_srl_no
 FROM GN_TH_INVOICE
 where SUBSTR(bill_no,1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0000001';
 end;

		 l_Bil_no := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

			return (l_Bil_no);


END EPISVOC.GEN_EQ_BILL_NO_FN;
/

