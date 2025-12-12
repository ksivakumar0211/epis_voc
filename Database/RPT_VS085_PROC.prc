CREATE OR REPLACE PROCEDURE "RPT_VS085_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null,
p_movement_id   varchar2)
 
is

begin

If p_movement_id='BR' then 
OPEN P_RECORDSET FOR
     select a.VESSEL_NO, b.VESSEL_NAME, a.ACTUAL_TIME_IN ACTUAL_TIME, 
    (Select lt.MAN_LOC_CD from VS_MH_LOCMASTER lt where lt.LOCATION_CD = a.LOC_CD_TO) as LOC, 
     a.CREATED_ON
     from VS_TD_BERTH_ACTUAL a, VS_VSINFO_RPTVW b
    where a.VESSEL_NO = b.VESSEL_NO
    and a.MOVEMENT_TYPE = 'I'
    and a.ACTUAL_TIME_IN between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy')
    order by a.ACTUAL_TIME_IN, a.VESSEL_NO;
  elsif  p_movement_id='VC' then
    OPEN P_RECORDSET FOR
            select a.VESSEL_NO, b.VESSEL_NAME, a.ACTUAL_TIME_OUT ACTUAL_TIME,
            (Select lt.MAN_LOC_CD from VS_MH_LOCMASTER lt where lt.LOCATION_CD = a.LOC_CD_FROM) as LOC, 
             a.CREATED_ON
             from VS_TD_BERTH_ACTUAL a, VS_VSINFO_RPTVW b
            where a.VESSEL_NO = b.VESSEL_NO
            and a.MOVEMENT_TYPE = 'O'
            and a.ACTUAL_TIME_OUT between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy')
            order by a.ACTUAL_TIME_IN, a.VESSEL_NO;
  elsif  p_movement_id='SA' then
  OPEN P_RECORDSET FOR
            select sail.VESSEL_NO, vw.VESSEL_NAME, sail.SAILED_DATE ACTUAL_TIME,
(Select loc.MAN_LOC_CD from VS_TD_BERTH_ACTUAL ow, VS_MH_LOCMASTER loc where ow.LOC_CD_FROM = loc.LOCATION_CD
and ow.VESSEL_NO = sail.VESSEL_NO and ow.MOVEMENT_TYPE ='O') as LOC,
sail.CREATED_ON from VS_T_SAIL_OUT sail, VS_VSINFO_ENDR_VW vw
where sail.VESSEL_NO = vw.VESSEL_NO
and to_date(sail.SAILED_DATE,'dd-mm-rrrr') between to_date(p_from_date,'dd-mm-rrrr')  and to_date(p_to_date,'dd-mm-rrrr')
order by sail.SAILED_DATE, sail.VESSEL_NO;
elsif  p_movement_id='AN' then
OPEN P_RECORDSET FOR
select a.VESSEL_NO, b.VESSEL_NAME, a.ANCHORAGE_DT ACTUAL_TIME,
'OR' as LOC,
 a.CREATED_ON 
 from VS_T_VESSEL_ARRIVAL a, VS_VSINFO_RPTVW b
where a.VESSEL_NO = b.VESSEL_NO
and a.ANCHORAGE_DT between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy')
order by a.ANCHORAGE_DT, a.VESSEL_NO;
           
end if;           

  end; 
/

