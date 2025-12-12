CREATE OR REPLACE PROCEDURE "RPT_PO082_PROC" 
(
    P_RECORDSET          OUT    SYS_REFCURSOR,
    p_fromdate                     VARCHAR2 ,
    p_todate                      VARCHAR2 
)
IS
BEGIN

OPEN P_RECORDSET FOR

  SELECT *
  FROM RPT_PO082_TEMP
  WHERE to_date(TRANS_DATE,'dd/mm/rrrr') BETWEEN TO_date(p_fromdate,'dd/mm/rrrr') AND to_date(p_todate,'dd/mm/rrrr');

END ; 
/

