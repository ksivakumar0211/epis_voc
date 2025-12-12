CREATE OR REPLACE PROCEDURE           "RPT_PO011_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_MONTH_YEAR IN VARCHAR2
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
           SELECT srno "ROW_NUM",ITEM, REVENUE_AMOUNT, REVENUE_DATE,
          CASE WHEN to_char(REVENUE_DATE,'rrrr')=to_number(substr(P_MONTH_YEAR,3,4)) - 1 THEN
          'PREVIOUS YEAR '||'('|| replace(to_char(REVENUE_DATE,'Month')||', '||to_char(REVENUE_DATE,'rrrr'),' ') ||')'
          WHEN to_char(REVENUE_DATE,'rrrr')=to_number(substr(P_MONTH_YEAR,3,4)) THEN
          'CURRENT YEAR '||'('||replace(to_char(REVENUE_DATE,'Month')||', '||to_char(REVENUE_DATE,'rrrr'),' ')||')'
          END MONTH_YEAR_DESC
          FROM RPT_PO011_TEMP
          WHERE to_char(REVENUE_DATE,'MM')=substr(P_MONTH_YEAR,1,2)
          and to_number(to_char(REVENUE_DATE,'rrrr')) between to_number(substr(P_MONTH_YEAR,3,4)) - 1 and to_number(substr(P_MONTH_YEAR,3,4))
          order by to_char(REVENUE_DATE,'rrrr') ;

END; 
/

