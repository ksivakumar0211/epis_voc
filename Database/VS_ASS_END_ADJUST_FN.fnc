CREATE OR REPLACE function EPISVOC.VS_ASS_END_ADJUST_FN(P_VESSEL_NO VARCHAR2,P_END_SERVICE_TYPE VARCHAR2,P_CHARGE_TYPE VARCHAR2)
RETURN NUMBER IS
L_ADJ_ADDL_ASS_AMT     NUMBER;
BEGIN
  BEGIN
    SELECT ADJ_ADDL_ASS_AMT INTO L_ADJ_ADDL_ASS_AMT
    FROM
    (
    select nvl(x.charge_type,y.charge_type) CHARGE_TYPE ,nvl(y.REF_ACTUAL_AMT,0) - nvl(x.REF_ASSESS_AMT,0) ADJ_ADDL_ASS_AMT
    from 
    (select b.charge_type, sum(nvl(REF_ASSESS_AMT,0)) REF_ASSESS_AMT
    from GN_TH_INVOICE a, VS_M_SERVICE_GL_MAP b 
    where a.vessel_no = p_vessel_no
    and a.gl_code = b.gl_code
    and SUBSTR(a.ref_cfs_no,-3) = DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC')
    and a.ref_cfs_no not in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST)
    group by b.charge_type
    ) x,
    (select b.charge_type,
    sum(nvl(REF_ACTUAL_AMT,0))  REF_ACTUAL_AMT
    from gn_th_invoice a, VS_M_SERVICE_GL_MAP b 
    where vessel_no = p_vessel_no
    and a.gl_code = b.gl_code
    and SUBSTR(ref_endorsement_no,-3) = p_end_service_type
    group by b.charge_type) y
    where x.charge_type = y.charge_type(+)
    union
    select  nvl(x.charge_type,y.charge_type),nvl(y.REF_ACTUAL_AMT,0) - nvl(x.REF_ASSESS_AMT,0) ADJ_ADDL_ASS_AMT
    from
    (select b.charge_type, sum(nvl(REF_ASSESS_AMT,0)) REF_ASSESS_AMT, sum(nvl(REF_ASSESS_ST,0)) REF_ASSESS_ST,
    sum(nvl(REF_ASSESS_EDU_CESS,0)) REF_ASSESS_EDU_CESS, sum(nvl(REF_ASSESS_H_EDU_CESS,0)) REF_ASSESS_H_EDU_CESS,      
    sum(nvl(REF_ASSESS_TDS,0)) REF_ASSESS_TDS, sum(nvl(REF_ASSESS_TOT_AMT,0)) REF_ASSESS_TOT_AMT
    from gn_th_invoice a, VS_M_SERVICE_GL_MAP b 
    where a.vessel_no = p_vessel_no
    and a.gl_code = b.gl_code
    and SUBSTR(a.ref_cfs_no,-3) = DECODE(p_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC')
    and a.ref_cfs_no not in (select CFS_NO from GN_END_ADDITIONAL_CFS_HIST)
    group by b.charge_type
    ) x,
    (select b.charge_type,
    sum(nvl(REF_ACTUAL_AMT,0))  REF_ACTUAL_AMT, sum(nvl(REF_ACTUAL_ST,0))  REF_ACTUAL_ST,  
    sum(nvl(REF_ACTUAL_EDU_CESS,0))  REF_ACTUAL_EDU_CESS,sum(nvl(REF_ACTUAL_H_EDU_CESS,0)) REF_ACTUAL_H_EDU_CESS,  
    sum(nvl(REF_ACTUAL_TDS,0))  REF_ACTUAL_TDS,  sum(nvl(REF_ACTUAL_TOT_AMT,0)) REF_ACTUAL_TOT_AMT
    from gn_th_invoice a, VS_M_SERVICE_GL_MAP b 
    where vessel_no = p_vessel_no
    and a.gl_code = b.gl_code
    and SUBSTR(ref_endorsement_no,-3) = p_end_service_type
    group by b.charge_type) y
    where x.charge_type(+) = y.charge_type
    )
    WHERE CHARGE_TYPE = P_CHARGE_TYPE;
  EXCEPTION
    WHEN NO_DATA_FOUND THEN
    L_ADJ_ADDL_ASS_AMT := 0;
 END ;
    
    RETURN(L_ADJ_ADDL_ASS_AMT);
END; 
/

