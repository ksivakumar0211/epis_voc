CREATE OR REPLACE PACKAGE BODY EPISVOC.chlp_off_batch_list_gen
IS
   PROCEDURE off_bat_list_get (p_designation_id VARCHAR2)
   IS
      l_sql1   LONG;
      l_sql2   LONG;
   BEGIN
      DELETE FROM   chlp_off_batch_list_st;

      FOR j IN 1 .. 3
      LOOP
         l_sql1 := 'INSERT INTO CHLP_OFF_BATCH_LIST_ST(';
         l_sql2 := 'VALUES(';

         FOR i
         IN (  SELECT   shift,
                        week,
                        roll_list_gen_fn (
                           wm_concat (roll_no || '(' || serial_priority || ')')
                        )
                           roll_list
                 FROM   chlp_off_batch_list
                WHERE   designation_id = p_designation_id AND shift = j
             GROUP BY   shift, week)
         LOOP
            l_sql1 := l_sql1 || i.week || ',';
            l_sql2 := l_sql2 || '''' || i.roll_list || '''' || ',';
         END LOOP;

         l_sql1 := l_sql1 || 'DESIGNATION_ID,SHIFT_ID)';
         l_sql2 :=
            l_sql2 || '''' || p_designation_id || '''' || ',' || j || ')';

         EXECUTE IMMEDIATE l_sql1 || ' ' || l_sql2;
      END LOOP;
   END;

   FUNCTION roll_list_gen_fn (p_qry_str VARCHAR2)
      RETURN VARCHAR2
   IS
      l_priv_roll    VARCHAR2 (40);
      l_cnt          NUMBER (3) := 0;
      l_roll_range   VARCHAR2 (50);
   BEGIN
      FOR i IN (  SELECT   *
                    FROM   table (chlp_brake_comma_sep_value_fn (p_qry_str))
                ORDER BY   TO_NUMBER (sl_no))
      LOOP
         IF l_cnt = 0
         THEN
            l_roll_range := i.VALUE || '-*';
            l_priv_roll := i.VALUE;
         ELSE
            IF l_priv_roll + 1 <> i.VALUE
            THEN
               l_roll_range := l_roll_range || ',' || i.VALUE || '-*';
            ELSE
               l_roll_range :=
                  REGEXP_REPLACE (l_roll_range, '(\d{3}|\d{4}|\*)$', i.VALUE);
            END IF;

            l_priv_roll := i.VALUE;
         END IF;

         l_cnt := l_cnt + 1;
      END LOOP;

      RETURN REPLACE (l_roll_range, '-*', '');
   END;

   FUNCTION chlp_brake_comma_sep_value_fn (p_qry_str VARCHAR2)
      RETURN chlp_return_holder_tab
   AS
      l_chlp_return_holder_tab chlp_return_holder_tab
            := chlp_return_holder_tab () ;
      l_qry_str   VARCHAR2 (500);
   BEGIN
      l_qry_str := p_qry_str;

      WHILE (INSTR (l_qry_str, ',', 1) > 0)
      LOOP
         l_chlp_return_holder_tab.EXTEND ();
         l_chlp_return_holder_tab (l_chlp_return_holder_tab.LAST) :=
            chlp_return_holder (
               SUBSTR (
                  l_qry_str,
                  INSTR (l_qry_str, '(', 1) + 1,
                  (INSTR (l_qry_str, ')', 1))
                  - (INSTR (l_qry_str, '(', 1) + 1)
               ),
               SUBSTR (l_qry_str, 1, INSTR (l_qry_str, '(', 1) - 1)
            );
         l_qry_str := SUBSTR (l_qry_str, INSTR (l_qry_str, ',', 1) + 1);
      END LOOP;

      l_chlp_return_holder_tab.EXTEND ();
      l_chlp_return_holder_tab (l_chlp_return_holder_tab.LAST) :=
         chlp_return_holder (
            SUBSTR (
               l_qry_str,
               INSTR (l_qry_str, '(', 1) + 1,
               (INSTR (l_qry_str, ')', 1)) - (INSTR (l_qry_str, '(', 1) + 1)
            ),
            SUBSTR (l_qry_str, 1, INSTR (l_qry_str, '(', 1) - 1)
         );
      RETURN l_chlp_return_holder_tab;
   END;

   PROCEDURE off_bat_list_set (p_designation_id VARCHAR2)
   IS
      l_sql1             LONG;
      l_sql2             LONG;
      l_designation_id   chlp_off_batch_list.designation_id%TYPE;
      l_shift_id         chlp_off_batch_list.shift%TYPE;
      l_roll_list        chlp_off_batch_list_st.saturday%TYPE;
      l_st_roll_list     VARCHAR2 (50);
      l_cnt              NUMBER := 1;
      l_first            NUMBER;
      l_last             NUMBER;
      l_cursor           sys_refcursor;
      l_sql              LONG;
      l_ref_roll         VARCHAR2 (10) := NULL;
   BEGIN
      DELETE FROM   chlp_off_batch_list
            WHERE   designation_id = p_designation_id;

      FOR i IN (SELECT   DISTINCT week FROM chlp_off_batch_list)
      LOOP
         OPEN l_cursor FOR
               'SELECT DESIGNATION_ID,SHIFT_ID,'
            || i.week
            || ' FROM CHLP_OFF_BATCH_LIST_ST WHERE DESIGNATION_ID ='
            || ''''
            || p_designation_id
            || '''';


         LOOP
            FETCH l_cursor INTO   l_designation_id, l_shift_id, l_roll_list;

            EXIT WHEN l_cursor%NOTFOUND;

            l_roll_list := l_roll_list || ',';

            WHILE INSTR (l_roll_list, ',') > 0
            LOOP
               l_st_roll_list :=
                  SUBSTR (l_roll_list, 1, INSTR (l_roll_list, ',') - 1);

               IF INSTR (l_st_roll_list, '(') > 0
               THEN
                  l_ref_roll :=
                     REGEXP_SUBSTR (l_st_roll_list,
                                    '[0-9]+',
                                    INSTR (l_st_roll_list, '('));

                  l_st_roll_list :=
                     SUBSTR (l_st_roll_list, 1, INSTR (l_roll_list, '(') - 1);
               END IF;

               IF INSTR (l_st_roll_list, '-') > 0
               THEN
                  l_first :=
                     SUBSTR (l_st_roll_list,
                             1,
                             INSTR (l_st_roll_list, '-') - 1);
                  l_last :=
                     SUBSTR (l_st_roll_list, INSTR (l_st_roll_list, '-') + 1);

                  FOR j IN l_first .. l_last
                  LOOP
                     INSERT INTO chlp_off_batch_list (week,
                                                      roll_no,
                                                      serial_priority,
                                                      shift,
                                                      designation_id,
                                                      ref_roll_no)
                       VALUES   (i.week,
                                 j,
                                 TO_NUMBER (l_shift_id || l_cnt),
                                 l_shift_id,
                                 l_designation_id,
                                 l_ref_roll);

                     l_cnt := l_cnt + 1;
                  END LOOP;
               ELSE
                  INSERT INTO chlp_off_batch_list (week,
                                                   roll_no,
                                                   serial_priority,
                                                   shift,
                                                   designation_id,
                                                   ref_roll_no)
                    VALUES   (i.week,
                              l_st_roll_list,
                              TO_NUMBER (l_shift_id || l_cnt),
                              l_shift_id,
                              l_designation_id,
                              l_ref_roll);

                  l_cnt := l_cnt + 1;
               END IF;

               l_ref_roll := NULL;
               l_roll_list :=
                  SUBSTR (l_roll_list, INSTR (l_roll_list, ',') + 1);
            END LOOP;

            l_cnt := 1;
         END LOOP;
      END LOOP;
   END;
END chlp_off_batch_list_gen; 
/

