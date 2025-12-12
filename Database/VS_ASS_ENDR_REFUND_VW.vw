CREATE OR REPLACE FORCE VIEW EPISVOC.VS_ASS_ENDR_REFUND_VW
(REF_ENDR_NO, REF_CFS_NO, AGENT_CODE, STATUS_FOREIGN_COASTAL, AGENT_ADDRESS, 
 DEPOSIT_AMT, DEPOSIT_ST, DEPOSIT_TDS, DEPOSIT_TOTAL, ACTUAL_AMT, 
 ACTUAL_ST, ACTUAL_TDS, ACTUAL_TOTAL)
AS 
select distinct d.BILL_ENDR_NO,b.SERV_REQ_ID,
c.party_cd AGENT_CODE, c.STATUS_FOREIGN_COASTAL,
(select (select STREET_NO||' '||PLACE||' '||CITY||' '||DISTRICT||' '||POSTAL_CODE||' '||(select COUNTRY_NAME from vs_m_country where country_cd=p.country_cd) from po_mh_agent p where PARTY_CD=x.party_cd) from VS_TH_BILL_ENDR x where BILL_ENDR_NO=c.BILL_ENDR_NO) AGENT_ADDRESS, 
b.BILL_AMT deposit_amt,(b.SERVICE_TAX + b.EDU_CESS + b.H_EDU_CESS)  DEPOSIT_ST,  
b.TDS deposit_TDS,b.GROSS_AMT Deposit_total,
d.BILL_AMT actual_amt,(d.SERVICE_TAX + d.EDU_CESS + d.H_EDU_CESS)  actual_ST,  
d.TDS actual_TDS,d.GROSS_AMT actual_total
from VS_TH_BILL_ASST a,VS_TD_BILL_ASST b,VS_TH_BILL_ENDR c,VS_TD_BILL_ENDR d 
where a.BILL_ASST_NO = b.BILL_ASST_NO 
and a.VESSEL_NO = c.VESSEL_NO 
and a.PARTY_CD = c.PARTY_CD 
and c.BILL_ENDR_NO = d.BILL_ENDR_NO 
and ( 
     substr(d.BILL_ENDR_NO,12,2) = substr(b.SERV_REQ_ID,12,2) OR  
     substr(d.BILL_ENDR_NO,12,2)/*||substr(d.BILL_ENDR_NO,-1)*/ = substr(b.SERV_REQ_ID,12,1)||substr(b.SERV_REQ_ID,-1) 
     )
/



