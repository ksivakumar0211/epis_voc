CREATE OR REPLACE PROCEDURE           "PT_TRAP_EXCEPTION" (
     f_step    number,
     f_gendate date,
     f_meg  varchar2,
     f_error_msg varchar2)
is
PRAGMA AUTONOMOUS_TRANSACTION;
begin 
    insert into pt_err_log values(f_step,f_gendate,f_meg,f_error_msg);
 
commit;
exception when others then
rollback;
end; 
/

