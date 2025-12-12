CREATE OR REPLACE PROCEDURE           "RPT_PO009_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_MONTH_YEAR IN VARCHAR2,
           P_SUB_REPORT_ID IN NUMBER
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
               SELECT rownum "ROW_NUM",COMMODITY, TARGET, ACTUAL,DATES,to_char(DATES,'Month')||', '||to_char(DATES,'rrrr') MONTH_YEAR_DESC
              FROM RPT_PO009_TEMP
              WHERE SUB_REPORT_ID =P_sub_report_id and to_char(DATES,'MM')||to_char(DATES,'rrrr')= P_MONTH_YEAR;

     /*
     if  P_SUB_REPORT_ID = 1 then
         OPEN P_RECORDSET FOR
               SELECT rownum "ROW_NUM",COMMODITY, TARGET, ACTUAL,DATES,to_char(DATES,'Month')||', '||to_char(DATES,'rrrr') MONTH_YEAR_DESC
              FROM RPT_PO009_TEMP
              WHERE SUB_REPORT_ID =P_sub_report_id and to_char(DATES,'MM')||to_char(DATES,'rrrr')= P_MONTH_YEAR;
     else
         OPEN P_RECORDSET FOR
               SELECT rownum "ROW_NUM",COMMODITY, TARGET, ACTUAL,DATES,to_char(DATES,'Month')||', '||to_char(DATES,'rrrr') MONTH_YEAR_DESC
              FROM RPT_PO009_TEMP
              WHERE SUB_REPORT_ID =P_sub_report_id and to_char(DATES,'MM')||to_char(DATES,'rrrr')= P_MONTH_YEAR;
     end if;
     */
END; 
/

