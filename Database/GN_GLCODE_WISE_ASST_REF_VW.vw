CREATE OR REPLACE FORCE VIEW EPISVOC.GN_GLCODE_WISE_ASST_REF_VW
(TRANSACTION_DT, ASST_REFUND_TYPE, AGENT_CATEGORY, GL_CODE, GL_DESCRIPTION, 
 CFS_REFUND_NO, ASST_REFUND_DATE, VESSEL_NO, VESSEL_NAME, AGENT_CUSTOMER_ID, 
 AGENT, ASSESS_REFUND_AMT, ZONE_ID)
AS 
(SELECT a.transaction_dt, 'A', a.agent_category, a.gl_code,
           b.gl_description, a.ref_cfs_no, a.ref_assessment_date, a.vessel_no,
           a.vessel_name, a.agent_customer_id, a.agent_customer_name AS AGENT,
           a.ref_assess_amt, ZONE_ID
      FROM gn_th_invoice a, gn_m_gl b
     WHERE a.gl_code = b.gl_code
     AND   a.TYPE_OF_TRANSACTION = 'A'
     AND   a.PAYMENT_REALISED_FLAG = 'Y'
     )
    UNION
    (
    SELECT a.transaction_dt, 'R', a.agent_category, a.gl_code,
           b.gl_description, a.ref_refund_no, a.ref_refund_date, a.vessel_no,
           a.vessel_name, a.agent_customer_id, a.agent_customer_name AS AGENT,
           a.ref_refund_amt, ZONE_ID
      FROM gn_th_invoice a, gn_m_gl b
     WHERE a.gl_code = b.gl_code AND a.ref_refund_amt > 0
     AND   a.TYPE_OF_TRANSACTION = 'E'
     AND   a.PAYMENT_REALISED_FLAG = 'Y'
     )
     ORDER BY gl_code
/



