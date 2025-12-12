CREATE OR REPLACE FUNCTION EPISVOC.chlp_adv_levy_chk_fn (
   p_vcn                  VARCHAR2,
   p_stevedore_agent      VARCHAR2,
   p_cargo_cd             VARCHAR2,
   p_type_of_operation    VARCHAR2,
   p_op_area_code         VARCHAR2,
   p_sp_operation         VARCHAR2
)
   RETURN NUMBER
AS
   l_cnt   NUMBER;
BEGIN
   IF p_sp_operation = 'N'
   THEN
      BEGIN
         SELECT   COUNT ( * )
           INTO   l_cnt
           FROM   chlp_th_adv_levy_chg
          WHERE       vcn = p_vcn
                  AND stevedore_agent = p_stevedore_agent
                  AND cargo_cd = p_cargo_cd
                  AND type_of_operation = p_type_of_operation;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_cnt := 0;
      END;

      IF l_cnt > 0
      THEN
         RETURN 1;
      ELSE
         RETURN 0;
      END IF;
   ELSE
      BEGIN
         SELECT   COUNT ( * )
           INTO   l_cnt
           FROM   chlp_th_adv_levy_chg
          WHERE       vcn = p_vcn
                  AND stevedore_agent = p_stevedore_agent
                  AND cargo_cd = p_cargo_cd
                  AND type_of_operation = p_op_area_code;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_cnt := 0;
      END;

      IF l_cnt > 0
      THEN
         RETURN 1;
      ELSE
         RETURN 0;
      END IF;
   END IF;
END chlp_adv_levy_chk_fn; 
/

