CREATE OR REPLACE TRIGGER EPISVOC."PO_TD_STORE_MOVE_OCCU_GIS" after insert on PO_TD_STORE_MOVE_OCCU
for each row
begin
insert into PO_T_PLOT_AREA_GIS
select 
  rownum PLOT_GIS_ID                 ,
  a.WAREHOUSE_TYPE PLOT_TYPE                   ,
  CURR_POS_ID PLOT_ID                     ,
   SQUARE_AREA PLOT_AREA                   ,
   ACTUAL_QTY_UOM PLOT_AREA_UOM               ,
 WAREHOUSE_DESC WAREHOUSE_ID                ,
  BAY_DESC BAY_ID                      ,
  a.STORE_ORDER_ID ALLOTMENT_NO                ,
  OCCU_FROM_DATE CONTRACT_START_DATE         ,
  OCCU_TO_DATE CONTRACT_END_DATE           ,
  OCCU_TO_DATE CONTRACT_RENEW_DATE         ,
  (select AGENT_NM from po_mh_agent x where x.party_cd=a.party_cd) LESSEE_NAME                 ,
  (select STREET_NO||' '||PLACE||' '||CITY||' '||DISTRICT from po_mh_agent x where x.party_cd=a.party_cd) LESSEE_ADDRESS              ,
  TOT_AREA PLOT_AREA_OCCUPIED          ,
  AREA_UOM PLOT_OCCUPIED_UOM           ,
  (TOT_AREA/SQUARE_AREA)*100 PLOT_AREA_OCCUPIED_PERCENT  ,
  CARGO_DESC CARGO_STORED                ,
  0 RENT_ASSESSED               ,
  0 RENT_PAID                   ,
    decode('CR','Vacant','CO','Occupied','CM','Vacant') STATUS                      ,
  a.CREATED_BY                  ,
  a.CREATED_ON                  ,
  a.MODIFIED_BY                 ,
  a.MODIFIED_ON   
from PO_T_STORE_ORDER a,
PO_TH_STORE_MOVE_OCCU b,
PO_TD_STORE_MOVE_OCCU c,
PO_MD_STORE_POSITION_TR d
where a.STORE_ORDER_ID=b.STORE_ORDER_ID
and b.OCCUPANCY_ID=c.OCCUPANCY_ID
and c.CURR_POS_ID=d.POSITION_ID;
end;
/

ALTER TRIGGER EPISVOC.PO_TD_STORE_MOVE_OCCU_GIS DISABLE
/




