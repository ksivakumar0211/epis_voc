CREATE OR REPLACE PROCEDURE "RPT_PO417_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date varchar2,
p_to_date   varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
--    OPEN P_RECORDSET FOR
--   select *
--    from RPT_PO417_TEMP where to_char(to_date(ALLOT_DATE,'DD/MM/RRRR'),'DD/MM/RRRR') 
--    between to_char(to_date(p_from_date,'DD/MM/RRRR'),'DD/MM/RRRR')
--    and to_char(to_date(p_to_date,'DD/MM/RRRR'),'DD/MM/RRRR');
    
  OPEN P_RECORDSET FOR
   select
  ALLOTMENT_NO ALLOT_NO   , 
  OCCUPANCY_DATE ALLOT_DATE  ,
  (select AGENT_CD from po_mh_agent where PARTY_CD=c.PARTY_CODE) AGENT_CD ,   
  (select AGENT_NM from po_mh_agent where PARTY_CD=c.PARTY_CODE) AGENT_NAME,  
  (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CARGO,       
  AREA AREA_ALLOT , 
   (select WAREHOUSE_DESC from PO_MH_STORE_POSITION_TR where WAREHOUSE_ID=a.WAREHOUSE_LOCATION)|| 'BAY_FROM ' ||a.BAY_FROM||' BAY_TO '||a.BAY_TO LOCATION,    
  OCCUPANCY_DATE LOC_DT,      
  null PKGS,        
  CARGO_QTY_MT WEIGHT,      
  LENGTH LENGTH_SQM,  
  BREADTH BREDTH_SQM,
  (SELECT vessel_no
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = C.vcn) vessel_no,
(SELECT vessel_name 
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = C.vcn) vessel_name  
  from PO_TD_RENTAL_OCCUPANCY a,
  PO_T_RENT_REQ_TR c
  where a.ALLOTMENT_NO=c.ALLOTMENT_ORDER_NO
  and to_date(OCCUPANCY_DATE,'DD/MM/RRRR')
    between to_date(p_from_date,'DD/MM/RRRR')
    and to_date(p_to_date,'DD/MM/RRRR');


 end; 
/

