CREATE OR REPLACE FORCE VIEW EPISVOC.SB_NON_SHUTOUT_VW148
(SB_NO, SB_DATE)
AS 
(SELECT   a.SB_NO, a.SB_DATE
      FROM   PO_TH_CHPOE05_SB_PCS a
     WHERE   a.SB_NO NOT IN
                   (SELECT   a.SB_NO
                      FROM   PO_TH_CHPOE09_SHUT_OUT_PCS c
                     WHERE   a.SB_NO = c.SB_NO AND a.SB_DATE = c.SB_DATE)
             AND a.SB_NO IN
                      (SELECT   d.SB_NO
                         FROM   PO_T_CHPOE07_LEO_PCS d
                        WHERE   a.SB_NO = d.SB_NO AND a.SB_DATE = d.SB_DATE)) order by sb_no desc
/



