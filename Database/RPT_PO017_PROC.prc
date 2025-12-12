CREATE OR REPLACE PROCEDURE           "RPT_PO017_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           f_yr IN VARCHAR2
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
           SELECT * FROM RPT_PO017_TEMP
          where CUR_YR_MONTH = f_yr
          ORDER BY SL_NO;
END; 
/

