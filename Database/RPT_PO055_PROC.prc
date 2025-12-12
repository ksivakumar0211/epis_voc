CREATE OR REPLACE PROCEDURE "RPT_PO055_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
P_REP_DATE               varchar2 default null,
p_subreport_id       number)
is

begin

if p_subreport_id=1 then

OPEN P_RECORDSET FOR
select rep_dt,commodity,DAYS_TONNAGE,CUM_TONNAGE,TARGET,TARGET-CUM_TONNAGE VAR_OVR_TARGET_TONNES,
round(decode(TARGET,0,0,((CUM_TONNAGE-TARGET)*100/TARGET)),2) VAR_OVR_TARGET_PER,
LAST_YR_ACHIEVED,
CUM_TONNAGE-LAST_YR_ACHIEVED VAR_OVR_PREV_YR_TONNES,
round(decode(LAST_YR_ACHIEVED,0,0,((CUM_TONNAGE-LAST_YR_ACHIEVED)*100/LAST_YR_ACHIEVED)),2) VAR_OVR_PREV_YR_PER,REMARKS
from
(
select distinct to_char(to_date(P_REP_DATE,'dd/mm/rrrr'),'dd/mm/rrrr') rep_dt,
 SHORT_NAME commodity,REMARKS,
case when root.SHORT_NAME<>'CONTS' then 
NVL( (select round(sum(nvl(QTY_MT,0))/1000,2)
 from PO_TH_LOGSHEET_TR a,PO_TD_LOGSHEET_CAR_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr')=to_date(P_REP_DATE,'dd/mm/rrrr')
and CARGO_DESC in (select DESCRIPT from PO_M_TABDET_PCS
where tabtype='IPA' and SHORT_NAME=root.SHORT_NAME)
),0)
+
nvl((select SUM (cargo_tonnage) from vs_td_service_lighterage
where  to_date(OPERATION_DATE,'dd/mm/rrrr')=to_date(P_REP_DATE,'dd/mm/rrrr')
and CARGO_CD in (select DESCRIPT from PO_M_TABDET_PCS
where tabtype='IPA' and SHORT_NAME=root.SHORT_NAME)
),0)
 else 
(SELECT round((SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))*15)/1000,2)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr')=to_date(P_REP_DATE,'dd/mm/rrrr'))
 end DAYS_TONNAGE,
case when root.SHORT_NAME<>'CONTS' then NVL( (select round(sum(nvl(QTY_MT,0))/1000,2)
 from PO_TH_LOGSHEET_TR a,PO_TD_LOGSHEET_CAR_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr') 
between GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))
and to_date(P_REP_DATE,'dd/mm/rrrr')
and CARGO_DESC in (select DESCRIPT from PO_M_TABDET_PCS
where tabtype='IPA' and SHORT_NAME=root.SHORT_NAME)
),0)
+
nvl((select SUM (cargo_tonnage) from vs_td_service_lighterage
where  to_date(OPERATION_DATE,'dd/mm/rrrr')
between GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))
and to_date(P_REP_DATE,'dd/mm/rrrr')
and CARGO_CD in (select DESCRIPT from PO_M_TABDET_PCS
where tabtype='IPA' and SHORT_NAME=root.SHORT_NAME)
),0) 
else 
(SELECT round((SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))*15)/1000,2)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr') 
between GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))
and to_date(P_REP_DATE,'dd/mm/rrrr'))
end CUM_TONNAGE,
(
select (s*a)/(1000*b)
from(
select sum(QUANTITY) s , CARGO_TYPE_CD,
(to_date(P_REP_DATE,'dd/mm/rrrr')-GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))) a,
(last_day(to_date(P_REP_DATE,'dd/mm/rrrr'))-GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))) b
from PO_T_MIN_TARG zz
 where TARGET_YEAR=GET_FIN_YEAR_YY(P_REP_DATE) 
