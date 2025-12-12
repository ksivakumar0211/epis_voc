CREATE OR REPLACE PROCEDURE "RPT_PO309_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_FROMYEAR IN VARCHAR2 default null,
           P_TOYEAR IN VARCHAR2 default null
 )
IS
BEGIN
--     OPEN P_RECORDSET FOR
--          SELECT *  FROM RPT_PO309_TEMP
--            WHERE to_char(TRAN_DATE,'rrrr') between P_FROMYEAR and P_TOYEAR ; 
            
            
  OPEN P_RECORDSET FOR
  select IMP_EXP,CARGO_DESC,RATE_FY,QUANTITY_FY,AMOUNT_FY,RATE_SY,QUANTITY_SY,AMOUNT_SY,
  QUANTITY_SY-QUANTITY_FY QUANTITY_DEFF,      
  AMOUNT_SY-AMOUNT_FY AMOUNT_DIFF  ,      
  decode(QUANTITY_FY,0,0,round((QUANTITY_SY-QUANTITY_FY)*100/QUANTITY_FY,2)) QUANTITY_DIFF_PER,  
  decode(AMOUNT_FY,0,0,round((AMOUNT_SY-AMOUNT_FY)*100/AMOUNT_FY,2)) AMOUNT_DIFF_PER,
  TRAN_DATE
  from(
  select 
  a.IA_EA_FLAG IMP_EXP,            
  a.CARGO_DESC CARGO_DESC,         
  nvl((select MAX(b.RATE) from po_wharfage_vw_prev b where a.CARGO_CODE=b.CARGO_CODE and b.year=P_FROMYEAR ),0) RATE_FY,         
  nvl((select SUM(b.ACTUAL_QTY_MT) from po_wharfage_vw_prev b where a.CARGO_CODE=b.CARGO_CODE and b.year=P_FROMYEAR ),0) QUANTITY_FY,        
  nvl((select SUM(b.REF_ACTUAL_TOT_AMT) from po_wharfage_vw_prev b where a.CARGO_CODE=b.CARGO_CODE and b.year=P_FROMYEAR ),0) AMOUNT_FY  ,        
  nvl(MAX(a.RATE),0) RATE_SY,        
  nvl(SUM(a.ACTUAL_QTY_MT),0) QUANTITY_SY,        
  nvl(SUM(a.REF_ACTUAL_TOT_AMT),0) AMOUNT_SY,        
  0 QUANTITY_DEFF,      
  0 AMOUNT_DIFF  ,      
  0 QUANTITY_DIFF_PER,  
  0 AMOUNT_DIFF_PER,    
  YEAR TRAN_DATE          
  from po_wharfage_vw a
  where  a.year=P_TOYEAR
  group by a.IA_EA_FLAG,a.CARGO_DESC,a.RATE,a.CARGO_CODE,YEAR);
                    
END; 
/

