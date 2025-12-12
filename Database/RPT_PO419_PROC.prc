CREATE OR REPLACE PROCEDURE "RPT_PO419_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_AS_ON_DATE varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
--RPT_PO419_TEMP 

  OPEN P_RECORDSET FOR
  select 
a.PARTY_CODE AGENT_CODE  ,
(select AGENT_NM from po_mh_agent where PARTY_CD=a.PARTY_CODE) AGENT_NAME,  
a.DEMAND_NOTE_ID RDN_NO,
a.ASSESS_DATE  RDN_DT,
a.ASSESS_DATE+10 DUE_DATE    , 
b.PENALTY_DAYS P_DAYS      ,
a.GRAND_TOTAL_AMT DEMAND_AMT  ,
(SELECT x.warehouse_desc||'-'||x.BAY_DESC
                   FROM po_md_store_position_tr x
                  WHERE x.position_id = c.position_id)  plot_no,
c.ALLOTMENT_ORDER_NO ALLOT_NO,
c.ALLOTMENT_ORDER_DATE  ALLOT_DATE ,
(SELECT vessel_no
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = C.vcn) vessel_no,
(SELECT vessel_name 
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = C.vcn) vessel_name               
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
    <= to_date(P_AS_ON_DATE,'DD/MM/RRRR');

 end; 
/

