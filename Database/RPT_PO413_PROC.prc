CREATE OR REPLACE PROCEDURE "RPT_PO413_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_year                    varchar2 default null)
is
begin

-- OPEN P_RECORDSET FOR
--select IMP_EXP,
--decode(IMP_EXP,'Import', 1, 2) impexp,
--CARGO,
--QTYHNDLED_FY,
--QTYHNDLED_TY,
--NOVESSEL_FY,
--NOVESSEL_TY,
--TUES_FY,
--TUES_TO,
--YEAR,
--QTYHNDLED_DIFF,
--NOVESSEL_DIFF,
--TUES_DIFF
--from RPT_PO413_TEMP
--where year=p_year
--order by impexp;

OPEN P_RECORDSET FOR
select IMP_EXP,
impexp,
CARGO,
(select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_PREV(a.year) and cargo=a.cargo) QTYHNDLED_FY,
SUM(WEIGHTTOT) QTYHNDLED_TY,
(select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_PREV(a.year) and cargo=a.cargo) NOVESSEL_FY,
count(distinct VESSEL_NO) NOVESSEL_TY,
(select SUM(TEUS) 
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_PREV(a.year) and cargo=a.cargo) TUES_FY,
SUM(TEUS) TUES_TO,
YEAR,
SUM(WEIGHTTOT)-(select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_PREV(a.year) and cargo=a.cargo) QTYHNDLED_DIFF,
count(distinct VESSEL_NO)-(select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_PREV(a.year) and cargo=a.cargo) NOVESSEL_DIFF,
SUM(TEUS)-(select SUM(TEUS) 
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_PREV(a.year) and cargo=a.cargo) TUES_DIFF
from PO_LOGSHEET_TON_HANDLED_YR_VW a
where year=p_year
group by impexp,imp_exp,CARGO,YEAR
order by impexp;

end ; 
/

