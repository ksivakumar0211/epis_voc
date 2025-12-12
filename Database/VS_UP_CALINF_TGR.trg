CREATE OR REPLACE TRIGGER EPISVOC.vs_up_calinf_tgr
   AFTER INSERT
   ON EPISVOC.VS_T_VESSEL_NUMBER    FOR EACH ROW
DECLARE
BEGIN
   UPDATE   po_th_calinf_pcs
      SET   vessel_no = :new.vessel_no
    WHERE   calinf_document_number =
               (SELECT   DISTINCT calinf_document_number
                  FROM   po_t_calinv_pcs
                 WHERE   calinv_vcn = :new.calinv_vcn);
END vs_up_calinf_tgr;
/




