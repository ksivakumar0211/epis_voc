CREATE OR REPLACE PROCEDURE "RPT_GN054_PROC" (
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
    end tran_month, MODULE,ZONE_ID,ZONE,GL_CODE,GL_DESCRIPTION,
DEBIT_AMT ,CREDIT_AMT 
from
(    
select x.MODULE,x.ZONE_ID,x.ZONE,x.GL_CODE,y.GL_DESCRIPTION,
DEBIT_AMT ,CREDIT_AMT 
FROM
( 
SELECT X_TYPE module,nvl(ZONE_ID,'ZONE/2') ZONE_ID,ZONE,GL_CODE,
SUM(NVL(DEBIT_AMT,0))  DEBIT_AMT,SUM(NVL(CREDIT_AMT,0))  CREDIT_AMT
FROM GN_ALL_MOD_AGENT_DR_CR_VW
WHERE YEAR_MONTH <= p_year_month
and X_TYPE = 'TRF'
GROUP BY X_TYPE,nvl(ZONE_ID,'ZONE/2'),ZONE,GL_CODE) x,GN_M_GL y
where x.gl_code = y.gl_code
);
 
 
/*select substr(p_year_month,1,4) tran_year,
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
    end tran_month, service_type,GL_CODE,GL_DESCRIPTION,
DEBIT_AMT ,CREDIT_AMT 
from
( 
 SELECT x.service_type,x.GL_CODE,y.GL_DESCRIPTION,
SUM(NVL(x.DEBIT_AMT,0)) DEBIT_AMT,SUM(NVL(x.CREDIT_AMT,0)) CREDIT_AMT
FROM
( 
SELECT substr(ref_cfs_no,-3) service_type,GL_CODE,
0  DEBIT_AMT,SUM(NVL(TOT_ASS_AMT,0))  CREDIT_AMT
FROM GN_ALL_MOD_AGENT_CUR_AC_VW
WHERE YEAR_MONTH <= P_YEAR_MONTH
AND SUBSTR(REF_CFS_NO,-3) NOT IN ('PDS','PLT','BHC','ANC','LGT','PLO','TUG','WTS')
GROUP BY substr(ref_cfs_no,-3),GL_CODE
UNION ALL
SELECT substr(ref_cfs_no,-3) service_type,GL_CODE,
0  DEBIT_AMT,SUM(NVL(TOT_ASS_AMT,0))  CREDIT_AMT
FROM GN_ALL_MOD_AGENT_CUR_AC_VW
WHERE YEAR_MONTH <= P_YEAR_MONTH
AND SUBSTR(REF_CFS_NO,-3) IN ('MSC')
AND REF_CFS_NO IN (SELECT MISC_CFS_NO FROM VS_T_MISC_ASS WHERE MARINE_TRAFIC_FLAG = 'T')
GROUP BY substr(ref_cfs_no,-3),GL_CODE
) x,GN_M_GL y
where x.gl_code = y.gl_code
GROUP BY x.service_type,x.GL_CODE,y.GL_DESCRIPTION
);*/

end; 
/

