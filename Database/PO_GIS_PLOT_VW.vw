CREATE OR REPLACE FORCE VIEW EPISVOC.PO_GIS_PLOT_VW
(WAREHOUSE_PLOT, PLOTLOCATION, PLOTID, PLOTAREA, ALLOTMENTNO, 
 CONTRACTSTARTDATE, CONTRACTENDDATE, CONTRACTRENDATE, LESSEENAME, LESSEEADDRESS, 
 AREAOCCUPIED, OCCUPIEDPERCENTAGE, CARGOSTORED, VOLUMEOFCARGO, STATUS)
AS 
SELECT      'PLOT' Warehouse_PLOT,
            WAREHOUSE_DESC PlotLocation,
            BAY_DESC PlotID,
            QUANTITY PlotArea,
            ALLOTMENT_ORDER_NO AllotmentNo,
            to_date(ALLOTMENT_ORDER_DATE,'dd/mm/rrrr') ContractStartDate,
            to_date(NVL(RENT_END_DATE,ALLOTMENT_ORDER_DATE+RENT_START_DATE),'dd/mm/rrrr') ContractEndDate,
            ALLOTMENT_ORDER_DATE ContractRenDate,
            (select AGENT_NM from po_mh_agent where PARTY_CD=PARTY_CODE) LesseeName,
            (select PLACE||' '||CITY||' '||DISTRICT from po_mh_agent where PARTY_CD=PARTY_CODE) LesseeAddress,
            QUANTITY AreaOccupied,
            100 OccupiedPercentage,
            (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CargoStored,
            CARGO_QTY_MT VolumeofCargo,
            'Occupied' Status
     FROM 
     PO_T_RENT_REQ_TR a,po_m_tabdet_pcs b,PO_MD_STORE_POSITION_TR c
     where ALLOTMENT_ORDER_NO is not null
     and nvl(VACATION_FLAG,'N') = 'N'
     and tabtype='WT'
     and b.SHORT_NAME=a.LOCATION_CODE
     and b.REMARKS='PLOT' 
     and c.POSITION_ID=a.POSITION_ID
 UNION
 SELECT      'PLOT' Warehouse_PLOT,
            WAREHOUSE_DESC PlotLocation,
            BAY_DESC PlotID,
            QUANTITY PlotArea,
            ALLOTMENT_ORDER_NO AllotmentNo,
            to_date(ALLOTMENT_ORDER_DATE,'dd/mm/rrrr') ContractStartDate,
            to_date(NVL(RENT_END_DATE,ALLOTMENT_ORDER_DATE+RENT_START_DATE),'dd/mm/rrrr') ContractEndDate,
            ALLOTMENT_ORDER_DATE ContractRenDate,
            (select AGENT_NM from po_mh_agent where PARTY_CD=PARTY_CODE) LesseeName,
            (select PLACE||' '||CITY||' '||DISTRICT from po_mh_agent where PARTY_CD=PARTY_CODE) LesseeAddress,
            QUANTITY AreaOccupied,
            100 OccupiedPercentage,
            (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CargoStored,
            CARGO_QTY_MT VolumeofCargo,
            'Vacant' Status
     FROM 
     PO_T_RENT_REQ_TR a,po_m_tabdet_pcs b,PO_MD_STORE_POSITION_TR c
     where ALLOTMENT_ORDER_NO is not null
     and nvl(VACATION_FLAG,'N') = 'Y'
     and tabtype='WT'
     and b.SHORT_NAME=a.LOCATION_CODE
     and b.REMARKS='PLOT' 
     and c.POSITION_ID=a.POSITION_ID
/



