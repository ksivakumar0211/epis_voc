CREATE OR REPLACE FUNCTION "RO_RAIL_ASSESSMENT_CHG_SHOW_FN" (
   p_private_flag         VARCHAR2,
   p_loco_flag            VARCHAR2,
   p_cargo_cont_flag      VARCHAR2,
   p_cargo_cd             VARCHAR2,
   p_cargo_qty            VARCHAR2 DEFAULT NULL,
   p_no_loaded_20         NUMBER DEFAULT NULL,
   p_no_loaded_above_20   NUMBER DEFAULT NULL,
   p_no_empty_20          NUMBER DEFAULT NULL,
   p_no_empty_above_20    NUMBER DEFAULT NULL,
   p_agent_cd             VARCHAR2
)
   RETURN VARCHAR2
IS
   l_return_msg                   VARCHAR2 (1000)                  := NULL;
   l_val                          NUMBER                           := 0;
   l_no_loaded_20_val             NUMBER                           := 0;
   l_no_loaded_above_20_val       NUMBER                           := 0;
   l_no_empty_20_val              NUMBER                           := 0;
   l_no_empty_above_20_val        NUMBER                           := 0;
   l_rate_value                   NUMBER                           := 0;
   l_loaded_20_rate_value         NUMBER                           := 0;
   l_empty_20_rate_value          NUMBER                           := 0;
   l_loaded_above_20_rate_value   NUMBER                           := 0;
   l_empty_above_20_rate_value    NUMBER                           := 0;
   l_pval                         tc_gn_m_systemparams.pval%TYPE;
   l_loco_without_loco            VARCHAR2 (500);
   l_empty_20                     VARCHAR2 (500);
   l_total_msg                    VARCHAR2 (1000);
