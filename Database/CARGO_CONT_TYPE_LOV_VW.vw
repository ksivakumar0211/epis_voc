CREATE OR REPLACE FORCE VIEW EPISVOC.CARGO_CONT_TYPE_LOV_VW
(SHORT_NAME, DESCRIPT)
AS 
SELECT   short_name, descript
     FROM   po_m_tabdet_pcs
    WHERE   tabtype = 'COG' order by descript
/



