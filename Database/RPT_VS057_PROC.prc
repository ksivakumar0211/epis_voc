CREATE OR REPLACE PROCEDURE           "RPT_VS057_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_BILL_FROM_DATE IN VARCHAR2,
           P_BILL_TO_DATE IN VARCHAR2
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
           SELECT * FROM RPT_VS057_TEMP
            where  to_date(BILL_DATE,'dd-mm-rrrr') >= to_date(P_BILL_FROM_DATE,'dd-mm-rrrr') 
            and to_date(BILL_DATE,'dd-mm-rrrr') <= to_date(P_BILL_TO_DATE,'dd-mm-rrrr') ;
END; 
/

