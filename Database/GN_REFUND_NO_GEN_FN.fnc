CREATE OR REPLACE FUNCTION "GN_REFUND_NO_GEN_FN"
 (p_prefix IN VARCHAR2,
 p_gen_date IN DATE DEFAULT SYSDATE
 )
 RETURN VARCHAR2 IS
 l_val VARCHAR2 (20);
 l_month VARCHAR2 (2);
 l_year VARCHAR2 (4);
 l_ret_year VARCHAR2 (4);
 l_srl_no VARCHAR2 (5);
 BEGIN
 BEGIN
 SELECT TO_CHAR(TO_DATE(p_gen_date,'DD/MM/RRRR'),'MM'),TO_CHAR(TO_DATE(p_gen_date,'DD/MM/RRRR'),'RRRR')
 INTO l_month, l_year
 FROM dual;
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
 END;
 IF l_month IN ('01','02','03') THEN
 l_ret_year := l_year - 1;
 ELSE
 l_ret_year := l_year;
 END IF;

 BEGIN
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REF_REFUND_NO, 6,5))),0) + 1),5,0)
 INTO l_srl_no
 FROM GN_TH_INVOICE
 WHERE REF_REFUND_NO is not null
 and SUBSTR(REF_REFUND_NO, 2,4) = l_ret_year;
 EXCEPTION
 WHEN NO_DATA_FOUND THEN
 l_srl_no := '00001';
 END;

 l_val := p_prefix||l_ret_year||l_srl_no;

 RETURN (l_val);
END EPISVOC.Gn_Refund_No_Gen_Fn; 
/

