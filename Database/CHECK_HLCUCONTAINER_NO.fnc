CREATE OR REPLACE FUNCTION           "CHECK_HLCUCONTAINER_NO" (container_no in varchar) return boolean is
c varchar(15);
p number:=1;
q number:=0;
i number;
d char(1);
ds number:=0;
cq number;
begin
c:=rpad(container_no,11,'0');

for i in 1..10
loop
d:=substr(c,i,1);
if i<5 then
if d='H' then
q:=4;
elsif d='L' then
q:=0;
elsif d='C' then
q:=2;
elsif d='U' then
q:=9;
end if;
/*begin
 select weight into q from check_digit_table where check_char=upper(d);
exception
when no_data_found then
  return false;
 end;*/
else
q:=to_number(d);
end if;
ds:=ds+q*p;
p:=p*2;
end loop;
cq:=mod(ds,11);
if cq=10 then
cq:=0;
end if;
if cq!=to_number(substr(c,11)) then
return false;
else
return true;
end if;

end; 
/

