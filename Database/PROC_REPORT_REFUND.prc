CREATE OR REPLACE PROCEDURE "PROC_REPORT_REFUND" (
P_RECORDSET OUT SYS_REFCURSOR,
p_cargo_cd varchar2 default null)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
 --STR_SQLSTRING:='select * from vs_m_cargomst ';
 
 
 
 OPEN P_RECORDSET FOR 
 select 'CFS001' SL_NO,sysdate TRANS_NO,sysdate TDATE,'ABC' AGENT_CODE,'V1' VESSEL_NO, 100 amount 
 from dual ;
 end EPISVOC.PROC_REPORT_REFUND; 
/

