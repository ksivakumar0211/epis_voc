CREATE OR REPLACE PROCEDURE "RPT_CH008_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_date               DATE default null,
p_shift              varchar2 default null)
is
---Absent Form Report Procedure 
cursor c1 is
/*select EMPLOYEE_ROLL,EMPLOYEE_NAME,DESIGNATION_ID
from chlp_m_emp
order by DESIGNATION_ID,EMPLOYEE_ROLL;*/

SELECT a.roll_no EMPLOYEE_ROLL, b.designation_name DESIGNATION_ID
  FROM chlp_t_next_day_priority_dtls a, chlp_m_designation b,(select * from CHLP_M_YRLY_SHIFT_ROSTER_DTLS
  where to_date(CURRENT_SHIFT_DATE,'dd/mm/rrrr') = to_date(p_date,'dd/mm/rrrr') and IS_WEEKLY_OFF_DAY = 'N' )  c
 WHERE to_date(roll_call_date,'dd/mm/rrrr') = to_date(p_date,'dd/mm/rrrr')
 AND a.EMPLOYEE_ROLL = c.EMPLOYEE_ROLL
   AND a.shift_id = p_shift
   AND a.designation_id = b.designation_id
   AND a.employee_roll NOT IN (
          SELECT employee_roll
            FROM chlp_t_emp_attendance_dtls                 
           WHERE TRUNC (attendance_date) = TRUNC (a.roll_call_date)
             AND shift_id = a.shift_id)
             order by decode(b.SHORT_DESG,'WM',4,
        'OBS',1,
        'SM',5,
        'MAI',3,
        'TC',2,
        'MAZ',6),a.priority_srl;


l_counter number:=1;
l_max_row number:=30;
l_desig   varchar2(100);
l_prev_desig  varchar2(100):=' ';
l_srl_no  number:=0;

begin

delete from RPT_CH008_TEMP;

l_counter :=1;
l_srl_no  :=0;
 for i in c1
 loop
 l_desig:=i.DESIGNATION_ID;
      
    if l_counter <= l_max_row then
      if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          insert into RPT_CH008_TEMP(page_no,col1,col2,row_no)
          values(1,l_desig,'',l_counter);
      l_prev_desig:=i.DESIGNATION_ID;
      l_counter:=l_counter+1;
      end if;
      l_srl_no:=l_srl_no+1;
      insert into RPT_CH008_TEMP(page_no,col1,col2,row_no)
      values(1,l_srl_no,i.EMPLOYEE_ROLL,l_counter);
      
    elsif   l_counter > l_max_row and l_counter <= l_max_row*2 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH008_TEMP
          set col3=l_desig,col4=''
          where  row_no=l_counter-l_max_row;
          l_counter:=l_counter+1;
      l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
       update RPT_CH008_TEMP
       set col3=l_srl_no,col4=i.EMPLOYEE_ROLL
       where  row_no=l_counter-l_max_row;     
    
    elsif   l_counter > l_max_row*2 and l_counter <= l_max_row*3 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH008_TEMP
          set col5=l_desig,col6=''
          where  row_no=l_counter-(l_max_row*2);
          l_counter:=l_counter+1;
          l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
      update RPT_CH008_TEMP
       set col5=l_srl_no,col6=i.EMPLOYEE_ROLL
       where  row_no=l_counter-(l_max_row*2);  
       
    elsif   l_counter > l_max_row*3 and l_counter <= l_max_row*4 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH008_TEMP
          set col7=l_desig,col8=''
          where  row_no=l_counter-(l_max_row*2);
          l_counter:=l_counter+1;
      l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
      update RPT_CH008_TEMP
       set col7=l_srl_no,col8=i.EMPLOYEE_ROLL
       where  row_no=l_counter-(l_max_row*3);      
    else
    exit;  
    end if;
    l_counter:=l_counter+1;
 end loop;
commit;

OPEN P_RECORDSET FOR 
  select PAGE_NO,  
  COL1,     
  COL2,     
  COL3,     
  COL4,     
  COL5,     
  COL6,     
  COL7,     
  COL8,     
  ROW_NO,
  (select count(row_no) from RPT_CH008_TEMP where col2 is not null)
  +(select count(row_no) from RPT_CH008_TEMP where col4 is not null)
  +(select count(row_no) from RPT_CH008_TEMP where col6 is not null)
  +(select count(row_no) from RPT_CH008_TEMP where col8 is not null) TOTAL_ABS_CNT
  from RPT_CH008_TEMP
  order by page_no,row_no;
 end; 
/

