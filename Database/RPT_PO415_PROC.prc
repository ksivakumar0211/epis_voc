CREATE OR REPLACE PROCEDURE "RPT_PO415_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_as_on_date         VARCHAR2  default null
)
is
begin

-- OPEN P_RECORDSET FOR
--  select * from RPT_PO415
--  where F_71 = p_as_on_date ;
OPEN P_RECORDSET FOR
select  
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY(p_as_on_date) and nvl(imp_exp,'Import')='Import' and cargo <> 'Container') F_1   ,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and nvl(imp_exp,'Import')='Import' and cargo <> 'Container'),0) F_6 ,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY(p_as_on_date) and nvl(imp_exp,'Import')='Import' and cargo <> 'Container')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and imp_exp='Import' and cargo <> 'Container'),0) F_15,  
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY(p_as_on_date) and nvl(imp_exp,'Import') <>'Import' and cargo <> 'Container') F_2   ,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and imp_exp='Import' and cargo <> 'Container'),0) F_5 ,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY(p_as_on_date) and nvl(imp_exp,'Import')<>'Import' and cargo <> 'Container')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and nvl(imp_exp,'Import') <>'Import' and cargo <> 'Container'),0) F_14,    
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date) and nvl(imp_exp,'Import')='Import' and cargo <> 'Container') F_9   ,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and nvl(imp_exp,'Import')='Import' and cargo <> 'Container'),0) F_12 ,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date) and nvl(imp_exp,'Import')='Import' and cargo <> 'Container')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and imp_exp='Import' and cargo <> 'Container'),0) F_18,  
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date) and nvl(imp_exp,'Import')<>'Import' and cargo <> 'Container') F_8   ,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and nvl(imp_exp,'Import')='Import' and cargo <> 'Container'),0) F_11 ,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date) and nvl(imp_exp,'Import')<>'Import' and cargo <> 'Container')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and imp_exp<>'Import' and cargo <> 'Container'),0) F_17, 
   (select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY(p_as_on_date)  and cargo <> 'Container') F_21   ,
  nvl((select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo <> 'Container'),0) F_20 ,  
    (select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY(p_as_on_date)  and cargo <> 'Container')-
 nvl((select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo <> 'Container'),0) F_19,  
  (select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date)  and cargo <> 'Container') F_27   ,
  nvl((select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo <> 'Container'),0) F_26 ,  
    (select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date)  and cargo <> 'Container')-
 nvl((select count(distinct VESSEL_NO)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo <> 'Container'),0) F_25,    
  (select SUM(TEUS)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY(p_as_on_date)  and cargo = 'Container') F_24   ,
  nvl((select SUM(TEUS)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'Container'),0) F_23 ,  
    (select SUM(TEUS)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY(p_as_on_date)  and cargo = 'Container')-
 nvl((select SUM(TEUS)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'Container'),0) F_22,  
  (select SUM(TEUS)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date)  and cargo = 'Container') F_51   ,
  nvl((select SUM(TEUS)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'Container'),0) F_50 ,  
    (select SUM(TEUS)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date)  and cargo = 'Container')-
 nvl((select SUM(TEUS)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'Container'),0) F_49,     
  0 F_30,  
  0 F_29,  
  0 F_28,  
  0 F_54,  
  0 F_53,  
  0 F_52,  
 (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY(p_as_on_date)  and cargo = 'T.COAL') F_57   ,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'T.COAL'),0) F_56 ,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY(p_as_on_date)  and cargo = 'T.COAL')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where  year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'T.COAL'),0) F_55, 
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date)  and cargo = 'T.COAL') F_33   ,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'T.COAL'),0) F_32 ,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date)  and cargo = 'T.COAL')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'T.COAL'),0) F_31,       
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_date(LOGSHEET_DATE,'dd/mm/rrrr') = to_date(p_as_on_date,'dd/mm/rrrr') and year=get_fin_year_YY(p_as_on_date)  and cargo = 'T.COAL') F_36   ,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_date(LOGSHEET_DATE,'dd/mm/rrrr') = to_date(p_as_on_date,'dd/mm/rrrr') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'T.COAL'),0) F_35 ,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_date(LOGSHEET_DATE,'dd/mm/rrrr') = to_date(p_as_on_date,'dd/mm/rrrr') and year=get_fin_year_YY(p_as_on_date)  and cargo = 'T.COAL')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_date(LOGSHEET_DATE,'dd/mm/rrrr') = to_date(p_as_on_date,'dd/mm/rrrr') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo = 'T.COAL'),0) F_34,         
  0 F_39,  
  0 F_38,  
  0 F_40,  
  0 F_37,  
  0 F_63,  
  0 F_66,  
  0 F_60,  
  0 F_44,  
  0 F_43,  
  0 F_42,  
  0 F_41,  
  0 F_62,  
  0 F_65,  
  0 F_59,  
  0 F_48,  
  0 F_47,  
  0 F_46,  
  0 F_45,  
  0 F_61,  
  0 F_64,  
  0 F_58,  
  0 F_72,  
  0 F_73,  
  0 F_74,  
  0 F_75,  
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))) F_67,  
  get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) F_68,  
  get_fin_year_YY(p_as_on_date) F_69,  
  (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY(p_as_on_date)) F_70,  
  0 F_71,  
   (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY(p_as_on_date) and cargo <> 'Container') F_3,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo <> 'Container'),0) F_4,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY(p_as_on_date)  and cargo <> 'Container')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo <> 'Container'),0) F_13,  
   (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date)  and cargo <> 'Container') F_7   ,
  nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo <> 'Container'),0) F_10 ,  
    (select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY(p_as_on_date)  and cargo <> 'Container')-
 nvl((select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where to_char(LOGSHEET_DATE,'mm') = to_char(to_date(p_as_on_date,'dd/mm/rrrr'),'mm') and year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date))  and cargo <> 'Container'),0) F_16 
  from dual;




 /*
  
  select 
(select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY(p_as_on_date) and imp_exp='Import' and cargo <> 'Container') f1,  
(select SUM(WEIGHTTOT)
from PO_LOGSHEET_TON_HANDLED_YR_VW
where year=get_fin_year_YY_prev(get_fin_year_YY(p_as_on_date)) and imp_exp='Import' and cargo <> 'Container') f6,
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
group by impexp,imp_exp,YEAR
order by impexp;
  */
  
end ; 
/

