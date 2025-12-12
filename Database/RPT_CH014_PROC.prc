CREATE OR REPLACE PROCEDURE EPISVOC.RPT_CH014_PROC (
P_RECORDSET OUT     SYS_REFCURSOR,
p_tran_no VARCHAR2) 
is
begin

--po_process_pkg.po_error_trap(p_tran_no);

delete from RPT_CH014_TEMP;

  insert into RPT_CH014_TEMP
  (LEAVY_DEMAND_ID,  
  LEAVY_DEMAND_DATE,
  NAME_OF_EMPLOYER,
  NAME_OF_VESSEL,
  VESSEL_NO, 
  NAME_OF_CARGO,    
  OPERATION,         
  QUANTITY,
  LEVY_AMT,
  LAVY_STAX,
  LAVY_EDU_CESS,
  LAVY_H_EDU_CESS,
  LAVY_RATE)
 (   
select a.TRAN_NO, 
a.TRAN_DT,
b.AGENT_NM,
c.VESSEL_NAME,
c.VESSEL_NO,
d.CARGO_CD_DESC,
decode(a.TYPE_OF_OPERATION,
         'N','STEVEDORE',
         'S','SHORE',
          NULL,decode(a.OP_AREA_CODE,
                       'SP/000007','C & F',
                       'SP/000008','ZONE-B')) operation,
a.QTY_OF_CARGO||' MT',
e.amt,
e.s_tax,
e.edu_cess,
e.h_edu_cess,
('Levy Wages @'||TO_CHAR(e.rate,'99.09')) LAVY_RATE
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='LA');

UPDATE RPT_CH014_TEMP
SET PFLA_AMT = (select e.amt
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='PFLA'), 
PFLA_stax = (select e.s_tax
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='PFLA'),
PFLA_edu_cess = (select e.edu_cess
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='PFLA'),
PFLA_h_edu_cess = (select e.h_edu_cess
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='PFLA'),
PFLA_rate= (select ('Pension Fund Wages @'||TO_CHAR(e.rate,'99.09')) PFLA_RATE
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='PFLA'),
tds=(select sum(tds)
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no);

UPDATE RPT_CH014_TEMP
SET TRLA_AMT = (select e.amt
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='TRLA'), 
TRLA_stax = (select e.s_tax
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='TRLA'),
TRLA_edu_cess = (select e.edu_cess
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='TRLA'),
TRLA_h_edu_cess = (select e.h_edu_cess
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='TRLA'),
trla_rate = (select ('Time Rage Wages @'||TO_CHAR(e.rate,'9999.09')) TRLA_RATE
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
and a.TRAN_NO=p_tran_no
and e.type='TRLA');

UPDATE RPT_CH014_TEMP
SET tds=(select sum(tds)
from CHLP_TH_ADV_LEVY_CHG a, po_mh_agent b, VS_VSINFO_ENDR_VW c, vs_m_cargomst d, CHLP_Td_ADV_LEVY_CHG e
where a.STEVEDORE_AGENT=b.PARTY_CD
and a.VCN=c.CALINV_VCN
and a.CARGO_CD=d.CARGO_CD
and a.TRAN_NO=e.TRAN_NO
and LEAVY_DEMAND_ID=a.TRAN_NO
--and a.STEVEDORE_AGENT=p_agent
--and a.VCN=p_vcn
and a.TRAN_NO=p_tran_no
group by a.TRAN_NO);

/*UPDATE RPT_CH014_TEMP
SET TOTAL_AMOUNT=NVL(TIME_RATE_WAGES,0)+NVL(PENSION_FUND,0)+NVL(LEVY_AMOUNT,0)+NVL(STAX,0),
RUPEES_IN_WORD=GN_NUMBER_TO_WORD_FN((NVL(TIME_RATE_WAGES,0)+NVL(PENSION_FUND,0)+NVL(LEVY_AMOUNT,0)+NVL(STAX,0)),'');*/

commit;


 OPEN P_RECORDSET FOR
  select * from RPT_CH014_TEMP
  ORDER BY leavy_demand_id, LEAVY_DEMAND_DATE;

  end ; 
/

