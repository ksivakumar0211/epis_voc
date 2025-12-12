CREATE OR REPLACE PROCEDURE EPISVOC.GN_END_INV_DELETE_PROC (
p_endr_no   GN_TH_INVOICE.REF_ENDORSEMENT_NO%TYPE
) IS
l_count                                                  NUMBER;
BEGIN

  if substr(p_endr_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') then 
          SELECT COUNT(*) INTO l_count 
          FROM GN_TH_BILL
          WHERE END_NO  = p_endr_no;
  
          if l_count > 0 THEN
            RAISE_APPLICATION_ERROR(-20001,'Bill already generated...Can not delete record');
  
          else
  
            delete from VS_TD_BILL_ENDR where BILL_ENDR_NO = p_endr_no;
            delete from VS_TH_BILL_ENDR where BILL_ENDR_NO = p_endr_no;
            delete from GN_TH_INVOICE where REF_ENDORSEMENT_NO = p_endr_no;
          end if;
  else
     null;
     
  end if;
  COMMIT;
END GN_END_INV_DELETE_PROC; 
/

