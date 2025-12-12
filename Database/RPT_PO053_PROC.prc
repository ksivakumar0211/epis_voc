CREATE OR REPLACE PROCEDURE "RPT_PO053_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_AS_ON_DATE IN VARCHAR2
                           )
IS
BEGIN
  
/*OPEN P_RECORDSET FOR 
          SELECT * FROM RPT_PO053_TEMP g
          WHERE TO_DATE(g.AS_ON_DATE,'dd-mm-rrrr') <= TO_DATE(P_AS_ON_DATE,'dd-mm-rrrr');*/

---Date wise Executive 
   
OPEN P_RECORDSET FOR     
select AS_ON_DATE,    case when TOT_TRAFIC_ON_DATE = 0 then null else TOT_TRAFIC_ON_DATE end TOT_TRAFIC_ON_DATE,    
case when TOT_TRAFIC_ON_DATE = 0 then null else TOT_TRAFIC_FOR_MNTH end TOT_TRAFIC_FOR_MNTH,    
case when TOT_TRAFIC_ON_DATE = 0 then null else TOT_TRAFIC_FOR_YEAR end TOT_TRAFIC_FOR_YEAR,    
case when TOT_TRAFIC_ON_DATE = 0 then null else CONT_TRAFIC_ON_DATE end CONT_TRAFIC_ON_DATE,    
case when TOT_TRAFIC_ON_DATE = 0 then null else CONT_TRAFIC_FOR_MNTH end CONT_TRAFIC_FOR_MNTH,    
case when TOT_TRAFIC_ON_DATE = 0 then null else CONT_TRAFIC_FOR_YEAR end CONT_TRAFIC_FOR_YEAR
from(
 select distinct 
  xdate AS_ON_DATE,            
  round(nvl((SELECT SUM(NVL(QTY_MT,0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CAR_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE =xdate),0)) +
  round(nvl((SELECT SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE =xdate),0)) *15 
 +nvl((select SUM (cargo_tonnage) from vs_td_service_lighterage
where to_date(OPERATION_DATE,'dd/mm/rrrr')=to_date(xdate,'dd/mm/rrrr')),0) TOT_TRAFIC_ON_DATE,
round(
((nvl((SELECT SUM(NVL(QTY_MT,0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CAR_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE BETWEEN FIRST_DATE AND xdate),0)
 +
 (round(nvl((SELECT SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE BETWEEN FIRST_DATE AND xdate),0)) *15)
  +nvl((select SUM (cargo_tonnage) from vs_td_service_lighterage
where  to_date(OPERATION_DATE,'dd/mm/rrrr') BETWEEN FIRST_DATE AND xdate),0)
 ) /100000),2)   TOT_TRAFIC_FOR_MNTH, 
  round(
 ((nvl((SELECT SUM(NVL(QTY_MT,0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CAR_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE BETWEEN first_date_year AND xdate),0)
 +
 (round(nvl((SELECT SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE BETWEEN first_date_year AND xdate),0)) *15)
   +nvl((select SUM (cargo_tonnage) from vs_td_service_lighterage
where  to_date(OPERATION_DATE,'dd/mm/rrrr') BETWEEN first_date_year AND xdate),0)
 ) /100000),2)  TOT_TRAFIC_FOR_YEAR,   
  round(nvl((SELECT SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE =xdate),0)) CONT_TRAFIC_ON_DATE ,
round((nvl((SELECT SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE BETWEEN FIRST_DATE AND xdate),0)),2)  CONT_TRAFIC_FOR_MNTH , 
round((nvl((SELECT SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND LOGSHEET_DATE BETWEEN first_date_year AND xdate),0)),2) CONT_TRAFIC_FOR_YEAR    
  from
  (select to_date('01/04/'||to_char(TO_DATE(P_AS_ON_DATE,'DD/MM/RRRR'),'rrrr'),'dd/mm/rrrr') first_date_year,
   LAST_DAY(ADD_MONTHS(TO_DATE(P_AS_ON_DATE,'DD/MM/RRRR'),-1))+1 FIRST_DATE,
          LAST_DAY(ADD_MONTHS(TO_DATE(P_AS_ON_DATE,'DD/MM/RRRR'),-1))+1 + rownum -1 xdate
  from all_objects
  where rownum <= 
  last_DAY(TO_DATE(P_AS_ON_DATE,'DD/MM/RRRR'))-(LAST_DAY(ADD_MONTHS(TO_DATE(P_AS_ON_DATE,'DD/MM/RRRR'),-1))+1) +1
  ) X
  ORDER BY x.xdate 
  );
     
     
    
END; 
/

