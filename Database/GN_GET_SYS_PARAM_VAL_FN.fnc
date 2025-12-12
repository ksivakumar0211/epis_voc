CREATE OR REPLACE function EPISVOC.GN_GET_SYS_PARAM_VAL_FN
(p_pkey     varchar2,
p_tran_date date)
return number
is
l_value number;
begin
    BEGIN
         SELECT pval INTO l_value
         FROM GN_M_ADJUST_PARAMS
         WHERE pkey = p_pkey
         AND TRUNC(TO_DATE(NVL(p_tran_date,SYSDATE),'dd/mm/rrrr')) 
         BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR'));
     EXCEPTION
     WHEN NO_DATA_FOUND THEN
        l_value := 0;
    END;
    
    return(l_value);
end GN_GET_SYS_PARAM_VAL_FN; 
/

