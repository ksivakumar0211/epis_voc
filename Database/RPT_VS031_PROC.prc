CREATE OR REPLACE PROCEDURE           "RPT_VS031_PROC" (
P_RECORDSET                 OUT         SYS_REFCURSOR,
from_date                   varchar2    default  null,
to_date                     varchar2    default  null,
agent_nm                    varchar2    default  null
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_VS031_TEMP
   where to_date(TRANS_DT,'dd/mm/rrrr') between to_date(from_date,'dd/mm/rrrr') and to_date(to_date,'dd/mm/rrrr')
   and upper(PARTY_CD) = upper(agent_nm);
end; 
/

