CREATE OR REPLACE PROCEDURE "RPT_PO412_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date varchar2,
p_to_date   varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
--    OPEN P_RECORDSET FOR
--    select *
--    from RPT_PO412_TEMP where to_char(to_date(OCCUPATION_DATE,'DD/MM/RRRR'),'DD/MM/RRRR') 
--    between to_char(to_date(p_from_date,'DD/MM/RRRR'),'DD/MM/RRRR')
--    and to_char(to_date(p_to_date,'DD/MM/RRRR'),'DD/MM/RRRR');
    
    
  OPEN P_RECORDSET FOR  
  select 
  (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) Cargo,
    (select AGENT_NM from po_mh_agent where PARTY_CD=a.PARTY_CODE) AGENT,   
QUANTITY AREA_OCCUPIED,      
  a.RENT_AMOUNT RENT_DUES_COLLEC ,       
c.REMARKS ,
ALLOTMENT_ORDER_DATE OCCUPATION_DATE,
(SELECT vessel_no
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = c.vcn) vessel_no,
(SELECT vessel_name 
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = c.vcn) vessel_name
  from 
  PO_demand_note_data a,
  CT_T_ASSESS_DEMAND_NOTE b,
  PO_T_RENT_REQ_TR c,
  PO_RENT_SCHEDULE_DATA d
  where a.DEMAND_NOTE_ID=b.DEMAND_NOTE_ID
  and a.ALLOTMENT_ORDER_NO=c.ALLOTMENT_ORDER_NO
  and a.ALLOTMENT_ORDER_NO=d.ALLOTMENT_ORDER_NO
  and a.PROCESS_ID=D.PROCESS_ID
  AND A.PARTY_CODE=D.PARTY_CODE
  AND A.ASSESS_DATE=D.ASSESS_DATE
  and to_date(ALLOTMENT_ORDER_DATE,'DD/MM/RRRR')
    between to_date(p_from_date,'DD/MM/RRRR')
    and to_date(p_to_date,'DD/MM/RRRR');

 end; 
/