and TARGET_MONTH_ID between 1 and (select TARGET_MONTH_ID from PO_T_MIN_TARG where CARGO_TYPE_CD=zz.CARGO_TYPE_CD and TARGET_MONTH=to_char(to_date(P_REP_DATE,'dd/mm/rrrr'),'MON') and TARGET_YEAR=GET_FIN_YEAR_YY(P_REP_DATE) )
group by  CARGO_TYPE_CD
) where  CARGO_TYPE_CD=root.SHORT_NAME
)  target,
case when root.SHORT_NAME<>'CONTS' then
NVL( (select round(sum(nvl(QTY_MT,0))/1000,2)
 from PO_TH_LOGSHEET_TR a,PO_TD_LOGSHEET_CAR_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr') 
between GN_GET_fin_year_start(add_months(to_date(P_REP_DATE,'dd/mm/rrrr'),-12))
and add_months(to_date(P_REP_DATE,'dd/mm/rrrr'),-12)
and CARGO_DESC in (select DESCRIPT from PO_M_TABDET_PCS
where tabtype='IPA' and SHORT_NAME=root.SHORT_NAME)
),0)
else
(SELECT round((SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))*15)/1000,2)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr')
between GN_GET_fin_year_start(add_months(to_date(P_REP_DATE,'dd/mm/rrrr'),-12))
and add_months(to_date(P_REP_DATE,'dd/mm/rrrr'),-12)
)
end LAST_YR_ACHIEVED
from PO_M_TABDET_PCS root
where tabtype='IPA'
and short_name<>'CONTN'
order by REMARKS
)
union
select rep_dt,commodity,DAYS_TONNAGE,CUM_TONNAGE,TARGET,TARGET-CUM_TONNAGE VAR_OVR_TARGET_TONNES,
round(decode(TARGET,0,0,((CUM_TONNAGE-TARGET)*100/TARGET)),2) VAR_OVR_TARGET_PER,
LAST_YR_ACHIEVED,
CUM_TONNAGE-LAST_YR_ACHIEVED VAR_OVR_PREV_YR_TONNES,
round(decode(LAST_YR_ACHIEVED,0,0,((CUM_TONNAGE-LAST_YR_ACHIEVED)*100/LAST_YR_ACHIEVED)),2) VAR_OVR_PREV_YR_PER,'Z' REMARKS
from
(
select to_char(to_date(P_REP_DATE,'dd/mm/rrrr'),'dd/mm/rrrr') rep_dt,
'OTH' commodity,
NVL( (select round(sum(nvl(QTY_MT,0))/1000,2)
 from PO_TH_LOGSHEET_TR a,PO_TD_LOGSHEET_CAR_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr')=to_date(P_REP_DATE,'dd/mm/rrrr')
and CARGO_DESC not in (select DESCRIPT from PO_M_TABDET_PCS
where tabtype='IPA')
),0)
 +nvl((select round(sum(nvl(cargo_tonnage,0))/1000,2) from vs_td_service_lighterage
where to_date(OPERATION_DATE,'dd/mm/rrrr')=to_date(P_REP_DATE,'dd/mm/rrrr')),0) DAYS_TONNAGE,
NVL( (select round(sum(nvl(QTY_MT,0))/1000,2)
 from PO_TH_LOGSHEET_TR a,PO_TD_LOGSHEET_CAR_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr') 
between GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))
and to_date(P_REP_DATE,'dd/mm/rrrr')
and CARGO_DESC not in (select DESCRIPT from PO_M_TABDET_PCS
where tabtype='IPA')
),0) 
+nvl((select round(sum(nvl(cargo_tonnage,0))/1000,2) from vs_td_service_lighterage
where to_date(OPERATION_DATE,'dd/mm/rrrr')
between GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))
and to_date(P_REP_DATE,'dd/mm/rrrr')
),0) CUM_TONNAGE,
(
select (s*a)/(1000*b)
from(
select sum(QUANTITY) s , CARGO_TYPE_CD,
(to_date(P_REP_DATE,'dd/mm/rrrr')-GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))) a,
(last_day(to_date(P_REP_DATE,'dd/mm/rrrr'))-GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))) b
from PO_T_MIN_TARG zz
 where TARGET_YEAR=GET_FIN_YEAR_YY(P_REP_DATE) 
