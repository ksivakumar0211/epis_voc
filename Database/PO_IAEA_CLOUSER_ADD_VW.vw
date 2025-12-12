CREATE OR REPLACE FORCE VIEW EPISVOC.PO_IAEA_CLOUSER_ADD_VW
(IA_EA_NO, APPLICATION_TYPE, AGENT_NAME, PARTY_CD, VCN, 
 ITEM_NO, CARGO_CD, CARGO_CD_DESC, QUANTITY_UOM, UOM_DESC, 
 QUANTITY_WEIGHT, POL_FLAG, NO_OF_PACKAGES, VESSEL_NO, VESSEL_NAME, 
 IGM_SB_NO, IGM_DATE, LINE_NO, SUB_LINE_NO, ORIGINAL_FOB_CIF, 
 IMP_ACTUAL_QTY_MT, EXP_ACTUAL_QTY_MT, IMP_ACTUAL_QTY, EXP_ACTUAL_QTY, FILED_QTY_MT, 
 FILED_FOB_CIF)
AS 
SELECT   a.IA_EA_NO,
            DECODE (a.PURPOSE,
                    'I',
                    'Import',
                    'E',
                    'Export',
                    'T',
                    'Transhipment')
               Application_type,
            (SELECT   AGENT_NM
               FROM   PO_MH_AGENT
              WHERE   PARTY_CD = a.PARTY_CD)
               AGENT_NAME,
            a.PARTY_CD,
            vcn,
            i.ITEM_NO,
            CARGO_CD,
            (SELECT   CARGO_CD_DESC
               FROM   VS_M_CARGOMST
              WHERE   CARGO_CD = i.CARGO_CD)
               CARGO_CD_DESC,
            i.QUANTITY_UOM,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   UOM_CD = i.QUANTITY_UOM)
               UOM_DESC,
            po_process_pkg.ROUNDPOINT5((case when nvl(i.QTY_TONS,0) = 0 then i.QUANTITY_WEIGHT else i.QTY_TONS end)) QUANTITY_WEIGHT,
            (SELECT   CASE
                         WHEN UPPER (TRIM (CARGO_TYPE_DESC)) LIKE 'POL%'
                         THEN
                            'Y'
                         ELSE
                            'N'
                      END
               FROM   VS_M_CARGOTYPE
              WHERE   CARGO_TYPE_CD = (SELECT   CARGO_TYPE_CD
                                         FROM   VS_M_CARGOMST
                                        WHERE   CARGO_CD = i.CARGO_CD))
               POL_FLAG,
               NO_OF_PACKAGES,VESSEL_NO,
               (select VESSEL_NAME from VS_VSINFO_ENDR_VW where VESSEL_NO=a.VESSEL_NO ) VESSEL_NAME,
               NVL(IGM_NO,SB_NO) IGM_SB_NO ,
               NVL(IGM_DATE,SB_DATE) IGM_DATE,
               LINE_NO,
               SUB_LINE_NO,
               FOB_CIF original_FOB_CIF,
              0 imp_actual_qty_MT ,
              0 exp_actual_qty_MT,
              0 imp_actual_qty,
              0 exp_actual_qty,
              0 filed_qty_MT,  
              0 filed_FOB_CIF
     FROM   PO_TH_IA_EA A, PO_TD_IA_EA_CONV_CARGO i
    WHERE   a.IA_EA_NO = i.IA_EA_NO 
    and status_flag='A' order by IA_EA_NO desc,ITEM_NO
/



