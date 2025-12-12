CREATE OR REPLACE PACKAGE BODY EPISVOC.TC_SA_ROLE_MOD_ACCESS_PKG IS
PROCEDURE SA_ROLE_MOD_ACC_PR
(
a_MODULE_ID             IN TC_SA_MH_MODULES.MODULE_ID%TYPE,
a_ROLE_ID               IN TC_SA_M_ROLE.ROLE_ID%TYPE,
a_CREATED_BY            IN TC_GN_M_USER.CREATED_BY%TYPE
)
AS
v_SRL_NO                                       NUMBER:=0;
v_REC_CNT                                   NUMBER:=0;
v_UNIQUE_CHECK                                 NUMBER;
v_cnt                                        NUMBER;
CURSOR C_Access_Key IS
SELECT ACCESS_KEY, PAGEID, MODULE_ID
FROM TC_M_ACCESS_KEY_MASTER
WHERE MODULE_ID = a_MODULE_ID;
CURSOR C_Submodule IS
SELECT ACCESS_KEY, PAGEID, MODULE_ID
FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
and PARENTPAGEID is null;
BEGIN
     select count(*) into v_cnt
     from TC_SA_MH_ROLEMODULE 
     where ROLE_ID     = a_ROLE_ID
     and  MODULE_ID    = a_MODULE_ID;
     if v_cnt > 0 then
        delete from TC_SA_MH_ROLEMODULE 
        where ROLE_ID     = a_ROLE_ID
        and  MODULE_ID    = a_MODULE_ID;
        delete from TC_SA_MH_ROLE_ACCESS 
        where ROLE_ID     = a_ROLE_ID
        and ACCESS_KEY in (SELECT ACCESS_KEY
        FROM TC_M_ACCESS_KEY_MASTER
        WHERE MODULE_ID = a_MODULE_ID);
     else
        null;
     end if;
            FOR j IN C_Submodule
            LOOP
                  insert into TC_SA_MH_ROLEMODULE 
                 (ROLE_ID, MODULE_ID,PARENTPAGEID, CREATED_BY, CREATED_ON)
                 values
                  (a_ROLE_ID,a_MODULE_ID,j.PAGEID,a_CREATED_BY,sysdate);
            END LOOP;
            FOR i IN C_Access_Key
                  LOOP
                      SELECT COUNT(*) INTO v_REC_CNT
                      FROM TC_SA_MH_ROLE_ACCESS
                      where ACCESS_KEY =  i.ACCESS_KEY
                      AND ROLE_ID = a_ROLE_ID;
                      IF v_REC_CNT = 0 THEN
                          SELECT NVL(MAX(TO_NUMBER(srl_no)),0) + 1 INTO v_SRL_NO
                          FROM TC_SA_MH_ROLE_ACCESS;  
                         select count(*) into v_UNIQUE_CHECK
                         from TC_SA_MH_ROLE_ACCESS 
                         where  ROLE_ID = a_ROLE_ID
                         and ACCESS_KEY = i.ACCESS_KEY;
                         if v_UNIQUE_CHECK = 0 then
                              INSERT INTO TC_SA_MH_ROLE_ACCESS 
                              (ACCESS_KEY, ROLE_ID, SRL_NO, CREATED_BY, CREATED_ON)
                              VALUES (i.ACCESS_KEY,a_ROLE_ID,v_SRL_NO,a_CREATED_BY,SYSDATE);
                        else
                             null;
                        end if;
                      END IF;
                 END LOOP;
     commit;
END SA_ROLE_MOD_ACC_PR;
PROCEDURE SA_ROLE_MOD_ACC_REV_PR
(
a_MODULE_ID             IN TC_SA_MH_MODULES.MODULE_ID%TYPE,
a_ROLE_ID               IN TC_SA_M_ROLE.ROLE_ID%TYPE
)
AS
v_REC_CNT   NUMBER:=0;
CURSOR C_Access_Revoke_Key IS
SELECT ACCESS_KEY, PAGEID, MODULE_ID
FROM TC_M_ACCESS_KEY_MASTER
WHERE MODULE_ID = a_MODULE_ID;
BEGIN
    FOR i IN C_Access_Revoke_Key
          LOOP
              SELECT COUNT(*) INTO v_REC_CNT
              FROM TC_SA_MH_ROLE_ACCESS 
              where ACCESS_KEY =  i.ACCESS_KEY
              AND ROLE_ID = a_ROLE_ID;
              IF v_REC_CNT > 0 THEN
                  DELETE FROM TC_SA_MH_ROLE_ACCESS
                  WHERE ACCESS_KEY = i.ACCESS_KEY
                  AND ROLE_ID = a_ROLE_ID;
              END IF;
         END LOOP;
         DELETE FROM TC_SA_MH_ROLEMODULE 
         WHERE ROLE_ID = a_ROLE_ID AND  MODULE_ID = a_MODULE_ID;
 commit;
