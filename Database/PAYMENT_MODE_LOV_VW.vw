CREATE OR REPLACE FORCE VIEW EPISVOC.PAYMENT_MODE_LOV_VW
(SHORT_NAME, DESCRIPT)
AS 
SELECT   short_name, descript
     FROM   po_m_tabdet_pcs
    WHERE   tabtype = 'PM' order by descript
/



