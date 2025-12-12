CREATE OR REPLACE FUNCTION EPISVOC.VS_DATEDIFF_IN_HHMI_FN(endtime Date,starttime Date)
RETURN varchar2  
is 
l_hhmi      varchar2(20);
l_length    NUMBER;

BEGIN

/*select to_hhmi(24*(to_date(endtime,'dd-mm-rrrr hh24:mi')-to_date(starttime,'dd-mm-rrrr hh24:mi'))*60) 
into l_hhmi from dual;*/

SELECT LENGTH(TRUNC((NVL(endtime,SYSDATE) - NVL(starttime,SYSDATE))*24)) INTO l_length FROM DUAL;

IF l_length = 1 THEN
  l_length := 2;
ELSE 
  l_length := l_length;
END IF;

SELECT (LPAD(TRUNC((NVL(endtime,SYSDATE) - NVL(starttime,SYSDATE))*24),l_length,'0') ||':'|| LPAD(ROUND(((((NVL(endtime,SYSDATE) - NVL(starttime,SYSDATE))*24) - TRUNC((NVL(endtime,SYSDATE) - NVL(starttime,SYSDATE))*24)))*60),2,'0'))  TIME_TAKEN INTO l_hhmi FROM DUAL;

RETURN l_hhmi;

END; 
/

