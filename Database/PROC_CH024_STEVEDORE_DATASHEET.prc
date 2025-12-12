CREATE OR REPLACE procedure EPISVOC.proc_CH024_stevedore_datasheet(
P_RECORDSET          OUT     SYS_REFCURSOR,
p_date varchar2,
p_shift varchar2,
p_indent_no varchar2)
is
/*
(c.SHORT_DESG,'WM',4,
        'OBS',1,
        'SM',5,
        'MAI',3,
        'TC',2,
        'MAZ',6)
*/
cursor c1 is
SELECT E.ROLL_NO,F.DESIGNATION_NAME,D.GANG_NUMBER,SUBSTR(A.SPECIAL_OP_DESC,-3,2) SPECIAL_OP_DESC,F.SHORT_DESG FROM
CHLP_M_SPECIAL_OPERATION A,
CHLP_TD_AGENT_INDENT_INFO B,
CHLP_TD_BRTHWSE_GNG_ALTMNT_ROL C,
CHLP_TH_BRTH_WISE_GNG_ALTMNT D,
CHLP_M_EMPLOYEE E,
CHLP_M_DESIGNATION F
WHERE
C.BERTH_GANG_ALLOT_ID = D.BERTH_GANG_ALLOT_ID
AND D.INDENT_CODE = B.INDENT_CODE
AND D.GANG_NUMBER = B.GANG_NUMBER
AND B.SPEC_OP_ID = A.SPECIAL_OP_ID(+)
AND C.EMPLOYEE_ROLL = E.EMPLOYEE_ROLL
AND C.DESIG_ID_IN_OPERATION = F.DESIGNATION_ID
AND to_date(D.DATE_OF_ALLOTMENT,'dd/mm/rrrr') = to_date(p_date,'dd/mm/rrrr')--'19-NOV-2012'     /************ PARAMETER GIVEN BY USER******************/
AND D.SHIFT_ID = p_shift--1                                 /************ PARAMETER GIVEN BY USER******************/
AND D.INDENT_CODE = p_indent_no--'IND/000209'                   /************ PARAMETER  COME FROM HEADER QUERY ******************/
AND (C.WORK_LEVEL IS NULL OR (C.WORK_LEVEL ='V' AND C.DESIG_ID_IN_OPERATION <> '01000408' AND C.IS_RELIEVER IS NULL ));

l_gang_no varchar2(20):='0';
l_count_maz number:=0;
l_count_sm number:=1;
l_count_wm number:=1;
l_temp_gang_no number:=0;
begin
delete from RPT_CH024_stevedore_datasheet;

 for i in c1 
 loop
  if l_gang_no <> to_char(i.GANG_NUMBER) then
  l_gang_no := to_char(i.GANG_NUMBER);
  insert into RPT_CH024_stevedore_datasheet(CARGO,CODE,GANG_No)
  values ('CARGO','CODE',i.GANG_NUMBER);
  l_count_maz:=1;
  l_count_sm:=1;
  l_count_wm:=1;
  
  if i.SHORT_DESG='WM' then
    if l_count_wm=1 then
    update RPT_CH024_stevedore_datasheet
    set WM1=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=2 then
    update RPT_CH024_stevedore_datasheet
    set WM2=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=3 then
    update RPT_CH024_stevedore_datasheet
    set WM3=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=4 then
    update RPT_CH024_stevedore_datasheet
    set WM4=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=5 then
    update RPT_CH024_stevedore_datasheet
    set WM5=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    end if;
    l_count_wm:=l_count_wm+1;
  elsif i.SHORT_DESG='SM' then
    if l_count_sm=1 then
    update RPT_CH024_stevedore_datasheet
    set SM1=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=2 then
    update RPT_CH024_stevedore_datasheet
    set SM2=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=3 then
    update RPT_CH024_stevedore_datasheet
    set SM3=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    end if;
    l_count_sm:=l_count_sm+1;
  elsif i.SHORT_DESG='MAZ' then
   
    if l_count_maz=1 then
    update RPT_CH024_stevedore_datasheet
    set MAZ1=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=2 then
    update RPT_CH024_stevedore_datasheet
    set MAZ2=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=3 then
    update RPT_CH024_stevedore_datasheet
    set MAZ3=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=4 then
    update RPT_CH024_stevedore_datasheet
    set MAZ4=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=5 then
    update RPT_CH024_stevedore_datasheet
    set MAZ5=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=6 then
    update RPT_CH024_stevedore_datasheet
    set MAZ6=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=7 then
    update RPT_CH024_stevedore_datasheet
    set MAZ7=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=8 then
    update RPT_CH024_stevedore_datasheet
    set MAZ8=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    end if;
    
     l_count_maz:=l_count_maz+1;
  elsif i.SHORT_DESG='TC' then
  update RPT_CH024_stevedore_datasheet
    set TC=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
  elsif i.DESIGNATION_NAME='MAI' then
  update RPT_CH024_stevedore_datasheet
    set MAIS=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
  end if;
  
  else
  if i.SHORT_DESG='WM' then
    if l_count_wm=1 then
    update RPT_CH024_stevedore_datasheet
    set WM1=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=2 then
    update RPT_CH024_stevedore_datasheet
    set WM2=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=3 then
    update RPT_CH024_stevedore_datasheet
    set WM3=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=4 then
    update RPT_CH024_stevedore_datasheet
    set WM4=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=5 then
    update RPT_CH024_stevedore_datasheet
    set WM5=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    end if;
    l_count_wm:=l_count_wm+1;
  elsif i.SHORT_DESG='SM' then
    if l_count_sm=1 then
    update RPT_CH024_stevedore_datasheet
    set SM1=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=2 then
    update RPT_CH024_stevedore_datasheet
    set SM2=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_wm=3 then
    update RPT_CH024_stevedore_datasheet
    set SM3=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    end if;
    l_count_sm:=l_count_sm+1;
  elsif i.SHORT_DESG='MAZ' then
   
    if l_count_maz=1 then
    update RPT_CH024_stevedore_datasheet
    set MAZ1=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=2 then
    update RPT_CH024_stevedore_datasheet
    set MAZ2=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=3 then
    update RPT_CH024_stevedore_datasheet
    set MAZ3=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=4 then
    update RPT_CH024_stevedore_datasheet
    set MAZ4=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=5 then
    update RPT_CH024_stevedore_datasheet
    set MAZ5=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=6 then
    update RPT_CH024_stevedore_datasheet
    set MAZ6=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=7 then
    update RPT_CH024_stevedore_datasheet
    set MAZ7=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    elsif l_count_maz=8 then
    update RPT_CH024_stevedore_datasheet
    set MAZ8=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
    end if;
    
     l_count_maz:=l_count_maz+1;
  elsif i.SHORT_DESG='TC' then
  update RPT_CH024_stevedore_datasheet
    set TC=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
  elsif i.SHORT_DESG='MAI' then
  update RPT_CH024_stevedore_datasheet
    set MAIS=i.ROLL_NO
    where GANG_NO=i.GANG_NUMBER;
  end if;
  end if;
 end loop;
 
 
  if l_gang_no < 5 then
  l_temp_gang_no :=l_gang_no+1; 
  while l_temp_gang_no <=5 
  loop
    insert into RPT_CH024_stevedore_datasheet(CARGO,CODE,GANG_No)
    values ('CARGO','CODE',l_temp_gang_no);
    l_temp_gang_no:=l_temp_gang_no+1;
  end loop;
end if;
 
commit; 

 OPEN P_RECORDSET FOR 
select * from RPT_CH024_stevedore_datasheet order by GANG_NO;
 
end; 
/

