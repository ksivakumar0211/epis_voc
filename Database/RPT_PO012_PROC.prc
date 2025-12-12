CREATE OR REPLACE PROCEDURE "RPT_PO012_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           f_frm_dt IN VARCHAR2,
           f_to_dt IN VARCHAR2
                           )
IS
BEGIN
--Weekly Information For Monitoring Of Port Performance

--     OPEN P_RECORDSET FOR
--           SELECT * FROM RPT_PO012_TEMP
--          where TO_DATE(FRM_DT,'dd/mm/rrrr') =TO_DATE(f_frm_dt,'dd/mm/rrrr')
--          and TO_DATE(TO_DT,'dd/mm/rrrr') =TO_DATE(f_to_dt,'dd/mm/rrrr')
--          ORDER BY SL_NO;
                   
 OPEN P_RECORDSET FOR
  SELECT
  1 SL_NO,            
 'Traffic handled(in lakh tonnes)' PARTICULARS,      
  'NA' SUB_PARTICULARS  ,
  TO_DATE(f_frm_dt,'dd/mm/rrrr') FRM_DT,           
  TO_DATE(f_to_dt,'dd/mm/rrrr') TO_DT ,           
  get_fin_year_YY(f_frm_dt) CUR_YR,           
  get_fin_year_YY_PREV(get_fin_year_YY(f_frm_dt)) PREV_YR,          
  round(sum(WEIGHTTOT)/10000,2) CURR_YR_INF,      
  (select round(SUM(WEIGHTTOT)/10000,2)
  from PO_LOGSHEET_TON_HANDLED_YR_VW 
  where year=get_fin_year_YY_PREV(get_fin_year_YY(f_frm_dt))) PREV_YR_INF,      
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_date(LOGSHEET_DATE,'dd/mm/rrrr') between  to_date(f_frm_dt,'dd/mm/rrrr') and to_date(f_to_dt,'dd/mm/rrrr')) WEEK_AMT         
 from PO_LOGSHEET_TON_HANDLED_YR_VW a
 where year=get_fin_year_YY(f_frm_dt)
 group by year;         
          

END; 
/

