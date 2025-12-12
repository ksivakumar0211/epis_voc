CREATE OR REPLACE FUNCTION EPISVOC.GN_ADDI_CFS_AVAILABLE_FUNC
(
p_endorsement_no          in varchar2
) RETURN VARCHAR2 IS
l_val               varchar2(1);
l_cnt               number;
BEGIN

    select count(*) into l_cnt 
    from GN_END_ADDITIONAL_CFS_HIST
    where ENDORSEMENT_NO = p_endorsement_no;
    
    if l_cnt > 0 then
        l_val := 'Y' ;    
    else
        l_val := 'N' ;
    end if;
    RETURN (l_val);
END; 
/

