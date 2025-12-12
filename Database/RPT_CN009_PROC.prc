CREATE OR REPLACE PROCEDURE "RPT_CN009_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           p_from_date           varchar2 default null,
           p_to_date             varchar2 default null
)
IS
BEGIN
     OPEN P_RECORDSET FOR
                       select SICAL_LINE_CODE Liner,CFS_NO,to_char(CFS_DATE,'dd/mm/yyyy HH12:MI:SS') CFS_DATE,demand_note_id CDN_No,to_char(demand_note_gen_date,'dd/mm/yyyy HH12:MI:SS') CDN_Date,to_char(Payable_Date,'dd/mm/yyyy HH12:MI:SS') Due_Date,
       GRAND_TOTAL_AMT Demand_Amt
       from   CT_T_ASSESS_DEMAND_NOTE
       where  CFS_NO in( select distinct REF_CFS_NO
                  from   GN_TH_INVOICE B 
                  where  substr(REF_CFS_NO,12,3) = 'PYT'
                  and    PAYMENT_REALISED_FLAG is null )   
       and    CFS_DATE between to_date(p_from_date,'dd/mm/yyyy') and to_date(p_to_date,'dd/mm/yyyy')
       order by SICAL_LINE_CODE;
END; 
/

