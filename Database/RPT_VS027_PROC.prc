CREATE OR REPLACE PROCEDURE "RPT_VS027_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
  Select (Select to_char(tug.TUG_TYPE||' '||tug.TUG_NM) from VS_M_TUG tug where tug.TUG_CD = a.TUG_CD) as TUG_NAME,
c.VESSEL_NO VESSEL_NO, c.VESSEL_NAME VESSEL_NAME, c.LOA_METER LOA,
(Select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where loc.LOCATION_CD = b.FROM_LOCATION_CD) as FROM_BERTH,
(Select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where loc.LOCATION_CD = b.TO_LOCATION_CD) as TO_BERTH,
(Select pt.PILOT_NM from VS_M_PILOT pt where pt.PILOT_CD = b.PILOT_CD) as PILOT_NAME,
a.START_DT PILOT_BOARDED_TIME,
a.END_DT PILOT_DISEMBARK_TIME,
round((a.END_DT - a.START_DT)*24,0) as DURATION_HR,mod((a.END_DT - a.START_DT)*24,1)*60 DURATION_MINUTE,
b.REMARKS as REMARKS,'Inward' MOVEMENT
from VS_TD_IW_PILOTAGE_CERTF a, VS_T_IW_PILOTAGE_CERTF b, VS_VSINFO_RPTVW c
where a.IW_PILOTAGE_CERTF_NO = b.IW_PILOTAGE_CERTF_NO
and b.VESSEL_NO = c.VESSEL_NO
and b.IW_PILOTAGE_CERTF_DT between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy')
union
Select (Select to_char(tug.TUG_TYPE||' '||tug.TUG_NM) from VS_M_TUG tug where tug.TUG_CD = a.TUG_CD) as TUG_NAME,
c.VESSEL_NO VESSEL_NO, c.VESSEL_NAME VESSEL_NAME, c.LOA_METER LOA,
(Select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where loc.LOCATION_CD = b.FROM_LOCATION_CD) as FROM_BERTH,
(Select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where loc.LOCATION_CD = b.TO_LOCATION_CD) as TO_BERTH,
(Select pt.PILOT_NM from VS_M_PILOT pt where pt.PILOT_CD = b.PILOT_CD) as PILOT_NAME,
a.START_DT PILOT_BOARDED_TIME,
a.END_DT PILOT_DISEMBARK_TIME,
round((a.END_DT - a.START_DT)*24,0) as DURATION_HR,mod((a.END_DT - a.START_DT)*24,1)*60 DURATION_MINUTE,
b.REMARKS as REMARKS,'Shifting' MOVEMENT
from VS_TD_SHIFT_PILOTAGE_CERTF a, VS_T_SHIFT_PILOTAGE_CERTF b, VS_VSINFO_RPTVW c
where a.SHIFT_PILOTAGE_CERTF_NO = b.SHIFT_PILOTAGE_CERTF_NO
and b.VESSEL_NO = c.VESSEL_NO
and b.SHIFT_PILOTAGE_CERTF_DT between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy')
UNION
Select (Select to_char(tug.TUG_TYPE||' '||tug.TUG_NM) from VS_M_TUG tug where tug.TUG_CD = a.TUG_CD) as TUG_NAME,
c.VESSEL_NO VESSEL_NO, c.VESSEL_NAME VESSEL_NAME, c.LOA_METER LOA,
(Select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where loc.LOCATION_CD = b.FROM_LOCATION_CD) as FROM_BERTH,
(Select loc.MAN_LOC_CD from VS_MH_LOCMASTER loc where loc.LOCATION_CD = b.TO_LOCATION_CD) as TO_BERTH,
(Select pt.PILOT_NM from VS_M_PILOT pt where pt.PILOT_CD = b.PILOT_CD) as PILOT_NAME,
a.START_DT PILOT_BOARDED_TIME,
a.END_DT PILOT_DISEMBARK_TIME,
round((a.END_DT - a.START_DT)*24,0) as DURATION_HR,mod((a.END_DT - a.START_DT)*24,1)*60 DURATION_MINUTE,
b.REMARKS as REMARKS,'Outward' MOVEMENT
from VS_TD_OW_PILOTAGE_CERTF a, VS_T_OW_PILOTAGE_CERTF b, VS_VSINFO_RPTVW c
where a.OW_PILOTAGE_CERTF_NO = b.OW_PILOTAGE_CERTF_NO
and b.VESSEL_NO = c.VESSEL_NO
and b.OW_PILOTAGE_CERTF_DT between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy');
end ; 
/

