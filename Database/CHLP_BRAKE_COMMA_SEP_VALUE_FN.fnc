CREATE OR REPLACE FUNCTION           "CHLP_BRAKE_COMMA_SEP_VALUE_FN" (p_qry_str VARCHAR2)
   RETURN chlp_return_holder_tab
AS
   l_chlp_return_holder_tab   chlp_return_holder_tab
                                                 := chlp_return_holder_tab
                                                                          ();
   l_qry_str                  VARCHAR2 (4000);
BEGIN

 select VALUE into l_qry_str
      from system_parameters where DESCRIPTION = p_qry_str;
   
   WHILE (INSTR (l_qry_str, ',', 1) > 0)
   LOOP
      l_chlp_return_holder_tab.EXTEND ();
      l_chlp_return_holder_tab (l_chlp_return_holder_tab.LAST) :=
         chlp_return_holder (SUBSTR (l_qry_str,
                                     INSTR (l_qry_str, '(', 1) + 1,
                                       (INSTR (l_qry_str, ')', 1)
                                       )
                                     - (INSTR (l_qry_str, '(', 1) + 1)
                                    ),
                             SUBSTR (l_qry_str,
                                     1,
                                     INSTR (l_qry_str, '(', 1) - 1
                                    )
                            );
      l_qry_str := SUBSTR (l_qry_str, INSTR (l_qry_str, ',', 1) + 1);
   END LOOP;

   l_chlp_return_holder_tab.EXTEND ();
   l_chlp_return_holder_tab (l_chlp_return_holder_tab.LAST) :=
      chlp_return_holder (SUBSTR (l_qry_str,
                                  INSTR (l_qry_str, '(', 1) + 1,
                                    (INSTR (l_qry_str, ')', 1)
                                    )
                                  - (INSTR (l_qry_str, '(', 1) + 1)
                                 ),
                          SUBSTR (l_qry_str, 1, INSTR (l_qry_str, '(', 1) - 1)
                         );
   RETURN l_chlp_return_holder_tab;
END; 
/

