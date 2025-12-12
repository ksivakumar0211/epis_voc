CREATE OR REPLACE PROCEDURE "RPT_PO079_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
P_VESSEL_NO          varchar2,
p_subreport_id       number)
is

begin

if p_subreport_id=1 then
/*OPEN P_RECORDSET FOR
       select *   
       from  RPT_PO079_HEADER_TEMP
       where  VESSEL_NO = P_VESSEL_NO;
  */     
  
  OPEN P_RECORDSET FOR
  select      
  a.vessel_no VESSEL_NO,
  C.VESSEL_NAME VESSEL_NAME,
  wm_concat(b.man_loc_cd) as BERTH,
  NVL((select IMP_EXP from VS_CALINV_CAR_RPTVW
 where vcn=c.CALINV_VCN),'Import') PURPOSE,
  C.STATUS_FOREIGN_COASTAL VOYAGE,
(select PARTY_CD from po_mh_agent where PARTY_CD=c.PARTY_CD)  STEAMER_AGENT_CD,
(select AGENT_NM from po_mh_agent where PARTY_CD=c.PARTY_CD) STEAMER_AGENT_NM,
NVL( (select distinct MAX(h.party_CD||'  '||h.AGENT_NM) as STEAMER_AGENT_NM from CHLP_TH_AGENT_INDENT_INFO m, po_mh_agent h 
where m.vcn=c.CALINV_VCN and m.STEVEDOR_AGENT=h.PARTY_CD),SV_AGENT) STEVEDOR_AGENT_NM,
 (select PARTY_CD from po_mh_agent where PARTY_CD=SV_AGENT) STEVEDOR_AGENT_CD
 from vs_td_berth_actual a,vs_mh_locmaster b, vs_vsinfo_vw c where A.LOC_CD_TO=B.LOCATION_CD 
 and b.man_loc_cd!='OR' and A.VESSEL_NO=C.VESSEL_NO  
 and a.vessel_no = P_VESSEL_NO 
 group by a.vessel_no,C.VESSEL_NAME,C.STATUS_FOREIGN_COASTAL,C.SV_AGENT,c.CALINV_VCN,AGENT_NAME,c.PARTY_CD;   

elsif p_subreport_id=2 then
/*OPEN P_RECORDSET FOR 
     select *   
       from  RPT_PO079_CARGO_TEMP 
       where  VESSEL_NO = P_VESSEL_NO; */

--po_iaea_to_bill_vw 
OPEN P_RECORDSET FOR
select CARGO,CARGO_TYPE,IMP_EXP_FLAG,MAX(ORG_DEST_PORT) ORG_DEST_PORT,
NATURE_OP_TYPE,SUM(FILED_QTY) FILED_QTY,FILED_QTY_UOM,MAX(HANDLED_QTY) HANDLED_QTY,SUM(FOB) FOB,VESSEL_NO
from
(
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
(select CARGO_CATEGORY from vs_m_cargotype where CARGO_TYPE_CD =(select CARGO_TYPE_CD from vs_m_cargomst where CARGO_CD=c.CARGO_CD) ) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd and vcn=a.vcn ) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='S'
union all
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
(select CARGO_CATEGORY from vs_m_cargotype where CARGO_TYPE_CD =(select CARGO_TYPE_CD from vs_m_cargomst where CARGO_CD=c.CARGO_CD) ) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd and vcn=a.vcn ) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='C'
union all
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
(select CARGO_CATEGORY from vs_m_cargotype where CARGO_TYPE_CD =(select CARGO_TYPE_CD from vs_m_cargomst where CARGO_CD=c.CARGO_CD) ) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd and vcn=a.vcn ) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='O'
union all
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
decode(quantity_uom,'U/1','Liquid bulk','Dry Bulk') NATURE_OP_TYPE,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='G'
union all
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
decode(quantity_uom,'U/1','Liquid bulk','Dry Bulk') NATURE_OP_TYPE,
--(select decode(y.SHIFT_CRANE_DERRIK ,'L','Liquid Bulk','Dry Bulk')
--from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
--where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd)='A'
union all
select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=c.CARGO_CD) CARGO,
decode(SHIP_STORE_FLAG,'Y','Ship Stores','Cargo') CARGO_TYPE,
--decode(PURPOSE,'I','Import','E','Export','T','Transshipment') IMP_EXP_FLAG,
PURPOSE IMP_EXP_FLAG,
(select PORT_NM ||'/'||(select COUNTRY_NAME from vs_m_country c where c.COUNTRY_CD=p.COUNTRY_CD) from vs_m_port p where PORT_CD=c.ORG_DES_PORT) ORG_DEST_PORT,
decode(quantity_uom,'U/1','Liquid bulk','Dry Bulk') NATURE_OP_TYPE,
--(select decode(y.SHIFT_CRANE_DERRIK ,'L','Liquid Bulk','Dry Bulk')
--from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
--where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) NATURE_OP_TYPE ,
c.QUANTITY_WEIGHT FILED_QTY,
(select UOM_DESC from vs_m_uom where UOM_CD=c.QUANTITY_UOM ) FILED_QTY_UOM ,
(select sum(QTY_MT)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) HANDLED_QTY,
round(c.FOB_CIF) FOB,
(select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN) as VESSEL_NO
from 
PO_TH_IA_EA a,
PO_TD_IA_EA_CONV_CARGO c
where c.IA_EA_NO=a.IA_EA_NO
and (select VESSEL_NO from PO_VS_VSINFO_VW where CALINV_VCN=a.VCN)=P_VESSEL_NO
and (select MAX(y.SLING_GRAB)
from PO_TH_LOGSHEET_TR x,PO_TD_LOGSHEET_CAR_TR y
where x.LOG_SHEET_NO=y.LOG_SHEET_NO and CARGO_DESC=c.cargo_cd) is null
)
group by CARGO,CARGO_TYPE,IMP_EXP_FLAG,NATURE_OP_TYPE,HANDLED_QTY,VESSEL_NO,FILED_QTY_UOM;

