CREATE OR REPLACE FUNCTION EPISVOC.VS_ADDI_PAY_PCS_ASS_NO_FUNC
(
p_endorsement_no                in varchar2
) RETURN varchar2 IS
l_available                     varchar2 (1);
l_ref_assessment_no             GN_TH_INVOICE.REF_ASSESSMENT_NO%type;
BEGIN
select GN_ADDI_CFS_AVAILABLE_FUNC(p_endorsement_no) into l_available from dual;

    IF l_available = 'Y' THEN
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

