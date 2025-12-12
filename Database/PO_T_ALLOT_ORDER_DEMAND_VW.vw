CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_ALLOT_ORDER_DEMAND_VW
(ALLOTMENT_ORDER_NO, ALLOTMENT_ORDER_DATE, AGENT_CODE, AGENT_NAME, LOCATION_DESC, 
 WAREHOUSE_ID, LOCATION, POSITION)
AS 
SELECT     a.ALLOTMENT_ORDER_NO,
            a.ALLOTMENT_ORDER_DATE,
            PARTY_CODE AGENT_CODE,
            (select AGENT_NM from PO_MH_AGENT where PARTY_CD=a.PARTY_CODE) AGENT_NAME,
            (select descript from po_m_tabdet_pcs where SHORT_NAME=LOCATION_CODE and TABTYPE='WT')||'--'||
            WAREHOUSE_TYPE_DESC LOCATION_DESC,
            WAREHOUSE_ID ,
            WAREHOUSE_DESC  Location,
            WAREHOUSE_DESC Position
     FROM   PO_T_RENT_REQ_TR a,PO_T_ALLOT_ORDER_CO_VW b 
    WHERE a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO  
    --and 
    --a.zone_id =nvl((select ZONE_ID from GN_ACTIVE_SESSION),a.zone_id)
    and (select PAYMENT_REALISED_ON from gn_th_invoice where REF_CFS_NO=b.ALLOTMENT_ORDER_NO and TYPE_OF_TRANSACTION='A' and rownum=1) is not null
    and a.ALLOTMENT_ORDER_NO IS NOT NULL 
    and a.allotment_order_no not in (select APPL_NO from PO_TH_RENTAL_ENDORSE where nvl(VACATION_STATUS,'N') ='Y')
    order by a.ALLOTMENT_ORDER_NO desc
/