END SA_ROLE_MOD_ACC_REV_PR;
PROCEDURE SA_ROLE_USER_RIGHTS_PR
(
a_MODULE_ID             IN TC_SA_MH_MODULES.MODULE_ID%TYPE,
a_ROLE_ID               IN TC_SA_M_ROLE.ROLE_ID%TYPE,
a_ACCESS_KEY            IN TC_M_ACCESS_KEY_MASTER.ACCESS_KEY%TYPE,
a_CREATED_BY            IN TC_GN_M_USER.CREATED_BY%TYPE
) IS
CURSOR C_User_Rights is
SELECT ACCESS_KEY FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND PAGEID = (
SELECT PARENTPAGEID FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND PAGEID = (SELECT PARENTPAGEID FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND PAGEID = (SELECT PARENTPAGEID FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND ACCESS_KEY = a_ACCESS_KEY)))
UNION
SELECT ACCESS_KEY FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND PAGEID = (SELECT PARENTPAGEID FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND PAGEID = (SELECT PARENTPAGEID FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND ACCESS_KEY = a_ACCESS_KEY))
UNION
SELECT ACCESS_KEY FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND PAGEID = (SELECT PARENTPAGEID FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
AND ACCESS_KEY = a_ACCESS_KEY);

v_Srl_No                           number;
v_UNIQUE_CHECK                    number;
BEGIN
   FOR i IN C_User_Rights
   LOOP
            SELECT NVL(MAX(TO_NUMBER(SRL_NO)),0) + 1 INTO v_Srl_No
            FROM TC_SA_MH_ROLE_ACCESS;
            
            
            select count(*) into v_UNIQUE_CHECK
            from TC_SA_MH_ROLE_ACCESS 
            where  ROLE_ID = a_ROLE_ID
            and ACCESS_KEY = i.ACCESS_KEY;
            
            if v_UNIQUE_CHECK = 0 then
               INSERT INTO TC_SA_MH_ROLE_ACCESS 
               (ACCESS_KEY, ROLE_ID, SRL_NO, CREATED_BY, CREATED_ON)
                VALUES(i.ACCESS_KEY, a_ROLE_ID, v_Srl_No, a_CREATED_BY, sysdate);
            else
               null;
            end if;
   END LOOP;
   COMMIT;
END SA_ROLE_USER_RIGHTS_PR;
PROCEDURE SA_ROLE_USER_RIGHTS_REV_PR
(
a_MODULE_ID             IN TC_SA_MH_MODULES.MODULE_ID%TYPE,
a_ROLE_ID               IN TC_SA_M_ROLE.ROLE_ID%TYPE,
a_ACCESS_KEY            IN TC_M_ACCESS_KEY_MASTER.ACCESS_KEY%TYPE
) IS
BEGIN
            DELETE FROM TC_SA_MH_ROLE_ACCESS 
            WHERE ACCESS_KEY = a_ACCESS_KEY AND ROLE_ID = a_ROLE_ID;
            COMMIT;
