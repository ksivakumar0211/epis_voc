CREATE OR REPLACE TRIGGER EPISVOC."PO_TH_PERMIT_TR_TRG" BEFORE INSERT ON EPISVOC.PO_TH_PERMIT_TR FOR EACH ROW
DECLARE

l_tot_assess_amt        NUMBER(14,2);
V_TOT_AMT               NUMBER(14,2);
l_only_service_tax_amt  NUMBER(14,2);
l_ref_assess_edu_cess   NUMBER(14,2);
l_ref_assess_h_edu_cess NUMBER(14,2);
V_INV_NO                VARCHAR2(20);
v_service_tax_pct       NUMBER(14,2);
v_tds_pct               NUMBER(14,2);
l_tds                    NUMBER(14,2);
/**************************************************************************************
  FILE NAME:         PO_TH_PERMIT_TR_TRG.trg 

  Description:       PERMIT ASSESSMENT TRIGGER 

  Version log

version  date(mm/dd/yyyy)  developer                cr#/release      description
-------  -----------       --------                 -----------   -------------------
1.0      06-AUG-2012       Subhabrata-Supratim       Development    Initial Creation  

***************************************************************************************/
  
BEGIN

BEGIN
l_tot_assess_amt := PO_PROCESS_PKG.FUNC_GET_PERMIT_RATE(:NEW.PERMIT_TYPE_ID,:NEW.OPERATION_CODE,:NEW.PERMIT_CATEGORY,:NEW.PERMIT_AREA_ID,SYSDATE);
 EXCEPTION
 WHEN OTHERS THEN V_TOT_AMT := 0;
 END;            
 
 begin
   select CHRGE_PERCENT 
   into   v_service_tax_pct
   from   PO_T_PAYMENT_HEAD
   where  upper(trim(SERVICE_DESC)) like '%WHARFAGE%'
   and    upper(trim(CHRGE_DESC))  like '%SERVICE TAX%';
exception when others then
 v_service_tax_pct:=0;
end;
begin
   select CHRGE_PERCENT 
   into   v_tds_pct
   from   PO_T_PAYMENT_HEAD
   where  upper(trim(SERVICE_DESC)) like '%WHARFAGE%'
   and    upper(trim(CHRGE_DESC))  like '%TDS%';
exception when others then
  v_tds_pct:=0;
end;

    l_only_service_tax_amt := (l_tot_assess_amt * (v_service_tax_pct/100));
    --l_ref_assess_edu_cess   := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_edu_cess_st)/100;
    --l_ref_assess_h_edu_cess := ((l_tot_assess_amt * (l_only_service_tax/100)) * l_higher_edu_cess_st)/100;
    l_tds:=((l_tot_assess_amt+l_only_service_tax_amt) *v_tds_pct)/100;
        
:NEW.PERMIT_FEES:=(l_tot_assess_amt+ l_only_service_tax_amt)-l_tds;      
:NEW.PERMIT_ASSESS_AMT:=l_tot_assess_amt;
:NEW.STATUS_FLAG:='A';

END PO_TH_PERMIT_TR_TRG;
/




