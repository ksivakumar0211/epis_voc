CREATE OR REPLACE PROCEDURE "RPT_PO252_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_MONTH_YEAR IN VARCHAR2
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
           SELECT to_char(LOC_DATE,'Month RRRR') LOC_DATE_DESC , LOC_DATE,
           LOC_IS, LOC_VR, LOC_TOTAL
          FROM RPT_PO252_TEMP
          where to_char(LOC_DATE,'mmrrrr') =P_MONTH_YEAR;
END; 
/

