CREATE OR REPLACE PROCEDURE "RPT_PO212M_PROC" (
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
  (SELECT AGENT_NM FROM PO_MH_AGENT WHERE  PARTY_Cd=a.PARTY_CODE) PARTY      ,    
  (select MIN(INTERVAL_START_DATE) from PO_RENT_SCHEDULE_DATA d where a.ALLOTMENT_ORDER_NO=c.ALLOTMENT_ORDER_NO and a.PROCESS_ID=D.PROCESS_ID
  AND A.PARTY_CODE=D.PARTY_CODE
  AND A.ASSESS_DATE=D.ASSESS_DATE)  FROM_DATE   ,   
  (select MAX(INTERVAL_END_DATE) from PO_RENT_SCHEDULE_DATA d where a.ALLOTMENT_ORDER_NO=c.ALLOTMENT_ORDER_NO and a.PROCESS_ID=D.PROCESS_ID
  AND A.PARTY_CODE=D.PARTY_CODE
  AND A.ASSESS_DATE=D.ASSESS_DATE)  TO_DATE     ,   
  a.DEMAND_NOTE_ID RDN_NO      ,   
  a.ASSESS_DATE RDN_DATE    ,   
  a.GRAND_TOTAL_AMT DEMAND      ,   
  c.ALLOTMENT_ORDER_NO ALLOT_NO    ,   
  ALLOTMENT_ORDER_DATE ALLOT_DATE  ,   
  LOCATION_CODE ALLOT_TYPE  ,   
  QUANTITY AREA        ,   
  (select MIN(RENT_RATE) from PO_RENT_SCHEDULE_DATA d where a.ALLOTMENT_ORDER_NO=c.ALLOTMENT_ORDER_NO and a.PROCESS_ID=D.PROCESS_ID
  AND A.PARTY_CODE=D.PARTY_CODE
  AND A.ASSESS_DATE=D.ASSESS_DATE)  RATE        ,   
  a.RENT_AMOUNT AMOUNT      ,   
  RENT_END_DATE VACATION_DATE,  
  a.GRAND_TOTAL_AMT COLLECTION  ,   
  (select CFS_NO from CT_T_ASSESS_DEMAND_NOTE where DEMAND_NOTE_ID=a.DEMAND_NOTE_ID) CFS_NO,   
  (select CFS_DATE from CT_T_ASSESS_DEMAND_NOTE where DEMAND_NOTE_ID=a.DEMAND_NOTE_ID) CFS_DATE,
  (select PENALTY_DAYS from CT_T_ASSESS_DEMAND_NOTE where DEMAND_NOTE_ID=a.DEMAND_NOTE_ID) L_DAYS      ,
  (select PENALTY_AMT from CT_T_ASSESS_DEMAND_NOTE where DEMAND_NOTE_ID=a.DEMAND_NOTE_ID) PENALTY   ,
  (select  (select PAYMENT_REALISED_ON from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1) 
  from CT_T_ASSESS_DEMAND_NOTE b where DEMAND_NOTE_ID=a.DEMAND_NOTE_ID) payment_realized_on,
  (select (select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1)
   from CT_T_ASSESS_DEMAND_NOTE b where DEMAND_NOTE_ID=a.DEMAND_NOTE_ID) payment_realized_flag,
    (SELECT vessel_no
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = c.vcn) vessel_no,
(SELECT vessel_name 
                FROM vs_vsinfo_vw
               WHERE calinv_vcn = c.vcn) vessel_name    
  from 
  PO_demand_note_data a,
  --CT_T_ASSESS_DEMAND_NOTE b,
  PO_T_RENT_REQ_TR c
  where 
  LOCATION_CODE in ('MYC','MYO')--a.DEMAND_NOTE_ID=b.DEMAND_NOTE_ID
  and 
  a.ALLOTMENT_ORDER_NO=c.ALLOTMENT_ORDER_NO;
 -- AND  to_date(A.ASSESS_DATE,'DD/MM/RRRR') between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'));
--  AND   (select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1)  
--  =NVL(p_status,(select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1));  
 
 
 elsif p_subreport_id=2 then
     /*OPEN P_RECORDSET FOR
        select *
        from RPT_PO212_AMT_TEMP where to_char(to_date(FROM_DATE,'DD/MM/RRRR'),'MM/RRRR') =  to_char(to_date(p_as_on_date,'DD/MM/RRRR'),'MM/RRRR');*/
        
--  OPEN P_RECORDSET FOR     
--  select 
--  sum(RENT_AMOUNT+po_process_pkg.PO_GET_ST_VALUE(RENT_AMOUNT)) DEMAND_AMT ,               
--  sum(b.GRAND_TOTAL_AMT-b.PENALTY_AMT) COLLECTION_AMT,            
--  sum(RENT_AMOUNT+po_process_pkg.PO_GET_ST_VALUE(RENT_AMOUNT)) - sum(b.GRAND_TOTAL_AMT-b.PENALTY_AMT) PENDING_AMT,               
--  max(select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE) OPENING_BAL,               
--  sum(RENT_AMOUNT) RENT_DEMANDED,             
--  sum(CAUTION_DEPOSIT_OPBAL) + sum(RENT_AMOUNT) TOTAL,                     
--  0 RENT_COLLECTED_CURR ,      
--  0 RENT_COLLECTED_PREV ,      
--  sum(CAUTION_DEPOSIT_OPBAL) + sum(RENT_AMOUNT) CLOSING_BAL,               
--  0 PENAL_INTEREST_COLLECTED,  
--  sum(QUANTITY) NO_OF_PLOTS_OCCUPIED_1,    
--  sum(QUANTITY) NO_OF_PLOTS_ALLOTED,       
--  0 NO_OF_PLOTS_VACATED,       
--  0 NO_OF_PLOTS_OCCUPIED_END,  
--  null FROM_DATE                 
-- from 
--  PO_demand_note_data a,
--  CT_T_ASSESS_DEMAND_NOTE b,
--  PO_T_RENT_REQ_TR c
--  where a.DEMAND_NOTE_ID=b.DEMAND_NOTE_ID
--  and a.ALLOTMENT_ORDER_NO=c.ALLOTMENT_ORDER_NO
--  AND  to_date(A.ASSESS_DATE,'DD/MM/RRRR') between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'))
--  AND   (select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1)  =NVL(p_status,(select case when PAYMENT_REALISED_ON is not null then 'C' else 'P' end from gn_th_invoice where ref_cfs_no=b.cfs_no and rownum=1));        
 
    OPEN P_RECORDSET FOR  
    select (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR')) ) DEMAND_AMT ,   
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'))
    and CFS_NO in (select ref_cfs_no from gn_th_invoice where PAYMENT_REALISED_FLAG='Y')) COLLECTION_AMT,    
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'))
    and CFS_NO in (select ref_cfs_no from gn_th_invoice where NVL(PAYMENT_REALISED_FLAG,'N')='N')) PENDING_AMT,
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE 
    where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') <= last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) ) OPENING_BAL,    
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'))) RENT_DEMANDED, 
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE 
    where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') <= last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) ) + 
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'))) TOTAL,
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE 
    where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') <= last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1))
    and CFS_NO in (select ref_cfs_no from gn_th_invoice where PAYMENT_REALISED_FLAG='Y') ) RENT_COLLECTED_PREV,    
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR'))
    and CFS_NO in (select ref_cfs_no from gn_th_invoice where PAYMENT_REALISED_FLAG='Y') ) RENT_COLLECTED_CURR,    
    (select sum(GRAND_TOTAL_AMT) from CT_T_ASSESS_DEMAND_NOTE 
    where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR')  <= last_day(to_date(p_as_on_date,'DD/MM/RRRR'))
    and CFS_NO in (select ref_cfs_no from gn_th_invoice where PAYMENT_REALISED_FLAG='Y') ) CLOSING_BAL,    
    (select sum(PENALTY_AMT) from CT_T_ASSESS_DEMAND_NOTE 
    where  to_date(DEMAND_NOTE_GEN_DATE,'DD/MM/RRRR')  <= last_day(to_date(p_as_on_date,'DD/MM/RRRR'))
    and CFS_NO in (select ref_cfs_no from gn_th_invoice where PAYMENT_REALISED_FLAG='Y') ) PENAL_INTEREST_COLLECTED,
    (select count(ALLOTMENT_ORDER_NO) from PO_T_RENT_REQ_TR where  to_date(ALLOTMENT_ORDER_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR')) and ALLOTMENT_ORDER_NO is not null ) NO_OF_PLOTS_OCCUPIED_1,
    (select count(ALLOTMENT_ORDER_NO) from PO_T_RENT_REQ_TR where  to_date(ALLOTMENT_ORDER_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR')) and ALLOTMENT_ORDER_NO is not null ) NO_OF_PLOTS_ALLOTED,
    (select count(ALLOTMENT_ORDER_NO) from PO_T_RENT_REQ_TR where  to_date(ALLOTMENT_ORDER_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR')) and ALLOTMENT_ORDER_NO is not null ) NO_OF_PLOTS_VACATED ,
    (select count(ALLOTMENT_ORDER_NO) from PO_T_RENT_REQ_TR where  to_date(ALLOTMENT_ORDER_DATE,'DD/MM/RRRR') 
    between  last_day(add_months(to_date(p_as_on_date,'DD/MM/RRRR'),-1)) 
    and  last_day(to_date(p_as_on_date,'DD/MM/RRRR')) and ALLOTMENT_ORDER_NO is not null ) NO_OF_PLOTS_OCCUPIED_END  ,  
    sysdate FROM_DATE
    from dual;


 end if;
 end; 
/

