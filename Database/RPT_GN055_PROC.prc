CREATE OR REPLACE PROCEDURE "RPT_GN055_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null,
p_report_id       number
)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
 if p_report_id=1 then
    OPEN P_RECORDSET FOR
        select * from RPT_GN055_DET1
        where to_date(T_DATE,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
 elsif p_report_id=2 then
     OPEN P_RECORDSET FOR
       select * from RPT_GN055_DET2
  where to_date(TDATE,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
  end if;
 end; 
/

