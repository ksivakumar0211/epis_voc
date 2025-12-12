CREATE OR REPLACE PROCEDURE EPISVOC.PROC_GN030_05 (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_year varchar2,
p_to_year varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin

 OPEN P_RECORDSET FOR 
  select *
 from RPT_GN030_05_TEMP where year between p_from_year and p_to_year order by SL_NO;
 
 end PROC_GN030_05; 
/

