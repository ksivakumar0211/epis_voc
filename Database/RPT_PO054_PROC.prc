CREATE OR REPLACE PROCEDURE "RPT_PO054_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           p_to_date varchar2 default null
                           )
IS 
--Annual 
BEGIN
    /* OPEN P_RECORDSET FOR
          SELECT * FROM RPT_PO054_TEMP g
          WHERE TO_DATE(g.T_DATE,'dd-mm-rrrr') <= TO_DATE(p_to_date,'dd-mm-rrrr')
           ;*/
    
 OPEN P_RECORDSET FOR
 select 
  MONTH,
  nvl(TOTAL_TRAFFIC_FOR_MONTH_ACT,0) TOTAL_TRAFFIC_FOR_MONTH_ACT  ,
  TOTAL_TRAFFIC_FOR_MONTH_ACT_PR, 
  TOTAL_TRAFFIC_FOR_MONTH_TAR   ,
  case when nvl(TOTAL_TRAFFIC_FOR_MONTH_ACT,0) =0 then 0.00 else nvl(TOTAL_TRAFFIC_UPTO_MONTH_ACT,0.00)  end TOTAL_TRAFFIC_UPTO_MONTH_ACT,
  TOTAL_TRAFFIC_UPTO_MONTH_ACT_P,
  TOTAL_TRAFFIC_UPTO_MONTH_TAR  ,
  case when nvl(TOTAL_TRAFFIC_FOR_MONTH_ACT,0) =0 then 0.00 else round(((TOTAL_TRAFFIC_UPTO_MONTH_ACT-TOTAL_TRAFFIC_UPTO_MONTH_TAR)*100/TOTAL_TRAFFIC_UPTO_MONTH_TAR)) end TOTAL_TRAFFIC_PERC,
  nvl(CONT_TRAFFIC_FOR_MONTH_ACT,0) CONT_TRAFFIC_FOR_MONTH_ACT,
  CONT_TRAFFIC_FOR_MONTH_ACT_PR,
  CONT_TRAFFIC_FOR_MONTH_TAR    ,
  case when nvl(TOTAL_TRAFFIC_FOR_MONTH_ACT,0) =0 then 0.00 else CONT_TRAFFIC_UPTO_MONTH_ACT end CONT_TRAFFIC_UPTO_MONTH_ACT  ,
  CONT_TRAFFIC_UPTO_MONTH_ACT_P,
  CONT_TRAFFIC_UPTO_MONTH_TAR   ,
  case when nvl(TOTAL_TRAFFIC_FOR_MONTH_ACT,0) =0 then 0.00 else round(((CONT_TRAFFIC_UPTO_MONTH_ACT-CONT_TRAFFIC_UPTO_MONTH_TAR)*100/CONT_TRAFFIC_UPTO_MONTH_TAR)) end  CONT_TRAFFIC_PERC             ,
  T_DATE                        
  from
  (
 select lpad(MM||YEAR,6,'0'),
 '01/'||lpad(to_char(to_date(p_to_date,'dd/mm/rrrr'),'mm')||'/'||YEAR,7,'0') ddx,
 to_date('01/'||lpad(mm||'/'||YEAR,7,'0'),'dd/mm/rrrr') dd,
  YEARMONTH MONTH                         ,
to_char(round(((SELECT SUM(qty_MT)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CAR_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND TO_CHAR(LOGSHEET_DATE,'mmrrrr') =lpad(MM||YEAR,6,'0'))
+ nvl((select SUM (cargo_tonnage) from vs_td_service_lighterage
where to_char(to_date(OPERATION_DATE,'dd/mm/rrrr'),'mmrrrr') =lpad(MM||YEAR,6,'0')),0)
+
  (round(nvl((SELECT SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND TO_CHAR(LOGSHEET_DATE,'mmrrrr') =lpad(MM||YEAR,6,'0')),0)) *15)
 )/100000,2))   TOTAL_TRAFFIC_FOR_MONTH_ACT   ,
 (select PREV_TONNAGE from RPT_MONTHWISE_EX_STATEMENT where MONTH_YEAR=lpad(MM||'/'||YEAR,7,'0') ) TOTAL_TRAFFIC_FOR_MONTH_ACT_PR,
 (select TARGET_TONNAGE from RPT_MONTHWISE_EX_STATEMENT where MONTH_YEAR=lpad(MM||'/'||YEAR,7,'0') ) TOTAL_TRAFFIC_FOR_MONTH_TAR   ,
 round(((SELECT SUM(qty_MT)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CAR_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND TO_date(LOGSHEET_DATE,'dd/mm/rrrr') between to_date('01/04/'||YEAR,'dd/mm/rrrr') 
 and last_day(to_date('01/'||lpad(MM||'/'||YEAR,7,'0'),'dd/mm/rrrr')))
 +
 (round(nvl((SELECT SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
  AND TO_date(LOGSHEET_DATE,'dd/mm/rrrr') between to_date('01/04/'||YEAR,'dd/mm/rrrr') 
 and last_day(to_date('01/'||lpad(MM||'/'||YEAR,7,'0'),'dd/mm/rrrr'))),0)) *15)
 +
 nvl((select SUM (cargo_tonnage) from vs_td_service_lighterage
where to_date(OPERATION_DATE,'dd/mm/rrrr') between to_date('01/04/'||YEAR,'dd/mm/rrrr') 
 and last_day(to_date('01/'||lpad(MM||'/'||YEAR,7,'0'),'dd/mm/rrrr'))
),0)
 )/100000,2) TOTAL_TRAFFIC_UPTO_MONTH_ACT  ,
  (select sum(PREV_TONNAGE) from RPT_MONTHWISE_EX_STATEMENT where (substr(MONTH_YEAR,1,2) <= MM and substr(MONTH_YEAR,-4) <= YEAR) or (substr(MONTH_YEAR,1,2) > MM and substr(MONTH_YEAR,-4) < YEAR) ) TOTAL_TRAFFIC_UPTO_MONTH_ACT_P,
 (select sum(TARGET_TONNAGE) from RPT_MONTHWISE_EX_STATEMENT where (substr(MONTH_YEAR,1,2) <= MM and substr(MONTH_YEAR,-4) <= YEAR) or (substr(MONTH_YEAR,1,2) > MM and substr(MONTH_YEAR,-4) < YEAR) ) TOTAL_TRAFFIC_UPTO_MONTH_TAR,
 0 TOTAL_TRAFFIC_PERC            ,
 round((SELECT SUM(IA_TEUS+EA_TEUS+RA_TEUS)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND TO_CHAR(LOGSHEET_DATE,'mmrrrr') =lpad(MM||YEAR,6,'0')),2) CONT_TRAFFIC_FOR_MONTH_ACT    ,
  (select PREV_TONNAGE_CNT from RPT_MONTHWISE_EX_STATEMENT where MONTH_YEAR=lpad(MM||'/'||YEAR,7,'0') ) CONT_TRAFFIC_FOR_MONTH_ACT_PR,
 (select TARGET_TONNAGE_CNT from RPT_MONTHWISE_EX_STATEMENT where MONTH_YEAR=lpad(MM||'/'||YEAR,7,'0') ) CONT_TRAFFIC_FOR_MONTH_TAR   ,
 round((SELECT SUM(IA_TEUS+EA_TEUS+RA_TEUS)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 AND TO_date(LOGSHEET_DATE,'dd/mm/rrrr') between to_date('01/04/'||YEAR,'dd/mm/rrrr') 
 and last_day(to_date('01/'||lpad(MM||'/'||YEAR,7,'0'),'dd/mm/rrrr'))),2) CONT_TRAFFIC_UPTO_MONTH_ACT   ,
   (select sum(PREV_TONNAGE_CNT) from RPT_MONTHWISE_EX_STATEMENT where (substr(MONTH_YEAR,1,2) <= MM and substr(MONTH_YEAR,-4) <= YEAR) or (substr(MONTH_YEAR,1,2) > MM and substr(MONTH_YEAR,-4) < YEAR) ) CONT_TRAFFIC_UPTO_MONTH_ACT_P,
 (select sum(TARGET_TONNAGE_CNT) from RPT_MONTHWISE_EX_STATEMENT where (substr(MONTH_YEAR,1,2) <= MM and substr(MONTH_YEAR,-4) <= YEAR) or (substr(MONTH_YEAR,1,2) > MM and substr(MONTH_YEAR,-4) < YEAR) ) CONT_TRAFFIC_UPTO_MONTH_TAR,
 0 CONT_TRAFFIC_PERC             ,
 to_date(p_to_date,'dd/mm/rrrr') T_DATE
  from PO_FIN_YEAR_VW    
  where FISCAL_YEAR =  case when to_number(to_char(to_date(p_to_date,'dd/mm/rrrr'),'mm')) in (1,2,3) then to_number(to_char(to_date(p_to_date,'dd/mm/rrrr'),'rr')) else to_number(to_char(to_date(p_to_date,'dd/mm/rrrr'),'rr'))+1 end  
  order by FISCAL);       
           
           
END; 
/

