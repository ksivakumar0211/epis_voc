CREATE OR REPLACE PROCEDURE "RPT_CH009_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_date               DATE default null,
p_shift              varchar2 default null
)
is
---Attendance Report Procedure 
cursor c1 is
select n.roll_no EMPLOYEE_ROLL,c.designation_name DESIGNATION_ID from  
chlp_t_next_day_priority_dtls n,chlp_t_emp_attendance_dtls a,  
--(select value from system_parameters where description = 'LAST SHIFT FOR GANG ALLOCATION') b,  
chlp_m_designation c  
where  
n.employee_roll = a.employee_roll  
and trunc(n.roll_call_date) = trunc(a.attendance_date)  
and to_date(a.attendance_date,'dd/mm/rrrr') = to_date(p_date,'dd/mm/rrrr') 
--and n.shift_id = b.value  
and n.shift_id =p_shift
and n.designation_id = c.designation_id  
--and n.designation_id = l_designation  
and a.employee_roll not in (select r.employee_roll from  
chlp_td_brthwse_gng_altmnt_rol r,chlp_th_brth_wise_gng_altmnt g  
where  
g.berth_gang_allot_id = r.berth_gang_allot_id  
and to_date(g.date_of_allotment,'dd/mm/rrrr') = to_date(p_date,'dd/mm/rrrr') 
and g.SHIFT_ID=p_shift
)  
order by decode(c.SHORT_DESG,'WM',4,
        'OBS',1,
        'SM',5,
        'MAI',3,
        'TC',2,
        'MAZ',6),n.priority_srl;

cursor c2 is
select EMPLOYEE_ROLL,DESIGNATION_ID from(
select n.roll_no  EMPLOYEE_ROLL,c.designation_name DESIGNATION_ID from  
chlp_t_next_day_priority_dtls n,chlp_t_emp_attendance_dtls a,  
--(select value from system_parameters where description = 'LAST SHIFT FOR GANG ALLOCATION') b,  
chlp_m_designation c  
where  
n.employee_roll = a.employee_roll  
and trunc(n.roll_call_date) = trunc(a.attendance_date)  
and to_date(a.attendance_date,'dd/mm/rrrr') = to_date(p_date,'dd/mm/rrrr') 
--and n.shift_id = b.value  
and n.shift_id =p_shift
and n.designation_id = c.designation_id  
--and n.designation_id = l_designation  
and a.employee_roll not in (select r.employee_roll from  
chlp_td_brthwse_gng_altmnt_rol r,chlp_th_brth_wise_gng_altmnt g  
where  
g.berth_gang_allot_id = r.berth_gang_allot_id  
and to_date(g.date_of_allotment,'dd/mm/rrrr') = to_date(p_date,'dd/mm/rrrr') 
and g.SHIFT_ID=p_shift
)  
order by 
/*decode(c.SHORT_DESG,'Winch Man',4,
        'On Board Supervisor',1,
        'Signal Man',5,
        'Maistry',3,
        'Tally Clerk',2,
        'Mazdoor',6)*/
        decode(c.SHORT_DESG,'WM',4,
        'OBS',1,
        'SM',5,
        'MAI',3,
        'TC',2,
        'MAZ',6)
        ,n.priority_srl)
where EMPLOYEE_ROLL not in (select nvl(col2,'0') from RPT_CH009_TEMP
                            union
                            select nvl(col4,'0') from RPT_CH009_TEMP  
                            union
                            select nvl(col6,'0') from RPT_CH009_TEMP
                            union
                            select nvl(col8,'0') from RPT_CH009_TEMP );

l_counter number:=1;
l_max_row number:=30;
l_desig   varchar2(100);
l_prev_desig  varchar2(100):=' ';
l_srl_no  number:=0;

begin

delete from RPT_CH009_TEMP;

