CREATE OR REPLACE function EPISVOC.VS_ENDR_PROC_GL_CODE_FN (p_vessel_no varchar2,P_ASS_SERVICE_TYPE VARCHAR2,P_FOREIGN_COASTAL VARCHAR2,P_DL_CRANE VARCHAR2)
RETURN VARCHAR2 
IS
l_pol_vessel        TC_GN_M_SYSTEMPARAMS.PVAL%TYPE;  
l_dredging_gl       varchar2 (10);
l_crane_gl          varchar2 (10); 
L_GL_CODE           varchar2 (10);   
l_vessel_type       VS_VSINFO_ENDR_VW.VESSEL_TYPE%TYPE;

BEGIN
 
  IF P_DL_CRANE = 'D' THEN
  
   SELECT VESSEL_TYPE INTO l_vessel_type FROM VS_VSINFO_ENDR_VW WHERE vessel_no = p_vessel_no;

     BEGIN
         SELECT pval INTO l_pol_vessel
         FROM TC_GN_M_SYSTEMPARAMS
         WHERE pkey = 'vs.serviceType.portDues.ot';
         EXCEPTION
         WHEN NO_DATA_FOUND THEN
            l_pol_vessel := NULL;
     END;

    IF p_ass_service_type = 'BHC' THEN
     IF INSTR(l_pol_vessel,l_vessel_type||',') > 0 THEN
     IF P_FOREIGN_COASTAL = 'F' THEN
     l_dredging_gl := 'R447';
     ELSIF P_FOREIGN_COASTAL = 'C' THEN
     l_dredging_gl := 'R448';
     END IF;
     ELSE
     IF P_FOREIGN_COASTAL = 'F' THEN
     l_dredging_gl := 'R443';
     ELSIF P_FOREIGN_COASTAL = 'C' THEN
     l_dredging_gl := 'R444';
     END IF;
     END IF;
     ELSIF p_ass_service_type = 'PLT' THEN
     IF P_FOREIGN_COASTAL = 'F' THEN
     l_dredging_gl := 'R423';
     ELSIF P_FOREIGN_COASTAL = 'C' THEN
     l_dredging_gl := 'R424';
     END IF;
     ELSIF p_ass_service_type = 'PDS' THEN
     IF P_FOREIGN_COASTAL = 'F' THEN
     l_dredging_gl := 'R483';
     ELSIF P_FOREIGN_COASTAL = 'C' THEN
     l_dredging_gl := 'R484';
     END IF;
     END IF;
    L_GL_CODE := l_dredging_gl; 
     --- End for Dredging Levy GL code searching---

     --- Start for Crane GL code searching---
  ELSIF P_DL_CRANE = 'C' THEN

     IF P_FOREIGN_COASTAL = 'F' THEN
     l_crane_gl := 'R252';
     ELSIF P_FOREIGN_COASTAL = 'C' THEN
     l_crane_gl := 'R253';
     END IF;
     
     L_GL_CODE := l_crane_gl; 
     
  END IF;
   RETURN (L_GL_CODE);
end; 
/

