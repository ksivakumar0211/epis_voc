CREATE OR REPLACE PROCEDURE "RPT_FINAL_BILL_SERV_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_vessel_no             IN          varchar2    default  null,
p_agent             IN          varchar2    default  null
)
is
begin
 OPEN P_RECORDSET FOR
  select x.SERV_TYPE SERVICE ,
  SUM(x.G_AMT) G_AMT,
  NVL(sum((select sum(nvl(REF_REFUND_TOT_AMT,0)) from gn_th_invoice where BILL_ENDR_NO=REF_ENDORSEMENT_NO)),0) REFUND,
  nvl(sum((select sum(nvl(REF_REFUND_TOT_AMT,0)) from gn_th_invoice where BILL_ENDR_NO=REF_ENDORSEMENT_NO)),
  SUM(x.G_AMT)) ACT_AMT,
(select ruppee_to_word(ABS(sum(a.ACT_AMT))) from RPT_VS_FINAL_BILL_SERV_TEMP a) ruppee_to_word
from 
( select BILL_ENDR_NO,SERV_TYPE,SOR,decode(SERVICE_TYPE_CD,'ST/5',HRS,0) HRS,AMT,
decode(SERVICE_TYPE_CD,'ST/5',CR_AMT,0) CR_AMT,D_LEVY,
decode(SERVICE_TYPE_CD,'ST/5',T_CHRGS,0) T_CHRGS,PRIORITY,S_TAX,G_AMT
from(
select b.BILL_ENDR_NO,(select SERVICE_TYPE_DESC from vs_m_servicetype where SERVICE_TYPE_CD=(select SERVICE_TYPE_CD from VS_M_SERVICES s where s.SERVICE_CD=b.SERVICE_CD)) SERV_TYPE,
(select SERVICE_TYPE_CD from VS_M_SERVICES s where s.SERVICE_CD=b.SERVICE_CD) SERVICE_TYPE_CD,
to_char(to_number(decode(replace(replace(RATE,'USD'),'INR'),' ','0',replace(replace(RATE,'USD'),'INR'))),'9999990.90000') SOR,
BERTH_HIRE_HOUR HRS,BASIC_AMT AMT,EXMP_AMT CR_AMT,DREDGING_LEVY D_LEVY,LEVY_AMT T_CHRGS,OUSTING_PRIO_CHRG PRIORITY,
(TDS+EDU_CESS+H_EDU_CESS) S_TAX,
GROSS_AMT G_AMT,a.VESSEL_NO VESSEL_NO,a.PARTY_CD PARTY_CODE
from VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
where a.BILL_ENDR_NO=b.BILL_ENDR_NO
  and a.VESSEL_NO=p_vessel_no
  and a.PARTY_CD=p_agent)) x  
 group by SERV_TYPE;
end; 
/

