CREATE OR REPLACE PROCEDURE "RPT_CN002_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2,
p_to_date         varchar2
)
is
begin

 OPEN P_RECORDSET FOR
     select rownum SL,sical_line_code Line,sical_line_name LINE_NAME,party_cd AGENT,demand_note_id RDN_NO,
       to_char(demand_note_gen_date,'dd-mm-yyyy') RDN_DATE,to_char(Payable_Date,'dd-mm-yyyy') DUE_DATE,
       GRAND_TOTAL_AMT DEMAND1,null DEMAND2,null COLLECTION,CFS_NO,to_char(CFS_DATE,'dd-mm-yyyy') CFS_DATE,PENALTY_DAYS P_DAYS,PENALTY_AMT PENALTY
       from   CT_T_ASSESS_DEMAND_NOTE
       where  CFS_DATE between to_date(p_from_date,'dd-mm-yyyy') and to_date(p_to_date,'dd-mm-yyyy');
  end ; 
/

