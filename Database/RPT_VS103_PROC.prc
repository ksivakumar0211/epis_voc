CREATE OR REPLACE procedure EPISVOC.RPT_VS103_PROC(P_RECORDSET  OUT   SYS_REFCURSOR,
p_year varchar2)
is
begin


OPEN P_RECORDSET FOR
select 
vw.PORT_NONPORT_AC, initcap(vw.DTN_DESC) DTN_DESC,
case
 when vw.CARGO_CATEGORY = 'Dry Bulk' and cargo_cat_desc = 'Mechanical'
 then  'Dry Bulk - Mechanical'
  when vw.CARGO_CATEGORY = 'Dry Bulk' and cargo_cat_desc != 'Mechanical'
 then  'Dry Bulk - Conventional'
 else
  vw.CARGO_CATEGORY
end CARGO_CAT_DESC,
sum(vw.DTN_TIME)
from VS_STAT_PRE_BERTHING_DETEN_VW vw
WHERE vw.anchorage_dt BETWEEN TO_DATE ('01-04-'||substr(p_year,1,instr(p_year,'-')-1), 'dd-mm-rrrr')
                                     AND TO_DATE ('31-03-'||substr(p_year,1,2)||substr(p_year,instr(p_year,'-')+1), 'dd-mm-rrrr')
and vw.CARGO_CATEGORY not in ('Others(Small vessel at Zone B)')
group by vw.PORT_NONPORT_AC, vw.DTN_DESC, vw.CARGO_CATEGORY, CARGO_CAT_DESC
order by vw.PORT_NONPORT_AC, vw.DTN_DESC, vw.CARGO_CATEGORY, CARGO_CAT_DESC;
end; 
/