elsif p_subreport_id=3 then

/*OPEN P_RECORDSET FOR
     select *   
       from  RPT_PO079_BERTH_TEMP
       where  VESSEL_NO = P_VESSEL_NO;*/

OPEN P_RECORDSET FOR
select 
--B.VESSEL_ALONG_BERTH_DT 
(select to_char(MIN(ACTUAL_TIME_IN),'dd/mm/rrrr hh24:mi') 
from vs_td_berth_actual 
where movement_type='I' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO) BERTH_DATE,
(select to_char(MAX(UPTO_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='PR'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) WORK_COMM,
(select to_char(MIN(FROM_TIME),'dd/mm/rrrr hh24:mi')
from
PO_TH_LOGSHEET_TR a,
PO_TD_LOGSHEET_SFTSTOP_TR b
where a.LOG_SHEET_NO=b.LOG_SHEET_NO
and STOPPAGE_TYPE='PO'
and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) WORK_COMPL,
 to_hhmi (round((((NVL((select ACTUAL_TIME_OUT 
from vs_td_berth_actual 
where movement_type='O' 
and vessel_no=a.VESSEL_NO),max(a.WORK_FINISH_TIME)) - (select ACTUAL_TIME_IN 
from vs_td_berth_actual 
where movement_type='I' 
and vessel_no=a.VESSEL_NO))*24*60)))
-nvl(((select sum(ACTUAL_TIME_IN-ACTUAL_TIME_OUT)
from vs_td_berth_actual 
where movement_type='S' 
and vessel_no=a.VESSEL_NO)*24*60),0)
) TOT_BERTH_TIME,
 to_hhmi(round(((select SUM((ACTUAL_TIME_IN)- (ACTUAL_TIME_OUT))
from vs_td_berth_actual 
where movement_type='S' 
and vessel_no=a.VESSEL_NO)*24*60)))  SHIFHTING_BERTH,
    to_hhmi(round(((round((((NVL((select ACTUAL_TIME_OUT 
from vs_td_berth_actual 
where movement_type='O' 
and vessel_no=a.VESSEL_NO),max(a.WORK_FINISH_TIME)) - (select ACTUAL_TIME_IN 
from vs_td_berth_actual 
where movement_type='I' 
and vessel_no=a.VESSEL_NO))*24*60)))
-nvl(((select sum(ACTUAL_TIME_IN-ACTUAL_TIME_OUT)
from vs_td_berth_actual 
where movement_type='S' 
and vessel_no=a.VESSEL_NO)*24*60),0)
) 
-  max((select (sum((UPTO_TIME-FROM_TIME)*24*60)) 
from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO 
  and l.vcn in (select distinct calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)))
  ))) TIME_ACTUAL_WORK,  
-- to_hhmi( round((
--(select MIN(FROM_TIME)
--from
--PO_TH_LOGSHEET_TR a,
--PO_TD_LOGSHEET_SFTSTOP_TR b
--where a.LOG_SHEET_NO=b.LOG_SHEET_NO
--and STOPPAGE_TYPE='PO'
--and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))
---(select MAX(UPTO_TIME)
--from
--PO_TH_LOGSHEET_TR a,
--PO_TD_LOGSHEET_SFTSTOP_TR b
--where a.LOG_SHEET_NO=b.LOG_SHEET_NO
--and STOPPAGE_TYPE='PR'
--and a.vcn=(select calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)) 
--))*24*60 ) TIME_ACTUAL_WORK,
to_hhmi(max((select (sum((UPTO_TIME-FROM_TIME)*24*60)) 
from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO 
  and l.vcn in (select distinct calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO)))
  +
  nvl(((select sum(ACTUAL_TIME_IN-ACTUAL_TIME_OUT)
from vs_td_berth_actual 
where movement_type='S' 
and vessel_no=a.VESSEL_NO)*24*60),0)) IDLE_TIME  ,      
  (select to_char(ACTUAL_TIME_OUT,'dd/mm/rrrr hh24:mi') 
from vs_td_berth_actual 
where movement_type='O' 
and vessel_no=a.VESSEL_NO)  TIME_VACATION,
  (select to_hhmi(round(((MAX(ACTUAL_TIME_IN) - MIN (ACTUAL_TIME_OUT))*24*60)))
from vs_td_berth_actual 
where movement_type='S' 
and (LOC_CD_TO='LOC/65' or LOC_CD_FROM ='LOC/65')
and vessel_no=a.VESSEL_NO) SHIFHTED_TO_ROADS,  
 decode(nvl((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT',((NVL((select MAX(ACTUAL_TIME_OUT) 
from vs_td_berth_actual 
where movement_type='O' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO),max(a.WORK_FINISH_TIME)) - (select MAX(ACTUAL_TIME_IN) 
from vs_td_berth_actual 
where movement_type='I' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO))),'')  BERTHED_TIME_IMP  , 
  decode(nvl((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT','',((NVL((select MAX(ACTUAL_TIME_OUT) 
from vs_td_berth_actual 
where movement_type='O' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO),max(a.WORK_FINISH_TIME)) - (select MIN(ACTUAL_TIME_IN) 
from vs_td_berth_actual 
where movement_type='I' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO)))) BERTHED_TIME_EXP   ,
  decode(nvl((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT',(((NVL((select MAX(ACTUAL_TIME_OUT) 
from vs_td_berth_actual 
where movement_type='O' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO),max(a.WORK_FINISH_TIME)) - (select MIN(ACTUAL_TIME_IN) 
from vs_td_berth_actual 
where movement_type='I' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO))*24*60) 
-  sum((select sum((UPTO_TIME-FROM_TIME)*24*60) from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO and l.vcn=a.vcn and l.log_sheet_no=a.log_sheet_no)))/(24*60),'') SERV_TIME_IMP      ,
  decode(nvl((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT','',(((NVL((select MAX(ACTUAL_TIME_OUT) 
from vs_td_berth_actual 
where movement_type='O' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO),max(a.WORK_FINISH_TIME)) - (select min(ACTUAL_TIME_IN) 
from vs_td_berth_actual 
where movement_type='I' 
--and a.LOC_cd=LOC_CD_TO
and vessel_no=a.VESSEL_NO))*24*60) 
-  sum((select sum((UPTO_TIME-FROM_TIME)*24*60) from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO and l.vcn=a.vcn and l.log_sheet_no=a.log_sheet_no)))/(24*60)) SERV_TIME_EXP      ,
decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT',nvl(round(max((select (sum((UPTO_TIME-FROM_TIME))) 
from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO 
  and l.vcn in (select distinct calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))),2),0),'') IDLE_TIME_IMP   ,
  decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT','',nvl(round(max((select (sum((UPTO_TIME-FROM_TIME))) 
