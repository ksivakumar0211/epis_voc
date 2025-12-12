CREATE OR REPLACE function EPISVOC.to_hhmi( xmin number)
return varchar2
is
a number;
b number;
begin
a:=floor(xmin/60);
b:=mod(xmin,60);
return to_char(to_number(lpad(a,4,'0')))||':'||lpad(b,2,'0');
end; 
/

