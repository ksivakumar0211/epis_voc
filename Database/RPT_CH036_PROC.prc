CREATE OR REPLACE PROCEDURE "RPT_CH036_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date         varchar2 default null,
p_to_date         varchar2 default null
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_CH036_TEMP
  where to_date(REP_DATE,'dd-mm-rrrr') between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy');
    
end ; 
/

