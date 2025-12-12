CREATE OR REPLACE PROCEDURE EPISVOC.TC_SA_USER_CREATION_TEST_PROC AS
CURSOR C1 IS SELECT a.EMP_ROLL,b.EMPLOYEE_NAME
FROM TC_SA_USR_ROLE_TEST a, CHLP_M_EMPLOYEE b
where a.EMP_ROLL = b.EMPLOYEE_ROLL;
L_USER_ID    VARCHAR2 (20);
BEGIN
   for i in C1 
   loop
      select 'U/'||lpad((max(to_number(substr(user_id,3))) + 1),5,'0') INTO L_USER_ID from TC_GN_M_USER;
        insert into TC_GN_M_USER
        (USER_ID,
        LOGIN_ID,LOGIN_PASSWORD,THEME,CREATED_BY,CREATED_ON,
        ACTIVE_FLAG,USER_NAME,EMPLOYEE_ROLL,EXT_INT_FLAG)
        values
        (L_USER_ID,
         i.EMP_ROLL,'7c6a180b36896a0a8c02787eeafb0e4c','them-1','U/00003',sysdate,
         'Y',i.EMPLOYEE_NAME,i.EMP_ROLL,'I');
         
         insert into TC_SA_MD_USER_ZONE
         (USER_ID,ZONE_ID,DEFAULT_ZONE,CREATED_BY,CREATED_ON)
         values
         (L_USER_ID,'ZONE/1','Y','U/00003',sysdate);    
   end loop;
   commit;
END TC_SA_USER_CREATION_TEST_PROC; 
/

