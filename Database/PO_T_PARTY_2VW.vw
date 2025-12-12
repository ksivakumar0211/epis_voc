CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_PARTY_2VW
(PARTY_CD, AGENT_NM, ACTIVE_FLAG, AGENT_CATEGORY, MESSAGE_FIELD)
AS 
SELECT b.PARTY_CD, a.agent_nm,GN_AGENT_VALID_CHK_FN (b.PARTY_CD,b.AGENT_CATEGORY,'F') active_flag,b.AGENT_CATEGORY ,
GN_AGENT_VALID_CHK_FN (b.PARTY_CD,b.AGENT_CATEGORY,'M') message_field
       FROM   po_mh_agent a,PO_MD_AGENT_BANK b 
       where a.PARTY_CD =b.PARTY_CD  
       and a.DEL_FLAG ='N' 
       and b.AGENT_CATEGORY is not null
       and b.AGENT_CATEGORY not in ('LI','LN')
       --and b.BANK_NAME is not null
       --and b.BRANCH_NAME is not null
       --and b.MICR_CODE is not null
       --and b.ACCOUNT_NUMBER is not null
   ORDER BY   a.AGENT_NM
/



