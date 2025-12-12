CREATE OR REPLACE procedure EPISVOC.gn_bill_Retrieve_process
( p_service_type varchar2, 
  p_VESSEL_NO varchar2 default null,
  p_agent_code varchar2 default null
)
is
begin

--delete from GN_ENDR_BILL_RETRIEVE_ST;

po_process_pkg.PO_ERROR_TRAP(p_service_type);

if p_service_type = 'WRE' then

insert into GN_ENDR_BILL_RETRIEVE_ST
select
VESSEL_NO||'/'||AGENT_CUSTOMER_ID REF_ENDORSEMENT_NO,
MAX(REF_ENDORSEMENT_DATE) REF_ENDORSEMENT_DATE,
 VESSEL_NO,         
 VESSEL_NAME,        
 AGENT_CUSTOMER_ID,  
 AGENT_CUSTOMER_NAME AGENT_NM ,          
 sum(REF_ACTUAL_TOT_AMT) BILL_AMT ,          
 sum(REF_REFUND_TOT_AMT) TOTAL_REFUND ,  
 GN_BILL_SERV_PAY_STATUS_FN_CR (VESSEL_NO,AGENT_CUSTOMER_ID,p_service_type) status    
from GN_TH_INVOICE
where AGENT_CUSTOMER_ID=nvl(p_agent_code,AGENT_CUSTOMER_ID) 
and VESSEL_NO=nvl(p_VESSEL_NO,VESSEL_NO)
and substr(REF_ENDORSEMENT_NO,-3)=p_service_type
and BILL_NO is  null
and GL_CODE <> 'E301'
group by VESSEL_NO,VESSEL_NAME,AGENT_CUSTOMER_ID,AGENT_CUSTOMER_NAME;

elsif  p_service_type = 'ADE' then

insert into GN_ENDR_BILL_RETRIEVE_ST
select
REF_ENDORSEMENT_NO ,
REF_ENDORSEMENT_DATE,
 VESSEL_NO ,         
 VESSEL_NAME,        
 AGENT_CUSTOMER_ID,  
 AGENT_CUSTOMER_NAME AGENT_NM ,          
 REF_ASSESS_TOT_AMT BILL_AMT ,          
 case when nvl(REF_ASSESS_TOT_AMT,0) > 0 then REF_ASSESS_TOT_AMT-gn_stamp_chg_calc_func(REF_ENDORSEMENT_NO) else nvl(REF_ASSESS_TOT_AMT,0) end TOTAL_REFUND ,      
  GN_BILL_SERV_PAY_STATUS_FN(REF_ENDORSEMENT_NO,p_service_type)  status
from GN_TH_INVOICE
where AGENT_CUSTOMER_ID=nvl(p_agent_code,AGENT_CUSTOMER_ID) 
and VESSEL_NO=nvl(p_VESSEL_NO,VESSEL_NO)
and substr(REF_ENDORSEMENT_NO,12,2) ='GR'
and BILL_NO is  null
and GL_CODE <> 'E301';

else

insert into GN_ENDR_BILL_RETRIEVE_ST
select
REF_ENDORSEMENT_NO ,
REF_ENDORSEMENT_DATE,
 VESSEL_NO ,         
 VESSEL_NAME,        
 AGENT_CUSTOMER_ID,  
 AGENT_CUSTOMER_NAME AGENT_NM ,          
 REF_ACTUAL_TOT_AMT BILL_AMT ,          
 case when nvl(REF_REFUND_TOT_AMT,0) > 0 then REF_REFUND_TOT_AMT-gn_stamp_chg_calc_func(REF_ENDORSEMENT_NO) else nvl(REF_REFUND_TOT_AMT,0) end TOTAL_REFUND ,      
  GN_BILL_SERV_PAY_STATUS_FN(REF_ENDORSEMENT_NO,p_service_type)  status
from GN_TH_INVOICE
where AGENT_CUSTOMER_ID=nvl(p_agent_code,AGENT_CUSTOMER_ID) 
and VESSEL_NO=nvl(p_VESSEL_NO,VESSEL_NO)
and substr(REF_ENDORSEMENT_NO,-3)=p_service_type
and BILL_NO is  null
and GL_CODE <> 'E301';

end if;
 
end; 
/

