CREATE OR REPLACE PROCEDURE "RPT_PO250M_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_allotment_no           varchar2
 )
is
begin
--AllotmentDetails_Allotmentwise 
-----------------------------------



-- OPEN P_RECORDSET FOR
--  select * from RPT_PO250_TEMP
--  where ALLOTMENT_NO = p_allotment_no
--  ;
  OPEN P_RECORDSET FOR
  select 
  c.ALLOTMENT_ORDER_NO ALLOTMENT_NO,     
  c.ALLOTMENT_ORDER_DATE ALLOTMENT_DATE,   
  a.PARTY_CODE AGENT_CODE    ,   
  (select AGENT_NM from po_mh_agent where PARTY_CD=a.PARTY_CODE) AGENT_NAME,   
  (select VACATION_DATE from PO_TH_RENTAL_ENDORSE where REF_ASSESSMENT_NO=c.ALLOTMENT_ORDER_NO) VACATION_DATE ,   
  (select VESSEL_NO from vs_vsinfo_vw where CALINV_VCN=VCN ) VESSEL_NO,   
  (select VESSEL_NAME from vs_vsinfo_vw where CALINV_VCN=VCN ) VESSEL_NAME,   
  a.DEMAND_NOTE_ID RDN_NO        ,   
  DEMAND_NOTE_GEN_DATE RDN_DATE      ,   
  DEMAND_NOTE_GEN_DATE+10 DUE_DATE      ,   
  PENALTY_DAYS PAYMENT_DAYS  ,   
  INTERVAL_START_DATE RDN_PAYMNT_FROM,  
  INTERVAL_END_DATE RDN_PAYMNT_TO ,   
  d.RENT_AMOUNT DEMAND_AMOUNT ,   
  CFS_NO CFS_NO    ,       
  CFS_DATE CFS_DATE  ,       
  a.RENT_AMOUNT PAID_AMT  ,       
  PENALTY_AMT PENALTY   ,       
  RENTED_AREA AREA      ,       
  RENT_RATE RATE      ,       
  SCHEDULE_ID WEEKS     ,       
  po_process_pkg.PO_GET_ST_VALUE(d.RENT_AMOUNT) SERVC_TAX 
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
  and c.LOCATION_CODE in ('MYC','MYO')
  and c.ALLOTMENT_ORDER_NO = nvl(p_allotment_no,c.ALLOTMENT_ORDER_NO);
  

end ; 
/

