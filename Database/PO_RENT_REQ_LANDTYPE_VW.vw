CREATE OR REPLACE FORCE VIEW EPISVOC.PO_RENT_REQ_LANDTYPE_VW
(LANDTYPE, LOCATION_NAME, LOCATION_CD, UOM_CD, UOM, 
 RENT_BASIS_CD, RENT_BASIS, ACTIVE_FLAG, ZONE_ID, BASE_RATE, 
 UOM_DESC)
AS 
select LANDTYPE, LOCATION_NAME, LOCATION_CD, UOM_CD, UOM, 
 RENT_BASIS_CD, RENT_BASIS, ACTIVE_FLAG, ZONE_ID, BASE_RATE, 
 UOM_DESC from
(select 
distinct a.remarks landtype,a.descript location_name,
 LOCATION_CODE location_cd,
 UNIT_QTY_UOM_CD uom_cd,
(SELECT uom_desc
FROM vs_m_uom
WHERE uom_cd = unit_qty_uom_cd) uom,
(SELECT substr(uom_desc,1,1)
FROM vs_m_uom
WHERE uom_cd = UNIT_TIME_UOM_CD) rent_basis_cd,
(SELECT uom_desc
FROM vs_m_uom
WHERE uom_cd = UNIT_TIME_UOM_CD) rent_basis,
'Y' ACTIVE_FLAG,
a.CREATED_BY ZONE_ID,
(select RATE from po_m_rent_license_sor where  SOR_SLAB_ID =(select min(SOR_SLAB_ID) from po_m_rent_license_sor where LOCATION_CODE=s.LOCATION_CODE and UNIT_TIME_UOM_CD=s.UNIT_TIME_UOM_CD)
and LOCATION_CODE=s.LOCATION_CODE and UNIT_TIME_UOM_CD=s.UNIT_TIME_UOM_CD) base_rate,
Initcap('Per '||UNIT_QTY||' '||(SELECT uom_desc
FROM vs_m_uom
WHERE uom_cd = unit_qty_uom_cd)||' Per '||(SELECT uom_desc
FROM vs_m_uom
WHERE uom_cd = UNIT_TIME_UOM_CD)) UOM_DESC,a.FIELD_CODE
from po_m_rent_license_sor s,po_m_tabdet_pcs a
 WHERE tabtype = 'GT' AND a.short_name =s.LOCATION_CODE
 order by a.FIELD_CODE)
/



