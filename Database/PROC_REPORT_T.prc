CREATE OR REPLACE PROCEDURE "PROC_REPORT_T" (
P_RECORDSET OUT SYS_REFCURSOR,
p_cargo_cd varchar2 default null)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
 --STR_SQLSTRING:='select * from vs_m_cargomst ';
 
 
 
 OPEN P_RECORDSET FOR select CARGO_CD,CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=NVL(p_cargo_cd,CARGO_CD) ;
 end EPISVOC.PROC_REPORT_T; 
/

