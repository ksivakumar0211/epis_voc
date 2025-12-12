CREATE OR REPLACE FORCE VIEW EPISVOC.PO_CARGO_RELEASE_VW155
(RELEASE_ID, RELEASE_DATE, STORE_ORDER_ID, PURPOSE, IA_EA_NO, 
 IA_EA_DATE, ITEM_NO, IGM_NO, IGM_DATE, LINE_NO, 
 SUB_LINE_NO, SB_NO, SB_DATE, CARGO, QUANTITY, 
 UOM_DESC)
AS 
SELECT   RELEASE_ID,
            TO_CHAR (RELEASE_DATE, 'dd-mm-rrrr') RELEASE_DATE,
            STORE_ORDER_ID,
            DECODE (I_E_T_FLAG,
                    'I',
                    'Import',
                    'E',
                    'Export',
                    'T',
                    'Transshipment')
               purpose,
            IA_EA_NO,
            TO_CHAR (IA_EA_DATE, 'dd-mm-rrrr') IA_EA_DATE,
            ITEM_NO,
            IGM_NO,
            TO_CHAR (IGM_DATE, 'dd-mm-rrrr') IGM_DATE,
            LINE_NO,
            SUB_LINE_NO,
            SB_NO,
            TO_CHAR (SB_DATE, 'dd-mm-rrrr') sb_date,
            (SELECT   a.cargo_cd_desc
               FROM   vs_m_cargomst a
              WHERE   a.cargo_cd = b.CARGO_CD)
               cargo,
            QUANTITY,
            (SELECT   uom_desc
               FROM   vs_m_UOM
              WHERE   uom_cd = uom)
               uom_desc
     FROM   PO_T_CARGO_RELEASE_TR b
    WHERE   RELEASE_CLOSER = 'N' order by created_on desc,RELEASE_ID desc
/



