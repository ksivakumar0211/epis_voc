CREATE OR REPLACE PROCEDURE           "RPT_VS038_PROC" (
P_RECORDSET                 OUT         SYS_REFCURSOR,
from_date                   varchar2    default  null,
to_date                     varchar2    default  null
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_VS038_TEMP
   where to_date(BILL_DATE,'dd/mm/rrrr') between to_date(from_date,'dd/mm/rrrr') and to_date(to_date,'dd/mm/rrrr')
   ORDER BY BILL_DATE;
end; 
/

