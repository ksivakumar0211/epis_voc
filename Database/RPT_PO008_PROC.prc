CREATE OR REPLACE PROCEDURE           "RPT_PO008_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_MONTH_YEAR IN VARCHAR2,
           P_sub_report_id in number
                           )
IS
BEGIN
if  P_sub_report_id = 1 then
     OPEN P_RECORDSET FOR
           SELECT COMMODITY, IMPORT, EXPORT, TRANS, DATES,to_char(DATES,'Month')||', '||to_char(DATES,'rrrr') month_year_desc  FROM RPT_PO008_TEMP where SUB_REPORT_ID =P_sub_report_id and to_char(DATES,'MM')||to_char(DATES,'rrrr')= P_MONTH_YEAR;
else
     OPEN P_RECORDSET FOR
           SELECT COMMODITY, IMPORT, EXPORT, TRANS, DATES,to_char(DATES,'Month')||', '||to_char(DATES,'rrrr') month_year_desc  FROM RPT_PO008_TEMP where SUB_REPORT_ID =P_sub_report_id and to_char(DATES,'MM')||to_char(DATES,'rrrr')= P_MONTH_YEAR;
end if;
END; 
/

