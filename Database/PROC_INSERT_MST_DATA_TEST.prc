CREATE OR REPLACE PROCEDURE "PROC_INSERT_MST_DATA_TEST" 
is
l_sql_qry long;
l_col_name varchar2(500);
l_key_col VARCHAR2(50);
l_key_gen varchar2(50);
l_cnt number;
BEGIN
FOR I IN (SELECT TABLE_NAME FROM PO_XML_M_TABLE_LIST WHERE XML_MSG_NAME = 'BERMAN' ORDER BY TABLE_LEVEL )
LOOP
l_sql_qry := 'INSERT INTO '||I.TABLE_NAME||' SELECT ';
FOR J IN (SELECT COLUMN_NAME,COLUMN_ID FROM USER_TAB_COLS WHERE TABLE_NAME = I.TABLE_NAME ORDER BY COLUMN_ID)
LOOP
BEGIN
SELECT QUREY_STR into l_col_name FROM PO_XML_MD_TABLE_LIST WHERE TABLE_NAME = I.TABLE_NAME AND TAB_COLMN_NAME = J.COLUMN_NAME;
l_cnt :=1;
EXCEPTION
WHEN NO_DATA_FOUND THEN
l_cnt :=0;
END;
if l_cnt = 1 then
 if J.COLUMN_ID = 1 THEN
 l_sql_qry := l_sql_qry ||l_col_name;
 ELSE
 l_sql_qry := l_sql_qry ||','||l_col_name;
 END IF;
else
 if J.COLUMN_ID = 1 THEN
 l_sql_qry := l_sql_qry ||J.COLUMN_NAME;
 ELSE
 l_sql_qry := l_sql_qry ||','||J.COLUMN_NAME;
 END IF;
 end if;
END LOOP;
l_sql_qry := l_sql_qry||' FROM '||I.TABLE_NAME||'_LT WHERE '||xml_process_data.g_key_col||'='||''''||xml_process_data.g_key_gen||''''||' AND MESSAGE=''Error Less Records''';
dbms_output.put_line(l_sql_qry);
execute immediate (l_sql_qry);
--insert into x values(l_sql_qry);
END LOOP;
--COMMIT;
END EPISVOC.proc_insert_mst_data_test; 
/

