CREATE OR REPLACE PACKAGE BODY "XML_PROCESS_DATA"
AS
 /*******************************************************************************
 file name: XML_PROCESS_DATA.pks

 description: this file contains EPISVOC.XML_PROCESS_DATA related procedure and functions

 version log

 version date(mm/dd/yyyy) developer cr#/release description
 ------- ----------- -------- ----------- ---------------------------------
 1.0 25-jul-2012 Arnab Development Initial Creation
 2.0 24-Nov-2012 Subhabrata UT and SIT solutions
 3.0 28-Nov-2012 Subhabrata UAT phase
 *******************************************************************************/
 PROCEDURE po_error_trap (f_msg VARCHAR2)
 IS
 PRAGMA AUTONOMOUS_TRANSACTION;
 BEGIN
 INSERT INTO po_error_log
 VALUES (f_msg);

 COMMIT;
 EXCEPTION
 WHEN OTHERS
 THEN
 ROLLBACK;
 END;

 PROCEDURE find_xml_wise_tab_proc (xml_name VARCHAR2)
 IS
 --l_xml_name varchar2(100);
 l_sql LONG;
 l_key_gen VARCHAR2 (20);
 l_tab_name VARCHAR2 (30);
 l_col_str VARCHAR2 (4000);
 l_val_str VARCHAR2 (4000);
 BEGIN
 xml_process_data.g_xml_name := xml_name;

 SELECT table_name, functional_key
 INTO l_tab_name, l_col_str
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_name AND table_level = 1;

 l_sql := 'SELECT ' || l_col_str || ' FROM ' || l_tab_name || '_ST';

 EXECUTE IMMEDIATE l_sql INTO l_val_str;

 IF xml_process_data.dup_chk_fn (xml_name, l_val_str)
 THEN
 xml_process_data.key_gen_proc (xml_name,
 10,
 '0',
 l_key_gen);

 --xml_process_data.key_gen_proc(xml_name,l_key_gen);
 SELECT TO_CHAR (SYSDATE, 'DDMMRRRRMIHH24SS')
 INTO xml_process_data.g_trn_id
 FROM DUAL;

 FOR i
 IN (SELECT table_name
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_process_data.g_xml_name
 AND is_mandetory = 'Y')
 LOOP
 l_sql :=
 'begin xml_process_data.ERR_FIND_PROC('
 || ''''
 || i.table_name
 || ''''
 || '); end;';

 EXECUTE IMMEDIATE (l_sql);
 END LOOP;

 --xxxxx
 FOR i IN (SELECT table_name
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_process_data.g_xml_name)
 LOOP
 l_sql :=
 'begin xml_process_data.final_xml_process('
 || ''''
 || i.table_name
 || ''''
 || '); end;';

 EXECUTE IMMEDIATE (l_sql);
 END LOOP;

 xml_process_data.proc_insert_mst_data;
 xml_process_data.proc_delete_stage_table;
 COMMIT;
 ELSE
 xml_process_data.proc_delete_stage_table;
 COMMIT;
 END IF;
 END find_xml_wise_tab_proc;

 PROCEDURE find_xml_wise_tab_proc (xml_name VARCHAR2,
 f_key_val OUT VARCHAR2)
 IS
 --l_xml_name varchar2(100);
 l_sql LONG;
 l_key_gen VARCHAR2 (20);
 l_tab_name VARCHAR2 (30);
 l_col_str VARCHAR2 (4000);
 l_val_str VARCHAR2 (4000);
 BEGIN
 xml_process_data.g_xml_name := xml_name;

 SELECT table_name, functional_key
 INTO l_tab_name, l_col_str
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_name AND table_level = 1;

 l_sql := 'SELECT ' || l_col_str || ' FROM ' || l_tab_name || '_ST';

 EXECUTE IMMEDIATE l_sql INTO l_val_str;

 IF xml_process_data.dup_chk_fn (xml_name, l_val_str)
 THEN
 xml_process_data.key_gen_proc (xml_name,
 10,
 '0',
 l_key_gen);
 f_key_val := l_key_gen;

 --xml_process_data.key_gen_proc(xml_name,l_key_gen);
 SELECT TO_CHAR (SYSDATE, 'DDMMRRRRMIHH24SS')
 INTO xml_process_data.g_trn_id
 FROM DUAL;

 FOR i
 IN (SELECT table_name
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_process_data.g_xml_name
 AND is_mandetory = 'Y')
 LOOP
 l_sql :=
 'begin xml_process_data.ERR_FIND_PROC('
 || ''''
 || i.table_name
 || ''''
 || '); end;';

 EXECUTE IMMEDIATE (l_sql);
 END LOOP;

 --xxxxx
 FOR i IN (SELECT table_name
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_process_data.g_xml_name)
 LOOP
 l_sql :=
 'begin xml_process_data.final_xml_process('
 || ''''
 || i.table_name
 || ''''
 || '); end;';

 EXECUTE IMMEDIATE (l_sql);
 END LOOP;

 xml_process_data.proc_insert_mst_data;
 xml_process_data.proc_delete_stage_table;
 COMMIT;
 ELSE
 xml_process_data.proc_delete_stage_table;
 COMMIT;
 END IF;
 END find_xml_wise_tab_proc;

 PROCEDURE err_find_proc (final_tab_name VARCHAR2)
 IS
 qry_str VARCHAR2 (32000) := NULL;
 l_msg VARCHAR2 (4000) := NULL;
 l_table_name VARCHAR2 (100);
 l_mandatory_table_cnt NUMBER := 0;
 --l_trn_id varchar2(20);
 BEGIN
 l_table_name := final_tab_name;

 --SELECT TO_CHAR(SYSDATE,'DDMMRRRRMIHH24SS') into l_trn_id FROM DUAL;
 SELECT COUNT (table_name)
 INTO l_mandatory_table_cnt
 FROM po_xml_m_table_list
 WHERE table_name = l_table_name AND is_mandetory = 'Y';

 IF l_mandatory_table_cnt > 0
 THEN
 qry_str := 'INSERT' || CHR (10);

 FOR i
 IN (SELECT ROWNUM sl, column_name, nullable
 FROM user_tab_cols
 WHERE table_name = l_table_name
 AND nullable = 'N'
 AND column_name NOT IN ('CREATED_BY', 'CREATED_ON'))
 LOOP
 l_msg := l_msg || i.column_name || ',';
 qry_str :=
 qry_str
 || 'WHEN ('
 || i.column_name
 || ' IS NULL) THEN'
 || CHR (10)
 || 'INTO PO_M_ERROR_LOG VALUES('
 || ''''
 || l_table_name
 || '_ST'
 || ''''
 || ',RF_ID,'
 || ''''
 || i.column_name
 || ''''
 || ','
 || ''''
 || xml_process_data.g_trn_id
 || ''''
 || ')'
 || CHR (10);
 END LOOP;

 qry_str :=
 qry_str
 || 'ELSE'
 || CHR (10)
 || 'INTO PO_M_ERROR_LOG VALUES('
 || ''''
 || l_table_name
 || '_ST'
 || ''''
 || ',RF_ID,'
 || ''''''
 || ','
 || ''''
 || xml_process_data.g_trn_id
 || ''''
 || ')'
 || CHR (10);
 l_msg :=
 SUBSTR (l_msg, 1, INSTR (l_msg,
 ',',
 -1,
 1)
 - 1);
 qry_str :=
 qry_str
 || 'SELECT ROWID RF_ID,'
 || l_msg
 || ' FROM '
 || l_table_name
 || '_ST';

 po_error_trap (qry_str);

 EXECUTE IMMEDIATE (qry_str);
 --xxxxx
 --execute immediate 'INSERT INTO '||l_table_name||'_LT'||' select A.*,gen_error_str('||''''||l_table_name||'_ST'||''''||',ROWID) MESSAGE from '||l_table_name||'_ST A';
 --execute immediate 'INSERT INTO '||l_table_name||'_LT'||' select A.*,gen_error_str('||l_table_name||'_ST,ROWID) MESSAGE from '||l_table_name||'_ST A';
 END IF;
 END err_find_proc;

 PROCEDURE key_gen_proc (xml_name VARCHAR2,
 len NUMBER,
 pad CHAR,
 key_gen OUT VARCHAR2)
 IS
 PRAGMA AUTONOMOUS_TRANSACTION;
 l_key_prefix VARCHAR2 (5);
 l_max_val NUMBER;
 l_num VARCHAR2 (20);
 l_len NUMBER;
 BEGIN
 SELECT key_prefix, max_val + 1
 INTO l_key_prefix, l_max_val
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_name AND table_level = 1
 FOR UPDATE ;

 IF l_key_prefix IS NULL
 THEN
 SELECT LPAD (l_max_val, len, pad) INTO l_num FROM DUAL;
 ELSE
 l_len := len - LENGTH (l_key_prefix);

 SELECT LPAD (l_max_val, l_len, pad) INTO l_num FROM DUAL;
 END IF;

 g_key_gen := l_key_prefix || TRIM (l_num);

 UPDATE po_xml_m_table_list
 SET max_val = max_val + 1
 WHERE table_level = 1 AND xml_msg_name = xml_name;

 COMMIT;
 key_gen := g_key_gen;
 END key_gen_proc;

 FUNCTION dup_chk_fn (xml_name VARCHAR2, val_str VARCHAR2)
 RETURN BOOLEAN
 IS
 l_sql LONG;
 l_tab_name VARCHAR2 (30);
 l_col_str VARCHAR2 (4000);
 l_cnt NUMBER;
 PRAGMA AUTONOMOUS_TRANSACTION;
 BEGIN
 SELECT table_name, functional_key
 INTO l_tab_name, l_col_str
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_name AND table_level = 1;

 BEGIN
 l_sql :=
 'SELECT COUNT(*) FROM '
 || l_tab_name
 || ' WHERE ('
 || l_col_str
 || ') = '
 || '('
 || ''''
 || val_str
 || ''''
 || ')';

 EXECUTE IMMEDIATE l_sql INTO l_cnt;
 --insert into x values(l_sql);
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_cnt := 0;
 END;

 IF l_cnt > 0 
 THEN
 RETURN FALSE;
 ELSE
 RETURN TRUE;
 END IF;
 END dup_chk_fn;

 FUNCTION gen_error_str (t_name VARCHAR2, ref_id ROWID)
 RETURN VARCHAR2
 IS
 l_table VARCHAR2 (100);
 l_ref_rowid ROWID;

 TYPE obj_table IS RECORD (
 ref_rowid po_m_error_log.ref_rowid%TYPE,
 error po_m_error_log.error%TYPE
 );

 TYPE table_type IS TABLE OF obj_table;

 table_ref table_type;
 l_msg VARCHAR2 (4000) := NULL;
 l_sql VARCHAR2 (4000) := NULL;
 BEGIN
 l_table := t_name;
 l_ref_rowid := ref_id;

 EXECUTE IMMEDIATE 'select REF_ROWID,ERROR from PO_M_ERROR_LOG where REF_ROWID = :1 and TABLE_NAME = :2'
 BULK COLLECT INTO table_ref
 USING IN l_ref_rowid, IN l_table;

 --if table_ref.count > 0 then
 FOR i IN 1 .. table_ref.COUNT
 LOOP
 IF table_ref (i).error IS NOT NULL
 AND table_ref (i).error <> 'Records Missing In relative Tables'
 AND table_ref (i).error <> 'Error Less Records'
 THEN
 l_msg := l_msg || table_ref (i).error || ',';
 ELSIF table_ref (i).error = 'Records Missing In relative Tables'
 THEN
 l_msg := table_ref (i).error;
 ELSIF table_ref (i).error = 'Error Less Records'
 THEN
 l_msg := table_ref (i).error;
 END IF;
 END LOOP;

 IF l_msg IS NOT NULL
 AND l_msg <> 'Records Missing In relative Tables'
 AND l_msg <> 'Error Less Records'
 THEN
 l_msg :=
 SUBSTR (l_msg, 1, INSTR (l_msg,
 ',',
 -1,
 1)
 - 1)
 || ' is required';
 RETURN l_msg;
 ELSIF l_msg = 'Records Missing In relative Tables'
 THEN
 RETURN l_msg;
 ELSIF l_msg = 'Error Less Records'
 THEN
 RETURN l_msg;
 ELSE
 RETURN NULL;
 END IF;
 END gen_error_str;

 PROCEDURE proc_delete_stage_table
 IS
 --l_xml_name varchar2(100);
 l_sql VARCHAR2 (4000);
 BEGIN
 --xml_process_data.g_xml_name := xml_name;

 FOR i IN ( SELECT table_name
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_process_data.g_xml_name
 ORDER BY table_level DESC)
 LOOP
 l_sql := 'DELETE FROM ' || i.table_name || '_ST ';

 EXECUTE IMMEDIATE (l_sql);
 END LOOP;
 END proc_delete_stage_table;

 PROCEDURE proc_insert_mst_data
 IS
 l_sql_qry LONG;
 l_col_name VARCHAR2 (500);
 l_key_col VARCHAR2 (50);
 l_key_gen VARCHAR2 (50);
 l_cnt NUMBER;
 BEGIN
 FOR i IN ( SELECT TRIM (table_name) table_name
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_process_data.g_xml_name
 ORDER BY table_level)
 LOOP
 l_sql_qry := 'INSERT INTO ' || i.table_name || ' SELECT ';

 FOR j IN ( SELECT column_name, column_id
 FROM user_tab_cols
 WHERE TRIM (table_name) = i.table_name
 ORDER BY column_id)
 LOOP
 BEGIN
 SELECT qurey_str
 INTO l_col_name
 FROM po_xml_md_table_list
 WHERE TRIM (table_name) = i.table_name
 AND TRIM (tab_colmn_name) = j.column_name;

 l_cnt := 1;
 EXCEPTION
 WHEN NO_DATA_FOUND
 THEN
 l_cnt := 0;
 END;

 IF l_cnt = 1
 THEN
 IF j.column_id = 1
 THEN
 l_sql_qry := l_sql_qry || l_col_name;
 ELSE
 l_sql_qry := l_sql_qry || ',' || l_col_name;
 END IF;
 ELSE
 IF j.column_id = 1
 THEN
 l_sql_qry := l_sql_qry || j.column_name;
 ELSE
 l_sql_qry := l_sql_qry || ',' || j.column_name;
 END IF;
 END IF;
 END LOOP;

 --l_sql_qry := l_sql_qry||' FROM '||I.TABLE_NAME||'_LT WHERE '||xml_process_data.g_key_col||'='||''''||xml_process_data.g_key_gen||''''||' AND MESSAGE=''Error Less Records''';
 l_sql_qry :=
 l_sql_qry
 || ' FROM '
 || i.table_name
 || '_LT WHERE '
 || xml_process_data.g_key_col
 || '='
 || ''''
 || xml_process_data.g_key_gen
 || ''''
 || '';
 DBMS_OUTPUT.put_line (l_sql_qry);

 --PT_TRAP_EXCEPTION(1,sysdate,'s',l_sql_qry);

 EXECUTE IMMEDIATE (l_sql_qry);
 --insert into x values(l_sql_qry);
 END LOOP;
 --COMMIT;
 END proc_insert_mst_data;

 PROCEDURE final_xml_process (final_tab_name VARCHAR2)
 IS
 l_cnt_tab_in_xml NUMBER;
 l_cnt_lab_in_err_log NUMBER;
 l_cnt_null_in_err_log NUMBER;
 l_cnt_in_err_log NUMBER;
 l_table_name VARCHAR2 (100);
 l_sql_qry LONG;
 l_key_gen VARCHAR2 (100);
 BEGIN
 l_table_name := final_tab_name || '_LT';

 SELECT COUNT ( * )
 INTO l_cnt_tab_in_xml
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_process_data.g_xml_name;

 SELECT COUNT (DISTINCT table_name)
 INTO l_cnt_lab_in_err_log
 FROM po_m_error_log
 WHERE trn_id = xml_process_data.g_trn_id;

 SELECT COUNT (table_name)
 INTO l_cnt_null_in_err_log
 FROM po_m_error_log
 WHERE trn_id = xml_process_data.g_trn_id AND error IS NULL;

 SELECT COUNT (table_name)
 INTO l_cnt_in_err_log
 FROM po_m_error_log
 WHERE trn_id = xml_process_data.g_trn_id;

 IF l_cnt_tab_in_xml <> l_cnt_lab_in_err_log
 THEN
 UPDATE po_m_error_log
 SET error = 'Records Missing In relative Tables'
 WHERE trn_id = xml_process_data.g_trn_id AND error IS NULL;
 ELSIF l_cnt_null_in_err_log = l_cnt_in_err_log
 THEN
 UPDATE po_m_error_log
 SET error = 'Error Less Records'
 WHERE trn_id = xml_process_data.g_trn_id AND error IS NULL;
 END IF;

 SELECT sys_key_col
 INTO xml_process_data.g_key_col
 FROM po_xml_m_table_list
 WHERE xml_msg_name = xml_process_data.g_xml_name AND table_level = 1;

 l_sql_qry := 'INSERT INTO ' || l_table_name || ' SELECT ';

 FOR j IN ( SELECT column_name, column_id
 FROM user_tab_cols
 WHERE table_name = l_table_name
 ORDER BY column_id)
 LOOP
 IF j.column_name = xml_process_data.g_key_col
 THEN
 IF j.column_id = 1
 THEN
 l_sql_qry :=
 l_sql_qry || '''' || xml_process_data.g_key_gen || '''';
 ELSE
 l_sql_qry :=
 l_sql_qry
 || ','
 || ''''
 || xml_process_data.g_key_gen
 || '''';
 END IF;
 ELSIF j.column_name = 'MESSAGE'
 THEN
 IF j.column_id = 1
 THEN
 l_sql_qry :=
 l_sql_qry
 || 'NVL(xml_process_data.gen_error_str('
 || ''''
 || final_tab_name
 || '_ST'
 || ''''
 || ',ROWID),''Error Records Found Other relative Tables'') MESSAGE';
 ELSE
 l_sql_qry :=
 l_sql_qry
 || ','
 || 'NVL(xml_process_data.gen_error_str('
 || ''''
 || final_tab_name
 || '_ST'
 || ''''
 || ',ROWID),''Error Records Found Other relative Tables'') MESSAGE';
 END IF;
 ELSE
 IF j.column_id = 1
 THEN
 l_sql_qry := l_sql_qry || j.column_name;
 ELSE
 l_sql_qry := l_sql_qry || ',' || j.column_name;
 END IF;
 END IF;
 END LOOP;

 l_sql_qry := l_sql_qry || ' FROM ' || final_tab_name || '_ST';

 --PT_TRAP_EXCEPTION(1,sysdate,'s',l_sql_qry);
 EXECUTE IMMEDIATE (l_sql_qry);
 --insert into x values(l_sql_qry);
 --end if;
 END final_xml_process;
END EPISVOC.xml_process_data; 
/

