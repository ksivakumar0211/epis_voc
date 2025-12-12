CREATE OR REPLACE FUNCTION "CT_END_CFS_NO_FN" 
	(
	p_prefix	 in varchar2,
	p_gen_date		 in date default sysdate
	)
	RETURN VARCHAR2 IS
 l_Cfs_No 	 	 	 	 CT_TD_ENDORSEMENT.CFS_NO%TYPE;
	 l_month				 varchar2 (2);
	 l_year					 varchar2 (2);
	 l_ret_year				 varchar2 (5);
	 l_srl_no 				 varchar2 (6);

	BEGIN
	 l_Cfs_No := 'XXX';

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
			SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(CFS_NO , 7,6))),0) + 1),6,0)
			INTO l_srl_no
			FROM CT_TD_ENDORSEMENT
			where SUBSTR(CFS_NO, 1,5) = l_ret_year;
		exception
		 when no_data_found then
		 l_srl_no := '000001';
 end;

		 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

			return (l_Cfs_No);


	END EPISVOC.CT_END_CFS_NO_FN;
/

