CREATE OR REPLACE PROCEDURE "RPT_CN011_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_DATE IN VARCHAR2 default null
)
IS
BEGIN
     OPEN P_RECORDSET FOR
           SELECT * FROM RPT_CN011_TEMP
          WHERE to_date(R_DATE,'dd-mm-rrrr')= to_date(P_DATE,'dd-mm-rrrr')
          ORDER BY YARD_CODE, CARGO_CD ;
END; 
/

