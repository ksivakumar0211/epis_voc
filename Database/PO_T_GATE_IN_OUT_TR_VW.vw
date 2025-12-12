CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_GATE_IN_OUT_TR_VW
(GATE_NAME, GATE_INOUT_FLAG, GATE_IN_PERSON, GATE_IN_CONTACT_NO, PURPOSE_OF_VISIT, 
 GATE_INOUT_TIME, STATUS_FLAG, GATE_INOUT_DOCUMENT_NO)
AS 
Select v.gate_name, decode(g.gate_inout_flag,'I','In','O','Out') gate_inout_flag, g.gate_in_person,
 g.gate_in_contact_no, g.purpose_of_visit, g.gate_inout_time, decode(g.status_flag,'S','Submit','D','Draft') status_flag, g.gate_inout_document_no 
 From PO_T_GATE_IN_OUT_TR g, PO_GATE_INOUT_ID_VW v
 WHERE g.gate_id = v.gate_id 
 AND to_date(g.gate_inout_time,'dd/mm/rrrr') = to_date(v.gate_operation_date,'dd/mm/rrrr')
 AND SHIFT=(select SHIFT_ID from CHLP_M_SHIFT  where to_date(to_char(g.gate_inout_time,'dd/mm/rrrr hh:mi:ss AM'),'dd/mm/rrrr hh:mi:ss AM') 
 between to_date(to_char(to_date(g.gate_inout_time,'dd/mm/rrrr hh:mi:ss AM'),'dd/mm/rrrr')||' '||to_char(SHIFT_START,'hh:mi:ss: AM') ,'dd/mm/rrrr hh:mi:ss AM')
 and to_date(to_char(to_date(g.gate_inout_time,'dd/mm/rrrr hh:mi:ss AM'),'dd/mm/rrrr')||' '||to_char(SHIFT_END,'hh:mi:ss: AM'),'dd/mm/rrrr hh:mi:ss AM'))
/



