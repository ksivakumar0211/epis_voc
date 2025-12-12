CREATE OR REPLACE PROCEDURE "RPT_CN005_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_from_date               varchar2 default null,
p_to_date               varchar2 default null,
p_subreport_id       number,
p_shift                VARCHAR2 DEFAULT NULL )
is

begin

/*
             case when TO_CHAR (a.CFS_DATE,'AM')='AM' and SHIFT_CODE=3 then
             trunc(a.CFS_DATE)-1
             else trunc(a.CFS_DATE) end=to_date(P_date,'DD/MM/RRRR')
*/

delete from ct_in_reg_temp;
insert into ct_in_reg_temp values(to_date(p_from_date,'dd/mm/rrrr') ,to_date(p_to_date,'dd/mm/rrrr') ,p_shift);
if p_subreport_id=1 then
-----------------------------------
delete from RPT_CN005_PROC_TAB;

insert into RPT_CN005_PROC_TAB 
   select /*Sl_No,*/chit_no,Container,Type,Agent_NAME,Line_name,Cargo,Vehicle_No,QUANTITY,Packages,Destination,
   to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi') Gate_In_Date_Time,shift_no,liner,Agent    
from
(
select nvl(sap_line_cd,sical_line_code) liner,A.PARTY_CD Agent,/*rownum Sl_No,*/chit_no,CONTAINER_NO Container,decode(CONTAINER_SIZE || LOADING_STATUS,'20Load','20L','20Empty','20E','40Load','40L','40Empty','40E',
                                                                                               'Above 40Load', 'A40L','A40E') Type,
         AGENT_NM Agent_NAME,SICAL_LINE_NAME Line_NAME,
        nvl((select CARGO_CD_DESC from VS_M_CARGOMST C where A.CARGO_CODE = C.CARGO_CD),A.CARGO_CODE) Cargo,
        VEHICLE_NO Vehicle_No,QUANTITY,Bags Packages,LOCATION_NAME Destination,to_char(GATE_IN_DATE_TIME,'dd/mm/yyyy HH24:MI') Gate_In_Date_Time,
        case
        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 06:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||'
                                                                              14:00','dd/mm/rrrr hh24:mi')) then 1
        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 14:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||'
                                                                              22:00','dd/mm/rrrr hh24:mi')) then 2
        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 22:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME + 1) ||'
                                                                              06:00','dd/mm/rrrr hh24:mi')) then 3
        end shift_no          
 from   ct_t_container_in_port_area A, VS_MH_LOCMASTER B,-- VS_M_CARGOMST C, 
 PO_MH_AGENT D
 where  A.TO_LOC_ID = B.LOCATION_CD
 --and    A.CARGO_CODE = C.CARGO_CD
 and    A.PARTY_CD = D.PARTY_CD  
  )
 where --trunc(to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi')) between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
  CASE  --Post go live issue --start
   WHEN TO_CHAR (to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi'), 'AM') = 'AM'
   AND nvl(shift_no,3) = 3
    THEN TRUNC (to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi') - 1)
    ELSE TRUNC(to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi'))
    END --Post go live issue --end
   between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
 and   chit_no like '%GI'
 and   nvl(shift_no,3) = nvl(p_shift,nvl(shift_no,3))
 order by chit_no;
------------------------------------------------------------


OPEN P_RECORDSET FOR
   select /*Sl_No,*/chit_no,Container,Type,Agent,Liner,Cargo,Vehicle_No,QUANTITY,Packages,Destination,to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi') Gate_In_Date_Time,shift_no    
from
(
select /*rownum Sl_No,*/chit_no,CONTAINER_NO Container,decode(CONTAINER_SIZE || LOADING_STATUS,'20Load','20L','20Empty','20E','40Load','40L','40Empty','40E',
                                                                                               'Above 40Load', 'A40L','A40E') Type,
         AGENT_NM Agent,SICAL_LINE_NAME Liner,
        nvl((select CARGO_CD_DESC from VS_M_CARGOMST C where A.CARGO_CODE = C.CARGO_CD),A.CARGO_CODE) Cargo,
        VEHICLE_NO Vehicle_No,QUANTITY,Bags Packages,LOCATION_NAME Destination,to_char(GATE_IN_DATE_TIME,'dd/mm/yyyy HH24:MI') Gate_In_Date_Time,
        case
        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 06:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||'
                                                                              14:00','dd/mm/rrrr hh24:mi')) then 1
        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 14:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||'
                                                                              22:00','dd/mm/rrrr hh24:mi')) then 2
        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 22:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME + 1) ||'
                                                                              06:00','dd/mm/rrrr hh24:mi')) then 3
        end shift_no          
 from   ct_t_container_in_port_area A, VS_MH_LOCMASTER B,-- VS_M_CARGOMST C, 
 PO_MH_AGENT D
 where  A.TO_LOC_ID = B.LOCATION_CD
 --and    A.CARGO_CODE = C.CARGO_CD
 and    A.PARTY_CD = D.PARTY_CD  
  )
 where --trunc(to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi')) between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
  CASE  --Post go live issue --start
   WHEN TO_CHAR (to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi'), 'AM') = 'AM'
   AND nvl(shift_no,3) = 3
    THEN TRUNC (to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi') - 1)
    ELSE TRUNC(to_date(Gate_In_Date_Time,'dd/mm/rrrr hh24:mi'))
    END --Post go live issue --end
   between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
 and   chit_no like '%GI'
 and   nvl(shift_no,3) = nvl(p_shift,nvl(shift_no,3))
 order by chit_no;


elsif p_subreport_id=2 then
OPEN P_RECORDSET FOR
WITH sub_query AS 
     (SELECT   a.liner, a.line_name, a.TYPE, COUNT (a.type) cnt
FROM (SELECT * FROM RPT_CN005_PROC_TAB) A
--          FROM (SELECT chit_no, gate_in_date_time, sical_line_code liner,
--                       sical_line_name line_name,
--                       container_size || loading_status TYPE,
--                       container_size || loading_status type_count,
--        case
--        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 06:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||'
--                                                                              14:00','dd/mm/rrrr hh24:mi')) then 1
--        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 14:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||'
--                                                                              22:00','dd/mm/rrrr hh24:mi')) then 2
--        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 22:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME + 1) ||'
--                                                                              06:00','dd/mm/rrrr hh24:mi')) then 3
--        end shift_no          
--                  FROM ct_t_container_in_port_area) a, ct_in_reg_temp b
--         WHERE --TRUNC (a.gate_in_date_time)
--    CASE  --Post go live issue --start
--    WHEN TO_CHAR (to_date(a.Gate_In_Date_Time,'dd/mm/rrrr hh24:mi'), 'AM') = 'AM'
--    AND nvl(shift_no,3) = 3
--    THEN TRUNC (to_date(a.Gate_In_Date_Time,'dd/mm/rrrr hh24:mi') - 1)
--    ELSE TRUNC(to_date(a.Gate_In_Date_Time,'dd/mm/rrrr hh24:mi'))
--    END --Post go live issue --end        
--          BETWEEN  b.FROM_DT AND b.TO_DT
--           AND a.chit_no LIKE '%GI'
--           AND nvl(a.shift_no,3) = NVL (b.SHIFT, nvl(a.shift_no,3))
      GROUP BY a.liner, a.line_name, TYPE)
SELECT   q.liner, q.line_name,
         NVL ((SELECT cnt
                 FROM sub_query
                WHERE liner = q.liner
                  AND line_name = q.line_name
                  AND TYPE = '20E'),
              0
             ) e20,
         NVL ((SELECT cnt
                 FROM sub_query
                WHERE liner = q.liner
                  AND line_name = q.line_name
                  AND TYPE = '20L'),
              0
             ) l20,
         NVL ((SELECT cnt
                 FROM sub_query
                WHERE liner = q.liner
                  AND line_name = q.line_name
                  AND TYPE = '40E'),
              0
             ) e40,
         NVL ((SELECT cnt
                 FROM sub_query
                WHERE liner = q.liner
                  AND line_name = q.line_name
                  AND TYPE = '40L'),
              0
             ) l40,
         NVL (( SELECT cnt
                FROM sub_query
                where liner = q.liner
                AND line_name = q.line_name
                AND TYPE = 'A40E'),
              0
              ) a40e,
         NVL (( SELECT cnt
                FROM sub_query
                where liner = q.liner
                AND line_name = q.line_name
                AND TYPE = 'A40L'),
              0
              ) a40l     
    FROM sub_query q
GROUP BY q.liner, q.line_name;



elsif p_subreport_id=3 then
OPEN P_RECORDSET FOR     
   WITH sub_query AS
     (select Agent,Agent_Name,a.Type,count(a.type) cnt
     FROM (SELECT * FROM RPT_CN005_PROC_TAB) A
--          FROM (select chit_no,Gate_In_Date_Time,A.PARTY_CD Agent,B.AGENT_NM Agent_Name,CONTAINER_SIZE || LOADING_STATUS Type,CONTAINER_SIZE || LOADING_STATUS type_count,
--       case
--        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 06:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||'
--                                                                              14:00','dd/mm/rrrr hh24:mi')) then 1
--        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 14:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||'
--                                                                              22:00','dd/mm/rrrr hh24:mi')) then 2
--        when (GATE_IN_DATE_TIME between  TO_DATE(TRUNC(GATE_IN_DATE_TIME) ||' 22:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(GATE_IN_DATE_TIME + 1) ||'
--                                                                              06:00','dd/mm/rrrr hh24:mi')) then 3
--        end shift_no
--                  FROM ct_t_container_in_port_area A, po_mh_agent B
--where  A.party_cd = B.party_cd) a, ct_in_reg_temp b
--         WHERE --TRUNC (a.gate_in_date_time)
--    CASE  --Post go live issue --start
--    WHEN TO_CHAR (to_date(a.Gate_In_Date_Time,'dd/mm/rrrr hh24:mi'), 'AM') = 'AM'
--    AND nvl(a.shift_no,3) = 3
--    THEN TRUNC (to_date(a.Gate_In_Date_Time,'dd/mm/rrrr hh24:mi') - 1)
--    ELSE TRUNC(to_date(a.Gate_In_Date_Time,'dd/mm/rrrr hh24:mi'))
--    END --Post go live issue --end
--                  BETWEEN b.FROM_DT
--                      AND b.TO_DT
--           AND a.chit_no LIKE '%GI'
--           AND nvl(a.shift_no,3) = NVL (b.SHIFT, nvl(a.shift_no,3))
      GROUP BY a.Agent, a.Agent_name, TYPE)
SELECT   q.Agent, q.Agent_name,
         NVL ((SELECT cnt
                 FROM sub_query
                WHERE Agent = q.Agent
                  AND Agent_name = q.Agent_name
                  AND TYPE = '20E'),
              0
             ) e20,
         NVL ((SELECT cnt
                 FROM sub_query
                WHERE Agent = q.Agent
                  AND Agent_name = q.Agent_name
                  AND TYPE = '20L'),
              0
             ) l20,
         NVL ((SELECT cnt
                 FROM sub_query
                WHERE Agent = q.Agent
                  AND Agent_name = q.Agent_name
                  AND TYPE = '40E'),
              0
             ) e40,
         NVL ((SELECT cnt
                 FROM sub_query
                WHERE Agent = q.Agent
                  AND Agent_name = q.Agent_name
                  AND TYPE = '40L'),
              0
             ) l40,
         NVL (( SELECT cnt
                FROM sub_query
                where Agent = q.Agent
                  AND Agent_name = q.Agent_name
                AND TYPE = 'A40E'),
              0
              ) a40e,
         NVL (( SELECT cnt
                FROM sub_query
                where Agent = q.Agent
                  AND Agent_name = q.Agent_name
                AND TYPE = 'A40L'),
              0
              ) a40l   
    FROM sub_query q
GROUP BY q.Agent, q.Agent_name;
  end if;

commit;
exception when others then
null;
  end; 
/

