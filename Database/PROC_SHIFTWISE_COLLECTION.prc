CREATE OR REPLACE PROCEDURE EPISVOC.PROC_SHIFTWISE_COLLECTION (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_date               VARCHAR2,
P_shift              number,
P_location           varchar2 default null
)
is
 STR_SQLSTRING VARCHAR2(4000);
begin

 OPEN P_RECORDSET FOR 
 select        TO_CHAR (a.CFS_DATE, 'DD/MM/RRRR HH:MI') pass_DATE,
 a.CFS_DATE,decode (a.LOCATION,'GG','Green Gate','CP','Check Post','CT','Container Pass','VP','Visitors Pass Section','ZB','Zone B Pass') LOCATION,decode(a.SHIFT_CODE,1,'I',2,'II',3,'III') SHIFT_CODE
               ,a.GATEPASS_NO,a.VEHICLE_PVT_EQUIP,
(select PASS_RATE from PO_M_GATE_PASS_SOR_CR
 where RATE_ID=a.PASSRATE_CODE) PASSRATE_CODE,a.VALID_FROM,a.VALID_TO,a.NO_OF_PERSON,a.AMOUNT,a.ST_AMOUNT,to_char(sysdate,'dd/mm/rrrr hh:mi:ss AM') run_date
from PO_T_GATEPASS_LICENSE_CR a 
             where
             case when TO_CHAR (a.CFS_DATE,'AM')='AM' and SHIFT_CODE=3 then
             trunc(a.CFS_DATE)-1
             else trunc(a.CFS_DATE) end=to_date(P_date,'DD/MM/RRRR')
             and SHIFT_CODE=P_shift
             and LOCATION=NVL(P_location,LOCATION) 
             group by a.CFS_DATE,a.LOCATION,a.SHIFT_CODE,a.GATEPASS_NO,a.VEHICLE_PVT_EQUIP,
--a.PASSRATE_CODE||' -- '||(select GL_DESCRIPTION from gn_m_gl where GL_CODE=a.PASSRATE_CODE) PASSRATE_CODE,
a.VALID_FROM,a.VALID_TO,a.NO_OF_PERSON,a.AMOUNT,a.ST_AMOUNT
order by a.GATEPASS_NO;
 
 end PROC_SHIFTWISE_COLLECTION; 
/

