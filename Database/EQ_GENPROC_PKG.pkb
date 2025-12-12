CREATE OR REPLACE PACKAGE BODY "EQ_GENPROC_PKG" IS
 FUNCTION GENERATE_SRL_NO_FN
 (
 a_Resource_Indent_Id VARCHAR2
 ) RETURN NUMBER IS

 l_Srl_No NUMBER;
 BEGIN
 select nvl(max(EQUIP_SRL_NO),0) + 1 into l_Srl_No
 from EQ_TD_RES_INDENT_EQUIP
 where RESOURCE_INDENT_ID = a_Resource_Indent_Id;

 RETURN(l_Srl_No);

 END GENERATE_SRL_NO_FN;

 FUNCTION GENERATE_SPEC_SRL_NO_FN
 (
 a_Resource_Indent_Id VARCHAR2,
 a_Equip_Srl_No NUMBER
 ) RETURN NUMBER IS

 l_Specific_Srl_No NUMBER;
 BEGIN
 select nvl(max(SPECIFIC_EQUIP_SRL_NO),0) + 1 into l_Specific_Srl_No
 from EQ_DOFD_RES_ALLO_EQUIP
 where RESOURCE_INDENT_ID = a_Resource_Indent_Id
 and EQUIP_SRL_NO = a_Equip_Srl_No ;

 RETURN(l_Specific_Srl_No);

 END GENERATE_SPEC_SRL_NO_FN;

 FUNCTION GENERATE_LOGSHEET_SRL_NO_FN
 (
 a_Log_Sheet_No VARCHAR2
 ) RETURN NUMBER IS

 l_Log_Srl_No NUMBER;
 BEGIN
 select nvl(max(EQUIP_LOG_SRLNO),0) + 1 into l_Log_Srl_No
 from EQ_TD_LOGSHEET_EQUIP_TR
 where LOG_SHEET_NO = a_Log_Sheet_No;

 RETURN(l_Log_Srl_No);

 END GENERATE_LOGSHEET_SRL_NO_FN;

 FUNCTION GENERATE_IN_OUT_ACT_SRL_NO_FN
 (
 a_Priv_Equip_In_Out_Id VARCHAR2
 ) RETURN NUMBER IS

 l_Usage_Srl_No NUMBER;
 BEGIN
 select nvl(max(USAGE_SRL_NO),0) into l_Usage_Srl_No
 from EQ_TD_EQUIP_IN_OUT_ACTIVITY
 where PRIV_EQUIP_IN_OUT_ID = a_Priv_Equip_In_Out_Id;

 RETURN(l_Usage_Srl_No);

 END GENERATE_IN_OUT_ACT_SRL_NO_FN;

 FUNCTION GENERATE_EQ_TD_RENT_ORDER_FN
 (
 a_Equip_Rent_Order_No VARCHAR2
 ) RETURN NUMBER IS

 l_Rent_Order_Srl_No NUMBER;
 BEGIN
 select nvl(max(RENT_ORDER_SRL_NO),0) into l_Rent_Order_Srl_No
 from EQ_TD_RENT_ORDER
 where EQUIP_RENT_ORDER_NO = a_Equip_Rent_Order_No;

 RETURN(l_Rent_Order_Srl_No);

 END GENERATE_EQ_TD_RENT_ORDER_FN;

 /*Subjahit Eta Kaje Lagas*/

 FUNCTION GEN_EQ_TD_EQUIP_HIRE_ASS_FN
 (
 a_Eq_Hire_Assm_Id VARCHAR2
 ) RETURN NUMBER IS
 l_Hire_Assm_Srl_No NUMBER;
 BEGIN
 select nvl(max(HIRE_ASSM_SRL_NO),0) into l_Hire_Assm_Srl_No
 from EQ_TD_EQUIP_HIRE_ASS
 where EQ_HIRE_ASSM_ID = a_Eq_Hire_Assm_Id;

 RETURN(l_Hire_Assm_Srl_No);

 END GEN_EQ_TD_EQUIP_HIRE_ASS_FN;



/* Requisition for Equipment */