BEGIN
   BEGIN
      SELECT pval
        INTO l_pval
        FROM tc_gn_m_systemparams
       WHERE pkey = 'ro.ass.agentCd';
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         raise_application_error
                     (-20001,
                      'Agent Code is not present in the System Parameters...'
                     );
   END;

   IF l_pval = p_agent_cd
   THEN
      BEGIN
         SELECT DISTINCT rate_amt / NVL (cargo_unit, 1)
           INTO l_rate_value
           FROM ro_m_siding_charge e
          WHERE e.private_flag = p_private_flag
            AND e.agent_cd IS NOT NULL
            AND e.del_flag = 'N'
            AND e.eff_to_dt IS NULL;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
         WHEN TOO_MANY_ROWS
         THEN
            raise_application_error
               (-20001,
                'Rate is present in the Rate Master, but in duplicate manner...'
               );
      END;

      l_val := p_cargo_qty * l_rate_value;
      l_return_msg :=
           'For ' || ' SPIC special Rate ' || l_rate_value || 'Per Metric Ton';
   ELSE
      IF p_private_flag = 'Y'
      THEN
         BEGIN
            SELECT DISTINCT rate_amt / NVL (cargo_unit, 1)
              INTO l_rate_value
              FROM ro_m_siding_charge e
             WHERE e.private_flag = p_private_flag
               AND e.agent_cd IS NULL
               AND e.del_flag = 'N'
               AND e.eff_to_dt IS NULL;
         EXCEPTION
            WHEN NO_DATA_FOUND
            THEN
               raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
            WHEN TOO_MANY_ROWS
            THEN
               raise_application_error
                  (-20001,
                   'Rate is present in the Rate Master, but in duplicate manner...'
                  );
         END;

         l_val := p_cargo_qty * l_rate_value;
         l_return_msg :=
               'For '
            || ' Private Parties The Rate is Rs. '
            || l_rate_value
            || ' Per Metric Ton';
      ELSIF p_private_flag = 'N'
      THEN
         IF p_cargo_cont_flag = 'C'
         THEN
            BEGIN
               SELECT rate_amt / NVL (cargo_unit, 1)
                 INTO l_rate_value
                 FROM ro_m_siding_charge e
                WHERE e.cargo_cont_flag = p_cargo_cont_flag
                  AND e.loco_flag = p_loco_flag
                  AND e.private_flag = p_private_flag
                  AND e.agent_cd IS NULL
                  AND e.del_flag = 'N'
                  AND e.eff_to_dt IS NULL;

               SELECT DECODE (p_loco_flag,
                              'Y', 'With Loco',
                              'N', 'Without Loco'
                             )
                 INTO l_loco_without_loco
                 FROM DUAL;
            EXCEPTION
               WHEN NO_DATA_FOUND
               THEN
                  raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
               WHEN TOO_MANY_ROWS
               THEN
                  raise_application_error
                     (-20001,
                      'Rate is present in the Rate Master, but in duplicate manner...'
                     );
            END;

            l_val := p_cargo_qty * l_rate_value;
            l_return_msg :=
                  'For '
               || ' Shipping Operation '
               || l_loco_without_loco
               || ' Rate is Rs. '
               || l_rate_value
               || ' Per Metric Ton ';
         ELSIF p_cargo_cont_flag = 'T'
         THEN
            IF p_no_loaded_20 IS NOT NULL
            THEN
               BEGIN
                  SELECT rate_amt / NVL (cargo_unit, 1)
                    INTO l_loaded_20_rate_value
                    FROM ro_m_siding_charge e
                   WHERE e.cargo_cont_flag = p_cargo_cont_flag
                     AND e.loco_flag = p_loco_flag
                     AND e.private_flag = p_private_flag
                     AND e.load_empty_flag = 'L'
                     AND e.cont_size_flag = 'T'
                     AND e.del_flag = 'N'
                     AND e.eff_to_dt IS NULL;
               EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
                  WHEN TOO_MANY_ROWS
                  THEN
                     raise_application_error
                        (-20001,
                         'Rate is present in the Rate Master, but in duplicate manner...'
                        );
               END;
            ELSE
               l_loaded_20_rate_value := 0;
            END IF;

            IF p_no_loaded_above_20 IS NOT NULL
            THEN
               BEGIN
                  SELECT rate_amt / NVL (cargo_unit, 1)
                    INTO l_loaded_above_20_rate_value
                    FROM ro_m_siding_charge e
                   WHERE e.cargo_cont_flag = p_cargo_cont_flag
                     AND e.loco_flag = p_loco_flag
                     AND e.private_flag = p_private_flag
                     AND e.load_empty_flag = 'L'
                     AND e.cont_size_flag = 'F'
                     AND e.del_flag = 'N'
                     AND e.eff_to_dt IS NULL;
               EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
                  WHEN TOO_MANY_ROWS
                  THEN
                     raise_application_error
                        (-20001,
                         'Rate is present in the Rate Master, but in duplicate manner...'
                        );
               END;
            ELSE
               l_loaded_above_20_rate_value := 0;
            END IF;

            IF p_no_empty_20 IS NOT NULL
            THEN
               BEGIN
                  SELECT rate_amt / NVL (cargo_unit, 1)
                    INTO l_empty_20_rate_value
                    FROM ro_m_siding_charge e
                   WHERE e.cargo_cont_flag = p_cargo_cont_flag
                     AND e.loco_flag = p_loco_flag
                     AND e.private_flag = p_private_flag
                     AND e.load_empty_flag = 'E'
                     AND e.cont_size_flag = 'T'
                     AND e.del_flag = 'N'
                     AND e.eff_to_dt IS NULL;
               EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
                  WHEN TOO_MANY_ROWS
                  THEN
                     raise_application_error
                        (-20001,
                         'Rate is present in the Rate Master, but in duplicate manner...'
                        );
               END;
            ELSE
               l_empty_20_rate_value := 0;
            END IF;

            IF p_no_empty_above_20 IS NOT NULL
            THEN
               BEGIN
                  SELECT rate_amt / NVL (cargo_unit, 1)
                    INTO l_empty_above_20_rate_value
                    FROM ro_m_siding_charge e
                   WHERE e.cargo_cont_flag = p_cargo_cont_flag
                     AND e.loco_flag = p_loco_flag
                     AND e.private_flag = p_private_flag
                     AND e.load_empty_flag = 'E'
                     AND e.cont_size_flag = 'F'
                     AND e.del_flag = 'N'
                     AND e.eff_to_dt IS NULL;
               EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
                  WHEN TOO_MANY_ROWS
                  THEN
                     raise_application_error
                        (-20001,
                         'Rate is present in the Rate Master, but in duplicate manner...'
                        );
               END;
            ELSE
               l_empty_above_20_rate_value := 0;
            END IF;

            l_val :=
                 NVL (p_no_loaded_20, 0) * l_loaded_20_rate_value
               + NVL (p_no_loaded_above_20, 0) * l_loaded_above_20_rate_value
               + NVL (p_no_empty_20, 0) * l_empty_20_rate_value
               + NVL (p_no_empty_above_20, 0) * l_empty_above_20_rate_value;

            IF CASE
                  WHEN p_no_loaded_20 = ''
                     THEN NULL
                  ELSE p_no_loaded_20
               END IS NOT NULL
            THEN
               l_return_msg :=
                     'For '
                  || ' Loaded 20 feet Container Rate is Rs. '
                  || l_loaded_20_rate_value
                  || ' Per Container \n ';
            END IF;

            IF CASE
                  WHEN p_no_loaded_above_20 = ''
                     THEN NULL
                  ELSE p_no_loaded_above_20
               END IS NOT NULL
            THEN
               l_return_msg :=
                     l_return_msg
                  || ' For Loaded above 20 feet Container Rate is Rs. '
                  || l_loaded_above_20_rate_value
                  || ' Per Container.. \n';
            END IF;

            IF CASE
                  WHEN p_no_empty_20 = ''
                     THEN NULL
                  ELSE p_no_empty_20
               END IS NOT NULL
            THEN
               l_return_msg :=
                     l_return_msg
                  || 'For Empty 20 feet Container Rate is Rs. '
                  || l_empty_20_rate_value
                  || ' Per Container.. \n';
            END IF;

            IF CASE
                  WHEN p_no_empty_above_20 = ''
                     THEN NULL
                  ELSE p_no_empty_above_20
               END IS NOT NULL
            THEN
               l_return_msg :=
                     l_return_msg
                  || 'For Empty above 20 feet Container Rate is Rs.'
                  || l_empty_above_20_rate_value
                  || ' Per Container \n';
            END IF;
         END IF;
      END IF;
   END IF;
   RETURN (l_return_msg);
END; 
/

