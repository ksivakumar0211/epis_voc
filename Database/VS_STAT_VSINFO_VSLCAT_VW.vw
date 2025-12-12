CREATE OR REPLACE FORCE VIEW EPISVOC.VS_STAT_VSINFO_VSLCAT_VW
(CARGO_CAT_ORDER, CARGO_CATEGORY, CARGO_CAT_DESC, CARGO_DESC, VESSEL_NO, 
 NRT_MT, GRT_MT, DWT_MT, SAILED_DT, ANCHORAGE_DT, 
 REG_DT)
AS 
select 
CASE
    WHEN vw.CARGO_CATEGORY ='Container'
       THEN 1
    WHEN vw.CARGO_CATEGORY ='Break Bulk'
       THEN 2
    WHEN  vw.CARGO_CATEGORY ='Dry Bulk'
       THEN 3
    WHEN  vw.CARGO_CATEGORY ='Liquid Bulk'
       THEN 4
    WHEN  vw.CARGO_CATEGORY ='Lash'
       THEN 5
    WHEN  vw.CARGO_CATEGORY ='Ro-Ro'
       THEN 6
    WHEN  vw.CARGO_CATEGORY ='Passenger Carrier'
       THEN 7
    WHEN  vw.CARGO_CATEGORY ='Others(Small vessel at Zone B)'
       THEN 8
 END cargo_cat_order,
 vw.CARGO_CATEGORY, 
CASE
    WHEN vw.CARGO_CATEGORY ='Container'
       THEN 'Container'
    WHEN vw.CARGO_CATEGORY ='Break Bulk'     
       THEN 'Break Bulk'
    WHEN  vw.CARGO_CATEGORY ='Dry Bulk' and upper(nvl(vw.CARGO_DESC,'Others')) = upper('T.Coal')   
       THEN 'Mechanical'
    WHEN  vw.CARGO_CATEGORY ='Dry Bulk' and upper(nvl(vw.CARGO_DESC,'Others')) like '%FERTILIZER%'
       THEN 'Conventional - Fertiliser and FRM(Dry)'
    WHEN  vw.CARGO_CATEGORY ='Dry Bulk' and upper(nvl(vw.CARGO_DESC,'Others')) in ('STEAMING(NON-COKING)COAL(I.COAL)','WOOD CHARCOAL', 'COCONUT CHARCOAL', 'CHARCOAL IN BAGS', 'coal') 
       THEN 'Conventional - Coal'
     WHEN  vw.CARGO_CATEGORY ='Dry Bulk'
       THEN 'Conventional - Others'       
    WHEN  vw.CARGO_CATEGORY ='Liquid Bulk'  and upper(nvl(vw.CARGO_DESC,'Others')) like '%CRUDE%'
       THEN 'Crude'
    WHEN  vw.CARGO_CATEGORY ='Liquid Bulk'  and upper(nvl(vw.CARGO_DESC,'Others')) like '%PRODUCT%'
       THEN 'Product'
    WHEN  vw.CARGO_CATEGORY ='Liquid Bulk'  and upper(nvl(vw.CARGO_DESC,'Others')) like '%LPG%'
       THEN 'LPG/LNG'
    WHEN  vw.CARGO_CATEGORY ='Liquid Bulk'  and upper(nvl(vw.CARGO_DESC,'Others')) like '%FRM%'
       THEN 'FRM(L.Ammn. and P.Acd.'
    WHEN  vw.CARGO_CATEGORY ='Liquid Bulk'  and upper(nvl(vw.CARGO_DESC,'Others')) like '%CHIMICAL%'
       THEN 'Chimicals(VCM and CAUS.S.Acid)'
    WHEN  vw.CARGO_CATEGORY ='Liquid Bulk'  and upper(nvl(vw.CARGO_DESC,'Others')) in ('OIL SEEDS','FURNACE  OIL','PALM OIL','ANIMAL AND VEG-OILS')
       THEN 'Vegitable Oil(E.OIL)'
    WHEN  vw.CARGO_CATEGORY ='Liquid Bulk'
       THEN 'Others'
    WHEN  vw.CARGO_CATEGORY ='Lash'
       THEN 'Lash'
    WHEN  vw.CARGO_CATEGORY ='Ro-Ro'
       THEN 'Ro-Ro'
    WHEN  vw.CARGO_CATEGORY ='Passenger Carrier'
       THEN 'Passenger Carrier'
    WHEN  vw.CARGO_CATEGORY ='Others(Small vessel at Zone B)'
       THEN 'Others(Small vessel at Zone B)'
 END cargo_cat_desc,
 nvl(vw.CARGO_DESC,'Others') as CARGO_DESC, vw.VESSEL_NO, vw.NRT_MT, 
 vw.GRT_MT, vw.DWT_MT, vw.SAILED_DT, vw.ANCHORAGE_DT, vw.REG_DT
from         
VS_STAT_VSINFO_VSLCAT_FN_VW vw
order by cargo_cat_order, cargo_cat_desc
/