FUNCTION GEN_EQ_TH_REQ_IND_FN
 (
 p_gen_date in date default sysdate,
 p_prefix in varchar2
 )
 RETURN VARCHAR2 IS
 l_Resource_Indent_id EQ_TH_RESOURCE_INDENT.RESOURCE_INDENT_ID%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (4);

 BEGIN
 l_Resource_Indent_id := 'XXX';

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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(RESOURCE_INDENT_ID, 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM EQ_TH_RESOURCE_INDENT
 where SUBSTR(RESOURCE_INDENT_ID, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_Resource_Indent_id := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Resource_Indent_id);


 END GEN_EQ_TH_REQ_IND_FN;


/* Requisition for Pvt. Equipment */


FUNCTION GEN_EQ_TH_REQ_PVT_FN
 (
 p_gen_date in date default sysdate,
 p_prefix in varchar2
 )
 RETURN VARCHAR2 IS
 l_Appl_Id EQ_T_PRIV_EQUIP_OPR_APPLI.APPL_ID%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (4);

 BEGIN
 l_Appl_Id := 'XXX';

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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(APPL_ID, 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM EQ_T_PRIV_EQUIP_OPR_APPLI
 where SUBSTR(APPL_ID, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_Appl_Id := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Appl_Id);


 END GEN_EQ_TH_REQ_PVT_FN;



/* Pvt. Equipment License Assessment */

FUNCTION GEN_PRIV_EQUIP_LIC_ASS_FN
 (
 p_gen_date in date default sysdate,
 p_prefix in varchar2
 )
 RETURN VARCHAR2 IS
 l_Priv_Eq_Lic_Ass EQ_T_PRIV_EQUIP_LIC_ASS.PRIV_EQ_LICE_ASSM_ID%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (4);

 BEGIN
 l_Priv_Eq_Lic_Ass := 'XXX';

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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(PRIV_EQ_LICE_ASSM_ID,7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM EQ_T_PRIV_EQUIP_LIC_ASS
 where SUBSTR(PRIV_EQ_LICE_ASSM_ID,1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_Priv_Eq_Lic_Ass := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Priv_Eq_Lic_Ass);


 END GEN_PRIV_EQUIP_LIC_ASS_FN;

/* Pvt. Equipment License */



FUNCTION GEN_PRIV_EQUIP_LICENSE_FN
 (
 p_gen_date in date default sysdate,
 p_prefix in varchar2
 )
 RETURN VARCHAR2 IS
 l_License_Id EQ_T_PRIV_EQUIP_LICENSE.LICENSE_ID%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (4);

 BEGIN
 l_License_Id := 'XXX';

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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(LICENSE_ID, 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM EQ_T_PRIV_EQUIP_LICENSE
 where SUBSTR(LICENSE_ID, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_License_Id := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_License_Id);


 END GEN_PRIV_EQUIP_LICENSE_FN;



/* Assessment No Generation */

FUNCTION GEN_EQ_TH_ASSESSMENT_NO_FN
 (
 p_gen_date in date default sysdate,
 p_prefix in varchar2
 )
 RETURN VARCHAR2 IS
 l_Assessment_No EQ_TH_EQUIP_HIRE_ASS.EQ_HIRE_ASSM_ID%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (4);

 BEGIN
 l_Assessment_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(EQ_HIRE_ASSM_ID, 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM EQ_TH_EQUIP_HIRE_ASS
 where SUBSTR(EQ_HIRE_ASSM_ID, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_Assessment_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Assessment_No);


 END GEN_EQ_TH_ASSESSMENT_NO_FN;

/* CFS No Generation */

FUNCTION GEN_EQ_TH_CFS_NO_FN
 (
 p_prefix in varchar2,
 p_gen_date in date default sysdate
 )
 RETURN VARCHAR2 IS
 l_Cfs_No EQ_TH_EQUIP_HIRE_ASS.CFS_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (4);

 BEGIN
 l_Cfs_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(CFS_NO , 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM EQ_TD_EQUIP_HIRE_ASS
 where SUBSTR(CFS_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_Cfs_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Cfs_No);


 END GEN_EQ_TH_CFS_NO_FN;

/* Endorsement No Generation */

 FUNCTION GEN_EQ_TH_ENDORSE_NO_FN
 (
 p_gen_date in date default sysdate,
 p_prefix in varchar2
 )
 RETURN VARCHAR2 IS
 l_Endorse_No EQ_TH_ENDORSE_HIRE.ENDORSE_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (4);

 BEGIN
 l_Endorse_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(ENDORSE_NO, 7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM EQ_TH_ENDORSE_HIRE
 where SUBSTR(ENDORSE_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_Endorse_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Endorse_No);


 END GEN_EQ_TH_ENDORSE_NO_FN;

/* Refund No Generation */

 FUNCTION GEN_EQ_TH_REFUND_NO_FN
 (
 p_gen_date in date default sysdate,
 p_prefix in varchar2
 )
 RETURN VARCHAR2 IS
 l_Refund_No EQ_TH_REFUND.REFUND_NO%TYPE;
 l_month varchar2 (2);
 l_year varchar2 (2);
 l_ret_year varchar2 (5);
 l_srl_no varchar2 (4);

 BEGIN
 l_Refund_No := 'XXX';
/* p_prefix = 'INV' */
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
 SELECT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(REFUND_NO,7,4))),0) + 1),4,0)
 INTO l_srl_no
 FROM EQ_TH_REFUND
 where SUBSTR(REFUND_NO, 1,5) = l_ret_year;
 exception
 when no_data_found then
 l_srl_no := '0001';
 end;

 l_Refund_No := l_ret_year||'/'||l_srl_no||'/'||p_prefix;

 return (l_Refund_No);


 END GEN_EQ_TH_REFUND_NO_FN;
 
 
 FUNCTION GENERATE_USAGE_SRL_NO_FN
 (
 a_Hire_ASSM_Id VARCHAR2,
 a_Hire_ASSM_Srl_No NUMBER
 ) RETURN NUMBER IS

 l_Usage_Srl_No NUMBER;
 BEGIN
 select nvl(max(USAGE_SRL_NO),0) + 1 into l_Usage_Srl_No
 from EQ_T_EQUIP_USAGE
 where EQ_HIRE_ASSM_ID = a_Hire_ASSM_Id
 and HIRE_ASSM_SRL_NO = a_Hire_ASSM_Srl_No ;

 RETURN(l_Usage_Srl_No);

 END GENERATE_USAGE_SRL_NO_FN;


END EPISVOC.EQ_GENPROC_PKG; 
/

