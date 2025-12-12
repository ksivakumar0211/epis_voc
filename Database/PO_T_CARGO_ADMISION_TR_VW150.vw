CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_CARGO_ADMISION_TR_VW150
(CARGO_ADMISION_DOC_NO, ADMISSION_DATE, EA_APPL_NO, EA_DATE, ITEM_NO, 
 UOM, UOM_DESC, PACKAGE_CD, PACK_DESC, CARGO_CD, 
 CARGO_DESC, SB_NO, SB_DT, ADMISSION_QTY, DC_QTY, 
 PENDING_QTY)
AS 
(SELECT   CARGO_ADMISION_DOC_NO,
             TO_CHAR (a.ADMISSION_DATE, 'dd-mm-rrrr') ADMISSION_DATE,
             a.EA_APPL_NO,
             TO_CHAR (a.EA_DATE, 'dd-mm-rrrr') EA_DATE,
             a.ITEM_NO,
             a.UOM,
             (SELECT   UOM_DESC
                FROM   vs_m_uom
               WHERE   UOM_CD = UOM)
                UOM_DESC,
             a.PACKAGE_CD,
             (SELECT   PACKAGE_DESC
                FROM   PO_M_PACKAGE_PCS
               WHERE   PACKAGE_CODE = a.PACKAGE_CD)
                pack_desc,
             a.CARGO_CD,
             (SELECT   CARGO_CD_DESC
                FROM   vs_m_cargomst
               WHERE   CARGO_CD = a.CARGO_CD)
                cargo_desc,
             SB_NO,
             TO_CHAR (SB_DT, 'dd-mm-rrrr') SB_DT,
             round(nvl((select NVL(ADMISSION_QTY,0) 
     from PO_T_CARGO_ADMISION_TR x
     where CARGO_ADMISION_DOC_NO=a.CARGO_ADMISION_DOC_NO),0),2) ADMISSION_QTY,
     round(nvl((select SUM(NVL(DC_QTY,0)) 
     from PO_T_DOCK_CHALLAN_TR y
     where y.CARGO_ADMISION_DOC_NO=a.CARGO_ADMISION_DOC_NO),0),2) DC_QTY,
     round(nvl((select NVL(ADMISSION_QTY,0) 
     from PO_T_CARGO_ADMISION_TR x
     where CARGO_ADMISION_DOC_NO=a.CARGO_ADMISION_DOC_NO),0),2)-
     round(nvl((select SUM(NVL(DC_QTY,0)) 
     from PO_T_DOCK_CHALLAN_TR y
     where y.CARGO_ADMISION_DOC_NO=a.CARGO_ADMISION_DOC_NO),0),2) pending_QTY
      FROM   PO_T_CARGO_ADMISION_TR a
     WHERE   CLOSURE_FLAG = 'N' AND STATUS_FLAG = 'S') order by CARGO_ADMISION_DOC_NO
/



