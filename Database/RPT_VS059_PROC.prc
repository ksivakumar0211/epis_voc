CREATE OR REPLACE PROCEDURE           "RPT_VS059_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_FROM_DATE IN VARCHAR2,
           P_TO_DATE IN VARCHAR2
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
           SELECT * FROM RPT_VS059_TEMP
            where  to_date(SAILLING_TIME,'dd-mm-rrrr') >= to_date(P_FROM_DATE,'dd-mm-rrrr') 
            and to_date(SAILLING_TIME,'dd-mm-rrrr') <= to_date(P_TO_DATE,'dd-mm-rrrr') ;
END; 
/

