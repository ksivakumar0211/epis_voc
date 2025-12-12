CREATE OR REPLACE PROCEDURE EPISVOC.PROC_GN030_15 (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_year varchar2,
p_to_year varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
 --STR_SQLSTRING:='select * from vs_m_cargomst ';



 OPEN P_RECORDSET FOR
  select *
 from RPT_GN030_15_TEMP where year between p_from_year and p_to_year order by SERIAL,NAME_CRAFT ;

 end PROC_GN030_15; 
/

