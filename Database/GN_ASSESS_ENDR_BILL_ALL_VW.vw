CREATE OR REPLACE FORCE VIEW EPISVOC.GN_ASSESS_ENDR_BILL_ALL_VW
(ZONE_ID, TRAN_DT, AGENT_CODE, MRN_TRF_TYPE, AGENT_NM, 
 VESSEL_NO, VESSEL_NM, SERVICE, TOT_AMT, TDS, 
 REFUND_NO, TOT_REFUND)
AS 
select ZONE_ID,tran_dt,agent_code,MRN_TRF_TYPE, AGENT_NM, VESSEL_NO, VESSEL_NM, SERVICE, 
 TOT_AMT, TDS, REFUND_NO, TOT_REFUND 
 from (
 --Railway
 select ZONE_ID,tran_dt,agent_code,MRN_TRF_TYPE, AGENT_NM, VESSEL_NO, VESSEL_NM, SERVICE, 
 TOT_AMT, TDS, REFUND_NO, TOT_REFUND 
 from (
select  
ZONE_ID, to_date(ENDORSE_DATE,'dd-mm-rrrr') tran_dt, AGENT_CD agent_code,
'Traffic' MRN_TRF_TYPE,
(select agent_nm from po_mh_agent where PARTY_CD=a.AGENT_CD) AGENT_NM,
null  VESSEL_NO,   
null  VESSEL_NM,
ASST_BILL_NO SERVICE, 
ACT_AMT+ACT_ST_AMT TOT_AMT, 
ACT_TDS_AMT TDS, 
(select MAX(REF_REFUND_NO) from GN_TH_INVOICE where type_of_transaction='E' and REF_ENDORSEMENT_NO=a.ENDR_BILL_NO) REFUND_NO, 
nvl(REFUND_AMT,0) TOT_REFUND  
from RO_TH_ENDORSE_RAIL a,RO_TD_ENDORSE_RAIL b
where a.ENDR_BILL_NO=b.ENDR_BILL_NO
)
Union
 --Equipment
 select 
 ZONE_ID, to_date(ENDORSE_DATE,'dd-mm-rrrr') tran_dt, AGENT_CD agent_code,
 MRN_TRF_TYPE, AGENT_NM, VESSEL_NO, VESSEL_NM, SERVICE, 
 TOT_AMT, TDS, REFUND_NO, TOT_REFUND 
 from (
select  
ZONE_ID,
ENDORSE_DATE,
AGENT_CD,
'Traffic' MRN_TRF_TYPE,
(select agent_nm from po_mh_agent where PARTY_CD=a.AGENT_CD) AGENT_NM,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=b.VCN)  VESSEL_NO,   
(select VESSEL_NAME from PO_VS_VSINFO_VW where CALINV_VCN=b.VCN)  VESSEL_NM,
CFS_NO SERVICE, 
ACT_AMOUNT+ACT_ST TOT_AMT, 
ACT_TDS TDS, 
(select MAX(REF_REFUND_NO) from GN_TH_INVOICE where type_of_transaction='E' and REF_ENDORSEMENT_NO=a.ENDORSE_NO) REFUND_NO, 
nvl(REFUND_AMT,0) TOT_REFUND  
from EQ_TH_ENDORSE_HIRE a,EQ_TD_ENDORSE_HIRE b
where a.ENDORSE_NO=b.ENDORSE_NO
)
union
 --Rental 
select  a.ZONE_ID ZONE_ID,DEMAND_NOTE_GEN_DATE tran_dt,
b.PARTY_CD agent_code,'Rental' MRN_TRF_TYPE, 
(select agent_nm from po_mh_agent where PARTY_CD=b.party_cd) AGENT_NM, 
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=d.VCN) VESSEL_NO, 
(select VESSEL_NAME from PO_VS_VSINFO_VW where CALINV_VCN=d.VCN) VESSEL_NM, CFS_NO SERVICE, 
 b.GRAND_TOTAL_AMT TOT_AMT, b.LESS_TDS TDS, 
null REFUND_NO,
0 TOT_REFUND
from
PO_T_RENT_REQ_TR d,
PO_DEMAND_NOTE_DATA a,
CT_T_ASSESS_DEMAND_NOTE b
where   
d.ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
and b.DEMAND_NOTE_ID=a.DEMAND_NOTE_ID
and RDN_TYPE in ('R','M')
Union
 --demurrage Transit
