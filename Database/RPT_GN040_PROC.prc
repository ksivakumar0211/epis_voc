CREATE OR REPLACE PROCEDURE "RPT_GN040_PROC" (
P_RECORDSET      OUT     SYS_REFCURSOR,
P_from_date          varchar2,
P_to_date            varchar2, 
P_CATEGORY           varchar2,
P_PAYMENT_STATUS     varchar2,
P_Type_of_payment    varchar2)
is
begin
 OPEN P_RECORDSET FOR 
select decode(zone_id,'ZONE/2',DECODE(SUBSTR(CFS_NO,-3),'BHC','5.Zone B -Marine','PDS','5.Zone B -Marine','5.Zone B -Traffic'),DECODE(SUBSTR(cfs_no,1,1), 'R','3.Refunds',decode(SUBSTR(cfs_no,-3),'BHC','1.Marine','PLT','1.Marine','PDS','1.Marine','ANC','1.Marine','MSC','1.Marine','TUG','1.Marine','LGT','1.Marine','CHD','6.CHD operation','REM','4.Pass collection','2.Traffic')))  service,
BILL_NO, CFS_NO, REF_CFS_DATE, PAYMENT_STATUS, CATEGORY, 
 TYPE_OF_PAYMENT, PAYMENT_DATE, AGENT_CODE, initcap(AGENT_NAME) AGENT_NAME, agent_category,INSTRUMENT_NO, 
 INSTRUMENT_DATE, PAYMENT_MODE, PAYMENT_TYPE, BANK_NAME, BANK_BRANCH_NAME, 
 BANK_CODE, BANK_AC_NO, 0 GL_CODE,CASH_BOOK_REF_NO, sum(AMOUNT) AMOUNT , 
 VESSEL_NO, initcap(VESSEL_NAME) VESSEL_NAME, ZONE_ID, BILL_DT, sum(REF_ASSESS_AMT) REF_ASSESS_AMT, 
 sum(REF_ASSESS_ST) REF_ASSESS_ST, sum(TDS) TDS, sum(QTY) QTY ,
 (select SAILED_DT from vs_vsinfo_vw where VESSEL_NO=x.VESSEL_NO) SAILED_DT
 from
 GN_PAYMENT_STATUS_REPORT_VW x where AMOUNT > 0 and
 to_date(REF_CFS_DATE,'dd/mm/rrrr') between to_date(P_from_date,'dd/mm/rrrr') and to_date(P_to_date,'dd/mm/rrrr') and
 CATEGORY=NVL(p_CATEGORY,CATEGORY) and
 PAYMENT_STATUS=NVL(p_PAYMENT_STATUS,PAYMENT_STATUS) and
 PAYMENT_MODE=NVL(p_Type_of_payment,PAYMENT_MODE)
 group by BILL_NO, CFS_NO, REF_CFS_DATE, PAYMENT_STATUS, CATEGORY, 
 TYPE_OF_PAYMENT, PAYMENT_DATE, AGENT_CODE, AGENT_NAME, agent_category,INSTRUMENT_NO, 
 INSTRUMENT_DATE, PAYMENT_MODE, PAYMENT_TYPE, BANK_NAME, BANK_BRANCH_NAME, 
 BANK_CODE, BANK_AC_NO, CASH_BOOK_REF_NO,VESSEL_NO, VESSEL_NAME, ZONE_ID, BILL_DT
 order by service,ref_cfs_date;

end ; 
/

