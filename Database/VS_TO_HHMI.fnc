CREATE OR REPLACE function EPISVOC.vs_to_hhmi(xmin number)
return varchar2
is
a           number;
b           number;
l_length    number;

begin
a:=floor(xmin/60);
b:= mod(xmin,60);

SELECT LENGTH(TRUNC((NVL(a,0) - NVL(b,0))*24)) INTO l_length FROM DUAL;

IF l_length <= 1 THEN
  l_length := 2;
ELSE 
  l_length := l_length;
END IF;


return to_char(to_number(lpad(a,4,'0')))||':'||lpad(round(to_char(b)),2,'0');
end; 
/

