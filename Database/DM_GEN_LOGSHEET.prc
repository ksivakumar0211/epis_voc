CREATE OR REPLACE procedure EPISVOC.DM_GEN_LOGSHEET(f_from_date varchar2,f_to_date varchar2) 
is
cursor c_head is
select * from 
DM_HEAD
order by TRF_LSCRGH_D_BLS_DATE,TRF_LSCRGH_V_SHIFT_CODE,TRF_LSCRGH_V_VESSEL_NO,TRF_LSCRGH_V_BERTH_NO;

l_LOG_SHEET_NO varchar2(20);
l_srno number:=0;

begin


delete from  PO_TD_LOGSHEET_CAR_TR where LOG_SHEET_NO in (select LOG_SHEET_NO from PO_TH_LOGSHEET_TR where  to_date(LOGSHEET_DATE,'dd/mm/rrrr') between to_date(f_from_date,'dd/mm/rrrr') and to_date(f_to_date,'dd/mm/rrrr'));
delete from  PO_TD_LOGSHEET_CONT_SUMM_TR where LOG_SHEET_NO in (select LOG_SHEET_NO from PO_TH_LOGSHEET_TR where  to_date(LOGSHEET_DATE,'dd/mm/rrrr') between to_date(f_from_date,'dd/mm/rrrr') and to_date(f_to_date,'dd/mm/rrrr'));
delete from  PO_TD_LOGSHEET_EMP_TR where LOG_SHEET_NO in (select LOG_SHEET_NO from PO_TH_LOGSHEET_TR where  to_date(LOGSHEET_DATE,'dd/mm/rrrr') between to_date(f_from_date,'dd/mm/rrrr') and to_date(f_to_date,'dd/mm/rrrr'));
delete from  PO_TD_LOGSHEET_SFTSTOP_TR where LOG_SHEET_NO in (select LOG_SHEET_NO from PO_TH_LOGSHEET_TR where  to_date(LOGSHEET_DATE,'dd/mm/rrrr') between to_date(f_from_date,'dd/mm/rrrr') and to_date(f_to_date,'dd/mm/rrrr'));

delete from  PO_TH_LOGSHEET_TR where  to_date(LOGSHEET_DATE,'dd/mm/rrrr') between to_date(f_from_date,'dd/mm/rrrr') and to_date(f_to_date,'dd/mm/rrrr');
  

for i in c_head 
loop

l_srno:=l_srno+1;
l_LOG_SHEET_NO:='ELOG/'||LPAD(to_char(l_srno),6,'0');


