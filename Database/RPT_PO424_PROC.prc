CREATE OR REPLACE PROCEDURE "RPT_PO424_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date varchar2,
p_to_date   varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
--    OPEN P_RECORDSET FOR
--   select *
--    from RPT_PO424_TEMP where to_date(OCCUPATION_DT,'DD/MM/RRRR') 
--    between to_date(p_from_date,'DD/MM/RRRR')
--    and to_date(p_to_date,'DD/MM/RRRR');
    
   OPEN P_RECORDSET FOR
   select 
  OCCUPANCY_DATE OCCUPATION_DT,  
  (select AGENT_CD from po_mh_agent where PARTY_CD=c.PARTY_CODE) AGENT,  
  (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CARGO,  
  (select WAREHOUSE_DESC from PO_MH_STORE_POSITION_TR where WAREHOUSE_ID=a.WAREHOUSE_LOCATION)|| 'BAY_FROM ' ||a.BAY_FROM||' BAY_TO '||a.BAY_TO LOCATION_NO,  
  LOCATION_CODE LOCATION_TYPE,  
  ALLOTMENT_NO ALLOT_NO     ,  
  ALLOTMENT_ORDER_DATE ALLOT_DATE   ,  
  LENGTH LENGTH       ,  
  BREADTH BREADTH      ,  
  AREA AREA         ,  
  null LAST_REF_NO  ,  
  VACATION_DATE
  from PO_TD_RENTAL_OCCUPANCY a,
  PO_T_RENT_REQ_TR c,
  PO_TH_RENTAL_ENDORSE b
  where c.ALLOTMENT_ORDER_NO=b.REF_ASSESSMENT_NO
  and a.ALLOTMENT_NO=c.ALLOTMENT_ORDER_NO
  and to_date(OCCUPANCY_DATE,'DD/MM/RRRR')
    between to_date(p_from_date,'DD/MM/RRRR')
    and to_date(p_to_date,'DD/MM/RRRR');

 end; 
/

