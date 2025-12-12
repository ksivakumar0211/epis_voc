CREATE OR REPLACE FORCE VIEW EPISVOC.PIS_HANDLED_QTY_VW
(CARGO, CARGO_TYPE, IMP_EXP_FLAG, ORG_DEST_PORT, NATURE_OP_TYPE, 
 FILED_QTY, FILED_QTY_UOM, HANDLED_QTY, FOB, VESSEL_NO)
AS 
select CARGO,CARGO_TYPE,IMP_EXP_FLAG,MAX(ORG_DEST_PORT) ORG_DEST_PORT,
NATURE_OP_TYPE,SUM(FILED_QTY) FILED_QTY,FILED_QTY_UOM,MAX(HANDLED_QTY) HANDLED_QTY,SUM(FOB) FOB,VESSEL_NO
from
(
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
(select CARGO_CATEGORY from vs_m_cargotype where CARGO_TYPE_CD =(select CARGO_TYPE_CD from vs_m_cargomst where CARGO_CD=c.CARGO_CD) ) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd and vcn=a.vcn ) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
--and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=:P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='S'
union
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
(select CARGO_CATEGORY from vs_m_cargotype where CARGO_TYPE_CD =(select CARGO_TYPE_CD from vs_m_cargomst where CARGO_CD=c.CARGO_CD) ) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd and vcn=a.vcn ) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
--and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=:P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='C'
union
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
(select CARGO_CATEGORY from vs_m_cargotype where CARGO_TYPE_CD =(select CARGO_TYPE_CD from vs_m_cargomst where CARGO_CD=c.CARGO_CD) ) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd and vcn=a.vcn ) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
--and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=:P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='O'
union
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
decode(quantity_uom,'U/1','Liquid bulk','Dry Bulk') NATURE_OP_TYPE,
--(select decode(y.SHIFT_CRANE_DERRIK ,'L','Liquid Bulk','Dry Bulk')
--from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
--where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
--and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=:P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='G'
union
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
decode(quantity_uom,'U/1','Liquid bulk','Dry Bulk') NATURE_OP_TYPE,
--(select decode(y.SHIFT_CRANE_DERRIK ,'L','Liquid Bulk','Dry Bulk')
--from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
--where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
--and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=:P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='A'
union
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
decode(quantity_uom,'U/1','Liquid bulk','Dry Bulk') NATURE_OP_TYPE,
--(select decode(y.SHIFT_CRANE_DERRIK ,'L','Liquid Bulk','Dry Bulk')
--from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
--where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
--and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=:P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) is null
)
group by CARGO,CARGO_TYPE,IMP_EXP_FLAG,NATURE_OP_TYPE,HANDLED_QTY,VESSEL_NO,FILED_QTY_UOM
/



