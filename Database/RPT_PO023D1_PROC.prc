CREATE OR REPLACE PROCEDURE "RPT_PO023D1_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null,
p_subreport           varchar2 default null
)
is
begin

---Cargowise Tonnage Handled 
if p_subreport = 2 then  --- Report Abstruct 
OPEN P_RECORDSET FOR
select 
INITCAP(CARGO) CARGO,count(distinct VESSEL_NO) COUNT_VESSEL_NO,
SUM(FOREIGN_IMP) FOREIGN_IMP,
SUM(FOREIGN_EXP) FOREIGN_EXP,
SUM(COASTAL_IMP) COASTAL_IMP,
SUM(COASTAL_EXP) COASTAL_EXP
from
(
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=d.CARGO_DESC) cargo,
v.vessel_no,vessel_name,
NVL(ANCHORAGE_DT,BERTHING_DATE) Anchored_time,
BERTHING_DATE berthing_time,
SAILED_DT sailing_time,
(select MAX((select PORT_NM from vs_m_port where PORT_CD=ORG_DES_PORT)) 
  from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn
and x.CARGO_CODE=d.CARGO_DESC) port,
(select MAX((select COUNTRY_NAME from vs_m_country where COUNTRY_CD=ORG_DES_COUNTRY)) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn
and x.CARGO_CODE=d.CARGO_DESC) country,
(select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD=h.LOCATION) berth,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(d.IMP_EXP_TRANS_FLG,'I',QTY_MT,0),0) foreign_imp,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(d.IMP_EXP_TRANS_FLG,'E',QTY_MT,0),0) foreign_exp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(d.IMP_EXP_TRANS_FLG,'I',QTY_MT,0),0) coastal_imp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(d.IMP_EXP_TRANS_FLG,'E',QTY_MT,0),0) coastal_exp
from
PO_TH_LOGSHEET_TR h,
PO_TD_LOGSHEET_CAR_TR d,
vs_vsinfo_vw v
where
h.LOG_SHEET_NO=d.LOG_SHEET_NO
and v.CALINV_VCN=h.VCN
and TO_DATE(LOGSHEET_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
UNION ALL
select 'Container' cargo,
v.vessel_no,vessel_name,
NVL(ANCHORAGE_DT,BERTHING_DATE) Anchored_time,
BERTHING_DATE berthing_time,
SAILED_DT sailing_time,
(select MAX((select PORT_NM from vs_m_port where PORT_CD=ORG_DES_PORT)) 
  from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn) port,
(select MAX((select COUNTRY_NAME from vs_m_country where COUNTRY_CD=ORG_DES_COUNTRY)) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn) country,
(select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD=h.LOCATION) berth,
decode(v.STATUS_FOREIGN_COASTAL,'F',
decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn),'I'),'I',((NVL (ia_teus, 0) + NVL (ea_teus, 0)+ (NVL (ra_teus, 0)))*15),0),0) foreign_imp,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn),'I'),'E',((NVL (ia_teus, 0) + NVL (ea_teus, 0)+ (NVL (ra_teus, 0)))*15),0),0) foreign_exp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn),'I'),'I',((NVL (ia_teus, 0) + NVL (ea_teus, 0)+ (NVL (ra_teus, 0)))*15),0),0) coastal_imp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn),'I'),'E',((NVL (ia_teus, 0) + NVL (ea_teus, 0)+ (NVL (ra_teus, 0)))*15),0),0) coastal_exp
from
PO_TH_LOGSHEET_TR h,
PO_TD_LOGSHEET_CONT_SUMM_TR d,
vs_vsinfo_vw v
where
h.LOG_SHEET_NO=d.LOG_SHEET_NO
and v.CALINV_VCN=h.VCN
and TO_DATE(LOGSHEET_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
UNION ALL
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=d.CARGO_CD) cargo,
v.vessel_no,vessel_name,
NVL(ANCHORAGE_DT,BERTHING_DATE) Anchored_time,
BERTHING_DATE berthing_time,
SAILED_DT sailing_time,
(select MAX((select PORT_NM from vs_m_port where PORT_CD=ORG_DES_PORT)) 
  from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO) port,
(select MAX((select COUNTRY_NAME from vs_m_country where COUNTRY_CD=ORG_DES_COUNTRY)) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO) country,
'ANCO' berth,
decode(v.STATUS_FOREIGN_COASTAL,'F',
decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO),'I'),'I',d.CARGO_TONNAGE,0),0) foreign_imp,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO),'I'),'E',d.CARGO_TONNAGE,0),0) foreign_exp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO),'I'),'I',d.CARGO_TONNAGE,0),0) coastal_imp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO),'I'),'E',d.CARGO_TONNAGE,0),0) coastal_exp
from
VS_TD_SERVICE_LIGHTERAGE d,
vs_vsinfo_vw v
where
 v.VESSEL_NO=d.VESSEL_NO
and TO_DATE(d.OPERATION_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
)
group by CARGO
HAVING  SUM(FOREIGN_IMP)+ SUM(FOREIGN_EXP) +SUM(COASTAL_IMP) +SUM(COASTAL_EXP) >0
order by CARGO;

else  --Main Report Body 

