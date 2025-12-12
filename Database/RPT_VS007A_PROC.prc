CREATE OR REPLACE PROCEDURE EPISVOC.RPT_VS007A_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date     VARCHAR2,
p_to_date       VARCHAR2
)
is
begin

 OPEN P_RECORDSET FOR
   select * from RPT_VS007A_TEMP
  where to_date(rpt_date,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
end ; 
/

