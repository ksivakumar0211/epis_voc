CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_ALLOT_ORDER_VACATION_VW
(ALLOTMENT_ORDER_NO, VACATION_ON, ALLOTMENT_ORDER_DATE, CARGO_CODE, CARGO_DESC, 
 WAREHOUSE_TYPE, WAREHOUSE_TYPE_DESC, PARTY_CODE, AGENT_NM, VCN, 
 VESSEL_NO, VESSEL_NAME, RENT_BASIS, RENT_BASIS_DESC, PLOT, 
 IMP_EXP_FLAG, AREA, ADVANCE_AMT, MESSAGE_FIELD)
AS 
SELECT   a.ALLOTMENT_ORDER_NO,RENT_END_DATE VACATION_ON,
            a.ALLOTMENT_ORDER_DATE,
            a.CARGO_CODE,
            (select CARGO_CD_DESC from VS_M_CARGOMST WHERE CARGO_CD=a.CARGO_CODE) CARGO_DESC,
            LOCATION_CODE WAREHOUSE_TYPE,
            (select descript from po_m_tabdet_pcs where SHORT_NAME=LOCATION_CODE and TABTYPE='WT') WAREHOUSE_TYPE_DESC,
            a.PARTY_CODE,
            (select AGENT_NM from po_mh_agent where party_cd=a.PARTY_CODE) AGENT_NM,VCN,
            (select VESSEL_NO from VS_VSINFO_ENDR_VW where CALINV_VCN=VCN) VESSEL_NO,
            (select VESSEL_NAME from VS_VSINFO_ENDR_VW where CALINV_VCN=VCN) VESSEL_NAME,
             RENT_BASIS,
            (select DESCRIPT from po_m_tabdet_pcs where tabtype='CDT' and SHORT_NAME=RENT_BASIS) RENT_BASIS_DESC,
            WAREHOUSE_DESC Plot,
            NVL((select SHIP_OPERATION_TYPE from vs_vsinfo_vw where CALINV_VCN=vcn),'Import') imp_exp_flag,
            QUANTITY area,
            CAUTION_DEPOSIT_OPBAL Advance_amt,
case when (select count(*) from gn_th_invoice where nvl(PAYMENT_REALISED_FLAG,'Y')='Y' and TYPE_OF_TRANSACTION='A' 
and ref_cfs_no=a.ALLOTMENT_ORDER_NO) > 0 
then null else 'Payment not Realized' end  message_field
    FROM   PO_T_RENT_REQ_TR a,PO_T_ALLOT_ORDER_CO_VW b
    where a.ALLOTMENT_ORDER_NO=b.ALLOTMENT_ORDER_NO
     --and a.allotment_order_no not in (select APPL_NO from PO_TH_RENTAL_ENDORSE where nvl(VACATION_STATUS,'N') ='Y')
    --and a.zone_id =nvl((select ZONE_ID from GN_ACTIVE_SESSION),a.zone_id)
    and a.ALLOTMENT_ORDER_NO IS NOT NULL order by ALLOTMENT_ORDER_NO desc
/