END SA_ROLE_USER_RIGHTS_REV_PR;
PROCEDURE SA_ROLE_SUB_MOD_ACC_PR
(
a_MODULE_ID             IN TC_SA_MH_MODULES.MODULE_ID%TYPE,
a_PARENTPAGEID          IN TC_SA_MH_PAGES.PARENTPAGEID%TYPE,
a_ROLE_ID               IN TC_SA_M_ROLE.ROLE_ID%TYPE,
a_CREATED_BY            IN TC_GN_M_USER.CREATED_BY%TYPE
)
AS
v_SRL_NO                                       NUMBER:=0;
v_REC_CNT                                   NUMBER:=0;
v_UNIQUE_CHECK                                 NUMBER;
v_cnt                                        NUMBER;
CURSOR C_Sub_Module IS
SELECT PAGEID, MODULE_ID,ENGLISH
FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
and PARENTPAGEID =  a_PARENTPAGEID
and VISIBLE is null
union
SELECT PAGEID, MODULE_ID,ENGLISH
FROM TC_SA_MH_PAGES
WHERE MODULE_ID = a_MODULE_ID
and PARENTPAGEID is null
and PAGEID =  a_PARENTPAGEID
and VISIBLE is null;
CURSOR C_Access_Key (p_MODULE_ID varchar2,p_PAGEID varchar2 ) IS
SELECT ACCESS_KEY, PAGEID, MODULE_ID
FROM TC_M_ACCESS_KEY_MASTER
WHERE MODULE_ID = p_MODULE_ID
and PAGEID in (select PAGEID from TC_SA_MH_PAGES where PARENTPAGEID = p_PAGEID)
union
SELECT ACCESS_KEY, PAGEID, MODULE_ID
FROM TC_M_ACCESS_KEY_MASTER
WHERE MODULE_ID = p_MODULE_ID
and PAGEID = p_PAGEID;
BEGIN
     select count(*) into v_cnt
     from TC_SA_MH_ROLEMODULE 
     where ROLE_ID              = a_ROLE_ID
     and  MODULE_ID          = a_MODULE_ID
     and PARENTPAGEID          = a_PARENTPAGEID;
     if v_cnt = 0 then
         insert into TC_SA_MH_ROLEMODULE
         (ROLE_ID, MODULE_ID,PARENTPAGEID, CREATED_BY, CREATED_ON)
         values
          (a_ROLE_ID,a_MODULE_ID,a_PARENTPAGEID,a_CREATED_BY,sysdate);
         for i in C_Sub_Module
              loop
                FOR j IN C_Access_Key(i.MODULE_ID,i.PAGEID)
                      LOOP
                          SELECT COUNT(*) INTO v_REC_CNT
                          FROM TC_SA_MH_ROLE_ACCESS
                          where ACCESS_KEY =  j.ACCESS_KEY
                          AND ROLE_ID = a_ROLE_ID;
                          IF v_REC_CNT = 0 THEN
                             SELECT NVL(MAX(TO_NUMBER(srl_no)),0) + 1 INTO v_SRL_NO
                             FROM TC_SA_MH_ROLE_ACCESS;
                             select count(*) into v_UNIQUE_CHECK
                             from TC_SA_MH_ROLE_ACCESS
                             where  ROLE_ID = a_ROLE_ID
                             and ACCESS_KEY = j.ACCESS_KEY;
                             if v_UNIQUE_CHECK = 0 then
                                  INSERT INTO TC_SA_MH_ROLE_ACCESS
                                  (ACCESS_KEY, ROLE_ID, SRL_NO, CREATED_BY, CREATED_ON)
                                  VALUES (j.ACCESS_KEY,a_ROLE_ID,v_SRL_NO,a_CREATED_BY,SYSDATE);
                            else
                                  null;
                            end if;
                          END IF;
                     END LOOP;
            end loop;
     else
          null;
     end if;
commit;
END SA_ROLE_SUB_MOD_ACC_PR;
PROCEDURE SA_ROLE_SUB_MOD_ACC_REV_PR
(
a_MODULE_ID             IN TC_SA_MH_MODULES.MODULE_ID%TYPE,
a_SUBMODULE_ID          IN TC_SA_MH_PAGES.PARENTPAGEID%TYPE,
a_ROLE_ID               IN TC_SA_M_ROLE.ROLE_ID%TYPE
)
AS
v_REC_CNT   NUMBER:=0;
CURSOR C_Access_Revoke_Key IS
select a.ACCESS_KEY
from TC_M_ACCESS_KEY_MASTER a
where a.MODULE_ID = a_MODULE_ID
and pageid in (select pageid from TC_SA_MH_PAGES where MODULE_ID = a_MODULE_ID and  PARENTPAGEID = a_SUBMODULE_ID)
union
select a.ACCESS_KEY
from TC_M_ACCESS_KEY_MASTER a
where a.MODULE_ID = a_MODULE_ID
and pageid in
(select pageid from TC_SA_MH_PAGES where PARENTPAGEID in
(select pageid from TC_SA_MH_PAGES where MODULE_ID = a_MODULE_ID and  PARENTPAGEID = a_SUBMODULE_ID))
union
select a.ACCESS_KEY from TC_M_ACCESS_KEY_MASTER a where a.MODULE_ID = a_MODULE_ID
and pageid = a_SUBMODULE_ID;
BEGIN
    FOR i IN C_Access_Revoke_Key
          LOOP
              SELECT COUNT(*) INTO v_REC_CNT
              FROM TC_SA_MH_ROLE_ACCESS
              where ACCESS_KEY =  i.ACCESS_KEY
              AND ROLE_ID = a_ROLE_ID;
              IF v_REC_CNT > 0 THEN
                  DELETE FROM TC_SA_MH_ROLE_ACCESS
                  WHERE ACCESS_KEY = i.ACCESS_KEY
                  AND ROLE_ID = a_ROLE_ID;
              END IF;
         END LOOP;
         delete from TC_SA_MH_ROLEMODULE
         where ROLE_ID = a_ROLE_ID
         and MODULE_ID = a_MODULE_ID
         and PARENTPAGEID = a_SUBMODULE_ID;
   commit;
END SA_ROLE_SUB_MOD_ACC_REV_PR;
END TC_SA_ROLE_MOD_ACCESS_PKG; 
/

