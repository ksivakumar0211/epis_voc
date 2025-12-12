CREATE OR REPLACE PROCEDURE "RPT_PO418_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_VALID_DATE varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin


--    OPEN P_RECORDSET FOR
--   select *
--    from RPT_PO418_TEMP where to_char(to_date(VALID_TILL,'DD/MM/RRRR'),'DD/MM/RRRR') 
--    <= to_char(to_date(P_VALID_DATE,'DD/MM/RRRR'),'DD/MM/RRRR')
--    --and to_char(to_date(p_to_date,'DD/MM/RRRR'),'DD/MM/RRRR')
--    ;

  OPEN P_RECORDSET FOR
   select
   c.ALLOTMENT_ORDER_NO ALLOT_NO    ,
   c.ALLOTMENT_ORDER_DATE ALLOT_DATE  ,
   (select AGENT_NM from po_mh_agent where PARTY_CD=a.PARTY_CODE)  AGENT,
   LOCATION_CODE TYPE ,
   (SELECT x.warehouse_desc||'-'||x.BAY_DESC
                   FROM po_md_store_position_tr x
                  WHERE x.position_id = c.position_id) PLOT_NO     ,
   QUANTITY AREA_SQM    ,
    (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CARGO_CODE ,
   ALLOTMENT_ORDER_DATE+RENT_START_DATE  VALID_TILL,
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
    <=  to_date(P_VALID_DATE,'DD/MM/RRRR');
    
 end; 
/

