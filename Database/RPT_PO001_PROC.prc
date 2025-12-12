CREATE OR REPLACE PROCEDURE "RPT_PO001_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_AS_ON_DATE IN VARCHAR2
                           )
IS
BEGIN
     OPEN P_RECORDSET FOR
        Select inv.REF_ENDORSEMENT_DATE as AS_ON_DATE, inv.REF_ENDORSEMENT_NO as CFS_NO, to_char(inv.REF_ENDORSEMENT_DATE,'dd-mm-rrrr') as CFS_DATE, 
        inv.VESSEL_NO, vw.MT_MV||'-'||vw.VESSEL_NAME as VESSEL_NAME, inv.REF_ACTUAL_TOT_AMT as AMOUNT, 
        '' as REFUND_VESSEL_NO, ' ' as REFUND_VESSEL_NAME, ' ' as REFUND_SERVICE, '0.00' as REFUND_AMOUNT
         from GN_TH_INVOICE inv, VS_VSINFO_RPTVW vw
         where inv.VESSEL_NO = vw.VESSEL_NO 
         and BILL_NO is null and REF_ENDORSEMENT_NO is not null
         and to_date(inv.REF_ENDORSEMENT_DATE,'dd-mm-rrrr') <= to_date(P_AS_ON_DATE,'dd-mm-rrrr')
         order by inv.REF_ENDORSEMENT_DATE;
END; 
/

