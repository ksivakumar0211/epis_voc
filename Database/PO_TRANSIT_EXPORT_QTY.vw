CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TRANSIT_EXPORT_QTY
(ALLOTMENT_ORDER_NO, RENT_START_DATE, RENT_END_DATE, PARTY_CODE, LOCATION_CODE, 
 QUANTITY, QTY_TONS, CARGO_CD, UOM, ZONE_ID, 
 I_E_T_FLAG)
AS 
select allotment_order_no,demu_start_date rent_start_date,rent_end_date,party_code,LOCATION_CODE, sum(QUANTITY) QUANTITY,
QTY_TONS,CARGO_CD,UOM uom,ZONE_ID,I_E_T_FLAG
from
(
select b.IA_EA_NO allotment_order_no,TRANSIT_MOVE_ID,
APPLICATION_DATE allotment_order_date,
MOVEMENT_DATE rent_start_date,
po_process_pkg.transit_free_period (MOVEMENT_DATE,CARGO_CD,PURPOSE,b.ZONE_ID) free_days,
MOVEMENT_DATE+po_process_pkg.transit_free_period (MOVEMENT_DATE,CARGO_CD,PURPOSE,b.ZONE_ID)+1 demu_start_date,
EXPORT_CARGO_COMMENCE_DATE rent_end_date,
PARTY_CD party_code,
case when TO_LOCATION in ('LOC/21','LOC/22','LOC/23') then 'OW' else 'TW' end LOCATION_CODE,
t.QTY QUANTITY,
QTY_TONS,CARGO_CD,QUANTITY_UOM uom,
b.ZONE_ID,PURPOSE I_E_T_FLAG
from
PO_T_TRANSIT_MOVEMENT_CR t,
PO_TH_IA_EA b,
PO_TD_IA_EA_CONV_CARGO d,
PO_T_VESSEL_COMPLITION_CR c
where
t.IA_EA_NO=b.IA_EA_NO
and B.VESSEL_NO=C.VESSEL_NO
and B.IA_EA_NO=D.IA_EA_NO
and PURPOSE='E'
order by MOVEMENT_DATE
)
group by allotment_order_no,demu_start_date ,rent_end_date,party_code,LOCATION_CODE,
QTY_TONS,CARGO_CD,UOM,ZONE_ID,I_E_T_FLAG
order by demu_start_date
/



