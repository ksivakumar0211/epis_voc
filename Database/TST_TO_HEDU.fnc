CREATE OR REPLACE function EPISVOC.TST_TO_HEDU(TST number)
return number
is
ST number(14,2);
EDU number(14,2);
HEDU number(14,2);
begin

  if TST > 103 then
   ST:=TST/1.03;
   EDU:= ST*0.02;
   HEDU:= ST*0.01;
  elsif TST <= 103 and TST> 52 then
   ST:=(TST-1)/1.02;
   EDU:= ST*0.02;
   HEDU:= 1;
  else
   ST:=TST-2;
   EDU:= 1;
   HEDU:= 1;
  end if;
  
return ROUND(HEDU); 
         
end; 
/

