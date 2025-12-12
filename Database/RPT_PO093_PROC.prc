CREATE OR REPLACE PROCEDURE "RPT_PO093_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_FROM_DATE     varchar2,
P_TO_DATE       varchar2,
p_subreport_id       number
)
IS
BEGIN

if p_subreport_id=1 then
     OPEN P_RECORDSET FOR
        select *
         from RPT_PO093_TEMP a
         where to_date(a.VSL_SHIFT_DATE,'dd-mm-rrrr') between
         to_date(P_FROM_DATE,'dd-mm-rrrr') and to_date(P_TO_DATE,'dd-mm-rrrr');
elsif p_subreport_id=2 then
      OPEN P_RECORDSET FOR
         SELECT *
          FROM RPT_PO093B_TEMP
          /*where to_date(a.VSL_SHIFT_DATE,'dd-mm-rrrr') between
         to_date(P_FROM_DATE,'dd-mm-rrrr') and to_date(P_TO_DATE,'dd-mm-rrrr')*/
         ;
    end if;
END; 
/