insert into   
PO_TH_LOGSHEET_TR
values
( 
  l_LOG_SHEET_NO ,      
  i.TRF_LSCRGH_D_BLS_DATE ,     
  i.TRF_LSCRGH_V_SHIFT_CODE,     
  (select LOCATION_CD from VS_MH_LOCMASTER where MAN_LOC_CD=replace(trim(i.TRF_LSCRGH_V_BERTH_NO),' ')),     --convert 
  NVL((select CALINV_VCN from vs_vsinfo_vw where VESSEL_NO=i.TRF_LSCRGH_V_VESSEL_NO),'TUT1200000') ,    --convert  
  0   ,     
  null ,     
  null ,     
  null ,     
  i.TRF_LSCRGH_D_WRK_COMMENCED, 
  i.TRF_LSCRGH_D_WRK_COMPLETED  , 
  'N'  , 
  'N', 
  'UPLOAD',       
  sysdate  ,       
  null ,       
  null ,       
  decode(SUBSTR(i.TRF_LSCRGH_V_VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1'),      
  null,     
  0,          
  0,          
  null );
  
insert into 
PO_TD_LOGSHEET_CAR_TR
select
rownum,
l_log_sheet_no,
TRF_LSCRGD1_V_IMP_EXP,
NVL((select MAX(cargo_cd) from vs_m_cargomst where MAN_CARGO_CD=TRF_LSCRGD1_V_CARGO_CODE),TRF_LSCRGD1_V_CARGO_CODE),
'N',
'N',
'N',
null,
'N',
null,
null,
null,
TRF_LSCRGD1_V_SLING_GRAB,
TRF_LSCRGD1_N_HATCH_NO,
TRF_LSCRGD1_N_HOOK_NO,
TRF_LSCRGD1_N_BAGS,
TRF_LSCRGD1_N_QUANTITY,
'U/1',
TRF_LSCRGD1_V_DERRICK_YN,
null,
'UPLOAD',
sysdate,
null,
null,
null,
TRF_LSCRGD1_V_OPERATOR,
'N',
1,
TRF_LSCRGD1_N_QUANTITY,
null,
null,
TRF_LSCRGD1_V_OPERATOR,
TRF_LSCRGD1_N_GNG_NO
from 
DM_DET
where TRF_LSCRGD1_D_BLS_DATE=i.TRF_LSCRGH_D_BLS_DATE
and TRF_LSCRGD1_V_VESSEL_NO =i.TRF_LSCRGH_V_VESSEL_NO
and TRF_LSCRGD1_V_SHIFT_CODE=i.TRF_LSCRGH_V_SHIFT_CODE
and TRF_LSCRGD1_V_BERTH_NO  =i.TRF_LSCRGH_V_BERTH_NO;


insert into PO_TD_LOGSHEET_CONT_SUMM_TR
select 
rownum,
l_log_sheet_no,
TRF_LSCRGDS_V_20FE,
TRF_LSCRGDS_V_20FL,
TRF_LSCRGDS_V_40FE,
TRF_LSCRGDS_V_40FL,
0,
0,
TRF_LSCRGDS_V_20FE+
TRF_LSCRGDS_V_20FL+
TRF_LSCRGDS_V_40FE+
TRF_LSCRGDS_V_40FL,
TRF_LSCRGDS_V_20FE+
TRF_LSCRGDS_V_20FL+
(TRF_LSCRGDS_V_40FE*2)+
(TRF_LSCRGDS_V_40FL*2),
TRF_LSCRGDS_V_20FE_EXP,
TRF_LSCRGDS_V_20FL_EXP,
TRF_LSCRGDS_V_40FE_EXP,
TRF_LSCRGDS_V_40FL_EXP,
0,
0,
TRF_LSCRGDS_V_20FE_EXP+
TRF_LSCRGDS_V_20FL_EXP+
TRF_LSCRGDS_V_40FE_EXP+
TRF_LSCRGDS_V_40FL_EXP,
TRF_LSCRGDS_V_20FE_EXP+
TRF_LSCRGDS_V_20FL_EXP+
(TRF_LSCRGDS_V_40FE_EXP*2)+
(TRF_LSCRGDS_V_40FL_EXP*2),
TRF_LSCRGDS_V_20FE_RES,
TRF_LSCRGDS_V_20FL_RES,
TRF_LSCRGDS_V_40FE_RES,
TRF_LSCRGDS_V_40FL_RES,
0,0,
TRF_LSCRGDS_V_20FE_RES+
TRF_LSCRGDS_V_20FL_RES+
TRF_LSCRGDS_V_40FE_RES+
TRF_LSCRGDS_V_40FL_RES,
TRF_LSCRGDS_V_20FE_RES+
TRF_LSCRGDS_V_20FL_RES+
(TRF_LSCRGDS_V_40FE_RES*2)+
(TRF_LSCRGDS_V_40FL_RES*2),
'UPLOAD',
sysdate,
null,
null,
null
from DM_CONTAINER 
where 
  TRF_LSCRGDS_D_BLS_DATE        =i.TRF_LSCRGH_D_BLS_DATE
and   TRF_LSCRGDS_V_VESSEL_NO   =i.TRF_LSCRGH_V_VESSEL_NO
and   TRF_LSCRGDS_V_SHIFT_CODE  =i.TRF_LSCRGH_V_SHIFT_CODE
and   TRF_LSCRGDS_V_BERTH_NO    =i.TRF_LSCRGH_V_BERTH_NO;



update 
PO_TD_LOGSHEET_CONT_SUMM_TR
set IA_TEUS=
  nvl(IA_20E,0) +          
  nvl(IA_20L,0) +         
  (nvl(IA_40E,0) * 2) +         
  (nvl(IA_40L,0) * 2) +         
  (nvl(IA_GT_40E,0) * 2) +      
  (nvl(IA_GT_40L,0) * 2) ,     
EA_TEUS=
  nvl(EA_20E,0) +          
  nvl(EA_20L,0) +         
  (nvl(EA_40E,0) * 2) +         
  (nvl(EA_40L,0) * 2) +         
  (nvl(EA_GT_40E,0) * 2) +      
  (nvl(EA_GT_40L,0) * 2) , 
RA_TEUS=  
  nvl(RA_20E,0) +          
  nvl(RA_20L,0) +         
  (nvl(RA_40E,0) * 2) +         
  (nvl(RA_40L,0) * 2) +         
  (nvl(RA_GT_40E,0) * 2) +      
  (nvl(RA_GT_40L,0) * 2) 
where   LOG_SHEET_NO=l_log_sheet_no;



insert into PO_TD_LOGSHEET_EMP_TR
select 
rownum,
l_log_sheet_no,
NVL((select max(EMPLOYEE_ROLL) from chlp_m_employee where EMPLOYEE_ROLL =lpad(TRF_LSCRGD3_N_EMPCODE,8,'0')),'0000'),
NVL((select max(DESIGNATION_ID) from chlp_m_employee where EMPLOYEE_ROLL =lpad(TRF_LSCRGD3_N_EMPCODE,8,'0')),'0000'),
'UPLOAD',
sysdate,
null,
null,
null,
null
from DM_EMPL
where
     TRF_LSCRGD3_D_BLS_DATE      =i.TRF_LSCRGH_D_BLS_DATE
and  TRF_LSCRGD3_V_VESSEL_NO     =i.TRF_LSCRGH_V_VESSEL_NO
and  TRF_LSCRGD3_V_SHIFT_CODE    =i.TRF_LSCRGH_V_SHIFT_CODE
and  TRF_LSCRGD3_V_BERTH_NO      =i.TRF_LSCRGH_V_BERTH_NO;

insert into 
PO_TD_LOGSHEET_SFTSTOP_TR
select
rownum,
l_log_sheet_no,
'A',
TRF_LSCRGDS_FROM,
TRF_LSCRGDS_TO,
TRF_LSCRGDS_TOTAL_TM*60,
(select REASON_CD from PO_M_REASON
where REASON_TYPE_CD=TRF_LSCRGDS_REASON),
null,
'UPLOAD',
sysdate,
null,
null,
null,
null,
null,
(select AUTHORISED_BY from PO_M_REASON
where REASON_TYPE_CD=TRF_LSCRGDS_REASON)
from 
DM_STOPPAGE    
where
  TRF_LSCRGDS_D_BLS_DATE    =i.TRF_LSCRGH_D_BLS_DATE
and    TRF_LSCRGDS_V_VESSEL_NO   =i.TRF_LSCRGH_V_VESSEL_NO
and    TRF_LSCRGDS_V_SHIFT_CODE  =i.TRF_LSCRGH_V_SHIFT_CODE
and    TRF_LSCRGDS_V_BERTH_NO    =i.TRF_LSCRGH_V_BERTH_NO;     


end loop;

commit;


end; 
/