from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO  
  and l.vcn in (select distinct calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))),2),0))  IDLE_TIME_EXP   , 
  decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT',nvl(round(max((select (sum((UPTO_TIME-FROM_TIME))) 
from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO and s.STOPPAGE_ACCNT='P'
  and l.vcn in (select distinct calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))),2),0),'') IDLE_TIME_PA_IMP   ,
  decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT','',nvl(round(max((select (sum((UPTO_TIME-FROM_TIME))) 
from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO and s.STOPPAGE_ACCNT='P' 
  and l.vcn in (select distinct calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))),2),0)) IDLE_TIME_PA_EXP   ,
  decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT',nvl(round(max((select (sum((UPTO_TIME-FROM_TIME))) 
from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO and REASON_CODE in ('RES/000106','RES/000105') 
  and l.vcn in (select distinct calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))),2),0),'') IDLE_AT_PORT_IMP   ,
  decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT','',nvl(round(max((select (sum((UPTO_TIME-FROM_TIME))) 
from PO_TD_LOGSHEET_SFTSTOP_TR s,PO_TH_LOGSHEET_TR l  
  where l.LOG_SHEET_NO=s.LOG_SHEET_NO and REASON_CODE in ('RES/000106','RES/000105') 
  and l.vcn in (select distinct calinv_vcn from vs_vsinfo_vw where vessel_no=P_VESSEL_NO))),2),0)) IDLE_AT_PORT_EXP   ,
  decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT',(select round(sum((b1.PILOT_BOARD_DT-a1.ANCHORAGE_DT)* (1)))
