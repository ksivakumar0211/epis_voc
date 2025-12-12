CREATE OR REPLACE PROCEDURE "PROC_EQ017" (
P_RECORDSET OUT SYS_REFCURSOR,
P_FROM_TIME varchar2,
P_TO_TIME varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
 OPEN P_RECORDSET FOR
select b.cfs_no,
(select vessel_no from VS_VSINFO_ENDR_VW where CALINV_VCN = a.vcn) vessel_no,
(select AGENT_NM from po_mh_agent where party_cd = a.agent_cd) agent_name,
nvl(b.NO_OF_SHIFT,nvl(b.NO_OF_HOURS,b.TOTAL_TONNES)) assessed,
(select sum(nvl(NO_OF_SHIFTS,nvl(NO_OF_HRS,TONS_HANDLED))) from
EQ_T_EQUIP_USAGE where cfs_no= b.cfs_no group by cfs_no) actual,
(select nvl(BALANCE_USAGE,0) from EQ_TD_EQUIP_HIRE_ASS where cfs_no =
c.cfs_no) BALANCE_USAGE,
(select location_name from VS_MH_LOCMASTER where location_cd =
c.location_cd) location_name,
c.EQUIP_NO,c.FROM_TIME,c.TO_TIME,
(c.TO_TIME - c.FROM_TIME)*24 Duration,
case when b.NO_OF_SHIFT is not null
then 'Shift'
when b.NO_OF_HOURS is not null
then 'Hours'
else 'Tonnes Per Hoist'
end uom
from EQ_TH_EQUIP_HIRE_ASS a, EQ_TD_EQUIP_HIRE_ASS b,EQ_T_EQUIP_USAGE c
where a.EQ_HIRE_ASSM_ID = b.EQ_HIRE_ASSM_ID
and b.cfs_no = c.cfs_no
AND TO_DATE(c.FROM_TIME,'DD/MM/RRRR') BETWEEN TO_DATE(P_FROM_TIME,'DD/MM/RRRR') AND TO_DATE(P_TO_TIME, 'DD/MM/RRRR')
AND TO_DATE(c.TO_TIME,'DD/MM/RRRR') BETWEEN TO_DATE(P_FROM_TIME,'DD/MM/RRRR') AND TO_DATE(P_TO_TIME, 'DD/MM/RRRR');
 end EPISVOC.PROC_EQ017; 
/

