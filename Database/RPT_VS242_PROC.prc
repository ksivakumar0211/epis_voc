CREATE OR REPLACE PROCEDURE         "RPT_VS242_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           p_startdate IN VARCHAR2,
           p_enddate IN VARCHAR2
                           )
IS
l_startdate date := to_date(replace(p_enddate,'20-','01-'),'dd-mm-rrrr');
l_enddate date := last_day(to_date(p_enddate,'dd-mm-rrrr'));
BEGIN
     OPEN P_RECORDSET FOR
           select PILOT_CD ,   PILOT_NM  ,  
        DAY_MOVE, DAY_MOVE*(select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY ='vs.pilotageInctv.perAct.dayMov')  DAY_MOVE_AMT ,   
        NIGHT_MOVE , NIGHT_MOVE*(select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY ='vs.pilotageInctv.perAct.nightMov')  NIGHT_MOVE_AMT ,  
        DAY_COLD_MOVE ,  DAY_COLD_MOVE*(select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY ='vs.pilotageInctv.perAct.dayColdMov')  DAY_COLD_MOVE_AMT , 
        NIGHT_COLD_MOVE, NIGHT_COLD_MOVE*(select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY ='vs.pilotageInctv.perAct.nightColdMov')  NIGHT_COLD_AMT ,    
        ALLOW_DISMBARK    , ALLOW_DISMBARK*(select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY ='vs.pilotageInctv.perAct.disembark')  ALLOW_DISMBARK_AMT ,
        DRAUGHT_TNINE_ABOVE, DRAUGHT_TNINE_ABOVE*(select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY ='vs.pilotageInctv.perAct.above109')  DRAUGHT_TNINE_ABOVE_AMT 
         from 
        (
        Select plt.PILOT_CD, plt.PILOT_NM,
        (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD  
        and to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('06:00','hh24:mi') and to_date('17:59','hh24:mi')
        and to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('06:00','hh24:mi') and to_date('17:59','hh24:mi')
        and to_date(iw.MOV_DT,'dd-mm-rrrr') between l_startdate and l_enddate) as DAY_MOVE,
        (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD --and iw.LOA<600 
        and (to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('18:00','hh24:mi') and to_date('23:59','hh24:mi')
        or to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
        and (to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('18:00','hh24:mi') and to_date('23:59','hh24:mi')
        or to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
        and to_date(iw.MOV_DT,'dd-mm-rrrr') between l_startdate and l_enddate) as NIGHT_MOVE,
        (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD  and iw.COLD_MOVE_FLAG = 'C'
        and to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('06:00','hh24:mi') and to_date('17:59','hh24:mi')
        and to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('06:00','hh24:mi') and to_date('17:59','hh24:mi')
        and to_date(iw.MOV_DT,'dd-mm-rrrr') between l_startdate and l_enddate) as DAY_COLD_MOVE,
        (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and iw.COLD_MOVE_FLAG = 'C'
        and (to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('18:00','hh24:mi') and to_date('23:59','hh24:mi')
        or to_date(iw.PILOT_BOARDING,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
        and (to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('18:00','hh24:mi') and to_date('23:59','hh24:mi')
        or to_date(iw.PILOT_DISEMBARK,'hh24:mi') between to_date('00:01','hh24:mi') and to_date('05:59','hh24:mi'))
        and to_date(iw.MOV_DT,'dd-mm-rrrr') between l_startdate and l_enddate) as NIGHT_COLD_MOVE,
        0 AS ALLOW_DISMBARK,
        (Select count(*) from VS_PILOTAGE_CERTF_VW iw where iw.PILOT_CD = plt.PILOT_CD and iw.DRAUGHT_AFT >='10.9' and to_date(iw.MOV_DT,'dd-mm-rrrr') 
        between l_startdate and l_enddate) as DRAUGHT_TNINE_ABOVE
        from VS_M_PILOT plt
        where plt.DEL_FLAG = 'N'
        and plt.MAN_CODE = 'C'
        );
        
END; 
/

