CREATE OR REPLACE FORCE VIEW EPISVOC.GN_ALL_ASS_ENDR
(REF_ENDR_NO, REF_CFS_NO, AGENT_CODE, AGENT_NAME, AGENT_ADDRESS, 
 VESSEL_NO, VESSEL_NAME, VESSEL_TYPE, APPLICATION_NO, APPLICATION_TYPE, 
 ITEM_NO, CARGO_CD, CARGO_DESC, QTY_TONS, QUANTITY_UOM, 
 FOB_CIF, CONSIGNEE_NAME, ASSESS_RATE, ASSESS_AMT, CARGO_CONT_TYPE, 
 SERVICE_NAME, ZONE_ID, GL_CODE, SLAB_NO, INTERVAL_START_DATE, 
 INTERVAL_END_DATE, INTERVAL_DAYS, RENTED_AREA, DEPOSIT_AMT, DEPOSIT_ST, 
 DEPOSIT_TDS, DEPOSIT_TOTAL)
AS 
SELECT DISTINCT REF_ENDORSEMENT_NO ref_endr_no, a.REF_CFS_NO ref_cfs_no,    
(select PARTY_CD from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) AGENT_CODE,  
(select (select agent_nm from po_mh_agent where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) agent_name,   
(select (select STREET_NO||' '||PLACE||' '||CITY||' '||DISTRICT||' '||POSTAL_CODE||' '||(select COUNTRY_NAME from vs_m_country where country_cd=p.country_cd) from po_mh_agent p where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) agent_address,   
(select (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NO,   
(select (select VESSEL_NAME from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NAME,   
TRADE_TYPE Vessel_type,   
a.appl_no application_no,   
(select decode(PURPOSE,'I','Import','E','Export') from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) Application_type,   
ITEM_NO,   
CARGO_CD,   
(select CARGO_CD_DESC from vs_m_cargomst c where cargo_cd=a.cargo_cd) CARGO_DESC,   
QUANTITY_WEIGHT,   
(select max(ADVELORUM_FLAG) from PO_M_WHARFAGE_SOR where CARGO_CD=a.cargo_cd) QUANTITY_UOM,   
FOB_CIF,   
(select (select CONSIGN_NAME from PO_M_CONSIGNEE_EXPORT where CONSIGNEE_CODE=x.CONSIGNEE) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) CONSIGNEE_name,   
ASSESS_RATE assess_rate,   
ASSESS_AMT,   
(select CARGO_CONT_TYPE from  PO_TH_WHARF_ENDORSEMENT where REF_ENDORSEMENT_NO=a.REF_ENDORSEMENT_NO) CARGO_CONT_TYPE,   
'WHARFAGE' service_name,   
(select ZONE_ID from PO_TH_WHARF_ENDORSEMENT where REF_ENDORSEMENT_NO=a.REF_ENDORSEMENT_NO) ZONE_ID,   
(select GL_CODE from PO_TH_WHARF_ENDORSEMENT where REF_ENDORSEMENT_NO=a.REF_ENDORSEMENT_NO) GL_CODE,   
null SLAB_NO,   
null INTERVAL_START_DATE,   
null INTERVAL_END_DATE,   
null INTERVAL_DAYS,   
null RENTED_AREA ,  
c.REF_ASSESS_AMT deposit_amt,c.REF_ASSESS_ST+c.REF_ASSESS_EDU_CESS+c.REF_ASSESS_H_EDU_CESS DEPOSIT_ST,  
c.REF_ASSESS_TDS deposit_TDS,c.REF_ASSESS_TOT_AMT Deposit_total  
FROM PO_TD_WHARF_ENDORSEMENT_ASSESS a ,po_th_assessment c  
where a.REF_CFS_NO=c.REF_CFS_NO  
union   
SELECT DISTINCT REF_ENDORSEMENT_NO ref_endr_no,REF_CFS_NO ref_cfs_no,   
(select PARTY_CD from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) AGENT_CODE,   
(select (select agent_nm from po_mh_agent where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) agent_name,   
(select (select STREET_NO||' '||PLACE||' '||CITY||' '||DISTRICT||' '||POSTAL_CODE||' '||(select COUNTRY_NAME from vs_m_country where country_cd=p.country_cd) from po_mh_agent p where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) agent_address,   
(select (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NO,   
(select (select VESSEL_NAME from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NAME,   
(select (select STATUS_FOREIGN_COASTAL from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) Vessel_type,   
appl_no application_no,   
(select decode(PURPOSE,'I','Import','E','Export') from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) Application_type,   
1 ITEM_NO,   
null CARGO_CD,   
null CARGO_DESC,   
ASSESS_QTY_IN_TON QTY_TONS,   
'MT' QUANTITY_UOM,   
0 FOB_CIF,   
(select (select agent_nm from po_mh_agent where PARTY_CD=x.CONSIGNEE) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) CONSIGNEE_name,   
round(REF_ASSESS_AMT/ASSESS_QTY_IN_TON,2)  assess_rate,   
REF_ASSESS_AMT,   
'CARGO' CARGO_CONT_TYPE,   
'WEIGHMENT' service_name,   
ZONE_ID ,   
GL_CODE,   
null SLAB_NO,   
null INTERVAL_START_DATE,   
null INTERVAL_END_DATE,   
null INTERVAL_DAYS,   
null RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total   
from   
PO_TH_WEIGHMENT_ENDORSE a   
union   
SELECT DISTINCT a.REF_ENDORSEMENT_NO ref_endr_no, (select CFS_NO from CT_T_ASSESS_DEMAND_NOTE c where DEMAND_NOTE_ID=b.DEMAND_NOTE_ID)  ref_cfs_no,    
(select PARTY_CD from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) AGENT_CODE,  
(select (select agent_nm from po_mh_agent where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) agent_name,   
(select (select STREET_NO||' '||PLACE||' '||CITY||' '||DISTRICT||' '||POSTAL_CODE||' '||(select COUNTRY_NAME from vs_m_country where country_cd=p.country_cd) from po_mh_agent p where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) agent_address,   
(select (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NO,   
(select (select VESSEL_NAME from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NAME,   
(select (select STATUS_FOREIGN_COASTAL from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) Vessel_type,   
appl_no application_no,   
(select decode(PURPOSE,'I','Import','E','Export') from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) Application_type,   
1 ITEM_NO,   
' ' CARGO_CD,   
--(select CARGO_CD_DESC from vs_m_cargomst c1 where cargo_cd=c.cargo_cd)
'' CARGO_DESC,   
0 QTY_TONS,   
--(select UOM_DESC from vs_m_uom where uom_cd=c.UOM) 
' 'QUANTITY_UOM,   
0 FOB_CIF,   
(select (select agent_nm from po_mh_agent where PARTY_CD=x.CONSIGNEE) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) CONSIGNEE_name,   
RENT_RATE  assess_rate,   
ASSESS_AMT,   
'CARGO' CARGO_CONT_TYPE,   
'TRANSIT FEE' service_name,   
 a.ZONE_ID,   
a.GL_CODE,   
SCHEDULE_ID SLAB_NO,   
INTERVAL_START_DATE,   
INTERVAL_END_DATE,   
INTERVAL_DAYS,   
RENTED_AREA ,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total  
from PO_TD_DEMU_ENDORSEMENT_ASSESS b,PO_TH_DEMU_ENDORSEMENT a 
where a.REF_ENDORSEMENT_NO=b.REF_ENDORSEMENT_NO   
union  
SELECT DISTINCT a.REF_ENDORSEMENT_NO ref_endr_no, REF_CFS_NO ref_cfs_no,   
(select PARTY_CD from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) AGENT_CODE,  
(select (select agent_nm from po_mh_agent where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) agent_name,  
(select (select STREET_NO||' '||PLACE||' '||CITY||' '||DISTRICT||' '||POSTAL_CODE||' '||(select COUNTRY_NAME from vs_m_country where country_cd=p.country_cd) from po_mh_agent p where PARTY_CD=x.party_cd) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) agent_address,  
(select (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NO,  
(select (select VESSEL_NAME from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) VESSEL_NAME,  
(select (select STATUS_FOREIGN_COASTAL from PO_VS_VSINFO_VW where CALINV_VCN=x.VCN) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) Vessel_type,  
appl_no application_no,  
(select decode(PURPOSE,'I','Import','E','Export') from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) Application_type,  
1 ITEM_NO,  
null CARGO_CD,  
null CARGO_DESC,  
0 QTY_TONS,  
null QUANTITY_UOM,  
0 FOB_CIF,  
(select (select agent_nm from po_mh_agent where PARTY_CD=x.CONSIGNEE) from PO_TH_IA_EA x where IA_EA_NO=a.APPL_NO) CONSIGNEE_name,  
RENT_RATE  assess_rate,  
ASSESS_AMT,  
'CARGO' CARGO_CONT_TYPE,  
'RENTAL' service_name,  
 a.ZONE_ID,  
GL_CODE,  
SCHEDULE_ID SLAB_NO,  
INTERVAL_START_DATE,  
INTERVAL_END_DATE,  
INTERVAL_DAYS,  
RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total  
from  
PO_TD_RENTAL_ASSESS_ENDORSE b,PO_TH_RENTAL_ENDORSE a  
where a.REF_ENDORSEMENT_NO=b.REF_ENDORSEMENT_NO  
union   
select ENDORSE_NO, CFS_NO, null AGENT_CODE,null AGENT_NAME, null AGENT_ADDRESS, null VESSEL_NO,    
null VESSEL_NAME, null VESSEL_TYPE, null APPLICATION_NO, null APPLICATION_TYPE,    
null ITEM_NO, null CARGO_CD, null CARGO_DESC, null QTY_TONS,    
null QUANTITY_UOM, null FOB_CIF, null CONSIGNEE_NAME, null ASSESS_RATE,    
null ASSESS_AMT, null CARGO_CONT_TYPE, null SERVICE_NAME, null ZONE_ID,    
null GL_CODE, null SLAB_NO, null INTERVAL_START_DATE, null INTERVAL_END_DATE,    
null INTERVAL_DAYS, null RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total   
from EQ_TD_ENDORSE_HIRE   
union   
select ENDR_BILL_NO, ASST_BILL_NO,null AGENT_CODE,  null AGENT_NAME, null AGENT_ADDRESS, null VESSEL_NO,    
null VESSEL_NAME, null VESSEL_TYPE, null APPLICATION_NO, null APPLICATION_TYPE,    
null ITEM_NO, null CARGO_CD, null CARGO_DESC, null QTY_TONS,    
null QUANTITY_UOM, null FOB_CIF, null CONSIGNEE_NAME, null ASSESS_RATE,    
null ASSESS_AMT, null CARGO_CONT_TYPE, null SERVICE_NAME, null ZONE_ID,    
null GL_CODE, null SLAB_NO, null INTERVAL_START_DATE, null INTERVAL_END_DATE,    
null INTERVAL_DAYS, null RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total   
from RO_TD_ENDORSE_RAIL   
union   
select distinct d.BILL_ENDR_NO,b.SERV_REQ_ID,null AGENT_CODE,   null AGENT_NAME, null AGENT_ADDRESS, null VESSEL_NO,    
null VESSEL_NAME, null VESSEL_TYPE, null APPLICATION_NO, null APPLICATION_TYPE,    
null ITEM_NO, null CARGO_CD, null CARGO_DESC, null QTY_TONS,    
null QUANTITY_UOM, null FOB_CIF, null CONSIGNEE_NAME, null ASSESS_RATE,    
null ASSESS_AMT, null CARGO_CONT_TYPE, null SERVICE_NAME, null ZONE_ID,    
null GL_CODE, null SLAB_NO, null INTERVAL_START_DATE, null INTERVAL_END_DATE,    
null INTERVAL_DAYS, null RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total  
from VS_TH_BILL_ASST a,VS_TD_BILL_ASST b,VS_TH_BILL_ENDR c,VS_TD_BILL_ENDR d 
where a.BILL_ASST_NO = b.BILL_ASST_NO 
and a.VESSEL_NO = c.VESSEL_NO 
and a.PARTY_CD = c.PARTY_CD 
and c.BILL_ENDR_NO = d.BILL_ENDR_NO 
and ( 
     substr(d.BILL_ENDR_NO,12,2) = substr(b.SERV_REQ_ID,12,2) OR  
     substr(d.BILL_ENDR_NO,12,1)||substr(d.BILL_ENDR_NO,-1) = substr(b.SERV_REQ_ID,12,1)||substr(b.SERV_REQ_ID,-1) 
     ) 
union   
select ENDR_NO, MISC_CFS_NO,null AGENT_CODE,   null AGENT_NAME, null AGENT_ADDRESS, null VESSEL_NO,    
null VESSEL_NAME, null VESSEL_TYPE, null APPLICATION_NO, null APPLICATION_TYPE,    
null ITEM_NO, null CARGO_CD, null CARGO_DESC, null QTY_TONS,    
null QUANTITY_UOM, null FOB_CIF, null CONSIGNEE_NAME, null ASSESS_RATE,    
null ASSESS_AMT, null CARGO_CONT_TYPE, null SERVICE_NAME, null ZONE_ID,    
null GL_CODE, null SLAB_NO, null INTERVAL_START_DATE, null INTERVAL_END_DATE,    
null INTERVAL_DAYS, null RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total   
from VS_TD_MISC_END  
union   
select CFS_NO ENDR_NO, CFS_NO,null AGENT_CODE,   null AGENT_NAME, null AGENT_ADDRESS, null VESSEL_NO,    
null VESSEL_NAME, null VESSEL_TYPE, null APPLICATION_NO, null APPLICATION_TYPE,    
null ITEM_NO, null CARGO_CD, null CARGO_DESC, null QTY_TONS,    
null QUANTITY_UOM, null FOB_CIF, null CONSIGNEE_NAME, null ASSESS_RATE,    
null ASSESS_AMT, null CARGO_CONT_TYPE, null SERVICE_NAME, null ZONE_ID,    
null GL_CODE, null SLAB_NO, null INTERVAL_START_DATE, null INTERVAL_END_DATE,    
null INTERVAL_DAYS, null RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total   
from CT_T_ASSESS_DEMAND_NOTE
union
select b.TRAN_NO ENDR_NO, a.CFS_NO,null AGENT_CODE,   null AGENT_NAME, null AGENT_ADDRESS, null VESSEL_NO,    
null VESSEL_NAME, null VESSEL_TYPE, null APPLICATION_NO, null APPLICATION_TYPE,    
null ITEM_NO, null CARGO_CD, null CARGO_DESC, null QTY_TONS,    
null QUANTITY_UOM, null FOB_CIF, null CONSIGNEE_NAME, null ASSESS_RATE,    
null ASSESS_AMT, null CARGO_CONT_TYPE, null SERVICE_NAME, null ZONE_ID,    
null GL_CODE, null SLAB_NO, null INTERVAL_START_DATE, null INTERVAL_END_DATE,    
null INTERVAL_DAYS, null RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total   
from CHLP_TH_ADV_LEVY_CHG a,CHLP_TH_ACTUAL_LEVY b
where a.TRAN_NO = b.LEVY_CD
union   
select REF_ENDORSEMENT_NO ENDR_NO, APPL_NO CFS_NO,AGENT_CUSTOMER_ID AGENT_CODE,   null AGENT_NAME, null AGENT_ADDRESS, VESSEL_NO VESSEL_NO,    
VESSEL_NAME VESSEL_NAME, null VESSEL_TYPE, null APPLICATION_NO, null APPLICATION_TYPE,    
null ITEM_NO, null CARGO_CD, null CARGO_DESC, null QTY_TONS,    
null QUANTITY_UOM, null FOB_CIF, null CONSIGNEE_NAME, null ASSESS_RATE,    
null ASSESS_AMT, null CARGO_CONT_TYPE, null SERVICE_NAME, null ZONE_ID,    
GL_CODE GL_CODE, null SLAB_NO, null INTERVAL_START_DATE, null INTERVAL_END_DATE,    
null INTERVAL_DAYS, null RENTED_AREA,  
null deposit_amt,null DEPOSIT_ST,  
null deposit_TDS,null Deposit_total   
from PO_TH_RENTAL_ENDORSE
/



