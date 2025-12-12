CREATE OR REPLACE PROCEDURE "RPT_PO129_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_VESSEL_NO          varchar2,
P_SUBREPORT_ID       number
)
is
 STR_SQLSTRING VARCHAR2(4000);
begin
 if p_subreport_id=1 then
 --RPT_PO129A_TEMP 
   OPEN P_RECORDSET FOR
        select *
        from ( SELECT 
  VESSEL_NO ,        
  (select VESSEL_NAME from vs_vsinfo_vw where vessel_no=A.vessel_no) VESSEL_NAME ,      
  REF_ASSESSMENT_DATE APPL_DATE,       
  REF_CFS_NO CFS_NO,
  --CHA_PARTY_CD AGENT,       
  INITCAP((select AGENT_NM from po_mh_agent where PARTY_CD=CHA_PARTY_CD)) AGENT,      
  (select REF_ENDORSEMENT_DATE from PO_TH_WHARF_ENDORSEMENT where APPL_NO=a.APPL_NO) ENDORSEMENT_DATE,  
  (select REF_ENDORSEMENT_NO from PO_TH_WHARF_ENDORSEMENT where APPL_NO=a.APPL_NO) ENDORSEMENT_NO,    
  substr(APPL_NO,12,6) APPL_NO,           
  (select REF_ASSESS_AMT from po_th_assessment where REF_CFS_NO =a.REF_CFS_NO) CFS_AMT,           
  (select REF_ASSESS_ST + REF_ASSESS_EDU_CESS + REF_ASSESS_H_EDU_CESS from po_th_assessment where REF_CFS_NO =a.REF_CFS_NO) ST     ,           
  (select REF_REFUND_TOT_AMT from PO_TH_WHARF_ENDORSEMENT where APPL_NO=a.APPL_NO) REFUND ,           
  (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CARGO  ,           
  QUANTITY ASSESSED_QTY,      
  FOB_CIF ASSESSED_FOB_CIF,  
  (select ACTUAL_QUANTITY from PO_T_IA_EA_CLOSURE_CR where IA_EA_NO=a.APPL_NO) ACTUAL_QTY,        
  (select ACTUAL_FOB_CIF from PO_T_IA_EA_CLOSURE_CR where IA_EA_NO=a.APPL_NO)   ACTUAL_FOB_CIF,    
   (select BILL_NO FROM GN_TH_BILL b where END_NO=(select REF_ENDORSEMENT_NO from PO_TH_WHARF_ENDORSEMENT where APPL_NO=a.APPL_NO)) BILL_NO ,          
  (select BILL_DT FROM GN_TH_BILL b where END_NO=(select REF_ENDORSEMENT_NO from PO_TH_WHARF_ENDORSEMENT where APPL_NO=a.APPL_NO)) BILL_DATE          
  from PO_T_WHARFAGE_CHARGE_CR a
  where VESSEL_NO = P_VESSEL_NO);
 
 elsif p_subreport_id=2 then
 --RPT_PO129B_TEMP 
     OPEN P_RECORDSET FOR
        select   
        VESSEL_NO,     
        (select VESSEL_NAME from vs_vsinfo_vw where vessel_no=a.vessel_no) VESSEL_NAME,   
        (select CARGO_TONNAGE from vs_vsinfo_vw where vessel_no=a.vessel_no) MANIFEST_QTY,  
        sum(QUANTITY) ASSESSED_QTY,  
        SUM((select ACTUAL_QUANTITY from PO_T_IA_EA_CLOSURE_CR where IA_EA_NO=a.APPL_NO))  ACTUAL_QTY,    
        SUM((select ACTUAL_QUANTITY from PO_T_IA_EA_CLOSURE_CR where IA_EA_NO=a.APPL_NO and IA_EA_FLAG='E')) EXPORT_QTY,    
        SUM((select ACTUAL_QUANTITY from PO_T_IA_EA_CLOSURE_CR where IA_EA_NO=a.APPL_NO and IA_EA_FLAG='I')) IMPORT_QTY    
        from PO_T_WHARFAGE_CHARGE_CR A where VESSEL_NO = P_VESSEL_NO
        GROUP BY VESSEL_NO;
  end if;
 end; 
/

