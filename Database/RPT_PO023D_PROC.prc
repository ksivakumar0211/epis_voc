CREATE OR REPLACE PROCEDURE "RPT_PO023D_PROC" (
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
INITCAP(CARGO) CARGO,count(VESSEL_NO) COUNT_VESSEL_NO,
sum(FOREIGN_IMP) FOREIGN_IMP,
sum(FOREIGN_EXP) FOREIGN_EXP,
sum(COASTAL_IMP) COASTAL_IMP,
sum(COASTAL_EXP) COASTAL_EXP
from
(
select CARGO_CD_DESC cargo,vessel_no,vessel_name,
ANCHORAGE_DT Anchored_time,
BERTHING_DATE berthing_time,
SAILED_DT sailing_time,
PORT_NM port,
cn.COUNTRY_NAME country,
MAN_LOC_CD berth,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(d.IMP_EXP_TRANS_FLG,'I',QTY_MT,0),0) foreign_imp,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(d.IMP_EXP_TRANS_FLG,'E',QTY_MT,0),0) foreign_exp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(d.IMP_EXP_TRANS_FLG,'I',QTY_MT,0),0) coastal_imp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(d.IMP_EXP_TRANS_FLG,'E',QTY_MT,0),0) coastal_exp
from
PO_TH_LOGSHEET_TR h,
PO_TD_LOGSHEET_CAR_TR d,
vs_vsinfo_vw v,
vs_m_cargomst c,
VS_MH_LOCMASTER l,
vs_m_port p,
vs_m_country cn
where h.LOG_SHEET_NO=d.LOG_SHEET_NO
and v.CALINV_VCN=h.VCN
and c.CARGO_CD=d.CARGO_DESC
and l.LOCATION_CD=h.LOCATION
and p.PORT_CD=decode(d.IMP_EXP_TRANS_FLG,'I',v.LAST_PORT,v.NEXT_PORT_CALL)
and p.COUNTRY_CD=cn.COUNTRY_CD
and TO_DATE(LOGSHEET_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')

)
group by CARGO,VESSEL_NO,VESSEL_NAME,ANCHORED_TIME,BERTHING_TIME,SAILING_TIME,PORT,COUNTRY,BERTH
order by CARGO;

else  --Main Report Body 

OPEN P_RECORDSET FOR
select 
INITCAP(CARGO) CARGO,VESSEL_NO,INITCAP(VESSEL_NAME) VESSEL_NAME,ANCHORED_TIME,BERTHING_TIME,SAILING_TIME,
INITCAP(PORT) PORT,INITCAP(COUNTRY) COUNTRY,BERTH,
sum(FOREIGN_IMP) FOREIGN_IMP,
sum(FOREIGN_EXP) FOREIGN_EXP,
sum(COASTAL_IMP) COASTAL_IMP,
sum(COASTAL_EXP) COASTAL_EXP
from
(
select CARGO_CD_DESC cargo,vessel_no,vessel_name,
ANCHORAGE_DT Anchored_time,
BERTHING_DATE berthing_time,
SAILED_DT sailing_time,
PORT_NM port,
cn.COUNTRY_NAME country,
MAN_LOC_CD berth,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(d.IMP_EXP_TRANS_FLG,'I',QTY_MT,0),0) foreign_imp,
decode(v.STATUS_FOREIGN_COASTAL,'F',decode(d.IMP_EXP_TRANS_FLG,'E',QTY_MT,0),0) foreign_exp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(d.IMP_EXP_TRANS_FLG,'I',QTY_MT,0),0) coastal_imp,
decode(v.STATUS_FOREIGN_COASTAL,'C',decode(d.IMP_EXP_TRANS_FLG,'E',QTY_MT,0),0) coastal_exp
from
PO_TH_LOGSHEET_TR h,
PO_TD_LOGSHEET_CAR_TR d,
vs_vsinfo_vw v,
vs_m_cargomst c,
VS_MH_LOCMASTER l,
vs_m_port p,
vs_m_country cn
where h.LOG_SHEET_NO=d.LOG_SHEET_NO
and v.CALINV_VCN=h.VCN
and c.CARGO_CD=d.CARGO_DESC
and l.LOCATION_CD=h.LOCATION
and p.PORT_CD=decode(d.IMP_EXP_TRANS_FLG,'I',v.LAST_PORT,v.NEXT_PORT_CALL)
and p.COUNTRY_CD=cn.COUNTRY_CD
and TO_DATE(LOGSHEET_DATE,'DD/MM/RRRR') BETWEEN TO_DATE(p_from_date,'DD/MM/RRRR') and TO_DATE(p_to_date,'DD/MM/RRRR')
)
group by CARGO,VESSEL_NO,VESSEL_NAME,ANCHORED_TIME,BERTHING_TIME,SAILING_TIME,PORT,COUNTRY,BERTH
order by CARGO,VESSEL_NO;

end if;
end; 
/

