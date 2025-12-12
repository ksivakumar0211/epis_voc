CREATE OR REPLACE PROCEDURE "RPT_VS076_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_startdate varchar2,
p_enddate varchar2,
p_subreport_id number)
IS
BEGIN
if p_subreport_id=1 then
     OPEN P_RECORDSET FOR
        Select vw.SL, vw.MOV, vw.PILOT_CD, vw.PILOT, vw.VESSEL_NO, vw.MT_MV, initcap(vw.VESSEL_NAME) VESSEL_NAME, ceil(vw.LOA_METER) LOA_METER, vw.PILOT_BOARD_DT,
        vw.OUT_TIME, vw.IN_TIME, vw.PILOT_WORK_COMPL_DT, COLD_MOVE, DRAUGHT_TEN, vw.REMARKS
        from VS_MOVEMENT_CERTF_VW vw
        where to_date(vw.BOARD_DT,'dd-mm-rrrr') between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')
        order by vw.PILOT,vw.PILOT_BOARD_DT;
elsif p_subreport_id=2 then
     OPEN P_RECORDSET FOR
              Select plt.PILOT_CD, plt.PILOT_NM,
(Select count(*) from VS_T_IW_PILOTAGE_CERTF iw where iw.PILOT_CD = plt.PILOT_CD and to_date(iw.PILOT_BOARD_DT,'dd-mm-rrrr')
between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) as INWARD,
(Select count(*) from VS_T_OW_PILOTAGE_CERTF iw where iw.PILOT_CD = plt.PILOT_CD and to_date(iw.PILOT_BOARD_DT,'dd-mm-rrrr')
between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) as OUTWARD,
(Select count(*) from VS_T_SHIFT_PILOTAGE_CERTF iw where iw.PILOT_CD = plt.PILOT_CD and to_date(iw.PILOT_BOARD_DT,'dd-mm-rrrr')
between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) as SHIFTING,
'' TOTAL,
(Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and iw.LOA>=183 and to_date(iw.MOV_DT,'dd-mm-rrrr')
between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) as OVER_600,
 case when plt.MAN_CODE = 'P'
   then (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and iw.LOA<183
      and (to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('22:00','hh24:mi') and to_date('23:59','hh24:mi')
      or to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
      and (to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('22:00','hh24:mi') and to_date('23:59','hh24:mi')
      or to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
      and to_date(iw.MOV_DT,'dd-mm-rrrr') between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr'))
   else
     (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and iw.LOA<183
     and (to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('18:00','hh24:mi') and to_date('23:59','hh24:mi')
     or to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
     and (to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('18:00','hh24:mi') and to_date('23:59','hh24:mi')
     or to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
     and to_date(iw.MOV_DT,'dd-mm-rrrr') between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) 
 end NT_MVT_BELOW_600, 
 case when plt.MAN_CODE = 'P'
   then 
      (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and iw.LOA>=183
      and (to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('22:00','hh24:mi') and to_date('23:59','hh24:mi')
      or to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
      and (to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('22:00','hh24:mi') and to_date('23:59','hh24:mi')
      or to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
      and to_date(iw.MOV_DT,'dd-mm-rrrr') between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) 
  else 
      (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and iw.LOA>=183
      and (to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('18:00','hh24:mi') and to_date('23:59','hh24:mi')
      or to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
      and (to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('18:00','hh24:mi') and to_date('23:59','hh24:mi')
      or to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
      and to_date(iw.MOV_DT,'dd-mm-rrrr') between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr'))    
 end NT_MVT_ABOVE_600,
'' TOTAL_NIGHT_MVT,
(Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD  
and to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('06:00','hh24:mi') and to_date('17:59','hh24:mi')
--and to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('06:00','hh24:mi') and to_date('17:59','hh24:mi')
and to_date(iw.MOV_DT,'dd-mm-rrrr') between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) as DAY_MOVEMENT,
plt.MAN_CODE,
(Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and iw.COLD_MOVE_FLAG = 'C' and to_date(iw.MOV_DT,'dd-mm-rrrr')
between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) as COLD_MOVE,
(Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and greatest(iw.DRAUGHT_FWD,iw.DRAUGHT_AFT) >='10.9' and to_date(iw.MOV_DT,'dd-mm-rrrr')
between to_date(p_startdate,'dd-mm-rrrr') and to_date(p_enddate,'dd-mm-rrrr')) as DRAUGHT_AFT
from VS_M_PILOT plt
where plt.DEL_FLAG = 'N'
order by plt.PILOT_NM;
end if;
END; 
/

