CREATE OR REPLACE PROCEDURE "RPT_VS048_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
p_start_date     varchar2,
p_end_date       varchar2,
p_zone_id       varchar2
)
is
begin
 OPEN P_RECORDSET FOR 
    select * from CFS_NOT_BILLED_FOR_MARINE
    where to_date(CFS_DT,'DD-MM-RRRR') between to_date(p_start_date,'DD-MM-RRRR') and to_date(p_end_date,'DD-MM-RRRR')
    and zone_id = p_zone_id; 
end ; 
/

