CREATE OR REPLACE PROCEDURE "RPT_PO080_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_vessel_no           varchar2,
p_sub_report_id       number)
is
begin

/* OPEN P_RECORDSET FOR
  select * from RPT_PO080_TEMP
  where VESSEL_NO = p_vessel_no;
*/

if p_sub_report_id=1 then

 OPEN P_RECORDSET FOR
select VESSEL_NO,VESSEL_NAME,MAX(BERTH) BERTH,MAX(BERTH_NO) BERTH_NO,MAX(BAG) BAG,MAX(COMMODITY_CODE) COMMODITY_CODE,MAX(CARGO_NAME) CARGO_NAME,
'Bulk/Bags/Bleeding Bag' OPERATION,    
PRODUCT_DATE,
     to_char(MIN(WORK_COMMENCE),'hh24:mi') WORK_COMMENCE,
     to_char(MAX(WORK_COMPLETE),'hh24:mi') WORK_COMPLETE,
     -- '208:00' DURATION_SHIFT_1,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(DURATION_SHIFT_1) else null end DURATION_SHIFT_1,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(EFF_HRS_SHIFT_1)  else null  end  EFF_HRS_SHIFT_1,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(NO_OF_GRAB_SHIFT_1)   else null  end  NO_OF_GRAB_SHIFT_1,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(QTY_SHIFT_1)   else null  end QTY_SHIFT_1,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(DURATION_SHIFT_2)  else null  end  DURATION_SHIFT_2,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(EFF_HRS_SHIFT_2)  else null  end  EFF_HRS_SHIFT_2,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(NO_OF_GRAB_SHIFT_2)  else null  end  NO_OF_GRAB_SHIFT_2,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(QTY_SHIFT_2)  else null  end  QTY_SHIFT_2,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(DURATION_SHIFT_3)  else null  end  DURATION_SHIFT_3,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(EFF_HRS_SHIFT_3)  else null  end  EFF_HRS_SHIFT_3,
    case when NVL(SLING_GRAB,'X')<>'G' then sum(NO_OF_GRAB_SHIFT_3)  else null  end  NO_OF_GRAB_SHIFT_3,    
    case when NVL(SLING_GRAB,'X')<>'G' then sum(QTY_SHIFT_3)  else null  end  QTY_SHIFT_3,
    max(VESSEL_BERTH_TIME) VESSEL_BERTH_TIME,
    max(WORK_COMM_TIME)    WORK_COMM_TIME ,
    max(WORK_COMP_TIME)    WORK_COMP_TIME,
    max(VESSEL_SAIL_TIME) VESSEL_SAIL_TIME ,LOGSHEET_DATE   
