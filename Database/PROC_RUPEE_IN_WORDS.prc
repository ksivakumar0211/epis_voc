CREATE OR REPLACE PROCEDURE           "PROC_RUPEE_IN_WORDS" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_amt   in             number)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
 OPEN P_RECORDSET FOR  select ruppee_to_word(p_amt) from dual ;
 end;
/

