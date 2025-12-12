CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CARGO_RELEASE_IGM_VW152
(IA_EA_NO, APPLICATION_DATE, ITEM_NO, IGM_SB_NO, IGM_DATE, 
 LINE_NO, SUB_LINE_NO, BE, OUT_OF_CHARGE_NO, OUT_OF_CHARGE_DATE, 
 OUT_OF_CHARGE_TYPE, BILL_OF_LADING_NO, BILL_OF_LADING_DATE, CARGO_CD, CARGO_DESC)
AS 
(SELECT   a.IA_EA_NO,
             a.APPLICATION_DATE,
             b.ITEM_NO,
             a.IGM_SB_NO,
             a.IGM_sb_DATE IGM_DATE,
             b.LINE_NO,
             b.SUB_LINE_NO,
             'Y' BE,
             e.OUT_OF_CHARGE_NO,
             e.OUT_OF_CHARGE_DATE,
             e.OUT_OF_CHARGE_TYPE,
             f.BILL_OF_LADING_NO,
             f.BILL_OF_LADING_DATE,
             b.CARGO_CD,
             (SELECT   cargo_cd_desc
                FROM   vs_m_cargomst
               WHERE   cargo_cd = b.CARGO_CD)
                cargo_desc
      FROM   PO_TH_IA_EA a,
             PO_TD_IA_EA_CONV_CARGO b,
             PO_TD_CHPOI03_IGM_CARGO_PCS c,
             PO_TD_CHPOI09_BE_ITEM_PCS d,
             PO_TH_CHPOI10_OOC_PCS e,
             PO_TH_AGDORD_BL_PCS f,
             PO_TH_CHPOI03_IGM_SUB_PCS g,
             PO_TH_CHPOI09_BE_SUB_PCS h
     WHERE       a.IA_EA_NO = b.IA_EA_NO
             AND a.IA_EA_AMEND_SRL_NO = b.IA_EA_AMEND_SRL_NO
             AND a.IGM_SB_NO = c.IGM_NO
             AND a.IGM_SB_DATE = c.IGM_DATE
             AND b.LINE_NO = c.LINE_NO
             AND b.SUB_LINE_NO = c.SUB_LINE_NO
             AND c.IGM_NO = d.IGM_NO
             AND c.IGM_DATE = d.IGM_DATE
             AND c.LINE_NO = d.LINE_NO
             AND c.SUB_LINE_NO = d.SUB_LINE_NO
             AND c.IGM_NO = e.IGM_NO
             AND c.IGM_DATE = e.IGM_DATE
             AND c.LINE_NO = e.LINE_NUMBER
             AND c.SUB_LINE_NO = e.SUB_LINE_NO
             AND c.IGM_NO = f.IGM_NUMBER
             AND c.IGM_DATE = f.IGM_DATE
             AND c.LINE_NO = f.IGM_LINE_NUMBER
             AND c.SUB_LINE_NO = f.IGM_SUB_LINE_NUMBER
             AND a.IA_EA_CLOSURE = 'N'
             AND c.CHPOI03_DOCUMENT_NUMBER = g.CHPOI03_DOCUMENT_NUMBER
             AND c.CHPOI03_AMENDMENT_NUMBER = g.CHPOI03_AMENDMENT_NUMBER
             AND g.IGM_CLOSURE = 'N'
             AND d.CHPOI09_DOCUMENT_NUMBER = h.CHPOI09_DOCUMENT_NUMBER
             AND d.CHPOI09_AMENDMENT_NUMBER = h.CHPOI09_AMENDMENT_NUMBER
             AND h.BE_CLOSURE = 'N'
             AND e.OOC_CLOSURE = 'N'
             AND f.ADO_CLOSURE = 'N'
             AND a.STATUS_FLAG = 'S'
             AND e.STATUS_FLAG = 'S'
             AND f.STATUS_FLAG = 'S'
             AND g.STATUS_FLAG = 'S'
             AND h.STATUS_FLAG = 'S') order by IA_EA_NO desc
/



