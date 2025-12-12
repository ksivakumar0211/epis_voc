CREATE OR REPLACE PACKAGE "XML_PROCESS_DATA" 
as
/*******************************************************************************
 file name: XML_PROCESS_DATA.pks

 description: this file contains EPISVOC.XML_PROCESS_DATA related procedure and functions

  version log

version  date(mm/dd/yyyy)  developer                cr#/release      description
-------  -----------       --------                 -----------   ---------------------------------
1.0      25-jul-2012       Arnab                     Development    Initial Creation
2.0      24-Nov-2012       Subhabrata                UT and SIT solutions 
3.0      28-Nov-2012       Subhabrata                UAT phase 
*******************************************************************************/
g_trn_id varchar2(20);
g_xml_name varchar2(20);
g_key_gen varchar2(20);
g_key_col varchar2(30);
procedure find_xml_wise_tab_proc(xml_name varchar2);
procedure find_xml_wise_tab_proc(xml_name varchar2,f_key_val out varchar2);
procedure key_gen_proc(xml_name varchar2,len number,pad char,key_gen OUT VARCHAR2);
procedure err_find_proc(final_tab_name varchar2);
function gen_error_str(t_name varchar2,ref_id rowid) return varchar2;
--procedure final_xml_process(final_tab_name varchar2);
procedure final_xml_process(final_tab_name varchar2);
procedure proc_delete_stage_table;
function dup_chk_fn(xml_name varchar2,val_str varchar2) return boolean;
procedure proc_insert_mst_data;
procedure po_error_trap(f_msg varchar2);
end; 
/

