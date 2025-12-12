CREATE OR REPLACE procedure EPISVOC.gn_bill_generate_process
(
p_service_type varchar2, 
p_ENDORSEMENT_NO varchar2,
p_o_refund_no_str OUT varchar   
)
is
l_sqlstr varchar2(4000);
l_x     number:=0;
l_cnt   number;
temp_ENDORSEMENT_NO varchar2(40);
prev_ENDORSEMENT_NO varchar2(2000); 
l_REF_REFUND_NO     varchar2(40);
   p_vessel_no                 GN_TH_INVOICE.VESSEL_NO%TYPE;
   p_agent_cd                  GN_TH_INVOICE.AGENT_CUSTOMER_ID%TYPE;   
   p_zone_id                   GN_TH_INVOICE.ZONE_ID%TYPE;               
   p_created_by                VS_TH_BILL_ENDR.CREATED_BY%TYPE;
   p_created_on                VS_TH_BILL_ENDR.CREATED_ON%TYPE;
   
    
begin

 po_process_pkg.PO_ERROR_TRAP(p_ENDORSEMENT_NO);

 l_cnt:=length(p_ENDORSEMENT_NO) - length(replace(p_ENDORSEMENT_NO,','));
 prev_ENDORSEMENT_NO:= p_ENDORSEMENT_NO||',';

 while l_x <= l_cnt 
 loop  

 temp_ENDORSEMENT_NO:=substr(prev_ENDORSEMENT_NO,1,instr(prev_ENDORSEMENT_NO,',')-1);
 prev_ENDORSEMENT_NO:=substr(prev_ENDORSEMENT_NO,length(temp_ENDORSEMENT_NO)+2);

  if p_service_type = 'WRE' then

      l_REF_REFUND_NO:=GN_REFUND_NO_GEN_FN('R',sysdate);
       
      l_sqlstr:='update GN_TH_INVOICE
      set 
      REF_REFUND_NO='''||l_REF_REFUND_NO||''',REF_REFUND_DATE=sysdate,
      MODIFIED_BY=''SB''
      where BILL_NO is null and VESSEL_NO||''/''||AGENT_CUSTOMER_ID in ('''||temp_ENDORSEMENT_NO||''') 
      and substr(REF_ENDORSEMENT_NO,-3)='''||p_service_type||''' and NVL(REF_REFUND_TOT_AMT,0) >= 51';
  execute immediate l_sqlstr;
      
      l_sqlstr:='update GN_TH_INVOICE
      set BILL_NO= GN_BILL_NO_GEN_FN('''||p_service_type||''',sysdate),
      MODIFIED_BY=''SB''
      where BILL_NO is null and VESSEL_NO||''/''||AGENT_CUSTOMER_ID in ('''||temp_ENDORSEMENT_NO||''') 
      and substr(REF_ENDORSEMENT_NO,-3)='''||p_service_type||''' ';
  execute immediate l_sqlstr;
  
      p_o_refund_no_str:=p_o_refund_no_str||','||l_REF_REFUND_NO;
      
  /* 
  
   select vessel_no,AGENT_CUSTOMER_ID,ZONE_ID,CREATED_BY,CREATED_ON
    into p_vessel_no,p_agent_cd,p_zone_id,p_created_by,p_created_on
    from GN_TH_INVOICE
    where  REF_ENDORSEMENT_NO=temp_ENDORSEMENT_NO
    and REF_REFUND_NO=l_REF_REFUND_NO;
  
     
   GN_STAMP_CHARGE_POST_PROC (
   temp_ENDORSEMENT_NO,
   l_REF_REFUND_NO,
   sysdate,
   p_vessel_no,              
   p_agent_cd ,              
   p_zone_id  ,              
   p_created_by,             
   p_created_on             
   );
  */ 
  l_sqlstr :=
  'insert into GN_TH_BILL(TRANSACTION_NO,      
  BILL_NO,               
  BILL_DT,               
  END_NO,                
  VESSEL_NO,             
  AGENT_CODE,            
  SERVICE_AMT,           
  DL_AMT,                
  CRANE_AMT,             
  ST_AMT,                
  EDU_CESS,              
   H_EDU_CESS,            
  TOT_ST_AMT,            
  TDS,                   
  TOT_SERVICE_AMT,       
  REFUND_NO,             
  CREATED_BY,            
  CREATED_ON,            
  MODIFIED_BY,           
  MODIFIED_ON)
  select 
  TRANSACTION_NO,      
  BILL_NO,               
  TRANSACTION_DT BILL_DT,               
  REF_ENDORSEMENT_NO END_NO,                
  VESSEL_NO,             
  AGENT_CUSTOMER_ID AGENT_CODE,            
  REF_ACTUAL_AMT SERVICE_AMT,           
  0 DL_AMT,                
  0 CRANE_AMT,             
  REF_ACTUAL_ST ST_AMT,                
  REF_ACTUAL_EDU_CESS EDU_CESS,              
  REF_ACTUAL_H_EDU_CESS H_EDU_CESS,            
  REF_ACTUAL_ST+REF_ACTUAL_EDU_CESS+REF_ACTUAL_H_EDU_CESS TOT_ST_AMT,            
  REF_ACTUAL_TDS TDS,                   
  REF_ACTUAL_TOT_AMT TOT_SERVICE_AMT,       
  REF_REFUND_NO REFUND_NO,             
  CREATED_BY,            
  CREATED_ON,            
  MODIFIED_BY,           
  MODIFIED_ON           
  from gn_th_invoice
  where VESSEL_NO||''/''||AGENT_CUSTOMER_ID in ('''||temp_ENDORSEMENT_NO||''')
    and substr(REF_ENDORSEMENT_NO,-3)='''||p_service_type||''' and BILL_NO is not null';   


   begin
   execute immediate l_sqlstr;
   exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr);
   end;
   

  elsif p_service_type = 'ADE' then
  
  

    l_REF_REFUND_NO:=GN_REFUND_NO_GEN_FN('R',sysdate);
     
      l_sqlstr:='update GN_TH_INVOICE
      set 
      REF_REFUND_NO='''||l_REF_REFUND_NO||''',REF_REFUND_DATE=sysdate,
      MODIFIED_BY=''SB''
      where BILL_NO is null and REF_ENDORSEMENT_NO in ('''||temp_ENDORSEMENT_NO||''')
      and substr(REF_ENDORSEMENT_NO,12,2) =''GR'' and NVL(REF_REFUND_TOT_AMT,0) >= 51 ';
      
   execute immediate l_sqlstr;     

    l_sqlstr:='update GN_TH_INVOICE
    set BILL_NO= GN_BILL_NO_GEN_FN('''||p_service_type||''',sysdate),
    MODIFIED_BY=''SB''
    where BILL_NO is null and REF_ENDORSEMENT_NO in ('''||temp_ENDORSEMENT_NO||''')
    and substr(REF_ENDORSEMENT_NO,12,2) =''GR'' ' ;
   execute immediate l_sqlstr;

    p_o_refund_no_str:=p_o_refund_no_str||','||l_REF_REFUND_NO;

   
    select vessel_no,AGENT_CUSTOMER_ID,ZONE_ID,CREATED_BY,CREATED_ON
    into p_vessel_no,p_agent_cd,p_zone_id,p_created_by,p_created_on
    from GN_TH_INVOICE
    where  REF_ENDORSEMENT_NO=temp_ENDORSEMENT_NO;
    --and REF_REFUND_NO=l_REF_REFUND_NO;
  
  
   GN_STAMP_CHARGE_POST_PROC (
   temp_ENDORSEMENT_NO,
   l_REF_REFUND_NO,
   sysdate,
   p_vessel_no,              
   p_agent_cd ,              
   p_zone_id  ,              
   p_created_by,             
   p_created_on             
   );
   
  l_sqlstr :=
  'insert into GN_TH_BILL(TRANSACTION_NO,      
  BILL_NO,               
  BILL_DT,               
  END_NO,                
  VESSEL_NO,             
  AGENT_CODE,            
  SERVICE_AMT,           
  DL_AMT,                
  CRANE_AMT,             
  ST_AMT,                
  EDU_CESS,              
   H_EDU_CESS,            
  TOT_ST_AMT,            
  TDS,                   
  TOT_SERVICE_AMT,       
  REFUND_NO,             
  CREATED_BY,            
  CREATED_ON,            
  MODIFIED_BY,           
  MODIFIED_ON)
  select 
  TRANSACTION_NO,      
  BILL_NO,               
  TRANSACTION_DT BILL_DT,               
  REF_ENDORSEMENT_NO END_NO,                
  VESSEL_NO,             
  AGENT_CUSTOMER_ID AGENT_CODE,            
  REF_ACTUAL_AMT SERVICE_AMT,           
  0 DL_AMT,                
  0 CRANE_AMT,             
  REF_ACTUAL_ST ST_AMT,                
  REF_ACTUAL_EDU_CESS EDU_CESS,              
  REF_ACTUAL_H_EDU_CESS H_EDU_CESS,            
  REF_ACTUAL_ST+REF_ACTUAL_EDU_CESS+REF_ACTUAL_H_EDU_CESS TOT_ST_AMT,            
  REF_ACTUAL_TDS TDS,                   
  REF_ACTUAL_TOT_AMT TOT_SERVICE_AMT,       
  REF_REFUND_NO REFUND_NO,             
  CREATED_BY,            
  CREATED_ON,            
  MODIFIED_BY,           
  MODIFIED_ON           
  from gn_th_invoice
  where REF_ENDORSEMENT_NO in ('''||temp_ENDORSEMENT_NO||''')
    and substr(REF_ENDORSEMENT_NO,12,2) =''GR'' and BILL_NO is not null'; 

   begin
   execute immediate l_sqlstr;
   exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr);
   end;    

  else

    
    l_REF_REFUND_NO:=GN_REFUND_NO_GEN_FN('R',sysdate);
     
      l_sqlstr:='update GN_TH_INVOICE
      set 
      REF_REFUND_NO='''||l_REF_REFUND_NO||''',REF_REFUND_DATE=sysdate,
      MODIFIED_BY=''SB''
      where BILL_NO is null and REF_ENDORSEMENT_NO in ('''||temp_ENDORSEMENT_NO||''')
      and substr(REF_ENDORSEMENT_NO,-3)='''||p_service_type||''' and NVL(REF_REFUND_TOT_AMT,0) >= 51 ';
   execute immediate l_sqlstr;     

    l_sqlstr:='update GN_TH_INVOICE
    set BILL_NO= GN_BILL_NO_GEN_FN('''||p_service_type||''',sysdate),
    MODIFIED_BY=''SB''
    where BILL_NO is null and REF_ENDORSEMENT_NO in ('''||temp_ENDORSEMENT_NO||''')
    and substr(REF_ENDORSEMENT_NO,-3)='''||p_service_type||''' ' ;
   execute immediate l_sqlstr;

    p_o_refund_no_str:=p_o_refund_no_str||','||l_REF_REFUND_NO;

   begin
    select vessel_no,AGENT_CUSTOMER_ID,ZONE_ID,CREATED_BY,CREATED_ON
    into p_vessel_no,p_agent_cd,p_zone_id,p_created_by,p_created_on
    from GN_TH_INVOICE
    where  REF_ENDORSEMENT_NO=temp_ENDORSEMENT_NO;
    --and REF_REFUND_NO=l_REF_REFUND_NO;
  exception when others then
   null;
  end;
  
   GN_STAMP_CHARGE_POST_PROC (
   temp_ENDORSEMENT_NO,
   l_REF_REFUND_NO,
   sysdate,
   p_vessel_no,              
   p_agent_cd ,              
   p_zone_id  ,              
   p_created_by,             
   p_created_on             
   );
   
  l_sqlstr :=
  'insert into GN_TH_BILL(TRANSACTION_NO,      
  BILL_NO,               
  BILL_DT,               
  END_NO,                
  VESSEL_NO,             
  AGENT_CODE,            
  SERVICE_AMT,           
  DL_AMT,                
  CRANE_AMT,             
  ST_AMT,                
  EDU_CESS,              
   H_EDU_CESS,            
  TOT_ST_AMT,            
  TDS,                   
  TOT_SERVICE_AMT,       
  REFUND_NO,             
  CREATED_BY,            
  CREATED_ON,            
  MODIFIED_BY,           
  MODIFIED_ON)
  select 
  TRANSACTION_NO,      
  BILL_NO,               
  TRANSACTION_DT BILL_DT,               
  REF_ENDORSEMENT_NO END_NO,                
  VESSEL_NO,             
  AGENT_CUSTOMER_ID AGENT_CODE,            
  REF_ACTUAL_AMT SERVICE_AMT,           
  0 DL_AMT,                
  0 CRANE_AMT,             
  REF_ACTUAL_ST ST_AMT,                
  REF_ACTUAL_EDU_CESS EDU_CESS,              
  REF_ACTUAL_H_EDU_CESS H_EDU_CESS,            
  REF_ACTUAL_ST+REF_ACTUAL_EDU_CESS+REF_ACTUAL_H_EDU_CESS TOT_ST_AMT,            
  REF_ACTUAL_TDS TDS,                   
  REF_ACTUAL_TOT_AMT TOT_SERVICE_AMT,       
  REF_REFUND_NO REFUND_NO,             
  CREATED_BY,            
  CREATED_ON,            
  MODIFIED_BY,           
  MODIFIED_ON           
  from gn_th_invoice
  where REF_ENDORSEMENT_NO in ('''||temp_ENDORSEMENT_NO||''')
    and substr(REF_ENDORSEMENT_NO,-3)='''||p_service_type||''' and BILL_NO is not null'; 

   begin
   execute immediate l_sqlstr;
   exception when others then
    po_process_pkg.PO_ERROR_TRAP(l_sqlstr);
   end;
   
  end if; 

 l_x:=l_x+1;

 po_process_pkg.PO_ERROR_TRAP(l_sqlstr);

-- execute immediate l_sqlstr;


 end loop;

commit;
end; 
/

