CREATE OR REPLACE function EPISVOC.gn_auto_cnt_gen(f_srno number)
return number
is
l_srno number;
pragma autonomous_transaction;

begin
  select counter+incrementer
  into l_srno
  from gn_auto_counter
  where srno =f_srno;

  update gn_auto_counter
  set counter=l_srno
  where srno =f_srno;
commit;  
  return l_srno;
exception when others then 
return 1;
rollback;   
end; 
/

