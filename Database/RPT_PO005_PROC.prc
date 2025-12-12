CREATE OR REPLACE PROCEDURE "RPT_PO005_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_AGENT IN VARCHAR2,
           P_FROM_DATE IN VARCHAR2,
           P_TO_DATE IN VARCHAR2
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
     select rownum sl_no,REFUND_NO,REFUND_DATE,VESSEL_NO,VESSEL_NAME,SERVICE_TYPE,AGENT,AMOUNT
     from
     (
    select 
    ref_refund_no REFUND_NO,ref_refund_date REFUND_DATE,vessel_no VESSEL_NO,
    vessel_name VESSEL_NAME,
    decode(SUBSTR(REF_ENDORSEMENT_NO,-3),'PDE','Port Dues','ANE','Anchorage','WME','Weighment','PLE','Pilotage','EQE','Equipment Hire','WRE','Wharfage','TGE','Tug Hire','LGE','Lightrage','ADE','Advance for Ground Rental','MSE','Miscellaneous','TDE','Transit','RLE','Railway','BHE','Berth Hire','RDE','Rental',SUBSTR(REF_ENDORSEMENT_NO,-3))
     SERVICE_TYPE,
    sum(nvl(REF_REFUND_TOT_AMT,0)) AMOUNT,AGENT_CUSTOMER_NAME AGENT
    from GN_TH_INVOICE
    where ref_refund_no is not null
    and substr(ref_endorsement_no,-4) not in 'CHDE'
    and  AGENT_CUSTOMER_NAME = P_AGENT
    and to_date(ref_refund_date,'dd-mm-rrrr') >= to_date(P_FROM_DATE,'dd-mm-rrrr') 
    and to_date(ref_refund_date,'dd-mm-rrrr') <= to_date(P_TO_DATE,'dd-mm-rrrr') 
    group by ref_refund_no ,ref_refund_date ,vessel_no ,
    vessel_name ,
    decode(SUBSTR(REF_ENDORSEMENT_NO,-3),'PDE','Port Dues','ANE','Anchorage','WME','Weighment','PLE','Pilotage','EQE','Equipment Hire','WRE','Wharfage','TGE','Tug Hire','LGE','Lightrage','ADE','Advance for Ground Rental','MSE','Miscellaneous','TDE','Transit','RLE','Railway','BHE','Berth Hire','RDE','Rental',SUBSTR(REF_ENDORSEMENT_NO,-3))
     ,AGENT_CUSTOMER_NAME
     )
     where AMOUNT > 0    
     order by SL_NO;
END; 
/

