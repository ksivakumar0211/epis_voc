CREATE OR REPLACE PROCEDURE "RPT_INCOME_CODEWISE_ABST" (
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
 
select x.*, 
case
 when x.m_t_flag like 'Marine%'
 then 'Marine'
 when x.m_t_flag like 'Traffic%'
 then 'Traffic'
 when x.m_t_flag like 'Pass%'
 then 'Pass Collection'
 else x.m_t_flag
end marine_trafic
 from
(
select  /*
        case 
          when a.m_t_flag = 'Traffic Assessment' and a.gl_code in ('R743','R744','R745')
          then 'Pass Collection Assessment' 
          when a.m_t_flag = 'Traffic Refund' and a.gl_code in ('R743','R744','R745')
          then 'Pass Collection Refund'
          else a.m_t_flag
          end m_t_flag,
          */
        case 
          when a.m_t_flag like 'Traffic%' and a.gl_code in ('R743','R744','R745')
          then 'Pass Collection' 
          when a.m_t_flag like 'Traffic%' and a.gl_code not in ('R743','R744','R745')
          then 'Traffic'
          when a.m_t_flag like 'Marine%' 
          then 'Marine'
          else a.m_t_flag
          end m_t_flag,
DECODE(nvl(A.ZONE_ID,'ZONE/1'),'ZONE/1','ZONE-A','ZONE/2','ZONE-B',nvl(A.ZONE_ID,'ZONE/1')) ZONE_ID,a.gl_code,a.gl_description,
sum(CR_AMT), sum(CR_ST),sum(CR_E_CESS),sum(CR_HE_CESS),sum(CR_TDS), sum(DR_AMT), sum(DR_ST),sum(DR_E_CESS),sum(DR_HE_CESS),sum(DR_TDS),
(sum(CR_TOTAL)-sum(DR_TOTAL)) NET,
(sum(CR_AMT)-sum(DR_AMT)) ACCOUNTS
   FROM GN_GLCODE_WISE_REPORT_VW a WHERE to_date(TRANSACTION_DT, 'dd-mm-rrrr')  BETWEEN to_date(P_from_date,'dd-mm-rrrr') AND to_date(P_to_date,'dd-mm-rrrr')
    and nvl(A.ZONE_ID,'ZONE/1') = p_zone_id                       --ZONE/1
    GROUP BY  
       case 
          when a.m_t_flag like 'Traffic%' and a.gl_code in ('R743','R744','R745')
          then 'Pass Collection' 
          when a.m_t_flag like 'Traffic%' and a.gl_code not in ('R743','R744','R745')
          then 'Traffic'
          when a.m_t_flag like 'Marine%' 
          then 'Marine'
          else a.m_t_flag
          end,
         DECODE(nvl(A.ZONE_ID,'ZONE/1'),'ZONE/1','ZONE-A','ZONE/2','ZONE-B',nvl(A.ZONE_ID,'ZONE/1')), a.gl_code,a.gl_description     
 ) x
 where m_t_flag like decode(p_marine_traffic,'All',m_t_flag,p_marine_traffic)||'%'      --Marine/Traffic/All 
 --and  m_t_flag like '%'||decode(p_ass_refund,'All',m_t_flag,p_ass_refund)               -- Assessment/Refund/All 
 and gl_code = decode(p_gl_code,'All',gl_code,p_gl_code)
 ORDER BY  ZONE_ID, m_t_flag, gl_code, gl_description;
 
end ; 
/

