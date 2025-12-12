CREATE OR REPLACE procedure EPISVOC.RPT_PO078_ALL_LOGSHEET_PROC
(
           P_RECORDSET OUT SYS_REFCURSOR,
           P_VCN varchar2,
           P_sub_report_id varchar2,
           p_log_dt date default null,
           p_shift  varchar2 default null
)
is           
BEGIN

if P_sub_report_id = 1 then
OPEN P_RECORDSET FOR
 select VESSEL_NO,VESSEL_NAME,'Date '||to_char(LOGSHEET_DATE,'dd/mm/rrrr') ||'                          Shift Code '|| SHIFT LOGSHEET_DATE,SHIFT, LOGSHEET_DATE LOGSHEET_DATE_dt,
(select distinct LOCATION_NAME from VS_MH_LOCMASTER where LOCATION_CD=a.LOCATION) berth,
WORK_COMMENCE_TIME,
WORK_FINISH_TIME,
round(((WORK_FINISH_TIME-WORK_COMMENCE_TIME)* 24),2) avail_hrs,
0 stop_hrs,
(select distinct LOCATION_NAME from VS_MH_LOCMASTER where LOCATION_CD=a.LOCATION) LOCATION
from
PO_TH_LOGSHEET_TR a ,
VS_VSINFO_ENDR_VW b
where VCN=p_vcn
and a.VCN=b.CALINV_VCN
--and to_date(LOGSHEET_DATE,'dd/mm/rrrr') =to_date(p_log_dt,'dd/mm/rrrr') ----remove 
order by VESSEL_NO,LOGSHEET_DATE ,SHIFT;


elsif P_sub_report_id = 2 then

OPEN P_RECORDSET FOR
select a.imp_exp_trans_flg, (select CARGO_CD_DESC from vs_m_cargomst where cargo_cd=a.CARGO_DESC ) CARGO_DESC,
EQUIPMENT_NO crane_code,OPERATOR_CODE,
sling_grab,HATCH_NUM,hook_num, qty, a.CREATED_BY--, d.CARGO_CD_DESC 
from PO_TD_LOGSHEET_CAR_TR a, PO_TH_LOGSHEET_TR b, VS_VSINFO_ENDR_VW c--, VS_M_CARGOMST d
where a.log_sheet_no=b.log_sheet_no
and b.vcn=c.CALINV_VCN
--and a.CARGO_DESC=d.CARGO_CD_DESC
and b.VCN=p_vcn
and to_date(LOGSHEET_DATE,'dd/mm/rrrr')=to_date(p_log_dt,'dd/mm/rrrr')
and shift=p_shift;

elsif P_sub_report_id = 3 then

OPEN P_RECORDSET FOR
/*select c.log_sheet_no, gang_no, on_board_or_shore, operation_type--, designation, onboard, onshore 
from PO_TH_LOGSHEET_TR a, VS_VSINFO_ENDR_VW b, PO_TD_LOGSHEET_GANG_TR c
where a.vcn=b.CALINV_VCN
and a.VCN=p_vcn
and to_date(LOGSHEET_DATE,'dd/mm/rrrr')=to_date(p_log_dt,'dd/mm/rrrr')
and shift=p_shift;*/
select '' designation,0 on_board,0 off_shore from dual;

elsif P_sub_report_id = 4 then

OPEN P_RECORDSET FOR
select c.EMPNO, c.LOG_SHEET_NO, (SELECT employee_name
                     FROM chlp_m_employee
                    WHERE employee_roll = c.empno) emp_name
from PO_TH_LOGSHEET_TR a, VS_VSINFO_ENDR_VW b, PO_TD_LOGSHEET_EMP_TR c
where a.vcn=b.CALINV_VCN
and a.log_sheet_no=c.LOG_SHEET_NO
and a.VCN=p_vcn
and to_date(LOGSHEET_DATE,'dd/mm/rrrr')=to_date(p_log_dt,'dd/mm/rrrr')
and shift=p_shift;



elsif P_sub_report_id = 5 then

OPEN P_RECORDSET FOR
SELECT c.LOG_SHEET_NO, c.stoppage_accnt, (SELECT reason_desc
                            FROM po_m_reason
                           WHERE reason_cd = c.reason_code) reason,
       c.from_time, c.upto_time, C.DTN_DURATION
  FROM PO_TH_LOGSHEET_TR a, VS_VSINFO_ENDR_VW b, po_td_logsheet_sftstop_tr c
 where a.vcn=b.CALINV_VCN
 and  A.log_sheet_no = c.LOG_SHEET_NO
 and a.VCN=p_vcn
and to_date(LOGSHEET_DATE,'dd/mm/rrrr')=to_date(p_log_dt,'dd/mm/rrrr')
and shift=p_shift;


elsif P_sub_report_id = 6 then

OPEN P_RECORDSET FOR
select c.*
from  PO_TH_LOGSHEET_TR a, VS_VSINFO_ENDR_VW b, PO_TD_LOGSHEET_CONT_SUMM_TR c
 where a.vcn=b.CALINV_VCN
 and  a.log_sheet_no = c.LOG_SHEET_NO
 and a.VCN=p_vcn
and to_date(LOGSHEET_DATE,'dd/mm/rrrr')=to_date(p_log_dt,'dd/mm/rrrr')
and shift=p_shift;


end if;

END; 
/

