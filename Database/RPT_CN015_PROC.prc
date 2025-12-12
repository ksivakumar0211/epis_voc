CREATE OR REPLACE PROCEDURE "RPT_CN015_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_DATE IN VARCHAR2 default null
 )
IS
BEGIN
     OPEN P_RECORDSET FOR
           SELECT *  FROM RPT_CN015_TEMP
            WHERE to_date(DATE_TIME,'dd/mm/rrrr')= to_date(P_DATE,'dd/mm/rrrr')
            order by SL;            
END; 
/

