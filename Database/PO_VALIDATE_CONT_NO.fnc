CREATE OR REPLACE FUNCTION EPISVOC.PO_VALIDATE_CONT_NO(F_CONT_NUMBER VARCHAR2) RETURN NUMBER IS
c VARCHAR(15);
p NUMBER:=1;
q NUMBER:=0;
i NUMBER;
d CHAR(1);
ds NUMBER:=0;
cq NUMBER;
container_no varchar(15);
BEGIN
container_no:=F_CONT_NUMBER;
c:=UPPER(RPAD(container_no,11,'0'));
IF SUBSTR(c,1,4)='HLCU' THEN
if Check_Hlcucontainer_No( c ) then
RETURN 1;
else
RETURN 0;
end if;
END IF;
IF SUBSTR(c,1,4) IN ('FRLU','SJDU') THEN
if Check_FRLucontainer_No( c ) then
RETURN 1;
else
RETURN 0;
end if;
END IF;

FOR i IN 1..10
LOOP
d:=SUBSTR(c,i,1);
IF i<5 THEN
BEGIN
 SELECT weight INTO q FROM check_digit_table WHERE check_char=UPPER(d);
EXCEPTION
WHEN NO_DATA_FOUND THEN
  RETURN 0;
 END;
ELSE
q:=TO_NUMBER(d);
END IF;
ds:=ds+q*p;
p:=p*2;
END LOOP;
cq:=MOD(ds,11);
IF cq=10 THEN
cq:=0;
END IF;
IF cq<>TO_NUMBER(SUBSTR(c,11)) THEN
RETURN 0;
ELSE
RETURN 1;
END IF;

END; 
/

