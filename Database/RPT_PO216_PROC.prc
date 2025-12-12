CREATE OR REPLACE PROCEDURE "RPT_PO216_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date varchar2,
p_to_date   varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
--    OPEN P_RECORDSET FOR
--   select *
--    from RPT_PO216_TEMP where to_date(DATE_OF_VAC,'DD/MM/RRRR') between to_date(p_from_date,'DD/MM/RRRR')
--    and to_date(p_to_date,'DD/MM/RRRR');
    
  OPEN P_RECORDSET FOR  
  select rownum SL_NO,         
  (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CARGO ,        
  ALLOTMENT_ORDER_NO ALLOT_NO,      
  (SELECT x.warehouse_desc||'-'||x.BAY_DESC
                   FROM po_md_store_position_tr x
                  WHERE x.position_id = a.position_id) LOC,      
  (select AGENT_NM from po_mh_agent where PARTY_CD=a.PARTY_CODE) AGENT,      
  ALLOTMENT_ORDER_DATE DATE_OF_OCCU,  
  VACATION_DATE DATE_OF_VAC,   
  round((VACATION_DATE-ALLOTMENT_ORDER_DATE))+1 DWELL_TIME ,
  (SELECT vessel_no
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = a.vcn) vessel_no,
(SELECT vessel_name 
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = a.vcn) vessel_name   
  from PO_T_RENT_REQ_TR a ,PO_TH_RENTAL_ENDORSE b
  where a.ALLOTMENT_ORDER_NO=b.REF_ASSESSMENT_NO
  and LOCATION_CODE not in ('MYC','MYO')
  and to_date(VACATION_DATE,'DD/MM/RRRR') between to_date(p_from_date,'DD/MM/RRRR')
    and to_date(p_to_date,'DD/MM/RRRR');
    

 end; 
/

