CREATE OR REPLACE PROCEDURE "RPT_PO123_VHL_BANNED_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
select VEHICLE_NO,AGENT_CODE,CFS_NO,BANDED_FROM_ON,BAND_REMARK
from PO_T_BANDED_VEHICLES where to_date(ENTRY_DATE,'DD-MM-RRRR') between 
to_date(p_from_date,'DD-MM-RRRR') and to_date(p_to_date,'DD-MM-RRRR')
and ZONE_ID = nvl((select zone_id from gn_active_session),ZONE_ID );
end ; 
/

