CREATE OR REPLACE FORCE VIEW EPISVOC.PO_EA_LIST_VW
(IA_EA_NO, VESSEL_NAME, CARGO_DESC)
AS 
SELECT   a.IA_EA_NO, 
     (select VESSEL_NAME from vs_vsinfo_vw where CALINV_VCN=a.VCN) as Vessel_name,
     (select cm.CARGO_CD_DESC from vs_m_cargomst cm where cm.CARGO_CD=B.CARGO_CD) as cargo_desc 
       FROM   PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b
      WHERE   a.purpose = 'E' and A.IA_EA_NO=B.IA_EA_NO and B.ITEM_NO=1 
   ORDER BY   a.vessel_no DESC, a.CREATED_ON
/



