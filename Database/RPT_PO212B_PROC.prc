CREATE OR REPLACE PROCEDURE "RPT_PO212B_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_as_on_date varchar2,
p_subreport_id       number,
p_status      varchar2)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
 if p_subreport_id=1 then
  --  OPEN P_RECORDSET FOR
  --    select *
  --      from RPT_PO212_DETAIL_TEMP where to_char(to_date(FROM_DATE,'DD/MM/RRRR'),'MM/RRRR') =  to_char(to_date(p_as_on_date,'DD/MM/RRRR'),'MM/RRRR');
  
  OPEN P_RECORDSET FOR      
  SELECT 
   a.PARTY_CODE,     
  (SELECT AGENT_NM FROM PO_mH_AGENT WHERE  PARTY_Cd=a.PARTY_CODE) PARTY      ,    
  INTERVAL_START_DATE FROM_DATE   ,   
  INTERVAL_END_DATE TO_DATE     ,   
  a.DEMAND_NOTE_ID RDN_NO      ,   
  a.ASSESS_DATE RDN_DATE    ,   
  a.RENT_AMOUNT+po_process_pkg.PO_GET_ST_VALUE(d.RENT_AMOUNT) DEMAND      ,   
  c.ALLOTMENT_ORDER_NO ALLOT_NO    ,   
  ALLOTMENT_ORDER_DATE ALLOT_DATE  ,   
  LOCATION_CODE ALLOT_TYPE  ,   
  QUANTITY AREA        ,   
  RENT_RATE RATE        ,   
  d.RENT_AMOUNT AMOUNT      ,   
  RENT_END_DATE VACATION_DATE,  
  d.RENT_AMOUNT+po_process_pkg.PO_GET_ST_VALUE(d.RENT_AMOUNT) COLLECTION  ,   
  CFS_NO CFS_NO      ,   
  PAYMENT_DATE CFS_DATE    ,   
 PENALTY_DAYS L_DAYS      ,   
  B.PENALTY_AMT PENALTY   ,
  (select PAYMENT_REALISED_ON from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1)  payment_realized_on,
  (select case when PAYMENT_REALISED_ON is not null then 'Yes' else 'No' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1) payment_realized_flag ,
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
  AND c.LOCATION_CODE not in ('MYC','MYO')
  AND  to_date(A.ASSESS_DATE,'DD/MM/RRRR') between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'))
  AND   (select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1)  =NVL(p_status,(select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1));  
 
 
 elsif p_subreport_id=2 then
     /*OPEN P_RECORDSET FOR
        select *
        from RPT_PO212_AMT_TEMP where to_char(to_date(FROM_DATE,'DD/MM/RRRR'),'MM/RRRR') =  to_char(to_date(p_as_on_date,'DD/MM/RRRR'),'MM/RRRR');*/
        
  OPEN P_RECORDSET FOR     
  select 
  sum(RENT_AMOUNT+po_process_pkg.PO_GET_ST_VALUE(RENT_AMOUNT)) DEMAND_AMT ,               
  sum(b.GRAND_TOTAL_AMT-b.PENALTY_AMT) COLLECTION_AMT,            
  sum(RENT_AMOUNT+po_process_pkg.PO_GET_ST_VALUE(RENT_AMOUNT)) - sum(b.GRAND_TOTAL_AMT-b.PENALTY_AMT) PENDING_AMT,               
  sum(CAUTION_DEPOSIT_OPBAL) OPENING_BAL,               
  sum(RENT_AMOUNT) RENT_DEMANDED,             
  sum(CAUTION_DEPOSIT_OPBAL) + sum(RENT_AMOUNT) TOTAL,                     
  0 RENT_COLLECTED_CURR ,      
  0 RENT_COLLECTED_PREV ,      
  sum(CAUTION_DEPOSIT_OPBAL) + sum(RENT_AMOUNT) CLOSING_BAL,               
  0 PENAL_INTEREST_COLLECTED,  
  sum(QUANTITY) NO_OF_PLOTS_OCCUPIED_1,    
  sum(QUANTITY) NO_OF_PLOTS_ALLOTED,       
  0 NO_OF_PLOTS_VACATED,       
  0 NO_OF_PLOTS_OCCUPIED_END,  
  null FROM_DATE                 
 from 
  PO_demand_note_data a,
  CT_T_ASSESS_DEMAND_NOTE b,
  PO_T_RENT_REQ_TR c
  where a.DEMAND_NOTE_ID=b.DEMAND_NOTE_ID
  and a.ALLOTMENT_ORDER_NO=c.ALLOTMENT_ORDER_NO
  AND c.LOCATION_CODE not in ('MYC','MYO')
  AND  to_date(A.ASSESS_DATE,'DD/MM/RRRR') between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'))
  AND   (select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1)  =NVL(p_status,(select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1));        
  end if;
 end; 
/