l_counter :=1;
l_srl_no  :=0;
 for i in c1
 loop
 l_desig:=i.DESIGNATION_ID;
  --page 1   start   
  if  l_counter <= l_max_row*4 then
    if l_counter <= l_max_row then
      if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          insert into RPT_CH009_TEMP(page_no,col1,col2,row_no)
          values(1,l_desig,'',l_counter);
      l_prev_desig:=i.DESIGNATION_ID;
      l_counter:=l_counter+1;
      end if;
      l_srl_no:=l_srl_no+1;
      insert into RPT_CH009_TEMP(page_no,col1,col2,row_no)
      values(1,l_srl_no,i.EMPLOYEE_ROLL,l_counter);
      
    elsif   l_counter > l_max_row and l_counter <= l_max_row*2 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH009_TEMP
          set col3=l_desig,col4=''
          where  row_no=l_counter-l_max_row;
          l_counter:=l_counter+1;
      l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
       update RPT_CH009_TEMP
       set col3=l_srl_no,col4=i.EMPLOYEE_ROLL
       where  row_no=l_counter-l_max_row;     
    
    elsif   l_counter > l_max_row*2 and l_counter <= l_max_row*3 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH009_TEMP
          set col5=l_desig,col6=''
          where  row_no=l_counter-(l_max_row*2);
          l_counter:=l_counter+1;
          l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
      update RPT_CH009_TEMP
       set col5=l_srl_no,col6=i.EMPLOYEE_ROLL
       where  row_no=l_counter-(l_max_row*2);  
       
    elsif   l_counter > l_max_row*3 and l_counter <= l_max_row*4 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH009_TEMP
          set col7=l_desig,col8=''
          where  row_no=l_counter-(l_max_row*3);
          l_counter:=l_counter+1;
      l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
      update RPT_CH009_TEMP
       set col7=l_srl_no,col8=i.EMPLOYEE_ROLL
       where  row_no=l_counter-(l_max_row*3);      
    else
    exit;  
    end if;
    l_counter:=l_counter+1;
  end if; 
 end loop;
commit;

l_counter :=1;
--l_prev_desig:=' ';
--l_srl_no  :=0;
for i in c2
 loop
 l_desig:=i.DESIGNATION_ID;
--page 2   start   
    if l_counter <= l_max_row then
      if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          insert into RPT_CH009_TEMP(page_no,col1,col2,row_no)
          values(2,l_desig,'',l_counter);
      l_prev_desig:=i.DESIGNATION_ID;
      l_counter:=l_counter+1;
      end if;
      l_srl_no:=l_srl_no+1;
      insert into RPT_CH009_TEMP(page_no,col1,col2,row_no)
      values(2,l_srl_no,i.EMPLOYEE_ROLL,l_counter);
    
    elsif   l_counter > l_max_row and l_counter <= l_max_row*2 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH009_TEMP
          set col3=l_desig,col4=''
          where  row_no=l_counter-l_max_row and page_no=2;
          l_counter:=l_counter+1;
      l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
       update RPT_CH009_TEMP
       set col3=l_srl_no,col4=i.EMPLOYEE_ROLL
       where  row_no=l_counter-l_max_row and page_no=2;     
    
    elsif   l_counter > l_max_row*2 and l_counter <= l_max_row*3 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH009_TEMP
          set col5=l_desig,col6=''
          where  row_no=l_counter-(l_max_row*2) and page_no=2;
          l_counter:=l_counter+1;
          l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
      update RPT_CH009_TEMP
       set col5=l_srl_no,col6=i.EMPLOYEE_ROLL
       where  row_no=l_counter-(l_max_row*2) and page_no=2;  
       
    elsif   l_counter > l_max_row*3 and l_counter <= l_max_row*4 then
       if l_desig<>l_prev_desig then
       l_srl_no  :=0;
          update RPT_CH009_TEMP
          set col7=l_desig,col8=''
          where  row_no=l_counter-(l_max_row*3) and page_no=2;
          l_counter:=l_counter+1;
      l_prev_desig:=i.DESIGNATION_ID;
      end if;
      l_srl_no:=l_srl_no+1;
      update RPT_CH009_TEMP
       set col7=l_srl_no,col8=i.EMPLOYEE_ROLL
       where  row_no=l_counter-(l_max_row*3) and page_no=2;      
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
  (select count(row_no) from RPT_CH009_TEMP where col2 is not null)
  +(select count(row_no) from RPT_CH009_TEMP where col4 is not null)
  +(select count(row_no) from RPT_CH009_TEMP where col6 is not null)
  +(select count(row_no) from RPT_CH009_TEMP where col8 is not null) TOTAL_ABS_CNT
  from RPT_CH009_TEMP
  order by page_no,row_no;
 end; 
/

