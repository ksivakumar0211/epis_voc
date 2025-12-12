CREATE OR REPLACE FUNCTION EPISVOC.CHLP_TRAN_NO_GEN_FN
	(
	p_tab_name	  					 IN VARCHAR2,
	p_col_name						 IN VARCHAR2,
	p_vessel_no  	  				 IN VARCHAR2,
	p_stevedore_shore_flag			 IN VARCHAR2,
	p_postfix	      				 IN VARCHAR2
	)
	RETURN VARCHAR2 IS
     l_val 	   		  	 	   VARCHAR2 (20);
	 l_srl_no 				   VARCHAR2 (2);

BEGIN

    /* In case of Assessment
	   	  Use p_postfix = CHDA
		      p_tab_name = CHLP_TH_ADV_LEVY_CHG
			  p_col_name = TRAN_NO

	   In case of Endorsement
	   	  Use p_postfix  = CHDE
		      p_tab_name = CHLP_TH_ACTUAL_LEVY
			  p_col_name = TRAN_NO
	*/

		BEGIN
			EXECUTE IMMEDIATE  'SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR('||p_col_name||',   14,'||2||'))),0) + 1),'||2||',0)'
			||' FROM '|| p_tab_name
			||' where SUBSTR('||p_col_name||', 1,12) = '||''''||p_vessel_no||'/'||p_stevedore_shore_flag||''''
			INTO l_srl_no;
		EXCEPTION
		 WHEN NO_DATA_FOUND THEN
		     l_srl_no := '01';
		 WHEN OTHERS THEN
		     RAISE_APPLICATION_ERROR(-20001,'Wrong last Parameters....');
		END;
		    l_val := p_vessel_no||'/'||p_stevedore_shore_flag||'/'||l_srl_no||'/'||p_postfix;
		RETURN (l_val);
END CHLP_TRAN_NO_GEN_FN;
/

