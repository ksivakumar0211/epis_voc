CREATE OR REPLACE PROCEDURE "HOLIDAY_NORMAL_DIV_PROC" (
 p_start_dt DATE,
 p_end_dt DATE,
 start_time varchar2,
 end_time varchar2
)
AS
 TYPE hour_list IS RECORD (
 st_date DATE,
 end_date DATE,
 night_hour NUMBER,
 normal_hour NUMBER,
 type_flg CHAR
 );

 TYPE hour_list_obj IS TABLE OF hour_list;

 hour_list_tab hour_list_obj;
 l_cnt NUMBER := 0;
 l_h_cnt NUMBER;
BEGIN
 hour_list_tab := hour_list_obj ();

 WHILE (p_start_dt + l_cnt <
 TO_DATE (TO_CHAR (p_end_dt, 'DD-MON-RRRR') || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 )
 )
 LOOP
 hour_list_tab.EXTEND ();

 IF TRUNC (p_start_dt + l_cnt) = TRUNC (p_end_dt)
 THEN
 IF TRUNC (p_start_dt) = TRUNC (p_end_dt)
 THEN
 SELECT COUNT (*)
 INTO l_h_cnt
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) = TRUNC (p_start_dt);

 IF l_h_cnt > 0 OR TO_CHAR (p_start_dt, 'D') = 1
 THEN
 hour_list_tab (hour_list_tab.LAST).st_date := p_start_dt;
 hour_list_tab (hour_list_tab.LAST).end_date := p_end_dt;
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL ((p_end_dt - p_start_dt) * 24);
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 hour_list_tab (hour_list_tab.LAST).type_flg := 'H';
 ELSE
 hour_list_tab (hour_list_tab.LAST).st_date := p_start_dt;
 hour_list_tab (hour_list_tab.LAST).end_date := p_end_dt;
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 VS_SERVICE_CALC_AMT_PKG.vs_day_night_val_fn (p_start_dt, p_end_dt,start_time,end_time, 'D');
 hour_list_tab (hour_list_tab.LAST).night_hour :=
 VS_SERVICE_CALC_AMT_PKG.vs_day_night_val_fn (p_start_dt, p_end_dt,start_time,end_time, 'N');
 hour_list_tab (hour_list_tab.LAST).type_flg := 'W';
 END IF;
 ELSE
 SELECT COUNT (*)
 INTO l_h_cnt
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) =
 TRUNC (TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 )
 );

 IF l_h_cnt > 0
 OR TO_CHAR (TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 'D'
 ) = 1
 THEN
 hour_list_tab (hour_list_tab.LAST).st_date :=
 TO_DATE ( TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).end_date := p_end_dt;
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL ( ( p_end_dt
 - TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 )
 )
 * 24
 );
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 hour_list_tab (hour_list_tab.LAST).type_flg := 'H';
 ELSE
 hour_list_tab (hour_list_tab.LAST).st_date :=
 TO_DATE ( TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).end_date := p_end_dt;
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 VS_SERVICE_CALC_AMT_PKG.vs_day_night_val_fn (TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 p_end_dt,start_time,end_time,
 'D'
 );
 hour_list_tab (hour_list_tab.LAST).night_hour :=
 VS_SERVICE_CALC_AMT_PKG.vs_day_night_val_fn (TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 p_end_dt,start_time,end_time,
 'N'
 );
 hour_list_tab (hour_list_tab.LAST).type_flg := 'W';
 END IF;
 END IF;
 ELSE
 IF l_cnt = 0
 THEN
 SELECT COUNT (*)
 INTO l_h_cnt
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) = TRUNC (p_start_dt);

 IF l_h_cnt > 0 OR TO_CHAR (p_start_dt, 'D') = 1
 THEN
 hour_list_tab (hour_list_tab.LAST).st_date := p_start_dt;
 hour_list_tab (hour_list_tab.LAST).end_date :=
 TO_DATE (TO_CHAR (p_start_dt, 'DD-MON-RRRR') || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 CEIL ( ( TO_DATE ( TO_CHAR (p_start_dt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 )
 - p_start_dt
 )
 * 24
 );
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 hour_list_tab (hour_list_tab.LAST).type_flg := 'H';
 ELSE
 hour_list_tab (hour_list_tab.LAST).st_date := p_start_dt;
 hour_list_tab (hour_list_tab.LAST).end_date :=
 TO_DATE (TO_CHAR (p_start_dt, 'DD-MON-RRRR') || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 VS_SERVICE_CALC_AMT_PKG.vs_day_night_val_fn (p_start_dt,
 TO_DATE ( TO_CHAR (p_start_dt,
 'DD-MON-RRRR'
 )
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 ),start_time,end_time,
 'D'
 );
 hour_list_tab (hour_list_tab.LAST).night_hour :=
 VS_SERVICE_CALC_AMT_PKG.vs_day_night_val_fn (p_start_dt,
 TO_DATE ( TO_CHAR (p_start_dt,
 'DD-MON-RRRR'
 )
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 ),start_time,end_time,
 'N'
 );
 hour_list_tab (hour_list_tab.LAST).type_flg := 'W';
 END IF;
 ELSE
 SELECT COUNT (*)
 INTO l_h_cnt
 FROM chlp_m_yearly_holiday_list
 WHERE TRUNC (holiday_date) =
 TRUNC (TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 )
 );

 IF l_h_cnt > 0
 OR TO_CHAR (TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 'D'
 ) = 1
 THEN
 hour_list_tab (hour_list_tab.LAST).st_date :=
 TO_DATE ( TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).end_date :=
 TO_DATE ( TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).normal_hour := 24;
 hour_list_tab (hour_list_tab.LAST).night_hour := 0;
 hour_list_tab (hour_list_tab.LAST).type_flg := 'H';
 ELSE
 hour_list_tab (hour_list_tab.LAST).st_date :=
 TO_DATE ( TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).end_date :=
 TO_DATE ( TO_CHAR (p_start_dt + l_cnt, 'DD-MON-RRRR')
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 );
 hour_list_tab (hour_list_tab.LAST).normal_hour :=
 VS_SERVICE_CALC_AMT_PKG.vs_day_night_val_fn (TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 ),start_time,end_time,
 'D'
 );
 hour_list_tab (hour_list_tab.LAST).night_hour :=
 VS_SERVICE_CALC_AMT_PKG.vs_day_night_val_fn (TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 00:00:00',
 'DD-MON-RRRR HH24:MI:SS'
 ),
 TO_DATE ( TO_CHAR (p_start_dt + l_cnt,
 'DD-MON-RRRR'
 )
 || ' 23:59:59',
 'DD-MON-RRRR HH24:MI:SS'
 ),start_time,end_time,
 'N'
 );
 hour_list_tab (hour_list_tab.LAST).type_flg := 'W';
 END IF;
 END IF;
 END IF;

 l_cnt := l_cnt + 1;
 END LOOP;
 
 forall i in hour_list_tab.first..hour_list_tab.last
insert into TEST_LIST values hour_list_tab(i);
 
END EPISVOC.holiday_normal_div_proc; 
/

