CREATE OR REPLACE PROCEDURE "RPT_VS075_PROC" (
P_RECORDSET OUT SYS_REFCURSOR,
p_from_date varchar2,
p_to_date varchar2,
p_draft varchar2,
p_draft_type varchar2)
IS 
BEGIN 
 IF p_draft_type = 'above' THEN 
 OPEN P_RECORDSET FOR 
 SELECT * FROM VS_PILOTAGE_CERTF_VW WHERE DRAFT >= p_draft 
 AND TO_DATE(MOV_DT,'dd-mm-rrrr') BETWEEN TO_DATE(p_from_date,'dd-mm-rrrr')
 AND TO_DATE(p_to_date,'dd-mm-rrrr') order by MOV_DT;
 ELSE 
 OPEN P_RECORDSET FOR
 SELECT * FROM VS_PILOTAGE_CERTF_VW WHERE DRAFT < p_draft 
 AND TO_DATE(MOV_DT,'dd-mm-rrrr') BETWEEN TO_DATE(p_from_date,'dd-mm-rrrr')
 AND TO_DATE(p_to_date,'dd-mm-rrrr') order by MOV_DT;
 END IF;
END EPISVOC.RPT_VS075_PROC; 
/