from
(
select distinct 
(select max(SLING_GRAB)
from
PO_TH_LOGSHEET_TR aa,
PO_TD_LOGSHEET_CAR_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and vcn=a.VCN) SLING_GRAB,
(select VESSEL_NO from vs_vsinfo_vw where CALINV_VCN=a.VCN) as VESSEL_NO,
(select VESSEL_NAME from vs_vsinfo_vw where CALINV_VCN=a.VCN) as VESSEL_NAME,
(select LOCATION_NAME from vs_mh_locmaster where LOCATION_CD=a.LOCATION) as BERTH,
(select MAN_LOC_CD from vs_mh_locmaster where LOCATION_CD=a.LOCATION) as BERTH_NO,
b.BAGS AS BAG,
(select MAN_CARGO_CD from vs_m_cargomst where cargo_cd=b.CARGO_DESC) as COMMODITY_CODE,
(select cargo_cd_desc from vs_m_cargomst where cargo_cd=b.CARGO_DESC) as cargo_NAME,
decode(b.IMP_EXP_TRANS_FLG,'I','Unloading','Loading') as OPERATION,
to_char(a.LOGSHEET_DATE,'DD-mm-RR') as PRODUCT_DATE,
LOGSHEET_DATE,
--to_date(a.LOGSHEET_DATE,'DD-mm-RR') as PRODUCT_DATE,
greatest(a.WORK_COMMENCE_TIME,
(select MIN(UPTO_TIME)
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='DU'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))) as WORK_COMMENCE,
a.WORK_FINISH_TIME as WORK_COMPLETE,
(select (WORK_FINISH_TIME-WORK_COMMENCE_TIME) *24 from PO_TH_LOGSHEET_TR where shift=1 and LOG_SHEET_NO=a.LOG_SHEET_NO) as DURATION_SHIFT_1,
round((select (a.WORK_FINISH_TIME-a.WORK_COMMENCE_TIME)*24 - sum((UPTO_TIME-FROM_TIME)*24) from PO_TD_LOGSHEET_SFTSTOP_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and a.shift=1 group by a.LOG_SHEET_NO,a.shift ),2) as EFF_HRS_SHIFT_1,
(select sum(HOOK_NUM) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=1) as NO_OF_GRAB_SHIFT_1,
(select sum(QTY) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=1 and CARGO_DESC=b.CARGO_DESC) as QTY_SHIFT_1,
(select (WORK_FINISH_TIME-WORK_COMMENCE_TIME) *24 from PO_TH_LOGSHEET_TR where shift=2 and LOG_SHEET_NO=a.LOG_SHEET_NO) as DURATION_SHIFT_2,
round((select (a.WORK_FINISH_TIME-a.WORK_COMMENCE_TIME)* 24- sum((UPTO_TIME-FROM_TIME)*24) from PO_TD_LOGSHEET_SFTSTOP_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and a.shift=2 group by a.LOG_SHEET_NO,a.shift ),2) as EFF_HRS_SHIFT_2,
(select sum(HOOK_NUM) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=2) as NO_OF_GRAB_SHIFT_2,
(select sum(QTY) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=2 and CARGO_DESC=b.CARGO_DESC) as QTY_SHIFT_2,
(select (WORK_FINISH_TIME-WORK_COMMENCE_TIME) *24 from PO_TH_LOGSHEET_TR where shift=3 and LOG_SHEET_NO=a.LOG_SHEET_NO) as DURATION_SHIFT_3,
round((select (a.WORK_FINISH_TIME-a.WORK_COMMENCE_TIME)* 24-sum((UPTO_TIME-FROM_TIME)*24) from PO_TD_LOGSHEET_SFTSTOP_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and a.shift=3 group by a.LOG_SHEET_NO,a.shift ),2) as EFF_HRS_SHIFT_3,
(select sum(HOOK_NUM) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=3) as NO_OF_GRAB_SHIFT_3,
(select sum(QTY) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=3 and CARGO_DESC=b.CARGO_DESC) as QTY_SHIFT_3,
--(select to_char(EXPECTED_DATE_OF_BERTHING,'DD/MM/RRRR HH24:MI') from VS_TH_BERTH_ACTUAL hbact, VS_TD_BERTH_ACTUAL dbact where HBACT.VESSEL_NO=DBACT.VESSEL_NO and hbact.CALINV_VCN=a.vcn and dbact.MOVEMENT_TYPE='I') as VESSEL_BERTH_TIME,
(select to_char(MIN(UPTO_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='PR'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) as VESSEL_BERTH_TIME,
(select to_char(MIN(UPTO_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='DU'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) as WORK_COMM_TIME,
(select to_char(MIN(FROM_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='PO'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) as WORK_COMP_TIME,
(select to_char(MAX(UPTO_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='PO'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) as VESSEL_SAIL_TIME
from PO_TH_LOGSHEET_TR a,PO_TD_LOGSHEET_CAR_TR b
where A.LOG_SHEET_NO=B.LOG_SHEET_NO
and (select VESSEL_NO from vs_vsinfo_vw where CALINV_VCN=a.VCN) = p_vessel_no)
--and NVL(SLING_GRAB,'X') <> 'G')
--group by VESSEL_NO,VESSEL_NAME,BERTH,BERTH_NO,BAG,COMMODITY_CODE,CARGO_NAME,OPERATION,PRODUCT_DATE,LOGSHEET_DATE
group by VESSEL_NO,VESSEL_NAME,PRODUCT_DATE,LOGSHEET_DATE,SLING_GRAB
order by LOGSHEET_DATE asc;

else


 OPEN P_RECORDSET FOR
select VESSEL_NO,VESSEL_NAME,MAX(BERTH) BERTH,MAX(BERTH_NO) BERTH_NO,MAX(BAG) BAG,MAX(COMMODITY_CODE) COMMODITY_CODE,MAX(CARGO_NAME) CARGO_NAME,
'Bulk/Bags/Bleeding Bag'  OPERATION,    
PRODUCT_DATE,
     to_char(MIN(WORK_COMMENCE),'hh24:mi') WORK_COMMENCE,
     to_char(MAX(WORK_COMPLETE),'hh24:mi') WORK_COMPLETE,
     --'108:00' DURATION_SHIFT_1,
    case when NVL(SLING_GRAB,'X')='G' then sum(DURATION_SHIFT_1) else null end DURATION_SHIFT_1,
    case when NVL(SLING_GRAB,'X')='G' then sum(EFF_HRS_SHIFT_1) else null end  EFF_HRS_SHIFT_1,
    case when NVL(SLING_GRAB,'X')='G' then sum(NO_OF_GRAB_SHIFT_1) else null end  NO_OF_GRAB_SHIFT_1,
    case when NVL(SLING_GRAB,'X')='G' then sum(QTY_SHIFT_1) else null end  QTY_SHIFT_1,
    case when NVL(SLING_GRAB,'X')='G' then sum(DURATION_SHIFT_2) else null end  DURATION_SHIFT_2,
    case when NVL(SLING_GRAB,'X')='G' then sum(EFF_HRS_SHIFT_2) else null end  EFF_HRS_SHIFT_2,
    case when NVL(SLING_GRAB,'X')='G' then sum(NO_OF_GRAB_SHIFT_2) else null end  NO_OF_GRAB_SHIFT_2,
    case when NVL(SLING_GRAB,'X')='G' then sum(QTY_SHIFT_2) else null end  QTY_SHIFT_2,
    case when NVL(SLING_GRAB,'X')='G' then sum(DURATION_SHIFT_3) else null end  DURATION_SHIFT_3,
    case when NVL(SLING_GRAB,'X')='G' then sum(EFF_HRS_SHIFT_3) else null end  EFF_HRS_SHIFT_3,
    case when NVL(SLING_GRAB,'X')='G' then sum(NO_OF_GRAB_SHIFT_3) else null end  NO_OF_GRAB_SHIFT_3,    
    case when NVL(SLING_GRAB,'X')='G' then sum(QTY_SHIFT_3) else null end  QTY_SHIFT_3,
    max(VESSEL_BERTH_TIME) VESSEL_BERTH_TIME,
    max(WORK_COMM_TIME)    WORK_COMM_TIME ,
    max(WORK_COMP_TIME)    WORK_COMP_TIME,
    max(VESSEL_SAIL_TIME) VESSEL_SAIL_TIME ,LOGSHEET_DATE   
from
(
select distinct 
(select max(SLING_GRAB)
from
PO_TH_LOGSHEET_TR aa,
PO_TD_LOGSHEET_CAR_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and vcn=a.VCN) SLING_GRAB,
(select VESSEL_NO from vs_vsinfo_vw where CALINV_VCN=a.VCN) as VESSEL_NO,
(select VESSEL_NAME from vs_vsinfo_vw where CALINV_VCN=a.VCN) as VESSEL_NAME,
(select LOCATION_NAME from vs_mh_locmaster where LOCATION_CD=a.LOCATION) as BERTH,
(select MAN_LOC_CD from vs_mh_locmaster where LOCATION_CD=a.LOCATION) as BERTH_NO,
b.BAGS AS BAG,
(select MAN_CARGO_CD from vs_m_cargomst where cargo_cd=b.CARGO_DESC) as COMMODITY_CODE,
(select cargo_cd_desc from vs_m_cargomst where cargo_cd=b.CARGO_DESC) as cargo_NAME,
decode(b.IMP_EXP_TRANS_FLG,'I','Unloading','Loading') as OPERATION,
to_char(a.LOGSHEET_DATE,'DD-mm-RR') as PRODUCT_DATE,
LOGSHEET_DATE,
--to_date(a.LOGSHEET_DATE,'DD-mm-RR') as PRODUCT_DATE,
greatest(a.WORK_COMMENCE_TIME,
(select MIN(FROM_TIME)
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='DU'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))) as WORK_COMMENCE,
a.WORK_FINISH_TIME as WORK_COMPLETE,
(select (WORK_FINISH_TIME-WORK_COMMENCE_TIME) *24 from PO_TH_LOGSHEET_TR where shift=1 and LOG_SHEET_NO=a.LOG_SHEET_NO) as DURATION_SHIFT_1,
round((select (a.WORK_FINISH_TIME-a.WORK_COMMENCE_TIME)*24 - sum((UPTO_TIME-FROM_TIME)*24) from PO_TD_LOGSHEET_SFTSTOP_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and a.shift=1 group by a.LOG_SHEET_NO,a.shift ),2) as EFF_HRS_SHIFT_1,
(select sum(HOOK_NUM) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=1) as NO_OF_GRAB_SHIFT_1,
(select sum(QTY) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=1 and CARGO_DESC=b.CARGO_DESC) as QTY_SHIFT_1,
(select (WORK_FINISH_TIME-WORK_COMMENCE_TIME) *24 from PO_TH_LOGSHEET_TR where shift=2 and LOG_SHEET_NO=a.LOG_SHEET_NO) as DURATION_SHIFT_2,
round((select (a.WORK_FINISH_TIME-a.WORK_COMMENCE_TIME)* 24- sum((UPTO_TIME-FROM_TIME)*24) from PO_TD_LOGSHEET_SFTSTOP_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and a.shift=2 group by a.LOG_SHEET_NO,a.shift ),2) as EFF_HRS_SHIFT_2,
(select sum(HOOK_NUM) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=2) as NO_OF_GRAB_SHIFT_2,
(select sum(QTY) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=2 and CARGO_DESC=b.CARGO_DESC) as QTY_SHIFT_2,
(select (WORK_FINISH_TIME-WORK_COMMENCE_TIME) *24 from PO_TH_LOGSHEET_TR where shift=3 and LOG_SHEET_NO=a.LOG_SHEET_NO) as DURATION_SHIFT_3,
round((select (a.WORK_FINISH_TIME-a.WORK_COMMENCE_TIME)* 24-sum((UPTO_TIME-FROM_TIME)*24) from PO_TD_LOGSHEET_SFTSTOP_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and a.shift=3 group by a.LOG_SHEET_NO,a.shift ),2) as EFF_HRS_SHIFT_3,
(select sum(HOOK_NUM) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=3) as NO_OF_GRAB_SHIFT_3,
(select sum(QTY) from PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO=a.LOG_SHEET_NO and shift=3  and CARGO_DESC=b.CARGO_DESC) as QTY_SHIFT_3,
--(select to_char(EXPECTED_DATE_OF_BERTHING,'DD/MM/RRRR HH24:MI') from VS_TH_BERTH_ACTUAL hbact, VS_TD_BERTH_ACTUAL dbact where HBACT.VESSEL_NO=DBACT.VESSEL_NO and hbact.CALINV_VCN=a.vcn and dbact.MOVEMENT_TYPE='I') as VESSEL_BERTH_TIME,
(select to_char(MIN(UPTO_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='PR'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) as VESSEL_BERTH_TIME,
(select to_char(MIN(UPTO_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='DU'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) as WORK_COMM_TIME,
(select to_char(MIN(FROM_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='PO'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) as WORK_COMP_TIME,
(select to_char(MAX(UPTO_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='PO'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) as VESSEL_SAIL_TIME
from PO_TH_LOGSHEET_TR a,PO_TD_LOGSHEET_CAR_TR b
where A.LOG_SHEET_NO=B.LOG_SHEET_NO
and (select VESSEL_NO from vs_vsinfo_vw where CALINV_VCN=a.VCN) = p_vessel_no)
--and NVL(SLING_GRAB,'X') = 'G')
--group by VESSEL_NO,VESSEL_NAME,BERTH,BERTH_NO,BAG,COMMODITY_CODE,CARGO_NAME,OPERATION,PRODUCT_DATE,LOGSHEET_DATE
group by VESSEL_NO,VESSEL_NAME,PRODUCT_DATE,LOGSHEET_DATE,NVL(SLING_GRAB,'X')
order by LOGSHEET_DATE asc;



end if;
end ; 
/

