CREATE OR REPLACE procedure EPISVOC.CH025_PROC_RPT_OFF_BATCH
( p_date date,--1/13/2013,
  p_shift varchar2--1 
  )
is  
cursor C1 is
 select ROLL_NO,chlp_roster_generation_pg.no_of_day_worked
                                        (a.employee_roll,
                                         TO_CHAR (p_date - 1, 'rrrr'),
                                         p_date - 1
                                        ) no_of_day_worked,
chlp_roster_generation_pg.no_of_day_not_atn
                                        (p_date - 1,
                                          a.employee_roll,
                                         TO_CHAR (p_date - 1, 'rrrr')   
                                        ) atn                                      
from
CHLP_M_YRLY_SHIFT_ROSTER_DTLS a,
CHLP_M_EMPLOYEE b
where
a.EMPLOYEE_ROLL = b.EMPLOYEE_ROLL
and a.IS_WEEKLY_OFF_DAY = 'Y'
and a.SHIFT_ID = p_shift
and to_date(a.CURRENT_SHIFT_DATE,'dd/mm/rrrr') =p_date
order by to_number(roll_no);

l_ini_roll number;
l_prev_no  number;
l_left_no  number:=0;
begin

delete from RPT_CH025_OFFBATCH;

  for i in c1 
  loop  
    l_ini_roll:=to_number(i.roll_no);
    l_prev_no:=0;
     if l_ini_roll=l_prev_no+1 then
       l_prev_no:=l_ini_roll;
     else
     insert into RPT_CH025_OFFBATCH(EMPLOYEE_ROLL)
     values(l_left_no||'--'||l_prev_no);
       l_left_no:=l_ini_roll;
     end if;  
    
  end loop;  
commit;  
end; 
/

