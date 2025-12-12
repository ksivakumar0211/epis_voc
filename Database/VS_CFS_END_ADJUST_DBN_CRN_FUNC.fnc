CREATE OR REPLACE FUNCTION EPISVOC.VS_CFS_END_ADJUST_DBN_CRN_FUNC
(
p_endorsement_no          in varchar2
) RETURN VARCHAR2 IS
l_dbn_crn_flag      varchar2(1);
l_cnt               number;
BEGIN

    select count(*) into l_cnt 
    from VS_T_ADJUSTMENT_CFS_END
    where END_NO = p_endorsement_no;
    
    if l_cnt > 0 then
        select DBN_CRN_FLAG
        into l_dbn_crn_flag
        from VS_T_ADJUSTMENT_CFS_END
        where END_NO = p_endorsement_no;         
    else
        l_dbn_crn_flag := 'X';
    end if;
    RETURN (l_dbn_crn_flag);
END; 
/

