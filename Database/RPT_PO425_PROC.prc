CREATE OR REPLACE PROCEDURE "RPT_PO425_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_year                    varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR
select * from  RPT_PO425_TEMP
where year=p_year 
order by SLNO;
end ; 
/