select  a.ZONE_ID ZONE_ID,DEMAND_NOTE_GEN_DATE tran_dt,
b.PARTY_CD agent_code,'Rental' MRN_TRF_TYPE, 
(select agent_nm from po_mh_agent where PARTY_CD=b.party_cd) AGENT_NM, 
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=d.VCN) VESSEL_NO, 
(select VESSEL_NAME from PO_VS_VSINFO_VW where CALINV_VCN=d.VCN) VESSEL_NM, CFS_NO SERVICE, 
 b.GRAND_TOTAL_AMT TOT_AMT, b.LESS_TDS TDS, 
null REFUND_NO,
0 TOT_REFUND
from
PO_T_RENT_REQ_TR d,
PO_DEMAND_NOTE_DATA a,
CT_T_ASSESS_DEMAND_NOTE b
where   
d.ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
and b.DEMAND_NOTE_ID=a.DEMAND_NOTE_ID
and RDN_TYPE in ('D')
Union
 --weighment
select ZONE_ID, tran_dt,agent_code,MRN_TRF_TYPE, AGENT_NM, VESSEL_NO, VESSEL_NM, SERVICE, 
 TOT_AMT, TDS, REFUND_NO, TOT_REFUND 
 from (
select
a.ZONE_ID, to_date(REF_ENDORSEMENT_DATE,'dd-mm-rrrr') tran_dt, AGENT_CUSTOMER_ID agent_code,  
'Traffic' MRN_TRF_TYPE,
(select (select agent_nm from po_mh_agent where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) AGENT_NM,
(select (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NO,   
(select (select VESSEL_NAME from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NM,
REF_CFS_NO SERVICE, 
REF_ACTUAL_TOT_AMT TOT_AMT, 
REF_ACTUAL_TDS TDS, 
(select MAX(REF_REFUND_NO) from GN_TH_INVOICE where type_of_transaction='E' and REF_ENDORSEMENT_NO=a.REF_ENDORSEMENT_NO) REFUND_NO, 
nvl(REF_REFUND_TOT_AMT,0) TOT_REFUND
from   
PO_TH_WEIGHMENT_ENDORSE a
)
Union
---Cargo 
select 
ZONE_ID, tran_dt,agent_code,  
MRN_TRF_TYPE, AGENT_NM, VESSEL_NO, VESSEL_NM, SERVICE, 
 TOT_AMT, TDS, REFUND_NO, TOT_REFUND 
 from (select
 a.ZONE_ID, to_date(REF_ENDORSEMENT_DATE,'dd-mm-rrrr') tran_dt, d.AGENT_CUSTOMER_ID agent_code,  
'Traffic' MRN_TRF_TYPE,
(select AGENT_NM from po_mh_agent where party_cd=CHA_PARTY_CD) AGENT_NM,
a.VESSEL_NO VESSEL_NO,
v.VESSEL_NAME VESSEL_NM,
  d.REF_CFS_NO SERVICE,        
  f.REF_ACTUAL_TOT_AMT TOT_AMT,
  f.REF_ACTUAL_TDS TDS,    
  (select MAX(REF_REFUND_NO) from GN_TH_INVOICE where type_of_transaction='E' and REF_ENDORSEMENT_NO=f.REF_ENDORSEMENT_NO) REFUND_NO,    
  nvl(f.REF_REFUND_TOT_AMT,0) TOT_REFUND
from
PO_T_WHARFAGE_CHARGE_CR a,
PO_TH_ASSESSMENT d,
PO_TH_WHARF_ENDORSEMENT f,
PO_T_IA_EA_CLOSURE_CR g,
vs_vsinfo_vw v
where 
a.REF_ASSESSMENT_NO=d.REF_ASSESSMENT_NO
and v.vessel_no=a.VESSEL_NO
and D.APPL_NO=g.IA_EA_NO(+)
and A.REF_ASSESSMENT_NO=f.REF_ASSESSMENT_NO(+)
AND A.REF_CFS_NO=D.REF_CFS_NO)
where TOT_AMT>0
union 
--vessel -------------------------------------------
select ZONE_ID,tran_dt,agent_code,
mrn_trf_type, agent_nm, vessel_no, vessel_nm, service, tot_amt, tds,
refund_no, tot_refund
/*
(select sum(nvl(ninv.REF_REFUND_TOT_AMT,0)) from GN_TH_INVOICE ninv
where ninv.REF_REFUND_NO = refund_no
) tot_refund
from
(
select ZONE_ID,tran_dt,agent_code,mrn_trf_type, agent_nm, vessel_no, vessel_nm, service, tot_amt, tds,
(select distinct ninv.REF_REFUND_NO from GN_TH_INVOICE ninv, GN_END_ADDITIONAL_CFS_HIST ah
where ninv.REF_ENDORSEMENT_NO = ah.ENDORSEMENT_NO 
and ninv.REF_REFUND_NO is not null  and ninv.TYPE_OF_TRANSACTION = 'E' 
and ah.CFS_NO = service 
union
select distinct ninv.REF_REFUND_NO from GN_TH_INVOICE ninv, VS_T_BILL_ENDR_ASST_HIST ah
where ninv.REF_ENDORSEMENT_NO = ah.BILL_ENDR_NO 
and ninv.REF_REFUND_NO is not null  and ninv.TYPE_OF_TRANSACTION = 'E' 
and ah.SERV_REQ_ID = service 
union
select distinct ninv.REF_REFUND_NO from GN_TH_INVOICE ninv, VS_TD_MISC_END ah
where ninv.REF_ENDORSEMENT_NO = ah.ENDR_NO
and ninv.REF_REFUND_NO is not null  and ninv.TYPE_OF_TRANSACTION = 'E' 
and ah.MISC_CFS_NO = service 
) refund_no
*/
from 
(
select  inv.ZONE_ID, to_date(inv.TRANSACTION_DT,'dd-mm-rrrr') tran_dt, inv.AGENT_CUSTOMER_ID agent_code,     
'Marine' mrn_trf_type, inv.AGENT_CUSTOMER_NAME agent_nm, inv.VESSEL_NO vessel_no, vw.VESSEL_NAME vessel_nm, inv.REF_ENDORSEMENT_NO service, 
to_char(inv.TRANSACTION_DT,'dd-mm-rrrr') service_dt,
sum(nvl(inv.REF_ACTUAL_TOT_AMT,0)) tot_amt, sum(nvl(inv.REF_ACTUAL_TDS,0)) tds,
(select distinct ninv.REF_REFUND_NO from GN_TH_INVOICE ninv 
where ninv.REF_ENDORSEMENT_NO = inv.REF_ENDORSEMENT_NO and ninv.REF_REFUND_NO is not null) refund_no,
(select sum(nvl(ninv.REF_REFUND_TOT_AMT,0) - nvl(ninv.REF_ASSESS_TOT_AMT,0)) from GN_TH_INVOICE ninv 
where ninv.REF_ENDORSEMENT_NO = inv.REF_ENDORSEMENT_NO and ninv.REF_REFUND_NO is not null) tot_refund
from GN_TH_INVOICE inv, vs_vsinfo_vw vw
where inv.VESSEL_NO = vw.VESSEL_NO
--and (inv.vessel_no) in (select xinv.vessel_no from GN_TH_BILL xinv)
and inv.REF_ACTUAL_TOT_AMT > 0
and inv.REF_ENDORSEMENT_NO is not null
and substr(inv.REF_ENDORSEMENT_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE')
group by inv.ZONE_ID, to_date(inv.TRANSACTION_DT,'dd-mm-rrrr'), inv.AGENT_CUSTOMER_ID, inv.AGENT_CUSTOMER_NAME, inv.VESSEL_NO, vw.VESSEL_NAME, inv.REF_ENDORSEMENT_NO, to_char(inv.TRANSACTION_DT,'dd-mm-rrrr')
union 
select inv.ZONE_ID, to_date(inv.TRANSACTION_DT,'dd-mm-rrrr') tran_dt, inv.AGENT_CUSTOMER_ID agent_code,
'Marine' mrn_trf_type, inv.AGENT_CUSTOMER_NAME agent_nm, inv.VESSEL_NO vessel_no, vw.VESSEL_NAME vessel_nm, inv.REF_ENDORSEMENT_NO service, 
to_char(inv.TRANSACTION_DT,'dd-mm-rrrr') service_dt,
sum(nvl(inv.REF_ACTUAL_TOT_AMT,0)) tot_amt, sum(nvl(inv.REF_ACTUAL_TDS,0)) tds,
(select distinct ninv.REF_REFUND_NO from GN_TH_INVOICE ninv 
where ninv.REF_ENDORSEMENT_NO = inv.REF_ENDORSEMENT_NO and ninv.REF_REFUND_NO is not null) refund_no,
(select sum(nvl(ninv.REF_REFUND_TOT_AMT,0) - nvl(ninv.REF_ASSESS_TOT_AMT,0)) from GN_TH_INVOICE ninv 
where ninv.REF_ENDORSEMENT_NO = inv.REF_ENDORSEMENT_NO and ninv.REF_REFUND_NO is not null) tot_refund
from GN_TH_INVOICE inv, VS_TH_MISC_END mis, vs_vsinfo_vw vw
where inv.VESSEL_NO = vw.VESSEL_NO
and vw.VESSEL_NO = mis.VESSEL_NO
and inv.REF_ENDORSEMENT_NO = mis.ENDR_NO
and mis.MARINE_TRAFIC_FLAG = 'M'
and inv.REF_ENDORSEMENT_NO is not null
and inv.REF_ACTUAL_TOT_AMT > 0
--and (inv.vessel_no) in (select xinv.vessel_no from GN_TH_BILL xinv)
group by inv.ZONE_ID, to_date(inv.TRANSACTION_DT,'dd-mm-rrrr'), inv.AGENT_CUSTOMER_ID, inv.AGENT_CUSTOMER_NAME, inv.VESSEL_NO, vw.VESSEL_NAME, inv.REF_ENDORSEMENT_NO, to_char(inv.TRANSACTION_DT,'dd-mm-rrrr')
union 
select inv.ZONE_ID, to_date(inv.TRANSACTION_DT,'dd-mm-rrrr') tran_dt, inv.AGENT_CUSTOMER_ID agent_code,
'Traffic' mrn_trf_type, inv.AGENT_CUSTOMER_NAME agent_nm, inv.VESSEL_NO vessel_no, vw.VESSEL_NAME vessel_nm, inv.REF_ENDORSEMENT_NO service, 
to_char(inv.TRANSACTION_DT,'dd-mm-rrrr') service_dt,
sum(nvl(inv.REF_ACTUAL_TOT_AMT,0)) tot_amt, sum(nvl(inv.REF_ACTUAL_TDS,0)) tds,
(select max(ninv.REF_REFUND_NO) from GN_TH_INVOICE ninv 
where ninv.REF_ENDORSEMENT_NO = inv.REF_ENDORSEMENT_NO and ninv.REF_REFUND_NO is not null) refund_no,
(select sum(nvl(ninv.REF_REFUND_TOT_AMT,0) - nvl(ninv.REF_ASSESS_TOT_AMT,0)) from GN_TH_INVOICE ninv 
where ninv.REF_ENDORSEMENT_NO = inv.REF_ENDORSEMENT_NO and ninv.REF_REFUND_NO is not null) tot_refund
from GN_TH_INVOICE inv, VS_TH_MISC_END mis, vs_vsinfo_vw vw
where inv.VESSEL_NO = vw.VESSEL_NO
and vw.VESSEL_NO = mis.VESSEL_NO
and inv.REF_ENDORSEMENT_NO = mis.ENDR_NO
and mis.MARINE_TRAFIC_FLAG = 'T'
and inv.REF_ENDORSEMENT_NO is not null
and inv.REF_ACTUAL_TOT_AMT > 0
--and (inv.vessel_no) in (select xinv.vessel_no from GN_TH_BILL xinv)
group by inv.ZONE_ID, to_date(inv.TRANSACTION_DT,'dd-mm-rrrr'), inv.AGENT_CUSTOMER_ID, inv.AGENT_CUSTOMER_NAME, inv.VESSEL_NO, vw.VESSEL_NAME, inv.REF_ENDORSEMENT_NO, to_char(inv.TRANSACTION_DT,'dd-mm-rrrr')
order by zone_id, tran_dt, agent_code, vessel_no, service
)
)
order by mrn_trf_type, agent_nm, vessel_no, vessel_nm, substr(service, -3), refund_no
/