OPEN P_RECORDSET FOR
select 
INITCAP(CARGO) CARGO,VESSEL_NO,INITCAP(VESSEL_NAME) VESSEL_NAME,ANCHORED_TIME,BERTHING_TIME,SAILING_TIME,
INITCAP(PORT) PORT,INITCAP(COUNTRY) COUNTRY,BERTH,
SUM(FOREIGN_IMP) FOREIGN_IMP,
SUM(FOREIGN_EXP) FOREIGN_EXP,
SUM(COASTAL_IMP) COASTAL_IMP,
SUM(COASTAL_EXP) COASTAL_EXP
from
(
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=d.CARGO_DESC) cargo,
v.vessel_no,vessel_name,
NVL(ANCHORAGE_DT,BERTHING_DATE) Anchored_time,
BERTHING_DATE berthing_time,
SAILED_DT sailing_time,
(select MAX((select PORT_NM from vs_m_port where PORT_CD=ORG_DES_PORT)) 
  from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn
and x.CARGO_CODE=d.CARGO_DESC) port,
(select MAX((select COUNTRY_NAME from vs_m_country where COUNTRY_CD=ORG_DES_COUNTRY)) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn
and x.CARGO_CODE=d.CARGO_DESC) country,
(select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD=h.LOCATION) berth,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(d.IMP_EXP_TRANS_FLG,'I',QTY_MT,0),0) foreign_imp,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(d.IMP_EXP_TRANS_FLG,'E',QTY_MT,0),0) foreign_exp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(d.IMP_EXP_TRANS_FLG,'I',QTY_MT,0),0) coastal_imp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(d.IMP_EXP_TRANS_FLG,'E',QTY_MT,0),0) coastal_exp
from
PO_TH_LOGSHEET_TR h,
PO_TD_LOGSHEET_CAR_TR d,
vs_vsinfo_vw v
where
h.LOG_SHEET_NO=d.LOG_SHEET_NO
and v.CALINV_VCN=h.VCN
and TO_DATE(LOGSHEET_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
UNION ALL
select 'Container' cargo,
v.vessel_no,vessel_name,
NVL(ANCHORAGE_DT,BERTHING_DATE) Anchored_time,
BERTHING_DATE berthing_time,
SAILED_DT sailing_time,
(select MAX((select PORT_NM from vs_m_port where PORT_CD=ORG_DES_PORT)) 
  from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn) port,
(select MAX((select COUNTRY_NAME from vs_m_country where COUNTRY_CD=ORG_DES_COUNTRY)) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn) country,
(select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD=h.LOCATION) berth,
decode(v.STATUS_FOREIGN_COASTAL,'F',
decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn),'I'),'I',((NVL (ia_teus, 0) + NVL (ea_teus, 0)+ (NVL (ra_teus, 0)))*15),0),0) foreign_imp,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn),'I'),'E',((NVL (ia_teus, 0) + NVL (ea_teus, 0)+ (NVL (ra_teus, 0)))*15),0),0) foreign_exp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn),'I'),'I',((NVL (ia_teus, 0) + NVL (ea_teus, 0)+ (NVL (ra_teus, 0)))*15),0),0) coastal_imp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VCN=h.vcn),'I'),'E',((NVL (ia_teus, 0) + NVL (ea_teus, 0)+ (NVL (ra_teus, 0)))*15),0),0) coastal_exp
from
PO_TH_LOGSHEET_TR h,
PO_TD_LOGSHEET_CONT_SUMM_TR d,
vs_vsinfo_vw v
where
h.LOG_SHEET_NO=d.LOG_SHEET_NO
and v.CALINV_VCN=h.VCN
and TO_DATE(LOGSHEET_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
UNION ALL
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=d.CARGO_CD) cargo,
v.vessel_no,vessel_name,
NVL(ANCHORAGE_DT,BERTHING_DATE) Anchored_time,
BERTHING_DATE berthing_time,
SAILED_DT sailing_time,
(select MAX((select PORT_NM from vs_m_port where PORT_CD=ORG_DES_PORT)) 
  from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO) port,
(select MAX((select COUNTRY_NAME from vs_m_country where COUNTRY_CD=ORG_DES_COUNTRY)) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO) country,
'ANCO' berth,
decode(v.STATUS_FOREIGN_COASTAL,'F',
decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO),'I'),'I',d.CARGO_TONNAGE,0),0) foreign_imp,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO),'I'),'E',d.CARGO_TONNAGE,0),0) foreign_exp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO),'I'),'I',d.CARGO_TONNAGE,0),0) coastal_imp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(NVL((select MAX(APPLICATION_TYPE) 
from PO_T_WHARFAGE_CHARGE_CR x
 where x.VESSEL_NO=v.VESSEL_NO),'I'),'E',d.CARGO_TONNAGE,0),0) coastal_exp
from
VS_TD_SERVICE_LIGHTERAGE d,
vs_vsinfo_vw v
where
 v.VESSEL_NO=d.VESSEL_NO
and TO_DATE(d.OPERATION_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
)
group by CARGO,VESSEL_NO,VESSEL_NAME,ANCHORED_TIME,BERTHING_TIME,SAILING_TIME,PORT,COUNTRY,BERTH
HAVING  SUM(FOREIGN_IMP)+ SUM(FOREIGN_EXP) +SUM(COASTAL_IMP) +SUM(COASTAL_EXP) >0
order by CARGO,VESSEL_NO;
end if;
end; 
/

