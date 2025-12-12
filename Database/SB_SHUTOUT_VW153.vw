CREATE OR REPLACE FORCE VIEW EPISVOC.SB_SHUTOUT_VW153
(IA_EA_NO, APPLICATION_DATE, SB_NO, SB_DATE)
AS 
SELECT   b.IA_EA_NO,
            b.APPLICATION_DATE,
            b.IGM_SB_NO sb_no,
            b.igm_sb_date sb_date
     FROM   PO_TH_CHPOE05_SB_PCS a, PO_TH_IA_EA b, PO_TD_IA_EA_CONV_CARGO c
    WHERE   a.SB_NO IN
                  (SELECT   a.SB_NO
                     FROM   PO_TH_CHPOE09_SHUT_OUT_PCS d
                    WHERE       a.SB_NO = d.SB_NO
                            AND a.SB_DATE = d.SB_DATE
                            AND d.CHPOE09_CLOSURE = 'N'
                            AND d.STATUS_FLAG = 'S')
            AND b.IA_EA_NO = c.IA_EA_NO
            AND b.IA_EA_AMEND_SRL_NO = c.IA_EA_AMEND_SRL_NO
            AND a.SB_NO = c.sb_no
            AND a.sb_date = c.sb_date
            AND b.IA_EA_CLOSURE = 'N'
            AND a.SB_CLOSURE = 'N'
            AND a.STATUS_FLAG = 'S'
            AND b.STATUS_FLAG = 'S' order by SB_NO desc
/



