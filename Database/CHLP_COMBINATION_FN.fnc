CREATE OR REPLACE FUNCTION           "CHLP_COMBINATION_FN" (p_qry_str VARCHAR2, p_sep CHAR)
   RETURN chlp_return_holder_tab PIPELINED
AS
   TYPE l_holder IS TABLE OF VARCHAR2 (10);

   l_holder_tab   l_holder;
   l_qry_str      VARCHAR2 (200);
   l_last_str     VARCHAR2 (100) := NULL;
BEGIN
   l_qry_str := p_qry_str;
   l_holder_tab := l_holder ();

   WHILE (INSTR (l_qry_str, ',', 1) > 0)
   LOOP
      l_holder_tab.EXTEND ();
      l_holder_tab (l_holder_tab.LAST) :=
                          SUBSTR (l_qry_str, 1, INSTR (l_qry_str, ',', 1) - 1);
      l_qry_str := SUBSTR (l_qry_str, INSTR (l_qry_str, ',', 1) + 1);
   END LOOP;

   l_holder_tab.EXTEND ();
   l_holder_tab (l_holder_tab.LAST) := l_qry_str;

   FOR i IN l_holder_tab.FIRST .. l_holder_tab.LAST
   LOOP
      --DBMS_OUTPUT.put_line (l_holder_tab (i));
      PIPE ROW (chlp_return_holder (1, l_holder_tab (i)));

      FOR j IN (i + 1) .. l_holder_tab.LAST
      LOOP
         --DBMS_OUTPUT.put_line (l_holder_tab (i) || p_sep || l_holder_tab (j));
         PIPE ROW (chlp_return_holder (2,
                                          l_holder_tab (i)
                                       || p_sep
                                       || l_holder_tab (j)
                                      ));
      END LOOP;

      l_last_str := l_last_str || p_sep || l_holder_tab (i);
   END LOOP;

   PIPE ROW (chlp_return_holder (3, SUBSTR (l_last_str, 2)));
   --DBMS_OUTPUT.put_line (l_last_str);
   RETURN;
END;
/

