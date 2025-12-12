CREATE OR REPLACE PROCEDURE "RPT_GN051_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
P_YEAR_MONTH            IN          varchar2
)
is
begin
 OPEN P_RECORDSET FOR
   select substr(p_year_month,1,4) tran_year,
   case when substr(p_year_month,5,2) = '01' then
        'January'
       when substr(p_year_month,5,2) = '02' then
        'February' 
       when substr(p_year_month,5,2) = '03' then
        'March'  
       when substr(p_year_month,5,2) = '04' then
        'April' 
       when substr(p_year_month,5,2) = '05' then
        'May' 
       when substr(p_year_month,5,2) = '06' then
        'June'         
       when substr(p_year_month,5,2) = '07' then
        'July' 
       when substr(p_year_month,5,2) = '08' then
        'August' 
       when substr(p_year_month,5,2) = '09' then
        'September' 
       when substr(p_year_month,5,2) = '10' then
        'October' 
       when substr(p_year_month,5,2) = '11' then
        'November' 
       when substr(p_year_month,5,2) = '12' then
        'December'        
      else
         null
    end tran_month,   AGENT_CUSTOMER_ID,AGENT_NAME,tot_bal_amt
from
(select  
   AGENT_CUSTOMER_ID,AGENT_NAME,SUM(NVL(TOT_BAL_AMT,0)) tot_bal_amt 
FROM
( 
SELECT AGENT_CUSTOMER_ID,AGENT_NAME,SUM(NVL(BALANCE_AMT,0))  TOT_BAL_AMT
FROM GN_ALL_MOD_AGENT_CUR_AC_VW
WHERE YEAR_MONTH <= P_YEAR_MONTH
AND SUBSTR(REF_CFS_NO,-3) IN ('PDS','PLT','BHC','ANC','LGT','PLO','TUG','WTS')
AND BALANCE_AMT <> 0
GROUP BY AGENT_CUSTOMER_ID,AGENT_NAME
UNION ALL
SELECT AGENT_CUSTOMER_ID,AGENT_NAME,SUM(NVL(BALANCE_AMT,0)) TOT_BAL_AMT
FROM GN_ALL_MOD_AGENT_CUR_AC_VW
WHERE YEAR_MONTH <= P_YEAR_MONTH
AND SUBSTR(REF_CFS_NO,-3) IN ('MSC')
AND REF_CFS_NO IN (SELECT MISC_CFS_NO FROM VS_T_MISC_ASS WHERE MARINE_TRAFIC_FLAG = 'M')
AND BALANCE_AMT <> 0
GROUP BY AGENT_CUSTOMER_ID,AGENT_NAME
)
GROUP BY AGENT_CUSTOMER_ID,AGENT_NAME
)
ORDER BY 4;

end; 
/

