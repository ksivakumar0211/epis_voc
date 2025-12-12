CREATE OR REPLACE PROCEDURE "RPT_CH035_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_mnth_yr         varchar2 default null
)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_CH035_TEMP
  where to_char(DATE_REP,'mm rrrr') = p_mnth_yr;
    
end ; 
/

