CREATE OR REPLACE PROCEDURE "RPT_CN012_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           p_from_date IN VARCHAR2 default null,
           p_to_date IN VARCHAR2 default null
)
IS
BEGIN
     OPEN P_RECORDSET FOR
           select * from RPT_CN012_TEMP
           where to_date(R_DATE,'dd-mm-rrrr') between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
           ORDER BY R_DATE,VESSEL_NO;
END; 
/

