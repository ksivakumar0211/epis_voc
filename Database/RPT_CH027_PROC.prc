CREATE OR REPLACE PROCEDURE "RPT_CH027_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_date           varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR 
  select b.ROLL_NO, b.EMPLOYEE_NAME, a.ABSENT_FROM_DATE, (trunc(SYSDATE)-trunc(a.ABSENT_FROM_DATE)) NO_OF_DAYS
from CHLP_T_EMP_LONG_ABSENT_DTLS a, CHLP_M_EMPLOYEE b, CHLP_M_DESIGNATION d
where a.EMPLOYEE_ROLL=b.EMPLOYEE_ROLL
and d.DESIGNATION_ID = b.DESIGNATION_ID
and to_date(ABSENT_FROM_DATE,'dd-mm-rrrr') <= to_date(p_date,'dd-mm-rrrr')
ORDER BY decode(d.SHORT_DESG,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6,7),b.ROLL_NO;
  
end ; 
/

