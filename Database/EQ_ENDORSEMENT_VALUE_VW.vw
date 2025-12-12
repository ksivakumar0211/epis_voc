CREATE OR REPLACE FORCE VIEW EPISVOC.EQ_ENDORSEMENT_VALUE_VW
(EQ_HIRE_ASSM_ID, CFS_NO, CFS_DATE, AGENT_CD, AGENT_CAT, 
 VCN, VESSEL_NO, VESSEL_NAME, ASSESS_AMT, ASSESS_SER_TAX, 
 ASSESS_TDS, ACT_AMT, ACT_SER_TAX, ACT_LESS_TDS, REFUND_AMT, 
 ASSESS_UNIT_VAL, ACT_UNIT_VAL, STATUS)
AS 
SELECT EQ_HIRE_ASSM_ID,      
CFS_NO,CFS_DATE, AGENT_CD, agent_cat,
VCN, VESSEL_NO,      
VESSEL_NAME, ASSESS_AMT, ASSESS_SER_TAX, ASSESS_TDS,      
ACT_AMT, ACT_SER_TAX, ACT_LESS_TDS,     
((ASSESS_AMT - ACT_AMT) + ( ASSESS_SER_TAX -ACT_SER_TAX) /*-(ASSESS_TDS-ACT_LESS_TDS)*/) REFUND_AMT,
ASSESS_UNIT_VAL,ACT_UNIT_VAL,EQ_ASSESS_PAY_CHECK_FN(CFS_NO) PAY_STATUS      
 FROM     
 (      
 SELECT DISTINCT EQ_HIRE_ASSM_ID,CFS_NO,CFS_DATE,AGENT_CD,agent_cat,
 VCN,vessel_no,VESSEL_NAME,           
assess_amt, assess_ser_tax,assess_tds,           
act_amt ,act_ser_tax,ROUND((act_amt+act_ser_tax)*(SELECT ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY ='eq.tdsVal')/100) FROM dual)) act_less_tds,
assess_unit_val,act_unit_val        
FROM            
(            
SELECT a.EQ_HIRE_ASSM_ID,b.CFS_NO,b.CFS_DATE, A.AGENT_CD,
(select AGENT_CATEGORY from EQ_TH_RESOURCE_INDENT
where RESOURCE_INDENT_ID = a.RESOURCE_INDENT_ID) agent_cat,
a.VCN,c.VESSEL_NO,c.VESSEL_NAME,              
assess_amt, assess_ser_tax,assess_tds,           
(SELECT CEIL(Eq_Endorsement_Chg_Fn(b.cfs_no)) endorsement_amt FROM dual) act_amt,           
(   
ROUND((SELECT ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.onlyservicetax')/100)*CEIL(Eq_Endorsement_Chg_Fn(b.cfs_no)) FROM dual))   
+   
ROUND((SELECT ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.edu_cess_on_st')/100)*(ROUND((SELECT ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.onlyservicetax')/100)*CEIL(Eq_Endorsement_Chg_Fn(b.cfs_no)) FROM dual))) FROM dual))   
+   
ROUND((SELECT ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.higher_edu_cess_on_st')/100)*(ROUND((SELECT ((SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY = 'eq.ass.onlyservicetax')/100)*CEIL(Eq_Endorsement_Chg_Fn(b.cfs_no)) FROM dual))) FROM dual))   
) act_ser_tax,
(select Eq_Assessment_Unit_Val_Fn(b.cfs_no) from dual) assess_unit_val,
(select Eq_Endorsement_Unit_Val_Fn(b.cfs_no) from dual) act_unit_val    
FROM EQ_TH_EQUIP_HIRE_ASS a,            
(SELECT EQ_HIRE_ASSM_ID,CFS_NO,CFS_DATE,SUM(AMT) assess_amt, SUM(SERVICE_TAX_AMT) assess_ser_tax, SUM(LESS_TDS_AMT)  assess_tds           
FROM EQ_TD_EQUIP_HIRE_ASS GROUP BY EQ_HIRE_ASSM_ID,CFS_NO,CFS_DATE) b,VS_VSINFO_VW c           
WHERE a.EQ_HIRE_ASSM_ID = b.EQ_HIRE_ASSM_ID           
AND a.VCN = c.CALINV_VCN           
)     
)
/



