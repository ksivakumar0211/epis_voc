CREATE OR REPLACE PROCEDURE "RPT_CH034_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date         varchar2 default null,
p_to_date           varchar2 default null
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_CH034_TEMP
  where to_date(REP_DT,'DD-MM-RRRR') between to_date(p_from_date,'DD-MM-RRRR') and to_date(p_to_date,'DD-MM-RRRR');
    
end ; 
/

