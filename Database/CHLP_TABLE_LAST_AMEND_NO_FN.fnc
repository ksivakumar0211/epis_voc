CREATE OR REPLACE FUNCTION "CHLP_TABLE_LAST_AMEND_NO_FN" (
 p_tab_name VARCHAR2,
 p_col_name VARCHAR2,
 p_col_value VARCHAR2,
 p_r_col_name VARCHAR2
)
 RETURN NUMBER
IS
 l_max_number NUMBER;
 
BEGIN
EXECUTE IMMEDIATE 'SELECT MAX('
 || p_r_col_name
 || ') FROM '
 || p_tab_name
 || ' WHERE '
 || p_col_name
 || '='
 || ''''
 || p_col_value
 || ''''
 INTO l_max_number;
 
 RETURN l_max_number;
END EPISVOC.chlp_table_last_amend_no_fn; 
/

