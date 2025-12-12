CREATE OR REPLACE FUNCTION           "INCENTIVE_FOR_PORT" return number
AS
      l_avg_basic_pay                NUMBER;
      l_da                           NUMBER;
      l_processing_wage              NUMBER;
      --l_sql long;
begin

SELECT A.AVG_AMT into l_avg_basic_pay FROM
(SELECT SUM(AVG_AMT)/COUNT(*) AVG_AMT,EFFECTIVE_DT FROM CHLP_PAY_SCALES
GROUP BY EFFECTIVE_DT
ORDER BY EFFECTIVE_DT DESC) A
WHERE ROWNUM = 1;

select VALUE INTO l_da
from system_parameters 
WHERE DESCRIPTION = 'DEARNESS ALLOWANCE FOR INCENTIVE CALCULATION';

SELECT CHLP_GANG_WISE_INCENTIVE.calculate (REPLACE (REPLACE (text, 'AVG BASIC PAY', l_avg_basic_pay),
                                    'DA',
                                    l_da
                                   )
                          )
           INTO l_processing_wage
           FROM system_parameters
          WHERE description = 'PROCESSING WAGES FOR INCENTIVE CALCULATION';
   return l_processing_wage;
end; 
/

