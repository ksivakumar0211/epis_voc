CREATE OR REPLACE PACKAGE "EQ_GENPROC_PKG" IS
FUNCTION GENERATE_SRL_NO_FN
(
a_Resource_Indent_Id VARCHAR2
) RETURN NUMBER;
FUNCTION GENERATE_SPEC_SRL_NO_FN
(
a_Resource_Indent_Id VARCHAR2,
a_Equip_Srl_No NUMBER
) RETURN NUMBER;
FUNCTION GENERATE_LOGSHEET_SRL_NO_FN
(
a_Log_Sheet_No VARCHAR2
) RETURN NUMBER;

FUNCTION GENERATE_IN_OUT_ACT_SRL_NO_FN
(
a_Priv_Equip_In_Out_Id VARCHAR2
) RETURN NUMBER;

FUNCTION GENERATE_EQ_TD_RENT_ORDER_FN
(
a_Equip_Rent_Order_No VARCHAR2
) RETURN NUMBER;


FUNCTION GEN_EQ_TD_EQUIP_HIRE_ASS_FN
(
a_Eq_Hire_Assm_Id VARCHAR2
) RETURN NUMBER;

/* Requisition for Equipment */

FUNCTION GEN_EQ_TH_REQ_IND_FN
(
p_gen_date in date default sysdate,
p_prefix in varchar2
)
RETURN VARCHAR2;

/* Requisition for Pvt. Equipment */

FUNCTION GEN_EQ_TH_REQ_PVT_FN
(
p_gen_date in date default sysdate,
p_prefix in varchar2
)
RETURN VARCHAR2;

/* Pvt. Equipment License Assessment */

FUNCTION GEN_PRIV_EQUIP_LIC_ASS_FN
(
p_gen_date in date default sysdate,
p_prefix in varchar2
)
RETURN VARCHAR2;



/* Pvt. Equipment License */

FUNCTION GEN_PRIV_EQUIP_LICENSE_FN
(
p_gen_date in date default sysdate,
p_prefix in varchar2
)
RETURN VARCHAR2;

/* Assessment No Generation */

FUNCTION GEN_EQ_TH_ASSESSMENT_NO_FN
(
p_gen_date in date default sysdate,
p_prefix in varchar2
)
RETURN VARCHAR2;

/* CFS No Generation */

FUNCTION GEN_EQ_TH_CFS_NO_FN
 (
 p_prefix in varchar2,
 p_gen_date in date default sysdate
 )
 RETURN VARCHAR2;

/* Endorsement No Generation */

FUNCTION GEN_EQ_TH_ENDORSE_NO_FN
(
p_gen_date in date default sysdate,
p_prefix in varchar2
)
RETURN VARCHAR2;

/* Refund No Generation */

FUNCTION GEN_EQ_TH_REFUND_NO_FN
(
p_gen_date in date default sysdate,
p_prefix in varchar2)
RETURN VARCHAR2;


FUNCTION GENERATE_USAGE_SRL_NO_FN
(
a_Hire_ASSM_Id VARCHAR2,
a_Hire_ASSM_Srl_No NUMBER
) RETURN NUMBER;



end EPISVOC.EQ_GENPROC_PKG; 
/

