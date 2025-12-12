CREATE OR REPLACE FUNCTION EPISVOC.RO_PAY_CLEA_FILE_FN(
--p_bill_no varchar2,
p_cfs_no  varchar2
)
return varchar2 IS
l_str varchar2 (40);
BEGIN

  begin
    SELECT 
    distinct CASE 
        WHEN UPPER(REF_ASSESS_INST_NO) LIKE '%DBN' THEN
             SUBSTR(REF_ASSESS_INST_NO,1,(INSTR(REF_ASSESS_INST_NO,'.') - 1))
        WHEN UPPER(REF_ASSESS_INST_NO) LIKE '%CRN' THEN
             SUBSTR(REF_ASSESS_INST_NO,1,(INSTR(REF_ASSESS_INST_NO,'.') - 1))
        ELSE
             REF_ASSESS_INST_NO
        END REF_ASSESS_INST_NO into l_str
    FROM gn_th_invoice 
    WHERE REF_CFS_NO = p_cfs_no;
    
    /*IN (
    select REF_CFS_NO FROM GN_ALL_ASS_ENDR WHERE REF_ENDR_NO 
    IN (SELECT REF_ENDORSEMENT_NO FROM gn_th_invoice WHERE BILL_NO=P_BILL_NO))
    AND (ref_cfs_no like '%RLY' OR ref_cfs_no like '%EQH')
    and ref_cfs_no*/ 
  exception
   when no_data_found then
    l_str := null;
   end;

return (l_str);
END RO_PAY_CLEA_FILE_FN; 
/

