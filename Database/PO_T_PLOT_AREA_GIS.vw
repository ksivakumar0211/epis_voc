CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_PLOT_AREA_GIS
(PLOT_GIS_ID, PLOT_TYPE, PLOT_ID, PLOT_AREA, PLOT_AREA_UOM, 
 WAREHOUSE_ID, BAY_ID, ALLOTMENT_NO, CONTRACT_START_DATE, CONTRACT_END_DATE, 
 CONTRACT_RENEW_DATE, LESSEE_NAME, LESSEE_ADDRESS, PLOT_AREA_OCCUPIED, PLOT_OCCUPIED_UOM, 
 PLOT_AREA_OCCUPIED_PERCENT, CARGO_STORED, RENT_ASSESSED, RENT_PAID, STATUS, 
 CREATED_BY, CREATED_ON, MODIFIED_BY, MODIFIED_ON, PLOT_WHS_FLAG)
AS 
SELECT   ROWNUM PLOT_GIS_ID,
            a.WAREHOUSE_TYPE PLOT_TYPE,
            D.BAY_DESC PLOT_ID,
            SQUARE_AREA PLOT_AREA,
            ACTUAL_QTY_UOM PLOT_AREA_UOM,
            WAREHOUSE_DESC WAREHOUSE_ID,
            BAY_DESC BAY_ID,
            a.STORE_ORDER_ID ALLOTMENT_NO,
            OCCU_FROM_DATE CONTRACT_START_DATE,
            OCCU_TO_DATE CONTRACT_END_DATE,
            OCCU_TO_DATE CONTRACT_RENEW_DATE,
            (SELECT   AGENT_NM
               FROM   po_mh_agent x
              WHERE   x.party_cd = a.party_cd)
               LESSEE_NAME,
            (SELECT      STREET_NO
                      || ' '
                      || PLACE
                      || ' '
                      || CITY
                      || ' '
                      || DISTRICT
               FROM   po_mh_agent x
              WHERE   x.party_cd = a.party_cd)
               LESSEE_ADDRESS,
            TOT_AREA PLOT_AREA_OCCUPIED,
            AREA_UOM PLOT_OCCUPIED_UOM,
            (TOT_AREA / SQUARE_AREA) * 100 PLOT_AREA_OCCUPIED_PERCENT,
            CARGO_DESC CARGO_STORED,
            0 RENT_ASSESSED,
            0 RENT_PAID,
            DECODE ('CR', 'Vacant', 'CO', 'Occupied', 'CM', 'Vacant') STATUS,
            a.CREATED_BY,
            a.CREATED_ON,
            a.MODIFIED_BY,
            a.MODIFIED_ON,
            (SELECT   REMARKS
               FROM   PO_M_TABDET_PCS
              WHERE   TABTYPE = 'WT' AND FIELD_CODE = a.WAREHOUSE_TYPE)
               PLOT_WHS_FLAG
     FROM   PO_T_STORE_ORDER a,
            PO_TH_STORE_MOVE_OCCU b,
            PO_TD_STORE_MOVE_OCCU c,
            PO_MD_STORE_POSITION_TR d
    WHERE       a.STORE_ORDER_ID = b.STORE_ORDER_ID
            AND b.OCCUPANCY_ID = c.OCCUPANCY_ID
            AND c.CURR_POS_ID = d.POSITION_ID order by PLOT_GIS_ID desc
/



