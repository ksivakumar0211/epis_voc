CREATE OR REPLACE PROCEDURE           "RPT_VS051_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null
)
is
begin

    OPEN P_RECORDSET FOR
    select * from RPT_VS051_TEMP
    where to_date(FROM_TIME,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
    ORDER BY VESSEL_NO;
end; 
/