and TARGET_MONTH_ID between 1 and (select TARGET_MONTH_ID from PO_T_MIN_TARG where CARGO_TYPE_CD=zz.CARGO_TYPE_CD and TARGET_MONTH=to_char(to_date(P_REP_DATE,'dd/mm/rrrr'),'MON') and TARGET_YEAR=GET_FIN_YEAR_YY(P_REP_DATE) )
group by  CARGO_TYPE_CD
) where  CARGO_TYPE_CD='OTH'
)  target,
NVL( (select round(sum(nvl(QTY_MT,0))/1000,2)
 from PO_TH_LOGSHEET_TR a,PO_TD_LOGSHEET_CAR_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr') 
between GN_GET_fin_year_start(add_months(to_date(P_REP_DATE,'dd/mm/rrrr'),-12))
and add_months(to_date(P_REP_DATE,'dd/mm/rrrr'),-12)
and CARGO_DESC not in (select DESCRIPT from PO_M_TABDET_PCS
where tabtype='IPA')
),0)  LAST_YR_ACHIEVED
from dual)
order by remarks;
       
---------------------------------------------------------------------------------------------
---------------CONTAINER TEUS  PART BELOW -----------------------------------------------------------
---------------------------------------------------------------------------------------------

elsif p_subreport_id=2 then
--OPEN P_RECORDSET FOR
--     select *   
--       from  RPT_PO055_TEMP2
--       where  to_date(REP_DT,'dd/mm/yy') = to_date(P_REP_DATE,'dd/mm/yy');
OPEN P_RECORDSET FOR
select rep_dt,'Cont TEUS' commodity,DAYS_TONNAGE,CUM_TONNAGE,TARGET,TARGET-CUM_TONNAGE VAR_OVR_TARGET_TONNES,
round(decode(TARGET,0,0,((CUM_TONNAGE-TARGET)*100/TARGET)),2) VAR_OVR_TARGET_PER,
LAST_YR_ACHIEVED,
CUM_TONNAGE-LAST_YR_ACHIEVED VAR_OVR_PREV_YR_TONNES,
round(decode(LAST_YR_ACHIEVED,0,0,((CUM_TONNAGE-LAST_YR_ACHIEVED)*100/LAST_YR_ACHIEVED)),2) VAR_OVR_PREV_YR_PER,REMARKS
from
(
select distinct to_char(to_date(P_REP_DATE,'dd/mm/rrrr'),'dd/mm/rrrr') rep_dt,
 SHORT_NAME commodity,REMARKS,
(SELECT round((SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))),2)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr')=to_date(P_REP_DATE,'dd/mm/rrrr')) DAYS_TONNAGE,
(SELECT round((SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))),2)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr') 
between GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))
and to_date(P_REP_DATE,'dd/mm/rrrr')) CUM_TONNAGE,
(
select (s*a)/(b)
from(
select sum(QUANTITY) s , CARGO_TYPE_CD,
(to_date(P_REP_DATE,'dd/mm/rrrr')-GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))) a,
(last_day(to_date(P_REP_DATE,'dd/mm/rrrr'))-GN_GET_fin_year_start(to_date(P_REP_DATE,'dd/mm/rrrr'))) b
from PO_T_MIN_TARG zz
 where TARGET_YEAR=GET_FIN_YEAR_YY(P_REP_DATE) 
and TARGET_MONTH_ID between 1 and (select TARGET_MONTH_ID from PO_T_MIN_TARG where CARGO_TYPE_CD=zz.CARGO_TYPE_CD and TARGET_MONTH=to_char(to_date(P_REP_DATE,'dd/mm/rrrr'),'MON') and TARGET_YEAR=GET_FIN_YEAR_YY(P_REP_DATE) )
group by  CARGO_TYPE_CD
) where  CARGO_TYPE_CD=root.SHORT_NAME
)  target,
(SELECT round((SUM(NVL(nvl(IA_TEUS,0)+nvl(EA_TEUS,0)+nvl(RA_TEUS,0),0))),2)
FROM PO_TH_LOGSHEET_TR A, PO_TD_LOGSHEET_CONT_SUMM_TR B
 WHERE  A.LOG_SHEET_NO=B.LOG_SHEET_NO
 and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr')
between GN_GET_fin_year_start(add_months(to_date(P_REP_DATE,'dd/mm/rrrr'),-12))
and add_months(to_date(P_REP_DATE,'dd/mm/rrrr'),-12)
) LAST_YR_ACHIEVED
from PO_M_TABDET_PCS root
where tabtype='IPA'
and short_name='CONTN'
order by REMARKS
);

       
       
elsif p_subreport_id=3 then
OPEN P_RECORDSET FOR
     select *   
       from  RPT_PO055_TEMP3;
  end if;
  end; 
/

