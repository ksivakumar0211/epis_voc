CREATE OR REPLACE FUNCTION EPISVOC.VS_ADDI_PAY_PCS_AMT_FUNC
(
p_endorsement_no                in varchar2
) RETURN varchar2 IS
l_available                     varchar2 (1);
l_ref_assessment_tot_amt        number(14,2);
BEGIN
select GN_ADDI_CFS_AVAILABLE_FUNC(p_endorsement_no) into l_available from dual;

    IF l_available = 'Y' THEN
      SELECT SUM(NVL(REF_ASSESS_TOT_AMT,0)) INTO l_ref_assessment_tot_amt
      FROM GN_TH_INVOICE 
      WHERE REF_CFS_NO IN 
      ( SELECT CFS_NO FROM GN_END_ADDITIONAL_CFS_HIST WHERE ENDORSEMENT_NO = p_endorsement_no);
    ELSE
      l_ref_assessment_tot_amt := 0;
    END IF;
    RETURN (l_ref_assessment_tot_amt);
END; 
/

