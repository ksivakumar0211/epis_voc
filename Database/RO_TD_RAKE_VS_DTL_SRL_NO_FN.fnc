CREATE OR REPLACE FUNCTION EPISVOC.RO_TD_RAKE_VS_DTL_SRL_NO_FN(
    A_Rake_No    VARCHAR2
) RETURN NUMBER IS
        l_Srl_No    NUMBER;
BEGIN
    select nvl(max(SRL_NO),0) + 1 
    into l_Srl_No
    from RO_TD_RAKE_VESSEL_DETAIL
    where RAKE_NO = A_Rake_No;
    RETURN(l_Srl_No);
END RO_TD_RAKE_VS_DTL_SRL_NO_FN; 
/

