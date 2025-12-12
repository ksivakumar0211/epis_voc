CREATE OR REPLACE PROCEDURE "RPT_GN056_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
P_FROM_DATE             IN          varchar2,
P_TO_DATE               IN          varchar2,
P_ZONE_ID               IN          varchar2
)
is
begin
 OPEN P_RECORDSET FOR
   SELECT ROWNUM DATA_ORDER,DATA_TYPE, DT,VESSEL_NAME,CALL_SIGN,AGENT_NAME, COUNTRY_NAME,PORT_OF_CALL,SPEED
FROM 
(

select 
case when data_type = 'EXPECTED'
then  1
when data_type = 'ARRIVAL'
then  2
when data_type = 'BERTHING'
then  3
else  4
end data_order,
data_type, dt, vessel_name, call_sign, agent_name, country_name, --next_port, last_port,
case when data_type = 'ARRIVAL'
then last_port
else next_port
end port_of_call,
speed
from 
(
select 'EXPECTED' data_type, to_char(vw.EXPECTED_ARRIVAL_DATE,'dd-mm-rrrr hh24:mi') dt, (vw.VESSEL_NAME||'/'||initcap(vw.CARGO_DESC)) vessel_name, 
vw.CALL_SIGN, initcap(vw.AGENT_NAME) AGENT_NAME,  initcap(vw.COUNTRY_NAME) COUNTRY_NAME, 
(select initcap(p.PORT_NM) from vs_m_port p where p.PORT_CD = vw.NEXT_PORT_CALL) next_port,
(select initcap(p.PORT_NM) from vs_m_port p where p.PORT_CD = vw.LAST_PORT) last_port,  
'' speed
 from vs_vsinfo_vw vw
where vw.ANC_DIRECT_BERTH_DT is null
and vw.EXPECTED_ARRIVAL_DATE > to_date('01-08-2013','dd-mm-rrrr')
and nvl(vw.ZONE_ID,'ZONE/1') = P_ZONE_ID
union
select 'ARRIVAL' data_type, to_char(arr.ANCHORAGE_DT,'dd-mm-rrrr hh24:mi') dt,  (vw.VESSEL_NAME||'/'||initcap(vw.CARGO_DESC)) vessel_name, 
vw.CALL_SIGN, initcap(vw.AGENT_NAME) AGENT_NAME,  initcap(vw.COUNTRY_NAME) COUNTRY_NAME, 
(select initcap(p.PORT_NM) from vs_m_port p where p.PORT_CD = vw.NEXT_PORT_CALL) next_port,
(select initcap(p.PORT_NM) from vs_m_port p where p.PORT_CD = vw.LAST_PORT) last_port,  
to_char(arr.VESSEL_SPEED) speed
 from vs_vsinfo_vw vw, VS_T_VESSEL_ARRIVAL arr
where arr.vessel_no = vw.vessel_no
and arr.ANCHORAGE_DT between to_date(P_FROM_DATE,'dd-mm-rrrr hh24:mi') and to_date(P_TO_DATE,'dd-mm-rrrr hh24:mi')
and nvl(vw.ZONE_ID,'ZONE/1') = P_ZONE_ID
union
select decode(a.to_location_cd,'LOC/65','ARRIVAL','BERTHING') data_type, to_char(min(a.start_dt),'dd-mm-rrrr hh24:mi') dt, 
 (vw.VESSEL_NAME||'/'||initcap(vw.CARGO_DESC)) vessel_name, 
vw.CALL_SIGN, initcap(vw.AGENT_NAME) AGENT_NAME,  initcap(vw.COUNTRY_NAME) COUNTRY_NAME, 
(select initcap(p.PORT_NM) from vs_m_port p where p.PORT_CD = vw.NEXT_PORT_CALL) next_port,
(select initcap(p.PORT_NM) from vs_m_port p where p.PORT_CD = vw.LAST_PORT) last_port,  
to_char(arr.VESSEL_SPEED) speed
 from table(vs_day_wise_berth_info) a, vs_vsinfo_vw vw, VS_T_VESSEL_ARRIVAL arr
where a.vessel_no = vw.vessel_no
and arr.vessel_no = a.vessel_no
and arr.vessel_no = vw.vessel_no
and a.vessel_no not in (select sa.VESSEL_NO from VS_T_SAIL_OUT sa where sa.SAILED_DATE <= to_date(P_TO_DATE,'dd-mm-rrrr hh24:mi') )
and nvl(vw.ZONE_ID,'ZONE/1') = P_ZONE_ID
and a.start_dt between to_date(P_FROM_DATE,'dd-mm-rrrr hh24:mi') and to_date(P_TO_DATE,'dd-mm-rrrr hh24:mi')
group by a.to_location_cd, (vw.VESSEL_NAME||'/'||initcap(vw.CARGO_DESC)), vw.CALL_SIGN, vw.AGENT_NAME,  vw.COUNTRY_NAME, vw.NEXT_PORT_CALL, vw.LAST_PORT, arr.VESSEL_SPEED
union
select 'DEPARTURE' data_type, to_char(sail.SAILED_DATE,'dd-mm-rrrr hh24:mi') dt,  (vw.VESSEL_NAME||'/'||initcap(vw.CARGO_DESC)) vessel_name, 
vw.CALL_SIGN, initcap(vw.AGENT_NAME) AGENT_NAME,  initcap(vw.COUNTRY_NAME) COUNTRY_NAME, 
(select initcap(p.PORT_NM) from vs_m_port p where p.PORT_CD = vw.NEXT_PORT_CALL) next_port,
(select initcap(p.PORT_NM) from vs_m_port p where p.PORT_CD = vw.LAST_PORT) last_port,  
'' speed
 from vs_vsinfo_vw vw, VS_T_SAIL_OUT sail
where sail.vessel_no = vw.vessel_no
and nvl(vw.ZONE_ID,'ZONE/1') = P_ZONE_ID
and sail.SAILED_DATE between to_date(P_FROM_DATE,'dd-mm-rrrr hh24:mi') and to_date(P_TO_DATE,'dd-mm-rrrr hh24:mi')
) talex
order by data_order, dt 
);
end; 
/