from   vs_vsinfo_vw a1,vs_t_iw_pilotage_certf b1
where a1.VESSEL_NO=b1.VESSEL_NO
and a1.VESSEL_NO=a.VESSEL_NO
and b1.CERTF_TYPE_FLAG='N'),'') PRE_BERTH_DET_IMP  ,
 decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT','',(select round(sum((b1.PILOT_BOARD_DT-a1.ANCHORAGE_DT)* (1)))
from   vs_vsinfo_vw a1,vs_t_iw_pilotage_certf b1
where a1.VESSEL_NO=b1.VESSEL_NO
and a1.VESSEL_NO=a.VESSEL_NO
and b1.CERTF_TYPE_FLAG='N')) PRE_BERTH_DET_EXP  ,
 NVL((select to_char(decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT',IMPORT_CARGO_COMMENCE_DATE,EXPORT_CARGO_COMMENCE_DATE),'dd/mm/rrrr hh24:mi')
from  
PO_T_VESSEL_COMPLITION_CR
where VESSEL_NO=P_VESSEL_NO),
to_char(min(a.WORK_COMMENCE_TIME),'dd/mm/rrrr hh24:mi')) as COMMENCE,
  NVL((select to_char(decode(NVL((select UPPER(IMP_EXP) from VS_CALINV_CAR_RPTVW
 where vcn=a.VCN),'IMPORT'),'IMPORT',IMP_COMP_DATE,EXP_COMP_DATE),'dd/mm/rrrr hh24:mi')
from  
PO_T_VESSEL_COMPLITION_CR
where VESSEL_NO=P_VESSEL_NO),
to_char(max(a.WORK_FINISH_TIME),'dd/mm/rrrr hh24:mi')) as COMPLETE,
  A.VESSEL_NO VESSEL_NO          
  from 
  po_logsheet_hd_vw a
  where 
  A.VESSEL_NO = P_VESSEL_NO
  group by a.VCN,A.VESSEL_NO;

      
elsif p_subreport_id=4 then

OPEN P_RECORDSET FOR
select 
 decode(decode(f.AUTHORISED_BY,'PR','Pre-Commencement','DU','During','PO','Post Completion'),'Pre-Commencement',1,'During',2,'Post Completion',3) srno,
 decode(f.AUTHORISED_BY,'PR','Pre-Commencement','DU','During','PO','Post Completion') COMMENCE_TIME,    
  f.REASON_DESC REASON ,        
   sum(((UPTO_TIME-FROM_TIME)*24*60)) REASON_TIME,    
  VESSEL_NO,sum(((UPTO_TIME-FROM_TIME)*24*60)) REASON_TIME_MIN
from PO_TD_LOGSHEET_SFTSTOP_TR s,
PO_TH_LOGSHEET_TR  l,po_m_reason f ,VS_VSINFO_VW V 
where s.LOG_SHEET_NO=l.LOG_SHEET_NO   
AND V.CALINV_VCN=L.VCN
and v.VESSEL_NO = P_VESSEL_NO
and f.REASON_CD=s.REASON_CODE 
group by  v.vessel_no,s.REASON_CODE,f.AUTHORISED_BY,f.REASON_DESC;

elsif p_subreport_id=5 then

 OPEN P_RECORDSET FOR
 select (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=l.CARGO_CD) Cargo,sum(CARGO_TONNAGE) CARGO_TONNAGE
 from vs_td_service_lighterage l
 where VESSEL_NO= P_VESSEL_NO 
 group by VESSEL_NO,CARGO_CD ;

  end if;
  end; 
/

