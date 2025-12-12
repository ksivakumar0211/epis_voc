CREATE OR REPLACE PROCEDURE "RPT_PO209_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_as_on_date           varchar2
 )
is
begin

 /* OPEN P_RECORDSET FOR
  select * from RPT_PO209_TEMP
  where to_char(to_date(ALLOT_DATE,'dd-mm-rrrr'),'dd-mm-rrrr') = to_char(to_date(p_as_on_date,'dd-mm-rrrr'),'dd-mm-rrrr');*/
  
   OPEN P_RECORDSET FOR
  select 
  null BAY_FROM,      
  null BAY_TO  ,      
  null SIDE    ,      
  null BLK     ,      
  null LENGTH  ,      
  null BREADTH ,      
  QUANTITY AREA    ,      
  (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD= a.CARGO_CODE) CARGO   ,      
 'R' STATUS  ,      
  ALLOTMENT_ORDER_NO ALLOTMENT_NO,  
  ALLOTMENT_ORDER_DATE ALLOT_DATE,    
  (select AGENT_NM from po_mh_agent where party_cd = PARTY_CODE) AGENT   ,      
  LOCATION_CODE LOCATION,
    (SELECT vessel_no
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = A.vcn) vessel_no,
(SELECT vessel_name 
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = A.vcn) vessel_name
  from 
  PO_T_RENT_REQ_TR a
  where LOCATION_CODE not in ('SW')
  and  to_date(ALLOTMENT_ORDER_DATE,'dd-mm-rrrr') <= to_date(p_as_on_date,'dd-mm-rrrr')
  and NVL(VACATION_FLAG,'N')='Y'
  union
  select   
  b.BAY_FROM BAY_FROM,      
  b.BAY_TO BAY_TO  ,      
  SIDE SIDE    ,      
  UNITS BLK     ,      
  LENGTH LENGTH  ,      
  BREADTH BREADTH ,      
  AREA AREA    ,      
  (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD= x.CARGO_CODE) CARGO   ,      
  'R' STATUS  ,      
  a.ALLOTMENT_NO ALLOTMENT_NO,  
  a.OCCUPANCY_DATE ALLOT_DATE,    
  (select AGENT_NM from po_mh_agent where party_cd = x.PARTY_CODE) AGENT   ,      
  'SW' LOCATION,
  (SELECT vessel_no
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = X.vcn) vessel_no,
(SELECT vessel_name 
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = X.vcn) vessel_name
  from PO_T_RENT_REQ_TR x ,
  PO_TD_RENTAL_OCCUPANCY b,
  PO_TH_RENTAL_OCCUPANCY a
  where a.OCCUPANCY_ID=b.OCCUPANCY_ID
  and x.ALLOTMENT_ORDER_NO=a.ALLOTMENT_NO
 -- and LOCATION_CODE in ('SW')
  --and NVL(VACATION_FLAG,'N')='Y'
  and  to_date(a.OCCUPANCY_DATE,'dd-mm-rrrr') <= to_date(p_as_on_date,'dd-mm-rrrr');
  
end ; 
/

