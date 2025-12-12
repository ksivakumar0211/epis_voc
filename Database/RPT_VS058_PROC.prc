CREATE OR REPLACE PROCEDURE "RPT_VS058_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_FROM_DATE IN VARCHAR2,
           P_TO_DATE IN VARCHAR2
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
     /*
           SELECT * FROM RPT_VS058_TEMP
            where  to_date(BILL_DATE,'dd-mm-rrrr') >= to_date(P_FROM_DATE,'dd-mm-rrrr') 
            and to_date(BILL_DATE,'dd-mm-rrrr') <= to_date(P_TO_DATE,'dd-mm-rrrr') ;
            
   */         
  select inv.VESSEL_NO VESSEL_NO, inv.VESSEL_NAME VESSEL_NAME, to_date(vw.BERTHING_DATE,'dd-mm-rrrr') BERTHING_TIME, 
  inv.AGENT_CUSTOMER_NAME AGENT_NAME,
  --decode(substr(inv.REF_ENDORSEMENT_NO,-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS') SERVICE,
  decode(substr(inv.REF_ENDORSEMENT_NO,-3),'PDE','Port Dues','PLE','Pilotage','BHE','Berth Hire','ANE','Anchorage',
  'LGE','Lighterage','POE','Misc. Pilotage','TGE','Tug Hire','WTE','Water supply') SERVICE,
  inv.BILL_NO, to_date(bill.BILL_DT,'dd-mm-rrrr') BILL_DATE, 
  sum(inv.REF_ACTUAL_AMT) BILL_AMOUNT,
  (select sum(ninv.REF_ACTUAL_AMT) from GN_TH_INVOICE ninv where ninv.BILL_NO = inv.BILL_NO 
  and ninv.GL_CODE in ('R483','R484','R423','R424','R443','R444','R447','R448'))  D_LEVY,
  sum(inv.REF_ACTUAL_ST+inv.REF_ACTUAL_EDU_CESS+inv.REF_ACTUAL_H_EDU_CESS) SERVICE_TAX,
  sum(inv.REF_ACTUAL_TOT_AMT) TOTAL,
  inv.AGENT_CUSTOMER_ID AGENT_CODE
  from GN_TH_INVOICE inv, vs_vsinfo_vw vw, GN_TH_BILL bill
  where inv.VESSEL_NO = vw.vessel_no
  and inv.TRANSACTION_NO = bill.TRANSACTION_NO
  and inv.AGENT_CATEGORY = 'ST'
  and inv.TYPE_OF_TRANSACTION = 'E'
  and substr(inv.REF_ENDORSEMENT_NO,-3) not in ('MSE')
  and inv.GL_CODE not in ('R483','R484','R423','R424','R443','R444','R447','R448')
  and bill.BILL_DT between to_date(P_FROM_DATE,'dd-mm-rrrr') and to_date(P_TO_DATE,'dd-mm-rrrr') 
  and nvl(inv.ZONE_ID,'ZONE/1') = 'ZONE/1'
  group by inv.VESSEL_NO, inv.VESSEL_NAME, vw.BERTHING_DATE, inv.AGENT_CUSTOMER_NAME, substr(inv.REF_ENDORSEMENT_NO,-3),
  inv.BILL_NO, to_date(bill.BILL_DT,'dd-mm-rrrr'), inv.AGENT_CUSTOMER_ID 
  union
   select inv.VESSEL_NO VESSEL_NO, inv.VESSEL_NAME VESSEL_NAME, to_date(vw.BERTHING_DATE,'dd-mm-rrrr') BERTHING_TIME, 
  inv.AGENT_CUSTOMER_NAME AGENT_NAME,
  decode(substr(inv.REF_ENDORSEMENT_NO,-3),'MSE','Misc. Charges') SERVICE, 
  inv.BILL_NO, to_date(bill.BILL_DT,'dd-mm-rrrr') BILL_DATE, 
  sum(inv.REF_ACTUAL_AMT) BILL_AMOUNT,
  0  D_LEVY,
  sum(inv.REF_ACTUAL_ST+inv.REF_ACTUAL_EDU_CESS+inv.REF_ACTUAL_H_EDU_CESS) SERVICE_TAX,
  sum(inv.REF_ACTUAL_TOT_AMT) TOTAL,
  inv.AGENT_CUSTOMER_ID AGENT_CODE
  from GN_TH_INVOICE inv, vs_vsinfo_vw vw, GN_TH_BILL bill, VS_TH_MISC_END misc
  where inv.VESSEL_NO = vw.vessel_no
  and inv.TRANSACTION_NO = bill.TRANSACTION_NO
  and misc.ENDR_NO = inv.REF_ENDORSEMENT_NO
  and misc.VESSEL_NO = vw.VESSEL_NO
  and misc.MARINE_TRAFIC_FLAG = 'M'
  and inv.AGENT_CATEGORY = 'ST'
  and inv.TYPE_OF_TRANSACTION = 'E'
  and substr(inv.REF_ENDORSEMENT_NO,-3) in ('MSE')
  and bill.BILL_DT between to_date(P_FROM_DATE,'dd-mm-rrrr') and to_date(P_TO_DATE,'dd-mm-rrrr') 
  and nvl(inv.ZONE_ID,'ZONE/1') = 'ZONE/1'
  group by inv.VESSEL_NO, inv.VESSEL_NAME, vw.BERTHING_DATE, inv.AGENT_CUSTOMER_NAME, substr(inv.REF_ENDORSEMENT_NO,-3),
  inv.BILL_NO, to_date(bill.BILL_DT,'dd-mm-rrrr'), inv.AGENT_CUSTOMER_ID 
  order by VESSEL_NO;
 
END; 
/

