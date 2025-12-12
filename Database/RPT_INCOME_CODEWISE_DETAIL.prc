CREATE OR REPLACE PROCEDURE "RPT_INCOME_CODEWISE_DETAIL" (
P_RECORDSET      OUT     SYS_REFCURSOR,
P_from_date          varchar2,
P_to_date            varchar2,
p_marine_traffic     varchar2,
p_ass_refund         varchar2,
p_zone_id            varchar2,
p_gl_code            varchar2
)
is
begin
 OPEN P_RECORDSET FOR 
select m_t_flag, ZONE_ID, gl_code, gl_description, cfs_refund_no, asst_refund_date,vessel_no, VESSEL_NAME, AGENT,
  CR_AMT, CR_ST,CR_E_CESS,CR_HE_CESS,CR_TDS,CR_TOTAL,
 DR_AMT, DR_ST,DR_E_CESS,DR_HE_CESS,DR_TDS,DR_TOTAL,
 CASH_REF
from
(
SELECT  /* CASE
            WHEN a.agent_category = 'ST'
                 AND a.asst_refund_type = 'A'
               THEN 'Marine Assessment'
            WHEN a.agent_category != 'ST'
            AND a.asst_refund_type = 'A'
               THEN 'Traffic Assessment'
            WHEN a.agent_category = 'ST' AND a.asst_refund_type = 'R'
               THEN 'Marine Refund'
            WHEN a.agent_category != 'ST' AND a.asst_refund_type = 'R'
               THEN 'Traffic Refund'
         END m_t_flag,
         */
         case 
          when a.m_t_flag = 'Traffic Assessment' and a.gl_code in ('R743','R744','R745')
          then 'Pass Collection Assessment' 
          when a.m_t_flag = 'Traffic Refund' and a.gl_code in ('R743','R744','R745')
          then 'Pass Collection Refund'
          else a.m_t_flag
          end m_t_flag,         
         DECODE(nvl(A.ZONE_ID,'ZONE/1'),'ZONE/1','ZONE-A','ZONE/2','ZONE-B',nvl(A.ZONE_ID,'ZONE/1')) ZONE_ID,a.gl_code, a.gl_description, a.cfs_refund_no,
         TO_CHAR (a.TRANSACTION_DT, 'dd-mm-rrrr') AS asst_refund_date,
         a.vessel_no, decode(nvl(a.vessel_no,' '),' ',' ',initcap(a.vessel_name)||' - '|| substr(a.vessel_no,-4)) VESSEL_NAME,
         decode(nvl(a.agent_customer_id,' '),' ',' ',INITCAP(a.AGENT) || '/' || a.agent_customer_id ) AGENT, 
         CR_AMT, CR_ST,CR_E_CESS,CR_HE_CESS,CR_TDS,CR_TOTAL,
 DR_AMT, DR_ST,DR_E_CESS,DR_HE_CESS,DR_TDS,DR_TOTAL,
 CASH_REF
    FROM GN_GLCODE_WISE_REPORT_VW a
    WHERE to_date(transaction_dt,'dd/mm/rrrr') between to_date(P_from_date,'dd/mm/rrrr') and to_date(P_to_date,'dd/mm/rrrr')
    and nvl(A.ZONE_ID,'ZONE/1') = p_zone_id    --ZONE/1
 )
 where m_t_flag like decode(p_marine_traffic,'All',m_t_flag,p_marine_traffic)||'%'    --Marine/Traffic/All 
 and  m_t_flag like '%'||decode(p_ass_refund,'Both',m_t_flag,p_ass_refund)             -- Assessment/Refund/All 
 and gl_code = decode(p_gl_code,'All',gl_code,p_gl_code)
 order by ZONE_ID,m_t_flag,gl_code,asst_refund_date,cfs_refund_no desc;

end ; 
/

