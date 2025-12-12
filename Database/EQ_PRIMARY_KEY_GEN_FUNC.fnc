CREATE OR REPLACE FUNCTION "EQ_PRIMARY_KEY_GEN_FUNC" 
(
a_function_type in varchar2,
a_prefix        in varchar2
) RETURN varchar2 IS
l_primary_no                 VARCHAR2(20);
BEGIN
    BEGIN

    /*
        Use Prefix name in the following manner
        -----------------------------------------
        Table Name                                        Prefix Name
        =====================================================
        'EQ_TH_DEMAND_NOTE'                           'DNN'
        'EQ_TH_RENT_ORDER'                           'RON'
        'EQ_T_RENT_APPL'                           'ERA'
        'EQ_T_RENT_CLOSE_APPL'                       'RCA'

    */
               IF a_function_type = 'EQ_TH_RENT_ORDER' THEN

                        SELECT a_prefix||'/'||TO_CHAR(SYSDATE,'RRRR')||'/'||TO_CHAR(SYSDATE,'MM')||'/'||LPAD((NVL(MAX(TO_NUMBER(SUBSTR(EQUIP_RENT_ORDER_NO,13))),0) + 1),5,0) INTO l_primary_no
                        FROM EQ_TH_RENT_ORDER
                        WHERE SUBSTR(EQUIP_RENT_ORDER_NO,5,4)=TO_CHAR(SYSDATE,'RRRR')
                        AND    SUBSTR(EQUIP_RENT_ORDER_NO,10,2)=TO_CHAR(SYSDATE,'MM');
                ELSIF a_function_type = 'EQ_TH_DEMAND_NOTE' THEN
                        SELECT a_prefix||'/'||TO_CHAR(SYSDATE,'RRRR')||'/'||TO_CHAR(SYSDATE,'MM')||'/'||LPAD((NVL(MAX(TO_NUMBER(SUBSTR(DEMAND_NOTE_ID, 13))),0) + 1),5,0)
                        INTO l_primary_no
                        FROM EQ_TH_DEMAND_NOTE
                        WHERE SUBSTR(DEMAND_NOTE_ID,  5,4) = TO_CHAR(SYSDATE,'RRRR')
                        AND    SUBSTR(DEMAND_NOTE_ID,  10,2) = TO_CHAR(SYSDATE,'MM');


                ELSIF a_function_type = 'EQ_T_RENT_APPL' THEN
                        SELECT a_prefix||'/'||TO_CHAR(SYSDATE,'RRRR')||'/'||TO_CHAR(SYSDATE,'MM')||'/'||LPAD((NVL(MAX(TO_NUMBER(SUBSTR(EQUIP_RENT_APPL_ID,13))),0) + 1),5,0)
                        INTO l_primary_no
                        FROM EQ_T_RENT_APPL
                        WHERE SUBSTR(EQUIP_RENT_APPL_ID,   5,4) = TO_CHAR(SYSDATE,'RRRR')
                        AND    SUBSTR(EQUIP_RENT_APPL_ID,   10,2) = TO_CHAR(SYSDATE,'MM');
                ELSIF a_function_type = 'EQ_T_RENT_CLOSE_APPL' THEN
                        SELECT a_prefix||'/'||TO_CHAR(SYSDATE,'RRRR')||'/'||TO_CHAR(SYSDATE,'MM')||'/'||LPAD((NVL(MAX(TO_NUMBER(SUBSTR(RENT_CLOSE_APPL_ID, 13))),0) + 1),5,0)
                        INTO l_primary_no
                        FROM EQ_T_RENT_CLOSE_APPL
                        WHERE SUBSTR(RENT_CLOSE_APPL_ID,    5,4) = TO_CHAR(SYSDATE,'RRRR')
                        AND    SUBSTR(RENT_CLOSE_APPL_ID,    10,2) = TO_CHAR(SYSDATE,'MM');

                END IF;
    END;
      RETURN (l_primary_no);
END     ; 
/

