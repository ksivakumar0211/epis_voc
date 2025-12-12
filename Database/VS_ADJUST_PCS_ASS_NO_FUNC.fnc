CREATE OR REPLACE FUNCTION EPISVOC.VS_ADJUST_PCS_ASS_NO_FUNC
(
p_endorsement_no          in varchar2
) RETURN varchar2 IS
l_dbn_crn_flag               varchar2 (1);
l_ref_assessment_no          GN_TH_INVOICE.REF_ASSESSMENT_NO%type;
BEGIN
select VS_CFS_END_ADJUST_DBN_CRN_FUNC(p_endorsement_no) into l_dbn_crn_flag from dual;
IF l_dbn_crn_flag = 'D' THEN
  SELECT DISTINCT REF_ASSESSMENT_NO INTO l_ref_assessment_no
  FROM GN_TH_INVOICE 
  WHERE REF_CFS_NO IN 
  ( SELECT CFS_NO FROM GN_END_ADDITIONAL_CFS_HIST WHERE ENDORSEMENT_NO = p_endorsement_no);
ELSE
  l_ref_assessment_no := NULL;
END IF;
    RETURN (l_ref_assessment_no);
END; 
/

